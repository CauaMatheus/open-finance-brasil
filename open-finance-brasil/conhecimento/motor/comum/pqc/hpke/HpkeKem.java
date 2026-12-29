package net.openid.conformance.pqc.hpke;

import java.security.SecureRandom;

import static net.openid.conformance.pqc.hpke.HpkeBytes.ascii;
import static net.openid.conformance.pqc.hpke.HpkeBytes.concat;
import static net.openid.conformance.pqc.hpke.HpkeBytes.i2osp;

/**
 * The HPKE KEM interface (draft-ietf-hpke-hpke-06 Section 4.1), for the post-quantum KEMs of draft-ietf-hpke-pq-05.
 * Keys and encapsulations are the serialized byte strings, which for these KEMs is the identity encoding.
 */
public interface HpkeKem {

	record KeyPair(byte[] privateKey, byte[] publicKey) {
	}

	record Encapsulation(byte[] sharedSecret, byte[] enc) {
	}

	int getId();

	int getNsecret();

	int getNenc();

	int getNpk();

	int getNsk();

	/** Length of the randomness EncapDerand takes. */
	int getNrandom();

	/** DeriveKeyPair(ikm), which uses SHAKE256 LabeledDerive with the KEM's own suite_id. */
	KeyPair deriveKeyPair(byte[] ikm);

	/** DecapsToEncaps: recomputes the public key from the (seed format) private key. */
	byte[] publicKeyFromPrivate(byte[] privateKey);

	/** EncapDerand(pkR, randomness), draft-ietf-hpke-hpke-06 Appendix C.1. */
	Encapsulation encapDerand(byte[] publicKey, byte[] randomness);

	/** @throws HpkeException (DecapError) if the encapsulation or the key is invalid */
	byte[] decap(byte[] enc, byte[] privateKey);

	default KeyPair generateKeyPair(SecureRandom random) {
		byte[] ikm = new byte[getNsk()];
		random.nextBytes(ikm);
		return deriveKeyPair(ikm);
	}

	default Encapsulation encap(byte[] publicKey, SecureRandom random) {
		byte[] randomness = new byte[getNrandom()];
		random.nextBytes(randomness);
		return encapDerand(publicKey, randomness);
	}

	static HpkeKem forId(int id) {
		for (MlKem kem : MlKem.values()) {
			if (kem.getId() == id) {
				return kem;
			}
		}
		for (HybridKem kem : HybridKem.values()) {
			if (kem.getId() == id) {
				return kem;
			}
		}
		throw new IllegalArgumentException("Unsupported HPKE KEM id 0x" + Integer.toHexString(id));
	}

	/** suite_id = "KEM" || I2OSP(kem_id, 2), used for LabeledDerive inside the KEM. */
	static byte[] kemSuiteId(int kemId) {
		return concat(ascii("KEM"), i2osp(kemId, 2));
	}
}
