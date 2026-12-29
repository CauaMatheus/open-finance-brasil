package net.openid.conformance.pqc;

import com.nimbusds.jose.jwk.Curve;
import org.bouncycastle.util.encoders.Hex;

/**
 * The traditional half of a composite ML-DSA key, with the encodings from RFC 10073 Section 4 and
 * draft-ietf-jose-pq-composite-sigs-07 Section 4.2.
 *
 * <ul>
 *     <li>ECDSA public key: X9.62 uncompressed point, 0x04 || x || y.</li>
 *     <li>ECDSA private key: DER ECPrivateKey with the curve parameters and without the public key, which for a
 *     fixed curve is always {@code before || d || after}.</li>
 *     <li>ECDSA signature: DER Ecdsa-Sig-Value, not the fixed-width r || s used by plain JWS ES256.</li>
 *     <li>Ed25519: the RFC 8032 public key, 32-byte private seed and 64-byte signature.</li>
 * </ul>
 */
public enum TraditionalComponent {

	ECDSA_P256(Curve.P_256, "SHA256withECDSA", 32,
		"30310201010420", "a00a06082a8648ce3d030107"),
	ECDSA_P384(Curve.P_384, "SHA384withECDSA", 48,
		"303e0201010430", "a00706052b81040022"),
	ED25519(null, null, 32, "", "");

	private final Curve curve;
	private final String jcaSignatureAlgorithm;
	private final int scalarLength;
	private final byte[] privateKeyPrefix;
	private final byte[] privateKeySuffix;

	TraditionalComponent(Curve curve, String jcaSignatureAlgorithm, int scalarLength, String privateKeyPrefixHex, String privateKeySuffixHex) {
		this.curve = curve;
		this.jcaSignatureAlgorithm = jcaSignatureAlgorithm;
		this.scalarLength = scalarLength;
		this.privateKeyPrefix = Hex.decode(privateKeyPrefixHex);
		this.privateKeySuffix = Hex.decode(privateKeySuffixHex);
	}

	public boolean isEcdsa() {
		return curve != null;
	}

	/** The Nimbus curve, or null for Ed25519. */
	public Curve getCurve() {
		return curve;
	}

	public String getJcaSignatureAlgorithm() {
		return jcaSignatureAlgorithm;
	}

	/** Length of the ECDSA private scalar d or the Ed25519 seed, and of each ECDSA coordinate. */
	public int getScalarLength() {
		return scalarLength;
	}

	public int getPublicKeyLength() {
		return isEcdsa() ? 1 + 2 * scalarLength : 32;
	}

	public int getPrivateKeyLength() {
		return privateKeyPrefix.length + scalarLength + privateKeySuffix.length;
	}

	public byte[] getPrivateKeyPrefix() {
		return privateKeyPrefix.clone();
	}

	public byte[] getPrivateKeySuffix() {
		return privateKeySuffix.clone();
	}
}
