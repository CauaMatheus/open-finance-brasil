package net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

public abstract class AbstractPreparePortabilityRequestDischarge extends AbstractCondition {

	@Override
	@PreEnvironment()
	@PostEnvironment(required = "resource_request")
	public Environment evaluate(Environment env) {

		JsonObject data = new JsonObject();

		JsonObject payrollData = new JsonObject();
		payrollData.addProperty("contractId", "fkdhg-8274hg4uhg-789");
		payrollData.addProperty("registeringEntity", "SERPRO");

		data.addProperty("transactionId", "STR20181108000000013");
		data.add("payrollData", payrollData);

		JsonObject request = new JsonObject();
		request.add("data", data);

		env.putObject("resource_request_entity_claims", request);
		env.putObject("resource_request", request);

		logSuccess("Prepared full portability discharge request", args(
			"request", request
		));
		return env;
	}
}
