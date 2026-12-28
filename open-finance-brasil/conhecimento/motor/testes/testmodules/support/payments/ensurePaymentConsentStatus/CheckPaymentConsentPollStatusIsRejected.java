package net.openid.conformance.openbanking_brasil.testmodules.support.payments.ensurePaymentConsentStatus;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.BodyExtractor;
import net.openid.conformance.openbanking_brasil.testmodules.validators.payments.enums.PaymentConsentStatusEnum;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.text.ParseException;
import java.util.Optional;

public class CheckPaymentConsentPollStatusIsRejected extends AbstractCondition {

	public static final String RESPONSE_ENV_KEY = "resource_endpoint_response_full";

	@Override
	@PreEnvironment(required = RESPONSE_ENV_KEY)
	public Environment evaluate(Environment env) {
		try {
			JsonObject body = BodyExtractor.bodyFrom(env, RESPONSE_ENV_KEY)
				.orElseThrow(() -> error("Could not extract body from response")).getAsJsonObject();
			JsonElement dataElement = Optional.ofNullable(body.get("data"))
				.orElseThrow(() -> error("Could not extract data from body", args("body", body)));
			JsonObject data = dataElement.isJsonArray() ?
				dataElement.getAsJsonArray().get(0).getAsJsonObject() : dataElement.getAsJsonObject();

			String status = OIDFJSON.getString(
				Optional.ofNullable(data.get("status"))
					.orElseThrow(() -> error("Could not extract status from data", args("data", data)))
			);

			boolean rejected = PaymentConsentStatusEnum.REJECTED.toString().equals(status);
			env.putBoolean("payment_proxy_check_for_reject", rejected);
			if (rejected) {
				logSuccess("Consent reached the REJECTED status, polling can stop", args("status", status));
			} else {
				logSuccess("Consent is not REJECTED yet, polling should continue", args("status", status));
			}
		} catch (ParseException e) {
			throw error("Could not parse the body");
		}
		return env;
	}
}
