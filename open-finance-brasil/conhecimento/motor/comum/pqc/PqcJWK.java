package net.openid.conformance.pqc;

import com.nimbusds.jose.jwk.JWK;
import com.nimbusds.jose.jwk.JWKSet;
import com.nimbusds.jose.util.JSONObjectUtils;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * JWK and JWK Set parsing that understands the "AKP" key type (RFC 9964), which Nimbus 10.7 does not:
 * {@code JWK.parse} rejects it and {@code JWKSet.parse} silently drops it.
 *
 * <p>Any other key is parsed by Nimbus exactly as before, so swapping a Nimbus call for one of these only changes
 * the result when the input contains an AKP key.</p>
 */
public final class PqcJWK {

	private PqcJWK() {
	}

	public static boolean isAkp(Map<String, Object> jwk) {
		return AKPKey.AKP.getValue().equals(jwk.get("kty"));
	}

	public static JWK parse(String json) throws ParseException {
		return parse(JSONObjectUtils.parse(json));
	}

	public static JWK parse(Map<String, Object> json) throws ParseException {
		return isAkp(json) ? AKPKey.parse(json) : JWK.parse(json);
	}

	public static JWKSet parseSet(String json) throws ParseException {
		return parseSet(JSONObjectUtils.parse(json));
	}

	/** Like {@code JWKSet.parse}, keeping AKP keys in their original position; an invalid AKP key is an error. */
	public static JWKSet parseSet(Map<String, Object> json) throws ParseException {
		return parseSet(json, false);
	}

	/**
	 * Like {@link #parseSet(String)}, but drops an AKP key that does not parse, as {@code JWKSet.parse} drops a key
	 * of a type it does not support. For key sets published by the system under test, so that a malformed
	 * post-quantum key cannot stop a classical signature from verifying.
	 */
	public static JWKSet parseSetSkippingInvalidAkp(String json) throws ParseException {
		return parseSet(JSONObjectUtils.parse(json), true);
	}

	private static JWKSet parseSet(Map<String, Object> json, boolean skipInvalidAkp) throws ParseException {
		// Nimbus first, so classical input fails exactly as it did with JWKSet.parse
		JWKSet withoutAkp = JWKSet.parse(json);
		Map<String, Object>[] keys = JSONObjectUtils.getJSONObjectArray(json, "keys");
		if (keys.length == withoutAkp.size()) {
			return withoutAkp;
		}
		List<JWK> parsed = new ArrayList<>();
		for (Map<String, Object> key : keys) {
			if (isAkp(key)) {
				try {
					parsed.add(AKPKey.parse(key));
				} catch (ParseException e) {
					if (!skipInvalidAkp) {
						throw e;
					}
				}
			} else {
				// one key at a time through JWKSet.parse, so keys Nimbus skips are still skipped
				parsed.addAll(JWKSet.parse(Map.of("keys", List.of(key))).getKeys());
			}
		}
		return new JWKSet(parsed, withoutAkp.getAdditionalMembers());
	}
}
