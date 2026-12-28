package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

public class PreparePayrollPortabilityPaymentReversalRequest extends AbstractCondition {

	@Override
	@PreEnvironment(required = "resource")
	@PostEnvironment(required = "resource_request_entity_claims")
	public Environment evaluate(Environment env) {

		String contractId = env.getString("contractIdentification");
		if (contractId == null) {
			throw error("Could not find 'contractIdentification' in environment");
		}

		JsonObject payrollData = new JsonObject();
		payrollData.addProperty("contractId", contractId);
		payrollData.addProperty("registeringEntity", "SERPRO");

		JsonObject data = new JsonObject();
		data.addProperty("transactionId", getTransactionId());
		data.add("payrollData", payrollData);

		JsonObject request = new JsonObject();
		request.add("data", data);

		env.putObject("resource_request_entity_claims", request);
		logSuccess("Prepared payroll portability payment request", request);

		return env;
	}

	protected String getTransactionId() {
		return "STR" + System.currentTimeMillis();
	}
}
