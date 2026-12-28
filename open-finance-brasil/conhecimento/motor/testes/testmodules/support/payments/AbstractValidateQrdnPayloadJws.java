package net.openid.conformance.openbanking_brasil.testmodules.support.payments;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;
import net.openid.conformance.util.JWTUtil;

import java.text.ParseException;
import java.util.Optional;

public abstract class AbstractValidateQrdnPayloadJws extends AbstractCondition {

	@Override
	@PreEnvironment(required = "resource")
	public Environment evaluate(Environment env) {
		String payloadJws = OIDFJSON.getString(
			Optional.ofNullable(env.getElementFromObject("resource", "brazilQrdnPaymentConsent.data.payment.details.payloadJWS"))
				.orElseThrow(() -> error("QRDN consent config does not contain a payloadJWS at brazilQrdnPaymentConsent.data.payment.details.payloadJWS"))
		);

		JsonObject claims;
		try {
			claims = JWTUtil.jwtStringToJsonObjectForEnvironment(payloadJws).getAsJsonObject("claims");
		} catch (ParseException e) {
			throw error("Could not parse QRDN payloadJWS as a JWT", args("payloadJWS", payloadJws));
		}
		if (claims == null) {
			throw error("QRDN payloadJWS did not contain a 'claims' object after JWT decoding", args("payloadJWS", payloadJws));
		}

		return validateClaims(env, claims);
	}

	protected abstract Environment validateClaims(Environment env, JsonObject claims);

	protected String extractFss(JsonObject claims) {
		JsonObject saque = getSaque(claims);
		JsonElement fssElement = saque.get("prestadorDoServicoDeSaque");
		if (fssElement == null) {
			throw error("QRDN payloadJWS is missing valor.retirada.saque.prestadorDoServicoDeSaque", args("claims", claims));
		}
		return OIDFJSON.getString(fssElement);
	}

	protected JsonObject getSaque(JsonObject claims) {
		JsonElement valor = claims.get("valor");
		if (valor == null || !valor.isJsonObject()) {
			throw error("QRDN payloadJWS is missing the 'valor' claim", args("claims", claims));
		}
		JsonElement retirada = valor.getAsJsonObject().get("retirada");
		if (retirada == null || !retirada.isJsonObject()) {
			throw error("QRDN payloadJWS is missing the 'valor.retirada' claim", args("claims", claims));
		}
		JsonElement saque = retirada.getAsJsonObject().get("saque");
		if (saque == null || !saque.isJsonObject()) {
			throw error("QRDN payloadJWS is missing the 'valor.retirada.saque' claim", args("claims", claims));
		}
		return saque.getAsJsonObject();
	}
}
