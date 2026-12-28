package net.openid.conformance.openbanking_brasil.testmodules.support.ciba;

import com.google.gson.JsonSyntaxException;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.BodyExtractor;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;
import org.springframework.http.HttpStatus;

import java.text.ParseException;
import java.util.Map;
import java.util.Optional;

public class VerifyConsentRejectedPollingStopCondition extends AbstractCondition {

	public static final String STOP_POLLING_ENV_KEY = "ciba_consent_rejected_found";
	public static final String REJECTED = "REJECTED";

	@Override
	@PreEnvironment(required = "consent_endpoint_response_full")
	public Environment evaluate(Environment env) {
		Integer status = env.getInteger("consent_endpoint_response_full", "status");

		if (status == null || status != HttpStatus.OK.value()) {
			return keepPolling(env, "The consent endpoint did not answer 200, keep polling",
				args("status", String.valueOf(status)));
		}

		Optional<String> consentStatus = consentStatus(env);

		if (consentStatus.isEmpty()) {
			return keepPolling(env, "Could not read the consent status from the response, keep polling", args());
		}

		if (!REJECTED.equals(consentStatus.get())) {
			return keepPolling(env, "The holder has not rejected the consent yet, keep polling",
				args("status", consentStatus.get(), "expected", REJECTED));
		}

		env.putBoolean(STOP_POLLING_ENV_KEY, true);

		logSuccess("The holder rejected the consent, stop polling", args("status", consentStatus.get()));

		return env;
	}

	private Environment keepPolling(Environment env, String message, Map<String, Object> args) {
		env.putBoolean(STOP_POLLING_ENV_KEY, false);

		log(message, args);

		return env;
	}

	private Optional<String> consentStatus(Environment env) {
		try {
			return BodyExtractor.bodyFrom(env, "consent_endpoint_response_full")
				.map(OIDFJSON::toObject)
				.map(body -> body.getAsJsonObject("data"))
				.map(data -> data.get("status"))
				.map(OIDFJSON::getString);
		} catch (ParseException | JsonSyntaxException | IllegalStateException e) {
			return Optional.empty();
		}
	}
}
