package net.openid.conformance.condition.client;

import com.google.common.base.Strings;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.extensions.SpringContext;
import net.openid.conformance.extensions.yacs.CachedDiscoveryDocumentService;
import net.openid.conformance.testmodule.Environment;

public class GetDynamicServerConfiguration extends AbstractCondition {
	private CachedDiscoveryDocumentService cachedDiscoveryDocumentService;

	protected String getConfigurationEndpoint() {
		return "/.well-known/openid-configuration";
	}

	public GetDynamicServerConfiguration() {
		this.cachedDiscoveryDocumentService = SpringContext.getBean(CachedDiscoveryDocumentService.class);
	}

	@Override
	@PreEnvironment(required = "config")
	@PostEnvironment(required = { "server", "discovery_endpoint_response" } )
	public Environment evaluate(Environment env) {

		if (!env.containsObject("config")) {
			throw error("Couldn't find a configuration");
		}

		String staticIssuer = env.getString("config", "server.issuer");

		if (!Strings.isNullOrEmpty(staticIssuer)) {
			throw error("Test set to use dynamic server configuration but test configuration contains static server configuration", args("issuer", staticIssuer));
		}

		String discoveryUrl = env.getString("config", "server.discoveryUrl");

		if (Strings.isNullOrEmpty(discoveryUrl)) {

			String iss = env.getString("config", "server.discoveryIssuer");
			discoveryUrl = iss + getConfigurationEndpoint();

			if (Strings.isNullOrEmpty(iss)) {
				throw error("Couldn't find discoveryUrl or discoveryIssuer field for discovery purposes");
			}

		}

		try {
			JsonObject discoveryDocument = cachedDiscoveryDocumentService.getDiscoveryDocument(discoveryUrl, false);

			// Saving raw document and server config
			env.putObject("discovery_endpoint_response", discoveryDocument.deepCopy());
			env.putObject("server", discoveryDocument);

			logSuccess("Successfully retrieved cached server configuration", discoveryDocument);

			return env;

		} catch (Exception e) {
			throw error("Unable to retrieve discovery document via cache-backed service", e, args("discoveryUrl", discoveryUrl));
		}

	}

}
