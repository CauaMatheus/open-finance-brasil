package net.openid.conformance.openbanking_brasil.specLoader.semantic;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

// CNPJ (juridical-person document, 14-char identification under document). Configured value wins,
// else a valid mod-11 CNPJ — so a business-entity body is not left with the invalid spec example.
public class CnpjValueProvider extends AbstractSemanticValueProvider {

	@Override
	public SemanticType type() {
		return SemanticType.CNPJ;
	}

	@Override
	protected JsonElement synthesize(JsonObject leafSchema) {
		return new JsonPrimitive(BrazilianDocumentGenerator.cnpj());
	}
}
