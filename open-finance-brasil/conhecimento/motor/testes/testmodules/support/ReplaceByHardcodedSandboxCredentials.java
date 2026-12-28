package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.credentials.CredentialRegistry;
import net.openid.conformance.testmodule.Environment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ReplaceByHardcodedSandboxCredentials extends AbstractCondition {

	private static final Logger LOG = LoggerFactory.getLogger(ReplaceByHardcodedSandboxCredentials.class);

	private static final String CREDENTIAL_NAME = "dcr-sandbox-credentials-test";

	private static final String DIRECTORY_CLIENT_ID = "3473da82-e233-4da9-a6d5-d898383e2b51";
	private static final String DIRECTORY_API_BASE = "https://matls-api.sandbox.directory.openbankingbrasil.org.br/";
	private static final String DIRECTORY_KEYSTORE = "https://keystore.sandbox.directory.openbankingbrasil.org.br/";
	private static final String DIRECTORY_DISCOVERY_URL =
		"https://auth.sandbox.directory.openbankingbrasil.org.br/.well-known/openid-configuration";


	@Override
	@PreEnvironment(required = "config")
	public Environment evaluate(Environment env) {
		JsonObject clientObject = (JsonObject) env.getElementFromObject("config", "client");

		if (clientObject == null) {
			throw error("Client has not been specified");
		}

		clientObject.add("jwks",
			CredentialRegistry.jwks(CREDENTIAL_NAME));

		JsonObject directoryConfig = buildDirectory();

		env.putObject("config", "mtls", buildMtls());
		env.putObject("config", "directory", directoryConfig);

		LOG.info("Replaced client JWKS and MTLS cert/key with credential '{}'", CREDENTIAL_NAME);
		logSuccess("Successfully replaced client JWKS and MTLS cert/key with Sandbox Credentials");
		logSuccess("Successfully replaced directory by Sandbox Credentials one", directoryConfig);

		return env;
	}

	private JsonObject buildMtls() {

		CredentialRegistry.MtlsCredential mtlsCredential =
			CredentialRegistry.mtls(CREDENTIAL_NAME);

		JsonObject mtls = new JsonObject();
		mtls.addProperty("cert", mtlsCredential.cert());
		mtls.addProperty("key", mtlsCredential.key());
		mtls.addProperty("ca", mtlsCredential.ca());

		return mtls;
	}

	private JsonObject buildDirectory() {

		JsonObject directory = new JsonObject();
		directory.addProperty("discoveryUrl", DIRECTORY_DISCOVERY_URL);
		directory.addProperty("client_id", DIRECTORY_CLIENT_ID);
		directory.addProperty("apibase", DIRECTORY_API_BASE);
		directory.addProperty("keystore", DIRECTORY_KEYSTORE);

		return directory;
	}
}
