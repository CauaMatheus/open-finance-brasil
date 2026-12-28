package net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.BodyExtractor;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;
import net.openid.conformance.util.JWTUtil;

import java.math.BigDecimal;
import java.text.ParseException;
import java.util.Optional;

public class EnsureConsentResponseAmountEqualsOriginalPlusChangeValue extends AbstractCondition {

	@Override
	@PreEnvironment(required = {"consent_endpoint_response_full", "resource"})
	public Environment evaluate(Environment env) {

		String payloadJws = OIDFJSON.getString(
			Optional.ofNullable(env.getElementFromObject("resource", "brazilQrdnPaymentConsent.data.payment.details.payloadJWS"))
				.orElseThrow(() -> error("Config does not contain brazilQrdnPaymentConsent.data.payment.details.payloadJWS"))
		);

		JsonObject payloadClaims;
		try {
			payloadClaims = JWTUtil.jwtStringToJsonObjectForEnvironment(payloadJws).getAsJsonObject("claims");
		} catch (ParseException e) {
			throw error("Could not parse payloadJWS as a JWT", args("payloadJWS", payloadJws));
		}

		JsonObject valor = Optional.ofNullable(payloadClaims.getAsJsonObject("valor"))
			.orElseThrow(() -> error("Decoded payloadJWS does not contain valor", args("claims", payloadClaims)));

		String originalValueStr = OIDFJSON.getString(
			Optional.ofNullable(valor.get("original"))
				.orElseThrow(() -> error("Decoded payloadJWS does not contain valor.original", args("valor", valor)))
		);

		JsonObject retirada = Optional.ofNullable(valor.getAsJsonObject("retirada"))
			.orElseThrow(() -> error("Decoded payloadJWS does not contain valor.retirada", args("valor", valor)));

		JsonObject troco = Optional.ofNullable(retirada.getAsJsonObject("troco"))
			.orElseThrow(() -> error("Decoded payloadJWS does not contain valor.retirada.troco", args("retirada", retirada)));

		String changeValueStr = OIDFJSON.getString(
			Optional.ofNullable(troco.get("valor"))
				.orElseThrow(() -> error("Decoded payloadJWS does not contain valor.retirada.troco.valor", args("troco", troco)))
		);

		BigDecimal originalValue = new BigDecimal(originalValueStr);
		BigDecimal changeValue = new BigDecimal(changeValueStr);
		BigDecimal expectedAmount = originalValue.add(changeValue);

		try {
			JsonObject body = OIDFJSON.toObject(
				BodyExtractor.bodyFrom(env, "consent_endpoint_response_full")
					.orElseThrow(() -> error("Could not extract body from consent response"))
			);

			JsonObject data = Optional.ofNullable(body.getAsJsonObject("data"))
				.orElseThrow(() -> error("Consent response body does not have data field", args("body", body)));

			JsonObject payment = Optional.ofNullable(data.getAsJsonObject("payment"))
				.orElseThrow(() -> error("Consent response data does not have payment field", args("data", data)));

			String responseAmountStr = OIDFJSON.getString(
				Optional.ofNullable(payment.get("amount"))
					.orElseThrow(() -> error("Consent response payment does not have amount field", args("payment", payment)))
			);

			BigDecimal responseAmount = new BigDecimal(responseAmountStr);

			if (responseAmount.compareTo(expectedAmount) != 0) {
				throw error("Consent response payment.amount does not equal valor.original + valor.retirada.troco.valor",
					args("response_amount", responseAmountStr,
						"original_value", originalValueStr,
						"change_value", changeValueStr,
						"expected_amount", expectedAmount.toPlainString()));
			}

			logSuccess("Consent response payment.amount matches valor.original + valor.retirada.troco.valor",
				args("response_amount", responseAmountStr,
					"original_value", originalValueStr,
					"change_value", changeValueStr,
					"expected_amount", expectedAmount.toPlainString()));

		} catch (ParseException e) {
			throw error("Could not parse the consent response body");
		}

		return env;
	}
}
