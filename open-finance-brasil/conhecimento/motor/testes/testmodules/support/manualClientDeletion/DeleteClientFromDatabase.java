package net.openid.conformance.openbanking_brasil.testmodules.support.manualClientDeletion;

import com.google.common.base.Strings;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.extensions.SpringContext;
import net.openid.conformance.extensions.yacs.preregclient.PreRegisteredClientService;
import net.openid.conformance.testmodule.Environment;

public class DeleteClientFromDatabase extends AbstractCondition {

	@Override
	@PreEnvironment(required = {"config", "deletion_params", "client"})
	public Environment evaluate(Environment env) {

		String authorisationServerId = env.getString("config", "server.authorisationServerId");
		if (Strings.isNullOrEmpty(authorisationServerId)) {
			throw error("authorisationServerId not found in the server configuration");
		}

		String credentialProfile = env.getString("deletion_params", "credential_profile");
		if (Strings.isNullOrEmpty(credentialProfile)) {
			throw error("credential_profile not found in deletion_params");
		}

		String clientId = env.getString("client", "client_id");
		if (Strings.isNullOrEmpty(clientId)) {
			throw error("client_id of the pre-registered client to delete was not found");
		}

		PreRegisteredClientService preRegisteredClientService;
		try {
			preRegisteredClientService = SpringContext.getBean(PreRegisteredClientService.class);
		} catch (Exception e) {
			throw error("PreRegisteredClientService is not available. "
				+ "Ensure yacs.directory.allow_pre_reg_client is enabled.", e);
		}

		long deleted = preRegisteredClientService.deleteByAuthorisationServerIdAndCredProfAndClientId(
			authorisationServerId, credentialProfile, clientId);

		logSuccess("Successfully deleted pre-registered client from the internal database",
			args("client_id", clientId,
				"authorisation_server_id", authorisationServerId,
				"credential_profile", credentialProfile,
				"records_deleted", deleted));

		return env;
	}
}
