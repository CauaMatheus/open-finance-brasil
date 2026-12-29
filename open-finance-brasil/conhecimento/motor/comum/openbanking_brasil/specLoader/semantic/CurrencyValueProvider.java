package net.openid.conformance.openbanking_brasil.specLoader.semantic;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

// ISO-4217 currency (^[A-Z]{3}$). Configured value wins, else the leaf's first usable enum member or its
// example, else "BRL". Only string candidates are usable: a currency leaf is declared as a string, and
// emitting a number from a stray enum member would put a type-invalid value in the request body that the
// leaf validation deliberately skips.
public class CurrencyValueProvider extends AbstractSemanticValueProvider {

	@Override
	public SemanticType type() {
		return SemanticType.CURRENCY;
	}

	@Override
	protected JsonElement synthesize(JsonObject leafSchema) {
		if (leafSchema != null) {
			JsonElement enumEl = leafSchema.get("enum");
			if (enumEl != null && enumEl.isJsonArray()) {
				for (JsonElement member : enumEl.getAsJsonArray()) {
					if (isStringPrimitive(member)) {
						return member.deepCopy();
					}
				}
			}
			JsonElement example = leafSchema.get("example");
			if (isStringPrimitive(example)) {
				return example.deepCopy();
			}
		}
		return new JsonPrimitive("BRL");
	}

	private static boolean isStringPrimitive(JsonElement element) {
		return element != null && element.isJsonPrimitive() && element.getAsJsonPrimitive().isString();
	}
}
