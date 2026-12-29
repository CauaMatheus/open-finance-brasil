package net.openid.conformance.pqc;

import com.nimbusds.jose.JWEAlgorithm;
import com.nimbusds.jose.Requirement;
import net.openid.conformance.pqc.hpke.Hpke;
import net.openid.conformance.pqc.hpke.HpkeAead;
import net.openid.conformance.pqc.hpke.HpkeKdf;
import net.openid.conformance.pqc.hpke.HpkeKem;
import net.openid.conformance.pqc.hpke.HybridKem;
import net.openid.conformance.pqc.hpke.MlKem;

/**
 * The post-quantum JWE algorithms of draft-ietf-jose-hpke-pq-pqt-02 (Tables 1-4): HPKE with an ML-KEM or PQ/T
 * hybrid KEM, SHAKE256 and AES-256-GCM, in Integrated Encryption ("HPKE-n") or Key Encryption ("HPKE-n-KE") mode,
 * as defined by draft-ietf-jose-hpke-encrypt-22.
 */
public enum HpkeJWEAlgorithm {

	HPKE_8("HPKE-8", HybridKem.MLKEM768_P256, false),
	HPKE_9("HPKE-9", HybridKem.MLKEM768_X25519, false),
	HPKE_10("HPKE-10", HybridKem.MLKEM1024_P384, false),
	HPKE_12("HPKE-12", MlKem.ML_KEM_768, false),
	HPKE_13("HPKE-13", MlKem.ML_KEM_1024, false),
	HPKE_8_KE("HPKE-8-KE", HybridKem.MLKEM768_P256, true),
	HPKE_9_KE("HPKE-9-KE", HybridKem.MLKEM768_X25519, true),
	HPKE_10_KE("HPKE-10-KE", HybridKem.MLKEM1024_P384, true),
	HPKE_12_KE("HPKE-12-KE", MlKem.ML_KEM_768, true),
	HPKE_13_KE("HPKE-13-KE", MlKem.ML_KEM_1024, true);

	private final JWEAlgorithm jweAlgorithm;
	private final HpkeKem kem;
	private final boolean keyEncryption;

	HpkeJWEAlgorithm(String name, HpkeKem kem, boolean keyEncryption) {
		this.jweAlgorithm = new JWEAlgorithm(name, Requirement.OPTIONAL);
		this.kem = kem;
		this.keyEncryption = keyEncryption;
	}

	/** The algorithm with this "alg" name, or null. */
	public static HpkeJWEAlgorithm find(String name) {
		for (HpkeJWEAlgorithm alg : values()) {
			if (alg.jweAlgorithm.getName().equals(name)) {
				return alg;
			}
		}
		return null;
	}

	public JWEAlgorithm getJweAlgorithm() {
		return jweAlgorithm;
	}

	public String getName() {
		return jweAlgorithm.getName();
	}

	public HpkeKem getKem() {
		return kem;
	}

	/** True for the "-KE" Key Encryption algorithms, false for Integrated Encryption. */
	public boolean isKeyEncryption() {
		return keyEncryption;
	}

	/** True if the KEM has a traditional (ECDH) component, false for pure ML-KEM. */
	public boolean isHybrid() {
		return kem instanceof HybridKem;
	}

	public Hpke hpke() {
		return new Hpke(kem, HpkeKdf.SHAKE256, HpkeAead.AES_256_GCM);
	}
}
