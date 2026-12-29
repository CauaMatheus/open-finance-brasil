package net.openid.conformance.openbanking_brasil.specLoader.semantic;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

// IBGE town code (^\d{7}$). Configured value wins, else a valid 7-digit municipality code.
public class IbgeTownCodeValueProvider extends AbstractSemanticValueProvider {

	@Override
	public SemanticType type() {
		return SemanticType.IBGE_TOWN_CODE;
	}

	@Override
	protected JsonElement synthesize(JsonObject leafSchema) {
		return new JsonPrimitive("5300108"); // Brasília — a real, valid IBGE code matching ^\d{7}$
	}
}
