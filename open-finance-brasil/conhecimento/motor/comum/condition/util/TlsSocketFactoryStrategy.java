package net.openid.conformance.condition.util;

import net.openid.conformance.testmodule.Environment;
import org.apache.hc.client5.http.ssl.SSLConnectionSocketFactory;

import java.io.IOException;
import java.security.GeneralSecurityException;

/**
 * Builds the HTTPS socket factory for one outbound HTTP client. {@link TlsSocketFactoryBuilder} asks the registered
 * strategies in registration order, and the first whose {@link #appliesTo} is true builds the factory.
 * {@link ClassicalTlsSocketFactoryStrategy} is the fallback when none applies.
 */
public interface TlsSocketFactoryStrategy {

	boolean appliesTo(Environment env);

	SSLConnectionSocketFactory build(TlsSocketFactoryRequest request) throws GeneralSecurityException, IOException;
}
