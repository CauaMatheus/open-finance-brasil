package net.openid.conformance.openbanking_brasil.specLoader.negative;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import net.openid.conformance.testmodule.Environment;

// Emits a value of a different JSON type than the leaf's type (e.g. a number where a string is
// expected). Replaces SetPaymentsDataToBeJsonArray et al. An explicit jsonType param forces that type
// (used with unsafe overrides for unknown fields where the leaf schema is null).
public class WrongTypeProvider implements NegativeValueProvider {

	private final String jsonType;

	public WrongTypeProvider(String jsonType) {
		this.jsonType = jsonType;
	}

	public static WrongTypeProvider from(JsonObject sentinel) {
		return new WrongTypeProvider(NegativeSchemas.string(sentinel, "jsonType"));
	}

	@Override
	public String id() {
		return "wrongType";
	}

	@Override
	public NegativeResult produce(JsonObject leafSchema, JsonElement currentValue, Environment env) {
		if (jsonType != null) {
			return NegativeResult.set(ofType(jsonType));
		}
		String type = NegativeSchemas.string(leafSchema, "type");
		if (type == null) {
			// No single resolvable type (absent, or an array like ["string","null"]): a fallback value
			// could accidentally be valid. Fail loud — callers force a type with the jsonType param.
			throw new NegativeProviderException("wrongType needs a resolvable leaf 'type', or an explicit jsonType param");
		}
		if ("string".equals(type)) {
			return NegativeResult.set(new JsonPrimitive(12345));
		}
		if ("integer".equals(type) || "number".equals(type)) {
			return NegativeResult.set(new JsonPrimitive("not_a_number"));
		}
		if ("boolean".equals(type)) {
			return NegativeResult.set(new JsonPrimitive("not_a_boolean"));
		}
		if ("object".equals(type)) {
			return NegativeResult.set(new JsonArray());
		}
		if ("array".equals(type)) {
			return NegativeResult.set(new JsonObject());
		}
		return NegativeResult.set(new JsonPrimitive(12345));
	}

	private JsonElement ofType(String jt) {
		switch (jt) {
			case "string":
				return new JsonPrimitive("wrong_type_value");
			case "number":
			case "integer":
				return new JsonPrimitive(12345);
			case "boolean":
				return new JsonPrimitive(true);
			case "array":
				return new JsonArray();
			case "object":
				return new JsonObject();
			default:
				return new JsonPrimitive("wrong_type_value");
		}
	}
}
