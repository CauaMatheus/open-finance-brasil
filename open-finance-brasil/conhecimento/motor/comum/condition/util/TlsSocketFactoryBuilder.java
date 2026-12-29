package net.openid.conformance.condition.util;

import org.apache.hc.client5.http.ssl.SSLConnectionSocketFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Chooses how the HTTPS socket factory for an outbound HTTP client is built, so that AbstractCondition needs no
 * knowledge of alternative TLS stacks. Strategies register once at startup, in the same way the awsKms keystore
 * strategy registers with {@link AbstractMtlsStrategy}.
 */
public final class TlsSocketFactoryBuilder {

	private static final Logger LOG = LoggerFactory.getLogger(TlsSocketFactoryBuilder.class);
	private static final List<TlsSocketFactoryStrategy> STRATEGIES = new CopyOnWriteArrayList<>();
	private static final TlsSocketFactoryStrategy FALLBACK = new ClassicalTlsSocketFactoryStrategy();

	private TlsSocketFactoryBuilder() {
	}

	public static void register(TlsSocketFactoryStrategy strategy) {
		LOG.info("TLS socket factory strategy registered: {}", strategy.getClass().getName());
		STRATEGIES.add(strategy);
	}

	public static SSLConnectionSocketFactory build(TlsSocketFactoryRequest request) throws GeneralSecurityException, IOException {
		for (TlsSocketFactoryStrategy strategy : STRATEGIES) {
			if (strategy.appliesTo(request.env())) {
				return strategy.build(request);
			}
		}
		return FALLBACK.build(request);
	}

	/** For unit tests only: registration is static and would otherwise leak between tests. */
	static void reset() {
		STRATEGIES.clear();
	}
}
