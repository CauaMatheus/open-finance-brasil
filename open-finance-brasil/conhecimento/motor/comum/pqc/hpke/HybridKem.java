package net.openid.conformance.pqc.hpke;

import org.bouncycastle.crypto.digests.SHA3Digest;
import org.bouncycastle.crypto.digests.SHAKEDigest;
import org.bouncycastle.util.encoders.Hex;

import static net.openid.conformance.pqc.hpke.HpkeBytes.concat;
import static net.openid.conformance.pqc.hpke.HpkeBytes.slice;

/**
 * The PQ/T hybrid KEMs of draft-irtf-cfrg-concrete-hybrid-kems-04 Section 4, all instances of the CG framework of
 * draft-irtf-cfrg-hybrid-kems-12 Section 5.5 (C2PRI combiner, nominal group), with SHAKE256 as PRG and SHA3-256 as
 * KDF, wrapped as HPKE KEMs per draft-ietf-hpke-pq-05 Section 4.
 *
 * <pre>
 *   expandDecapsKey(seed): (seed_PQ, seed_T) = split(64, Group.Nseed, SHAKE256(seed))
 *                          dk_PQ = seed_PQ, ek_PQ = ML-KEM.KeyGen_internal(seed_PQ)
 *                          dk_T = RandomScalar(seed_T), ek_T = Exp(g, dk_T)
 *   ek = ek_PQ || ek_T,   ct = ct_PQ || ct_T
 *   ss = SHA3-256(ss_PQ || ss_T || ct_T || ek_T || Label)
 * </pre>
 *
 * <p>The private key is the 32-byte seed. MLKEM768-X25519 is X-Wing.</p>
 */
public enum HybridKem implements HpkeKem {

	MLKEM768_P256(0x0050, MlKem.ML_KEM_768, NominalGroup.P256, "4d4c4b454d3736382d50323536"),
	MLKEM768_X25519(0x647a, MlKem.ML_KEM_768, NominalGroup.CURVE25519, "5c2e2f2f5e5c"),
	MLKEM1024_P384(0x0051, MlKem.ML_KEM_1024, NominalGroup.P384, "4d4c4b454d313032342d50333834");

	public static final int SEED_LENGTH = 32;

	private final int id;
	private final MlKem pq;
	private final NominalGroup group;
	private final byte[] label;

	HybridKem(int id, MlKem pq, NominalGroup group, String labelHex) {
		this.id = id;
		this.pq = pq;
		this.group = group;
		this.label = Hex.decode(labelHex);
	}

	private record Expanded(byte[] ekPq, byte[] ekT, byte[] dkPq, byte[] dkT) {
	}

	@Override
	public int getId() {
		return id;
	}

	@Override
	public int getNsecret() {
		return 32;
	}

	@Override
	public int getNenc() {
		return pq.getNenc() + group.getNelem();
	}

	@Override
	public int getNpk() {
		return pq.getNpk() + group.getNelem();
	}

	@Override
	public int getNsk() {
		return SEED_LENGTH;
	}

	@Override
	public int getNrandom() {
		return MlKem.ENCAPS_RANDOMNESS_LENGTH + group.getNseed();
	}

	@Override
	public KeyPair deriveKeyPair(byte[] ikm) {
		byte[] seed = HpkeKdf.SHAKE256.labeledDerive(HpkeKem.kemSuiteId(id), ikm, "DeriveKeyPair", new byte[0], SEED_LENGTH);
		return new KeyPair(seed, publicKeyFromPrivate(seed));
	}

	@Override
	public byte[] publicKeyFromPrivate(byte[] privateKey) {
		Expanded e = expandDecapsKey(privateKey);
		return concat(e.ekPq(), e.ekT());
	}

	@Override
	public Encapsulation encapDerand(byte[] publicKey, byte[] randomness) {
		if (publicKey.length != getNpk()) {
			throw new HpkeException("EncapError: " + name() + " public key is " + publicKey.length + " bytes, expected " + getNpk());
		}
		if (randomness.length != getNrandom()) {
			throw new IllegalArgumentException(name() + " EncapDerand needs " + getNrandom() + " bytes of randomness");
		}
		byte[] ekPq = slice(publicKey, 0, pq.getNpk());
		byte[] ekT = slice(publicKey, pq.getNpk(), publicKey.length);

		// draft-irtf-cfrg-hybrid-kems-12 Appendix A: the PQ randomness comes first, the traditional seed last
		Encapsulation pqEncaps = pq.encapsDerand(ekPq, slice(randomness, 0, MlKem.ENCAPS_RANDOMNESS_LENGTH));
		byte[] skE = group.randomScalar(slice(randomness, MlKem.ENCAPS_RANDOMNESS_LENGTH, randomness.length));
		byte[] ctT = group.expBase(skE);
		byte[] ssT = group.elementToSharedSecret(group.exp(ekT, skE));

		byte[] ss = combine(pqEncaps.sharedSecret(), ssT, ctT, ekT);
		return new Encapsulation(ss, concat(pqEncaps.enc(), ctT));
	}

	@Override
	public byte[] decap(byte[] enc, byte[] privateKey) {
		if (enc.length != getNenc()) {
			throw new HpkeException("DecapError: " + name() + " encapsulation is " + enc.length + " bytes, expected " + getNenc());
		}
		byte[] ctPq = slice(enc, 0, pq.getNenc());
		byte[] ctT = slice(enc, pq.getNenc(), enc.length);
		Expanded e = expandDecapsKey(privateKey);
		byte[] ssPq = pq.decaps(e.dkPq(), ctPq);
		byte[] ssT = group.elementToSharedSecret(group.exp(ctT, e.dkT()));
		return combine(ssPq, ssT, ctT, e.ekT());
	}

	private Expanded expandDecapsKey(byte[] seed) {
		if (seed.length != SEED_LENGTH) {
			throw new HpkeException(name() + " private key must be the 32-byte seed, not " + seed.length + " bytes");
		}
		SHAKEDigest prg = new SHAKEDigest(256);
		prg.update(seed, 0, seed.length);
		byte[] seedFull = new byte[MlKem.SEED_LENGTH + group.getNseed()];
		prg.doFinal(seedFull, 0, seedFull.length);

		byte[] dkPq = slice(seedFull, 0, MlKem.SEED_LENGTH);
		byte[] dkT = group.randomScalar(slice(seedFull, MlKem.SEED_LENGTH, seedFull.length));
		return new Expanded(pq.publicKeyFromSeed(dkPq), group.expBase(dkT), dkPq, dkT);
	}

	/** C2PRICombiner with SHA3-256. */
	private byte[] combine(byte[] ssPq, byte[] ssT, byte[] ctT, byte[] ekT) {
		byte[] input = concat(ssPq, ssT, ctT, ekT, label);
		SHA3Digest sha3 = new SHA3Digest(256);
		sha3.update(input, 0, input.length);
		byte[] out = new byte[32];
		sha3.doFinal(out, 0);
		return out;
	}
}
