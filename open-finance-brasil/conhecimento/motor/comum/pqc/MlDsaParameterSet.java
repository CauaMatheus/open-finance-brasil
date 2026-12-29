package net.openid.conformance.pqc;

import org.bouncycastle.pqc.crypto.mldsa.MLDSAParameters;

/**
 * The FIPS 204 ML-DSA parameter sets, with the sizes from RFC 9964 Table 1.
 * Private keys are always the 32-byte seed (RFC 9964 and RFC 10073), never the expanded key.
 */
public enum MlDsaParameterSet {

	ML_DSA_44(MLDSAParameters.ml_dsa_44, 1312, 2420),
	ML_DSA_65(MLDSAParameters.ml_dsa_65, 1952, 3309),
	ML_DSA_87(MLDSAParameters.ml_dsa_87, 2592, 4627);

	public static final int SEED_LENGTH = 32;

	// enum constants serialize by name, so this is never written
	private final transient MLDSAParameters parameters;
	private final int publicKeyLength;
	private final int signatureLength;

	MlDsaParameterSet(MLDSAParameters parameters, int publicKeyLength, int signatureLength) {
		this.parameters = parameters;
		this.publicKeyLength = publicKeyLength;
		this.signatureLength = signatureLength;
	}

	public MLDSAParameters getParameters() {
		return parameters;
	}

	public int getPublicKeyLength() {
		return publicKeyLength;
	}

	public int getSignatureLength() {
		return signatureLength;
	}
}
