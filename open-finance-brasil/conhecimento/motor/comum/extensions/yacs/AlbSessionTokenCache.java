package net.openid.conformance.extensions.yacs;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import org.apache.commons.codec.digest.DigestUtils;

import java.time.Duration;

/**
 * Last ALB access token (hashed) seen per app-session cookie, recorded outside the
 * authorization callback paths. The ALB mints a new token at every login, so a callback
 * presenting the token already on record proves the ALB did not re-authenticate the
 * browser (and discard the URL fragment) on the way in.
 */
public final class AlbSessionTokenCache {

	private static final Cache<String, String> LAST_TOKEN_HASH = CacheBuilder.newBuilder()
		.maximumSize(100_000)
		.expireAfterWrite(Duration.ofHours(24))
		.build();

	private AlbSessionTokenCache() {
	}

	public static void record(String appSessionId, String accessToken) {
		LAST_TOKEN_HASH.put(appSessionId, hash(accessToken));
	}

	public static String lastSeenTokenHash(String appSessionId) {
		return LAST_TOKEN_HASH.getIfPresent(appSessionId);
	}

	public static String hash(String accessToken) {
		return DigestUtils.sha256Hex(accessToken);
	}
}
