package net.openid.conformance.openbanking_brasil.specLoader.negative;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.testmodule.Environment;

// Produces a constraint-violating value for a negative test, resolved at request-build time where the
// request schema and bound dot-path are known, so it can read the leaf schema to synthesise the value.
public interface NegativeValueProvider {

	// Stable id used in the {"$negative": "<id>"} override sentinel.
	String id();

	// leafSchema and the current body value may both be null; env allows cross-field reads.
	NegativeResult produce(JsonObject leafSchema, JsonElement currentValue, Environment env);
}
