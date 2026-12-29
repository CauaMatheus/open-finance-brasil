package net.openid.conformance.pqc.hpke;

import org.bouncycastle.crypto.InvalidCipherTextException;

import java.security.SecureRandom;

/**
 * An HPKE ciphersuite (KEM, KDF, AEAD) implementing the base and PSK modes of draft-ietf-hpke-hpke-06 with both the
 * one-stage and two-stage key schedules. BouncyCastle's own HPKE only has the two-stage HKDF schedule, which the
 * JOSE PQ/T algorithms (all SHAKE256) cannot use.
 */
public final class Hpke {

	public static final byte MODE_BASE = 0x00;
	public static final byte MODE_PSK = 0x01;

	private final HpkeKem kem;
	private final HpkeKdf kdf;
	private final HpkeAead aead;
	private final byte[] suiteId;

	public Hpke(HpkeKem kem, HpkeKdf kdf, HpkeAead aead) {
		this.kem = kem;
		this.kdf = kdf;
		this.aead = aead;
		this.suiteId = HpkeBytes.concat(HpkeBytes.ascii("HPKE"), HpkeBytes.i2osp(kem.getId(), 2), HpkeBytes.i2osp(kdf.getId(), 2), HpkeBytes.i2osp(aead.getId(), 2));
	}

	public HpkeKem getKem() {
		return kem;
	}

	public HpkeKdf getKdf() {
		return kdf;
	}

	public HpkeAead getAead() {
		return aead;
	}

	public record SenderSetup(byte[] enc, Context context) {
	}

	// ---------------------------------------------------------------- setup

	public SenderSetup setupBaseS(byte[] pkR, byte[] info, SecureRandom random) {
		return setupS(kem.encap(pkR, random), MODE_BASE, info, new byte[0], new byte[0]);
	}

	/** SetupBaseS with fixed encapsulation randomness (ikmE), for reproducing test vectors. */
	public SenderSetup setupBaseSDerand(byte[] pkR, byte[] info, byte[] ikmE) {
		return setupS(kem.encapDerand(pkR, ikmE), MODE_BASE, info, new byte[0], new byte[0]);
	}

	public Context setupBaseR(byte[] enc, byte[] skR, byte[] info) {
		return keySchedule(MODE_BASE, kem.decap(enc, skR), info, new byte[0], new byte[0]);
	}

	public SenderSetup setupPskS(byte[] pkR, byte[] info, byte[] psk, byte[] pskId, SecureRandom random) {
		return setupS(kem.encap(pkR, random), MODE_PSK, info, psk, pskId);
	}

	public Context setupPskR(byte[] enc, byte[] skR, byte[] info, byte[] psk, byte[] pskId) {
		return keySchedule(MODE_PSK, kem.decap(enc, skR), info, psk, pskId);
	}

	private SenderSetup setupS(HpkeKem.Encapsulation encapsulation, byte mode, byte[] info, byte[] psk, byte[] pskId) {
		return new SenderSetup(encapsulation.enc(), keySchedule(mode, encapsulation.sharedSecret(), info, psk, pskId));
	}

	// ---------------------------------------------------------------- single-shot API (Section 6.1)

	public record Sealed(byte[] enc, byte[] ciphertext) {
	}

	public Sealed seal(byte[] pkR, byte[] info, byte[] aad, byte[] plaintext, SecureRandom random) {
		SenderSetup setup = setupBaseS(pkR, info, random);
		return new Sealed(setup.enc(), setup.context().seal(aad, plaintext));
	}

	/** @throws HpkeException if decapsulation or decryption fails */
	public byte[] open(byte[] enc, byte[] skR, byte[] info, byte[] aad, byte[] ciphertext) {
		return setupBaseR(enc, skR, info).open(aad, ciphertext);
	}

	// ---------------------------------------------------------------- key schedule (Section 5.1)

