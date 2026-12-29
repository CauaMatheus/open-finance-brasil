package net.openid.conformance.pqc.hpke;

import org.bouncycastle.asn1.x9.X9ECParameters;
import org.bouncycastle.crypto.ec.CustomNamedCurves;
import org.bouncycastle.math.ec.ECPoint;
import org.bouncycastle.math.ec.rfc7748.X25519;
import org.bouncycastle.util.BigIntegers;

import java.math.BigInteger;

/**
 * The nominal groups of draft-irtf-cfrg-concrete-hybrid-kems-04 Section 3.1: the traditional half of a hybrid KEM.
 * Elements are encoded byte strings (uncompressed points for P-256/P-384, u-coordinates for Curve25519) and
 * scalars are fixed-length big-endian (P-256/P-384) or the raw 32 bytes (Curve25519).
 */
public enum NominalGroup {

	P256("secp256r1", 128, 32, 65, 32),
	P384("secp384r1", 48, 48, 97, 48),
	CURVE25519(null, 32, 32, 32, 32);

	private final String curveName;
	private final int nseed;
	private final int nscalar;
	private final int nelem;
	private final int nss;

	NominalGroup(String curveName, int nseed, int nscalar, int nelem, int nss) {
		this.curveName = curveName;
		this.nseed = nseed;
		this.nscalar = nscalar;
		this.nelem = nelem;
		this.nss = nss;
	}

	public int getNseed() {
		return nseed;
	}

	public int getNelem() {
		return nelem;
	}

	public int getNss() {
		return nss;
	}

	/** RandomScalar(seed): rejection sampling for the NIST curves, the identity for Curve25519. */
	byte[] randomScalar(byte[] seed) {
		if (seed.length != nseed) {
			throw new IllegalArgumentException(this + " RandomScalar needs a " + nseed + "-byte seed, not " + seed.length);
		}
		if (curveName == null) {
			return seed.clone();
		}
		BigInteger order = curve().getN();
		for (int start = 0; start + nscalar <= seed.length; start += nscalar) {
			BigInteger sk = BigIntegers.fromUnsignedByteArray(seed, start, nscalar);
			if (sk.signum() != 0 && sk.compareTo(order) < 0) {
				return BigIntegers.asUnsignedByteArray(nscalar, sk);
			}
		}
		throw new HpkeException("Rejection sampling failed for " + this);
	}

	/** Exp(g, scalar). */
	byte[] expBase(byte[] scalar) {
		if (curveName == null) {
			byte[] out = new byte[X25519.POINT_SIZE];
			X25519.scalarMultBase(scalar, 0, out, 0);
			return out;
		}
		return encode(curve().getG().multiply(new BigInteger(1, scalar)));
	}

	/**
	 * Exp(element, scalar). For the NIST curves the element is validated (on the curve, not the identity) first,
	 * so an invalid peer key or encapsulation fails here.
	 */
	byte[] exp(byte[] element, byte[] scalar) {
		if (element.length != nelem) {
			throw new HpkeException(this + " element is " + element.length + " bytes, expected " + nelem);
		}
		if (curveName == null) {
			byte[] out = new byte[X25519.POINT_SIZE];
			X25519.scalarMult(scalar, 0, element, 0, out, 0);
			return out;
		}
		if (element[0] != 0x04) {
			throw new HpkeException(this + " element must be an uncompressed point");
		}
		ECPoint point;
		try {
			point = curve().getCurve().decodePoint(element); // checks the point is on the curve
		} catch (IllegalArgumentException e) {
			throw new HpkeException(this + " element is not a valid point: " + e.getMessage(), e);
		}
		return encode(point.multiply(new BigInteger(1, scalar)));
	}

	/** ElementToSharedSecret: the x-coordinate for the NIST curves, the element itself for Curve25519. */
	byte[] elementToSharedSecret(byte[] element) {
		if (curveName == null) {
			return element.clone();
		}
		return HpkeBytes.slice(element, 1, 1 + nss);
	}

	private byte[] encode(ECPoint point) {
		ECPoint normalized = point.normalize();
		if (normalized.isInfinity()) {
			throw new HpkeException(this + " operation produced the point at infinity");
		}
		return normalized.getEncoded(false);
	}

	private X9ECParameters curve() {
		return CustomNamedCurves.getByName(curveName);
	}
}
