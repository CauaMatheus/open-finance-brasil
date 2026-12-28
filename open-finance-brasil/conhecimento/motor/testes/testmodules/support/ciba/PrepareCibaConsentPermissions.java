package net.openid.conformance.openbanking_brasil.testmodules.support.ciba;

import com.google.common.base.Strings;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.specLoader.consents.BuildPostConsentsRequest;
import net.openid.conformance.testmodule.Environment;

public class PrepareCibaConsentPermissions extends AbstractCondition {

	public static final String BRAZIL_CONSENT_ENV_KEY = "brazil_consent";
	public static final String REQUESTED_PERMISSIONS_KEY = "requested_permissions";

	@Override
	@PreEnvironment(strings = BuildPostConsentsRequest.CONSENT_PERMISSIONS_ENV_KEY)
	@PostEnvironment(required = BRAZIL_CONSENT_ENV_KEY)
	public Environment evaluate(Environment env) {
		String permissions = env.getString(BuildPostConsentsRequest.CONSENT_PERMISSIONS_ENV_KEY);
		if (Strings.isNullOrEmpty(permissions) || permissions.isBlank()) {
			throw error("No requested permissions found - build the permissions before preparing the consent record",
				args("env_key", BuildPostConsentsRequest.CONSENT_PERMISSIONS_ENV_KEY));
		}

		JsonArray requested = new JsonArray();
		for (String permission : permissions.trim().split("\\s+")) {
			requested.add(permission);
		}

		JsonObject brazilConsent = new JsonObject();
		brazilConsent.add(REQUESTED_PERMISSIONS_KEY, requested);
		env.putObject(BRAZIL_CONSENT_ENV_KEY, brazilConsent);

		logSuccess("Prepared the permissions for the CIBA consent", args("permissions", requested));

		return env;
	}
}
