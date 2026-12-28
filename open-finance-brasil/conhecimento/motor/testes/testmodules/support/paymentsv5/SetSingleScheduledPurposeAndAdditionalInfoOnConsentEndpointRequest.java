package net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

import java.util.Optional;

public class SetSingleScheduledPurposeAndAdditionalInfoOnConsentEndpointRequest extends AbstractCondition {

	@Override
	@PreEnvironment(required = "consent_endpoint_request")
	public Environment evaluate(Environment env) {
		JsonObject payment = Optional.ofNullable(env.getElementFromObject("consent_endpoint_request", "data.payment"))
			.map(JsonObject.class::cast)
			.orElseThrow(() -> error("Could not find data.payment in consent_endpoint_request"));

		payment.addProperty("purpose", "SINGLE_SCHEDULED");

		JsonObject schedule = Optional.ofNullable(payment.getAsJsonObject("schedule"))
			.orElseThrow(() -> error("Could not find schedule object in consent_endpoint_request payment", args("payment", payment)));
		schedule.addProperty("additionalInformation", "single");

		logSuccess("Set purpose to SINGLE_SCHEDULED and schedule.additionalInformation on consent_endpoint_request",
			args("payment", payment));
		return env;
	}
}
