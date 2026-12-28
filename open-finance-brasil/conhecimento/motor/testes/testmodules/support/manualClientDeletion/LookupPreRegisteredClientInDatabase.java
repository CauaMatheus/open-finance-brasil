package net.openid.conformance.openbanking_brasil.testmodules.support.manualClientDeletion;

import com.google.common.base.Strings;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.extensions.SpringContext;
import net.openid.conformance.extensions.yacs.preregclient.PreRegisteredClient;
import net.openid.conformance.extensions.yacs.preregclient.PreRegisteredClientService;
import net.openid.conformance.testmodule.Environment;

import java.util.Optional;

public class LookupPreRegisteredClientInDatabase extends AbstractCondition {

	@Override
	@PreEnvironment(required = {"config", "deletion_params"})
	@PostEnvironment(required = "client")
	public Environment evaluate(Environment env) {

		String authorisationServerId = env.getString("config", "server.authorisationServerId");
		if (Strings.isNullOrEmpty(authorisationServerId)) {
			throw error("authorisationServerId not found in the server configuration");
		}

		String credentialProfile = env.getString("deletion_params", "credential_profile");
		if (Strings.isNullOrEmpty(credentialProfile)) {
			throw error("credential_profile not found in deletion_params");
		}

		PreRegisteredClientService preRegisteredClientService;
		try {
			preRegisteredClientService = SpringContext.getBean(PreRegisteredClientService.class);
		} catch (Exception e) {
			throw error("PreRegisteredClientService is not available. "
				+ "Ensure yacs.directory.allow_pre_reg_client is enabled.", e);
		}

		Optional<PreRegisteredClient> clientOpt = preRegisteredClientService
			.findByAuthorisationServerIdAndCredProf(authorisationServerId, credentialProfile);

		if (clientOpt.isEmpty()) {
			throw error("No pre-registered client found in the database",
				args("authorisation_server_id", authorisationServerId,
					"credential_profile", credentialProfile));
		}

		PreRegisteredClient storedClient = clientOpt.get();

		String decryptedToken;
		try {
			decryptedToken = preRegisteredClientService.decryptRegistrationAccessToken(
				storedClient.getRegistrationAccessToken());
		} catch (Exception e) {
			throw error("Failed to decrypt registration_access_token for client", e,
				args("client_id", storedClient.getClientId()));
		}

		JsonObject client = new JsonObject();
		client.addProperty("client_id", storedClient.getClientId());
		client.addProperty("registration_access_token", decryptedToken);
		client.addProperty("registration_client_uri", storedClient.getRegistrationClientUri());
		env.putObject("client", client);

		logSuccess("Looked up pre-registered client and populated DCM credentials",
			args("client_id", storedClient.getClientId(),
				"authorisation_server_id", authorisationServerId,
				"credential_profile", credentialProfile,
				"registration_client_uri", storedClient.getRegistrationClientUri()));

		return env;
	}
}
