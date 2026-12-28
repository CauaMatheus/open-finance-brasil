package net.openid.conformance.openbanking_brasil.testmodules.support.payments;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

public class EnsureQrdnPayloadJwsModalidadeAlteracaoIsOne extends AbstractValidateQrdnPayloadJws {

	private static final int EXPECTED = 1;

	@Override
	protected Environment validateClaims(Environment env, JsonObject claims) {
		JsonObject saque = getSaque(claims);
		JsonElement modalidadeElement = saque.get("modalidadeAlteracao");
		if (modalidadeElement == null) {
			throw error("QRDN payloadJWS is missing valor.retirada.saque.modalidadeAlteracao", args("claims", claims));
		}
		int modalidade;
		try {
			modalidade = OIDFJSON.getInt(modalidadeElement);
		} catch (OIDFJSON.UnexpectedJsonTypeException e) {
			throw error("QRDN payloadJWS valor.retirada.saque.modalidadeAlteracao must be an integer",
				e, args("modalidadeAlteracao", modalidadeElement));
		}
		if (modalidade != EXPECTED) {
			throw error("QRDN payloadJWS valor.retirada.saque.modalidadeAlteracao must be 1 (changeable amount)",
				args("modalidadeAlteracao", modalidade));
		}
		logSuccess("QRDN payloadJWS modalidadeAlteracao is 1");
		return env;
	}
}
