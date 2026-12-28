package net.openid.conformance.openbanking_brasil.testmodules.support.ciba;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

public class EnsureSoftwareStatementContainsCibaNotificationEndpoint extends AbstractCondition {

	public static final String NOTIFICATION_ENDPOINT_CLAIM = "software_backchannel_client_notification_endpoint";

	@Override
	@PreEnvironment(required = "software_statement_assertion", strings = CreateBrazilCibaNotificationEndpointUri.NOTIFICATION_URI_ENV_KEY)
	public Environment evaluate(Environment env) {
		String expectedEndpoint = env.getString(CreateBrazilCibaNotificationEndpointUri.NOTIFICATION_URI_ENV_KEY);
		JsonObject softwareStatementAssertionClaims = env.getObject("software_statement_assertion").getAsJsonObject("claims");
		JsonElement registeredEndpoint = softwareStatementAssertionClaims.get(NOTIFICATION_ENDPOINT_CLAIM);

		if (registeredEndpoint == null) {
			throw error("Unable to find " + NOTIFICATION_ENDPOINT_CLAIM + " in the software statement. Register it "
					+ "in the Directory, on the software statement of the client under test, with the notification "
					+ "endpoint this Conformance instance serves",
				args("expected_endpoint", expectedEndpoint));
		}

		if (!registeredEndpoint.isJsonPrimitive() || !registeredEndpoint.getAsJsonPrimitive().isString()) {
			throw error(NOTIFICATION_ENDPOINT_CLAIM + " in the software statement is not a string",
				args("expected_endpoint", expectedEndpoint, "actual_endpoint", registeredEndpoint));
		}

		String actualEndpoint = OIDFJSON.getString(registeredEndpoint);
		if (!actualEndpoint.equals(expectedEndpoint)) {
			throw error(NOTIFICATION_ENDPOINT_CLAIM + " in the software statement does not match the notification "
					+ "endpoint this Conformance instance serves: the host must match the Conformance environment, "
					+ "the alias segment must match the alias field on the test configuration, and the path must end "
					+ "in /" + CreateBrazilCibaNotificationEndpointUri.NOTIFICATION_PATH,
				args("expected_endpoint", expectedEndpoint, "actual_endpoint", actualEndpoint));
		}

		logSuccess(NOTIFICATION_ENDPOINT_CLAIM + " in the software statement matches the notification endpoint "
				+ "this Conformance instance serves, so it is the one sent as backchannel_client_notification_endpoint",
			args(CreateBrazilCibaNotificationEndpointUri.NOTIFICATION_URI_ENV_KEY, expectedEndpoint));

		return env;
	}
}
