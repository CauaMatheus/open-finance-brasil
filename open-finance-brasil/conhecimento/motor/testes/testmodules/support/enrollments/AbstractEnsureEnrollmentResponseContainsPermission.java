package net.openid.conformance.openbanking_brasil.testmodules.support.enrollments;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.BodyExtractor;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.text.ParseException;
import java.util.HashSet;
import java.util.Set;

public abstract class AbstractEnsureEnrollmentResponseContainsPermission extends AbstractCondition {

	public static final String RESPONSE_ENV_KEY = "resource_endpoint_response_full";

	@Override
	@PreEnvironment(required = RESPONSE_ENV_KEY)
	public Environment evaluate(Environment env) {
		String expectedPermission = getExpectedPermission();

		try {
			JsonObject body = OIDFJSON.toObject(
				BodyExtractor.bodyFrom(env, RESPONSE_ENV_KEY)
					.orElseThrow(() -> error("Could not extract body from enrollment response"))
			);

			JsonObject data = body.getAsJsonObject("data");
			if (data == null) {
				throw error("Enrollment response missing 'data' field", args("body", body));
			}

			JsonArray permissionsArray = data.getAsJsonArray("permissions");
			if (permissionsArray == null) {
				throw error("Enrollment response missing 'data.permissions' field", args("data", data));
			}

			Set<String> permissions = new HashSet<>();
			permissionsArray.forEach(element -> permissions.add(OIDFJSON.getString(element)));

			if (permissions.contains(expectedPermission)) {
				logSuccess(String.format("Enrollment response contains expected permission '%s'", expectedPermission),
					args("permissions", permissions, "expected_permission", expectedPermission));
			} else {
				throw error(String.format("Enrollment response does not contain expected permission '%s'", expectedPermission),
					args("permissions", permissions, "expected_permission", expectedPermission));
			}

		} catch (ParseException e) {
			throw error("Could not parse enrollment response body");
		}

		return env;
	}

	protected abstract String getExpectedPermission();
}