	Context keySchedule(byte mode, byte[] sharedSecret, byte[] info, byte[] psk, byte[] pskId) {
		verifyPskInputs(mode, psk, pskId);
		int nk = aead.getNk();
		int nn = aead.getNn();
		int nh = kdf.getNh();
		byte[] key;
		byte[] baseNonce;
		byte[] exporterSecret;
		if (kdf.isOneStage()) {
			byte[] secrets = HpkeBytes.concat(HpkeBytes.lengthPrefixed(psk), HpkeBytes.lengthPrefixed(sharedSecret));
			byte[] context = HpkeBytes.concat(new byte[]{mode}, HpkeBytes.lengthPrefixed(pskId), HpkeBytes.lengthPrefixed(info));
			byte[] secret = kdf.labeledDerive(suiteId, secrets, "secret", context, nk + nn + nh);
			key = HpkeBytes.slice(secret, 0, nk);
			baseNonce = HpkeBytes.slice(secret, nk, nk + nn);
			exporterSecret = HpkeBytes.slice(secret, nk + nn, secret.length);
		} else {
			byte[] pskIdHash = kdf.labeledExtract(suiteId, new byte[0], "psk_id_hash", pskId);
			byte[] infoHash = kdf.labeledExtract(suiteId, new byte[0], "info_hash", info);
			byte[] context = HpkeBytes.concat(new byte[]{mode}, pskIdHash, infoHash);
			byte[] secret = kdf.labeledExtract(suiteId, sharedSecret, "secret", psk);
			key = kdf.labeledExpand(suiteId, secret, "key", context, nk);
			baseNonce = kdf.labeledExpand(suiteId, secret, "base_nonce", context, nn);
			exporterSecret = kdf.labeledExpand(suiteId, secret, "exp", context, nh);
		}
		return new Context(key, baseNonce, exporterSecret);
	}

	private static void verifyPskInputs(byte mode, byte[] psk, byte[] pskId) {
		boolean gotPsk = psk.length != 0;
		boolean gotPskId = pskId.length != 0;
		if (gotPsk != gotPskId) {
			throw new HpkeException("Inconsistent PSK inputs");
		}
		if (gotPsk && mode == MODE_BASE) {
			throw new HpkeException("PSK input provided when not needed");
		}
		if (!gotPsk && mode == MODE_PSK) {
			throw new HpkeException("Missing required PSK input");
		}
	}

	/** An encryption context (Section 5.2). Not thread safe: Seal/Open advance the sequence number. */
	public final class Context {

		private final byte[] key;
		private final byte[] baseNonce;
		private final byte[] exporterSecret;
		private long seq;

		Context(byte[] key, byte[] baseNonce, byte[] exporterSecret) {
			this.key = key;
			this.baseNonce = baseNonce;
			this.exporterSecret = exporterSecret;
		}

		public byte[] seal(byte[] aad, byte[] plaintext) {
			byte[] ct = aead.seal(key, computeNonce(seq), aad, plaintext);
			incrementSeq();
			return ct;
		}

		public byte[] open(byte[] aad, byte[] ciphertext) {
			byte[] pt;
			try {
				pt = aead.open(key, computeNonce(seq), aad, ciphertext);
			} catch (InvalidCipherTextException e) {
				throw new HpkeException("OpenError: " + e.getMessage(), e);
			}
			incrementSeq();
			return pt;
		}

		public byte[] export(byte[] exporterContext, int length) {
			if (kdf.isOneStage()) {
				return kdf.labeledDerive(suiteId, exporterSecret, "sec", exporterContext, length);
			}
			return kdf.labeledExpand(suiteId, exporterSecret, "sec", exporterContext, length);
		}

		byte[] getKey() {
			return key.clone();
		}

		byte[] getBaseNonce() {
			return baseNonce.clone();
		}

		byte[] getExporterSecret() {
			return exporterSecret.clone();
		}

		/** Jumps to a sequence number, so non-contiguous test vector encryptions can be reproduced. */
		void setSeq(long seq) {
			this.seq = seq;
		}

		private byte[] computeNonce(long s) {
			return HpkeBytes.xor(baseNonce, HpkeBytes.i2osp(s, baseNonce.length));
		}

		private void incrementSeq() {
			if (seq == Long.MAX_VALUE) {
				throw new HpkeException("MessageLimitReachedError");
			}
			seq++;
		}
	}
}
