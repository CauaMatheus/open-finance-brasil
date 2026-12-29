package net.openid.conformance.openbanking_brasil.specLoader.semantic;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

// ISPB participant code (^[0-9A-Z]{8}$). Configured value wins, else a valid 8-char code.
public class IspbValueProvider extends AbstractSemanticValueProvider {

	@Override
	public SemanticType type() {
		return SemanticType.ISPB;
	}

	@Override
	protected JsonElement synthesize(JsonObject leafSchema) {
		// 8 digits satisfies ^[0-9A-Z]{8}$; a real run seeds the institution's ISPB via config.
		return new JsonPrimitive("99999004");
	}
}
