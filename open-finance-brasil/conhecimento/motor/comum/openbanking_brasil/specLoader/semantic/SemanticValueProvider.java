package net.openid.conformance.openbanking_brasil.specLoader.semantic;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.testmodule.Environment;

// Supplies the default value for a SemanticType leaf during request building. See
// AbstractSemanticValueProvider for the "configured value wins, else synthesise from the leaf" rule.
public interface SemanticValueProvider {

	SemanticType type();

	// Value to write at the leaf, or null to leave the vanilla value untouched. leafSchema is the
	// live inlined leaf (carries pattern/minLength/maxLength/enum) and may be null.
	JsonElement resolve(Environment env, JsonObject leafSchema, String pointer);
}
