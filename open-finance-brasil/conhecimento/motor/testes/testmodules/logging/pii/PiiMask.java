package net.openid.conformance.openbanking_brasil.testmodules.logging.pii;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.HexFormat;

/**
 * The mask for a value in a test: an HMAC over the test id and the value, keyed with a
 * deployment secret. Values are low entropy (a CPF has a billion candidates) and the test id
 * is public, so without the key a mask could be brute-forced back to its value. Same value,
 * same test, same mask, so entries still correlate; another test gives another mask.
 */
public class PiiMask {

	private static final String ALGORITHM = "HmacSHA256";
	private static final int BYTES = 6;

	private final SecretKeySpec key;

	public PiiMask(String pepper) {
		if (pepper == null || pepper.isBlank()) {
			throw new IllegalArgumentException("pii.mask.pepper must be set when PII redaction is enabled");
		}
		this.key = new SecretKeySpec(pepper.getBytes(StandardCharsets.UTF_8), ALGORITHM);
		newMac();
	}

	public String of(String testId, String value) {
		Mac mac = newMac();
		mac.update(testId.getBytes(StandardCharsets.UTF_8));
		mac.update((byte) 0);
		byte[] digest = mac.doFinal(value.getBytes(StandardCharsets.UTF_8));
		return "###" + HexFormat.of().formatHex(digest, 0, BYTES) + "###";
	}

	private Mac newMac() {
		try {
			Mac mac = Mac.getInstance(ALGORITHM);
			mac.init(key);
			return mac;
		} catch (GeneralSecurityException e) {
			throw new IllegalStateException(e);
		}
	}
}
