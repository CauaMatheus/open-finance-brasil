package net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.payroll.preparePortabilityRequest;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.AbstractPreparePortabilityRequest;
import net.openid.conformance.testmodule.Environment;

public class PreparePayrollPortabilityRequestWithoutDigitalSignatureProof extends AbstractPreparePortabilityRequest {

	@Override
	@PreEnvironment(strings = {"contractId", "dueInstalments"})
	@PostEnvironment(required = "resource_request")
	public Environment evaluate(Environment env) {
		super.evaluate(env);

		JsonObject request = env.getObject("resource_request");
		JsonObject proposedContract = request
			.getAsJsonObject("data")
			.getAsJsonObject("proposedContract");

		proposedContract.remove("digitalSignatureProof");

		log("Removed digitalSignatureProof from proposedContract for invalid contract term test");

		env.putObject("resource_request", request);
		return env;
	}

	@Override
	protected boolean isPayrollCreditPortability() {
		return true;
	}
}
