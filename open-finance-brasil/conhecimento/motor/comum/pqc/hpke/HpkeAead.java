package net.openid.conformance.pqc.hpke;

import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.engines.AESEngine;
import org.bouncycastle.crypto.modes.AEADCipher;
import org.bouncycastle.crypto.modes.ChaCha20Poly1305;
import org.bouncycastle.crypto.modes.GCMBlockCipher;
import org.bouncycastle.crypto.params.AEADParameters;
import org.bouncycastle.crypto.params.KeyParameter;

import java.util.function.Supplier;

/** The HPKE AEADs of draft-ietf-hpke-hpke-06 Section 7.3. JOSE PQ/T algorithms only use AES-256-GCM. */
public enum HpkeAead {

	AES_128_GCM(0x0001, 16, () -> GCMBlockCipher.newInstance(AESEngine.newInstance())),
	AES_256_GCM(0x0002, 32, () -> GCMBlockCipher.newInstance(AESEngine.newInstance())),
	CHACHA20_POLY1305(0x0003, 32, ChaCha20Poly1305::new);

	public static final int NONCE_LENGTH = 12;
	public static final int TAG_LENGTH = 16;

	private final int id;
	private final int nk;
	private final Supplier<AEADCipher> cipher;

	HpkeAead(int id, int nk, Supplier<AEADCipher> cipher) {
		this.id = id;
		this.nk = nk;
		this.cipher = cipher;
	}

	public static HpkeAead forId(int id) {
		for (HpkeAead aead : values()) {
			if (aead.id == id) {
				return aead;
			}
		}
		throw new IllegalArgumentException("Unsupported HPKE AEAD id 0x" + Integer.toHexString(id));
	}

	public int getId() {
		return id;
	}

	public int getNk() {
		return nk;
	}

	public int getNn() {
		return NONCE_LENGTH;
	}

	byte[] seal(byte[] key, byte[] nonce, byte[] aad, byte[] plaintext) {
		try {
			return run(true, key, nonce, aad, plaintext);
		} catch (InvalidCipherTextException e) {
			throw new IllegalStateException("AEAD encryption failed", e);
		}
	}

	byte[] open(byte[] key, byte[] nonce, byte[] aad, byte[] ciphertext) throws InvalidCipherTextException {
		if (ciphertext.length < TAG_LENGTH) {
			throw new InvalidCipherTextException("Ciphertext is shorter than the authentication tag");
		}
		return run(false, key, nonce, aad, ciphertext);
	}

	private byte[] run(boolean encrypt, byte[] key, byte[] nonce, byte[] aad, byte[] input) throws InvalidCipherTextException {
		AEADCipher c = cipher.get();
		c.init(encrypt, new AEADParameters(new KeyParameter(key), TAG_LENGTH * 8, nonce, aad));
		byte[] out = new byte[c.getOutputSize(input.length)];
		int len = c.processBytes(input, 0, input.length, out, 0);
		len += c.doFinal(out, len);
		return len == out.length ? out : java.util.Arrays.copyOf(out, len);
	}
}
