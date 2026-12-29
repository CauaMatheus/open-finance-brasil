package net.openid.conformance.openbanking_brasil.specLoader.negative;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import net.openid.conformance.testmodule.Environment;

import java.util.HashSet;
import java.util.Set;

// Emits a value not present in the leaf's enum. Replaces SelectBADPaymentType, SelectInvalidPersonType, ...
public class OutOfEnumProvider implements NegativeValueProvider {

	@Override
	public String id() {
		return "outOfEnum";
	}

	@Override
	public NegativeResult produce(JsonObject leafSchema, JsonElement currentValue, Environment env) {
		JsonArray en = NegativeSchemas.array(leafSchema, "enum");
		if (en == null || en.isEmpty()) {
			throw new NegativeProviderException("outOfEnum requires a leaf with a non-empty enum");
		}
		Set<String> present = new HashSet<>();
		for (JsonElement e : en) {
			String member = NegativeSchemas.stringValue(e);
			if (member != null) {
				present.add(member);
			}
		}
		for (String candidate : new String[]{"INVALID", "BAD", "NOT_IN_ENUM"}) {
			if (!present.contains(candidate)) {
				return NegativeResult.set(new JsonPrimitive(candidate));
			}
		}
		return NegativeResult.set(new JsonPrimitive("NOT_IN_ENUM_" + present.size()));
	}
}
