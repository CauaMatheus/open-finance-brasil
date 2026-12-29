package net.openid.conformance.openbanking_brasil.specLoader.semantic;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import net.openid.conformance.testmodule.Environment;

// Standard SemanticValueProvider: the run-configured value (env.<type.envKey()>) wins, else a
// spec-valid value is synthesised from the leaf.
public abstract class AbstractSemanticValueProvider implements SemanticValueProvider {

	@Override
	public final JsonElement resolve(Environment env, JsonObject leafSchema, String pointer) {
		String configured = type().configuredValue(env);
		if (configured != null) {
			return new JsonPrimitive(configured);
		}
		return synthesize(leafSchema);
	}

	// Produces a spec-valid value from the leaf when no configured value is available.
	protected abstract JsonElement synthesize(JsonObject leafSchema);
}
