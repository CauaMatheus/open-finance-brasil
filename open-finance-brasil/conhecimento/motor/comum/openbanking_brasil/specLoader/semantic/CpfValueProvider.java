package net.openid.conformance.openbanking_brasil.specLoader.semantic;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

// CPF (natural-person document, ^\d{11}$). Configured value wins, else a valid mod-11 CPF.
public class CpfValueProvider extends AbstractSemanticValueProvider {

	@Override
	public SemanticType type() {
		return SemanticType.CPF;
	}

	@Override
	protected JsonElement synthesize(JsonObject leafSchema) {
		return new JsonPrimitive(BrazilianDocumentGenerator.cpf());
	}
}
