package net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentConsentStatus;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.BodyExtractor;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.text.ParseException;
import java.util.Optional;


public abstract class AbstractEnsurePaymentConsentStatusWas extends AbstractCondition {
	public static final String RESPONSE_ENV_KEY = "consent_endpoint_response_full";

	@Override
	@PreEnvironment(required = RESPONSE_ENV_KEY)
	public Environment evaluate(Environment environment) {
		String expectedStatus = getExpectedStatus();
		try {
			JsonObject body = OIDFJSON.toObject(
				BodyExtractor.bodyFrom(environment, RESPONSE_ENV_KEY)
					.orElseThrow(() -> error("Could not extract body from response"))
			);
			JsonObject data = Optional.ofNullable(body.getAsJsonObject("data"))
				.orElseThrow(() -> error("Body does not have data field", args("body", body)));

			String status = OIDFJSON.getString(
				Optional.ofNullable(data.get("status"))
					.orElseThrow(() -> error("Data does not have status field", args("data", data)))
			);

			if (!status.equals(expectedStatus)) {
				throw error("Consent not in the expected state", args("expected",expectedStatus,"status", status));
			}
			logSuccess("Consent was in the expected state after redirect", args("expected",expectedStatus,"status", status));
		} catch (ParseException e) {
			throw error("Could not parse the body");
		}
		return environment;
	}

	protected abstract String getExpectedStatus();
}
