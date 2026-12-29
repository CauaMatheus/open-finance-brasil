package net.openid.conformance.pqc.hpke;

import org.bouncycastle.crypto.SecretWithEncapsulation;
import org.bouncycastle.pqc.crypto.mlkem.MLKEMExtractor;
import org.bouncycastle.pqc.crypto.mlkem.MLKEMGenerator;
import org.bouncycastle.pqc.crypto.mlkem.MLKEMParameters;
import org.bouncycastle.pqc.crypto.mlkem.MLKEMPrivateKeyParameters;
import org.bouncycastle.pqc.crypto.mlkem.MLKEMPublicKeyParameters;

/**
 * ML-KEM as an HPKE KEM, draft-ietf-hpke-pq-05 Section 3. The private key is always the 64-byte seed d || z,
 * never the expanded decapsulation key.
 *
 * <p>The seed-level methods ({@link #publicKeyFromSeed}, {@link #encapsDerand}, {@link #decaps}) are the
 * FIPS 203 functions the hybrid KEMs of draft-irtf-cfrg-concrete-hybrid-kems build on.</p>
 */
public enum MlKem implements HpkeKem {

	ML_KEM_512(0x0040, MLKEMParameters.ml_kem_512, 2, 800, 768),
	ML_KEM_768(0x0041, MLKEMParameters.ml_kem_768, 3, 1184, 1088),
	ML_KEM_1024(0x0042, MLKEMParameters.ml_kem_1024, 4, 1568, 1568);

	public static final int SEED_LENGTH = 64;
	public static final int SHARED_SECRET_LENGTH = 32;
	public static final int ENCAPS_RANDOMNESS_LENGTH = 32;

	private static final int Q = 3329;

	private final int id;
	// enum constants serialize by name, so this is never written
	private final transient MLKEMParameters parameters;
	private final int k;
	private final int encapsulationKeyLength;
	private final int ciphertextLength;

	MlKem(int id, MLKEMParameters parameters, int k, int encapsulationKeyLength, int ciphertextLength) {
		this.id = id;
		this.parameters = parameters;
		this.k = k;
		this.encapsulationKeyLength = encapsulationKeyLength;
		this.ciphertextLength = ciphertextLength;
	}

	@Override
	public int getId() {
		return id;
	}

	@Override
	public int getNsecret() {
		return SHARED_SECRET_LENGTH;
	}

	@Override
	public int getNenc() {
		return ciphertextLength;
	}

	@Override
	public int getNpk() {
		return encapsulationKeyLength;
	}

	@Override
	public int getNsk() {
		return SEED_LENGTH;
	}

	@Override
	public int getNrandom() {
		return ENCAPS_RANDOMNESS_LENGTH;
	}

	@Override
	public KeyPair deriveKeyPair(byte[] ikm) {
		byte[] dk = HpkeKdf.SHAKE256.labeledDerive(HpkeKem.kemSuiteId(id), ikm, "DeriveKeyPair", new byte[0], SEED_LENGTH);
		return new KeyPair(dk, publicKeyFromSeed(dk));
	}

	@Override
	public byte[] publicKeyFromPrivate(byte[] privateKey) {
		return publicKeyFromSeed(privateKey);
	}

	@Override
	public Encapsulation encapDerand(byte[] publicKey, byte[] randomness) {
		return encapsDerand(publicKey, randomness);
	}

	@Override
	public byte[] decap(byte[] enc, byte[] privateKey) {
		return decaps(privateKey, enc);
	}

	// ---------------------------------------------------------------- FIPS 203 functions on the seed format

	/** KeyGen_internal(seed[0:32], seed[32:64]), returning the encapsulation key. */
	public byte[] publicKeyFromSeed(byte[] seed) {
		return privateKey(seed).getPublicKeyParameters().getEncoded();
	}

	/** Encaps with the 32-byte message m supplied, so test vectors can be reproduced. */
	public Encapsulation encapsDerand(byte[] encapsulationKey, byte[] m) {
		if (m.length != ENCAPS_RANDOMNESS_LENGTH) {
			throw new IllegalArgumentException("ML-KEM encapsulation randomness must be 32 bytes");
		}
		checkEncapsulationKey(encapsulationKey);
		SecretWithEncapsulation result = new MLKEMGenerator(null)
			.internalGenerateEncapsulated(new MLKEMPublicKeyParameters(parameters, encapsulationKey), m);
		return new Encapsulation(result.getSecret(), result.getEncapsulation());
	}

	public byte[] decaps(byte[] seed, byte[] ciphertext) {
		if (ciphertext.length != ciphertextLength) {
			throw new HpkeException("DecapError: " + name() + " ciphertext is " + ciphertext.length + " bytes, expected " + ciphertextLength);
		}
		return new MLKEMExtractor(privateKey(seed)).extractSecret(ciphertext);
	}

	/**
	 * The FIPS 203 Section 7.2 encapsulation key checks: the type check (length) and the modulus check (every
	 * 12-bit coefficient of the encoded vector is below q). An HPKE EncapError if either fails.
	 */
	void checkEncapsulationKey(byte[] ek) {
		if (ek.length != encapsulationKeyLength) {
			throw new HpkeException("EncapError: " + name() + " encapsulation key is " + ek.length + " bytes, expected " + encapsulationKeyLength);
		}
		int polyBytes = 384 * k;
		for (int i = 0; i < polyBytes; i += 3) {
			int b0 = ek[i] & 0xFF;
			int b1 = ek[i + 1] & 0xFF;
			int b2 = ek[i + 2] & 0xFF;
			int c0 = b0 | ((b1 & 0x0F) << 8);
			int c1 = (b1 >> 4) | (b2 << 4);
			if (c0 >= Q || c1 >= Q) {
				throw new HpkeException("EncapError: " + name() + " encapsulation key fails the FIPS 203 modulus check");
			}
		}
	}

	private MLKEMPrivateKeyParameters privateKey(byte[] seed) {
		if (seed.length != SEED_LENGTH) {
			// BouncyCastle would otherwise treat other lengths as an expanded decapsulation key
			throw new HpkeException(name() + " private key must be the 64-byte seed, not " + seed.length + " bytes");
		}
		return new MLKEMPrivateKeyParameters(parameters, seed);
	}
}
