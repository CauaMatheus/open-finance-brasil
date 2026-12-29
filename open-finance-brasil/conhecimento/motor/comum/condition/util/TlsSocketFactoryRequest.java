package net.openid.conformance.condition.util;

import net.openid.conformance.logging.TestInstanceEventLog;
import net.openid.conformance.testmodule.Environment;

import javax.net.ssl.TrustManager;

/**
 * What AbstractCondition.createHttpClient decides and hands to a {@link TlsSocketFactoryStrategy}. The trust managers
 * carry the test's trust_chain_validation choice, so every strategy honours it.
 */
public record TlsSocketFactoryRequest(
	Environment env,
	TestInstanceEventLog log,
	TrustManager[] trustManagers,
	boolean restrictAllowedTLSVersions) {
}
