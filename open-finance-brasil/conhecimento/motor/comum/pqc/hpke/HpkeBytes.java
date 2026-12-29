package net.openid.conformance.pqc.hpke;

import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;

/** The byte-string helpers of draft-ietf-hpke-hpke-06 Section 3. */
final class HpkeBytes {

	private HpkeBytes() {
	}

	static byte[] concat(byte[]... parts) {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		for (byte[] part : parts) {
			out.writeBytes(part);
		}
		return out.toByteArray();
	}

	/** I2OSP(n, w): n as a w-byte big-endian string. */
	static byte[] i2osp(long n, int w) {
		if (n < 0 || (w < 8 && n >= (1L << (8 * w)))) {
			throw new IllegalArgumentException(n + " does not fit in " + w + " bytes");
		}
		byte[] out = new byte[w];
		for (int i = w - 1; i >= 0 && n != 0; i--) {
			out[i] = (byte) n;
			n >>>= 8;
		}
		return out;
	}

	/** lengthPrefixed(x) = I2OSP(len(x), 2) || x. */
	static byte[] lengthPrefixed(byte[] x) {
		if (x.length > 0xFFFF) {
			throw new IllegalArgumentException("Value of " + x.length + " bytes is too long to length-prefix");
		}
		return concat(i2osp(x.length, 2), x);
	}

	static byte[] ascii(String s) {
		return s.getBytes(StandardCharsets.US_ASCII);
	}

	static byte[] xor(byte[] a, byte[] b) {
		if (a.length != b.length) {
			throw new IllegalArgumentException("xor of unequal lengths");
		}
		byte[] out = new byte[a.length];
		for (int i = 0; i < a.length; i++) {
			out[i] = (byte) (a[i] ^ b[i]);
		}
		return out;
	}

	static byte[] slice(byte[] b, int from, int to) {
		return java.util.Arrays.copyOfRange(b, from, to);
	}
}
