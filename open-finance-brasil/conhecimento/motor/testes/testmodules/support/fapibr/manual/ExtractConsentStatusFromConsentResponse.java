package net.openid.conformance.openbanking_brasil.testmodules.support.fapibr.manual;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.BodyExtractor;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.text.ParseException;

public class ExtractConsentStatusFromConsentResponse extends AbstractCondition {

	public static final String CONSENT_RESPONSE_KEY = "consent_endpoint_response_full";
	public static final String CONSENT_STATUS_KEY = "consent_status";

	@Override
	@PreEnvironment(required = CONSENT_RESPONSE_KEY)
	@PostEnvironment(strings = CONSENT_STATUS_KEY)
	public Environment evaluate(Environment env) {
		try {
			String status = BodyExtractor.bodyFrom(env, CONSENT_RESPONSE_KEY)
				.map(OIDFJSON::toObject)
				.map(body -> body.getAsJsonObject("data"))
				.map(data -> data.get("status"))
				.map(OIDFJSON::getString)
				.orElseThrow(() -> error("Could not extract status from consent response data"));

			env.putString(CONSENT_STATUS_KEY, status);

			logSuccess("Extracted the consent status from the consent response",
				args(CONSENT_STATUS_KEY, status));
		} catch (ParseException e) {
			throw error("Could not parse the body");
		}

		return env;
	}

}
