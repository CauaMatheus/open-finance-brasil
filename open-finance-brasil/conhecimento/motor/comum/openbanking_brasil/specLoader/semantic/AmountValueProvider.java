package net.openid.conformance.openbanking_brasil.specLoader.semantic;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

// Monetary amount string (^((\d{1,16}\.\d{2}))$, minLength 4). Configured value wins, else a minimal valid value.
public class AmountValueProvider extends AbstractSemanticValueProvider {

	@Override
	public SemanticType type() {
		return SemanticType.AMOUNT;
	}

	@Override
	protected JsonElement synthesize(JsonObject leafSchema) {
		// "100.00" has length 6 (>= minLength 4) and matches ^((\d{1,16}\.\d{2}))$.
		return new JsonPrimitive("100.00");
	}
}
