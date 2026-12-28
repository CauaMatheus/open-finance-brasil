package net.openid.conformance.openbanking_brasil.testmodules.support.enrollments;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.testmodule.Environment;

public class SaveEnrollmentsTokenAsOldAccessToken extends AbstractCondition {

	@Override
	@PreEnvironment(required = "enrollments_token")
	@PostEnvironment(required = "old_access_token")
	public Environment evaluate(Environment env) {
		JsonObject enrollmentsToken = env.getObject("enrollments_token");
		env.putObject("old_access_token", enrollmentsToken);
		logSuccess("Saved enrollments token as old_access_token");
		return env;
	}
}
