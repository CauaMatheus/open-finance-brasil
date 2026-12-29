package net.openid.conformance.openbanking_brasil.specLoader.negative;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.testmodule.Environment;

import java.util.List;

// Omits a required child from an object leaf, producing a missing-required negative. The sentinel
// targets the PARENT object path; this reads its required[] and picks field (if given) or the first
// required child. Fills a gap: no dedicated mutator class existed for this.
public class MissingRequiredProvider implements NegativeValueProvider {

	private final String field;

	public MissingRequiredProvider(String field) {
		this.field = field;
	}

	public static MissingRequiredProvider from(JsonObject sentinel) {
		return new MissingRequiredProvider(NegativeSchemas.string(sentinel, "field"));
	}

	@Override
	public String id() {
		return "missingRequired";
	}

	@Override
	public NegativeResult produce(JsonObject leafSchema, JsonElement currentValue, Environment env) {
		List<String> required = NegativeSchemas.requiredNames(leafSchema);
		if (required.isEmpty()) {
			throw new NegativeProviderException("missingRequired requires an object leaf with a non-empty required[]");
		}
		if (field != null) {
			if (required.contains(field)) {
				return NegativeResult.omitChild(field);
			}
			throw new NegativeProviderException("field '" + field + "' is not in the leaf required[]");
		}
		return NegativeResult.omitChild(required.get(0));
	}
}
