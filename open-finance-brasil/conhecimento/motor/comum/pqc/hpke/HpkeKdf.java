package net.openid.conformance.pqc.hpke;

import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.digests.SHA256Digest;
import org.bouncycastle.crypto.digests.SHA384Digest;
import org.bouncycastle.crypto.digests.SHA512Digest;
import org.bouncycastle.crypto.digests.SHAKEDigest;
import org.bouncycastle.crypto.macs.HMac;
import org.bouncycastle.crypto.params.KeyParameter;

import java.util.function.Supplier;

import static net.openid.conformance.pqc.hpke.HpkeBytes.ascii;
import static net.openid.conformance.pqc.hpke.HpkeBytes.concat;
import static net.openid.conformance.pqc.hpke.HpkeBytes.i2osp;
import static net.openid.conformance.pqc.hpke.HpkeBytes.lengthPrefixed;

/**
 * HPKE KDFs: the two-stage HKDFs of draft-ietf-hpke-hpke-06 Table 3 and the one-stage SHAKE KDFs of
 * draft-ietf-hpke-pq-05 Section 5. The JOSE PQ/T algorithms only use SHAKE256; HKDF is here so the
 * implementation can be checked against all the draft-ietf-hpke-pq test vectors.
 *
 * <p>TurboSHAKE (0x0012, 0x0013) is not implemented: BouncyCastle (1.84) has no TurboSHAKE and JOSE does not use it.</p>
 */
public enum HpkeKdf {

	HKDF_SHA256(0x0001, 32, false, SHA256Digest::new),
	HKDF_SHA384(0x0002, 48, false, SHA384Digest::new),
	HKDF_SHA512(0x0003, 64, false, SHA512Digest::new),
	SHAKE128(0x0010, 32, true, () -> new SHAKEDigest(128)),
	SHAKE256(0x0011, 64, true, () -> new SHAKEDigest(256));

	private static final byte[] VERSION = ascii("HPKE-v1");

	private final int id;
	private final int nh;
	private final boolean oneStage;
	private final Supplier<Digest> digest;

	HpkeKdf(int id, int nh, boolean oneStage, Supplier<Digest> digest) {
		this.id = id;
		this.nh = nh;
		this.oneStage = oneStage;
		this.digest = digest;
	}

	public static HpkeKdf forId(int id) {
		for (HpkeKdf kdf : values()) {
			if (kdf.id == id) {
				return kdf;
			}
		}
		throw new IllegalArgumentException("Unsupported HPKE KDF id 0x" + Integer.toHexString(id));
	}

	public int getId() {
		return id;
	}

	public int getNh() {
		return nh;
	}

	public boolean isOneStage() {
		return oneStage;
	}

	// ---------------------------------------------------------------- one-stage

	/** Derive(ikm, L) = SHAKE(M = ikm, d = 8 * L). */
	byte[] derive(byte[] ikm, int length) {
		requireOneStage();
		SHAKEDigest shake = (SHAKEDigest) digest.get();
		shake.update(ikm, 0, ikm.length);
		byte[] out = new byte[length];
		shake.doFinal(out, 0, length);
		return out;
	}

	/** LabeledDerive, draft-ietf-hpke-hpke-06 Section 4.4. */
	byte[] labeledDerive(byte[] suiteId, byte[] ikm, String label, byte[] context, int length) {
		byte[] labeledIkm = concat(ikm, VERSION, suiteId, lengthPrefixed(ascii(label)), i2osp(length, 2), context);
		return derive(labeledIkm, length);
	}

	// ---------------------------------------------------------------- two-stage

	byte[] extract(byte[] salt, byte[] ikm) {
		requireTwoStage();
		HMac hmac = new HMac(digest.get());
		hmac.init(new KeyParameter(salt.length == 0 ? new byte[nh] : salt));
		hmac.update(ikm, 0, ikm.length);
		byte[] prk = new byte[nh];
		hmac.doFinal(prk, 0);
		return prk;
	}

	byte[] expand(byte[] prk, byte[] info, int length) {
		requireTwoStage();
		if (length > 255 * nh) {
			throw new IllegalArgumentException("HKDF output length " + length + " is too long");
		}
		HMac hmac = new HMac(digest.get());
		hmac.init(new KeyParameter(prk));
		byte[] out = new byte[length];
		byte[] t = new byte[0];
		int pos = 0;
		for (int counter = 1; pos < length; counter++) {
			hmac.update(t, 0, t.length);
			hmac.update(info, 0, info.length);
			hmac.update((byte) counter);
			t = new byte[nh];
			hmac.doFinal(t, 0);
			int n = Math.min(nh, length - pos);
			System.arraycopy(t, 0, out, pos, n);
			pos += n;
		}
		return out;
	}

	byte[] labeledExtract(byte[] suiteId, byte[] salt, String label, byte[] ikm) {
		return extract(salt, concat(VERSION, suiteId, ascii(label), ikm));
	}

	byte[] labeledExpand(byte[] suiteId, byte[] prk, String label, byte[] info, int length) {
		return expand(prk, concat(i2osp(length, 2), VERSION, suiteId, ascii(label), info), length);
	}

	private void requireOneStage() {
		if (!oneStage) {
			throw new IllegalStateException(this + " is a two-stage KDF");
		}
	}

	private void requireTwoStage() {
		if (oneStage) {
			throw new IllegalStateException(this + " is a one-stage KDF");
		}
	}
}
