package net.openid.conformance.openbanking_brasil.specLoader.negative;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.testmodule.OIDFJSON;

import java.util.ArrayList;
import java.util.List;

// Null-safe reads of leaf-schema facets and JSON values, shared by the negative providers.
final class NegativeSchemas {

	private NegativeSchemas() {}

	static String string(JsonObject obj, String key) {
		if (obj == null) {
			return null;
		}
		JsonElement e = obj.get(key);
		return (e != null && e.isJsonPrimitive() && e.getAsJsonPrimitive().isString()) ? OIDFJSON.getString(e) : null;
	}

	static Integer intVal(JsonObject obj, String key) {
		if (obj == null) {
			return null;
		}
		JsonElement e = obj.get(key);
		if (e == null || !e.isJsonPrimitive() || !e.getAsJsonPrimitive().isNumber()) {
			return null;
		}
		try {
			return OIDFJSON.getInt(e);
		} catch (OIDFJSON.UnexpectedJsonTypeException ex) {
			throw new NegativeProviderException("'" + key + "' must be a whole number, got " + e, ex);
		}
	}

	static JsonArray array(JsonObject obj, String key) {
		if (obj == null) {
			return null;
		}
		JsonElement e = obj.get(key);
		return (e != null && e.isJsonArray()) ? e.getAsJsonArray() : null;
	}

	// The string value of an element, or null if it is not a string primitive.
	static String stringValue(JsonElement e) {
		return (e != null && e.isJsonPrimitive() && e.getAsJsonPrimitive().isString()) ? OIDFJSON.getString(e) : null;
	}

	// Required field names of an object leaf, folding allOf branches (the builder merges allOf, so a
	// missing-required negative must see required declared there too). Own required first, then allOf.
	static List<String> requiredNames(JsonObject leaf) {
		List<String> out = new ArrayList<>();
		collectRequired(leaf, out);
		return out;
	}

	private static void collectRequired(JsonObject node, List<String> out) {
		if (node == null) {
			return;
		}
		JsonArray required = array(node, "required");
		if (required != null) {
			for (JsonElement e : required) {
				String name = stringValue(e);
				if (name != null && !out.contains(name)) {
					out.add(name);
				}
			}
		}
		JsonArray allOf = array(node, "allOf");
		if (allOf != null) {
			for (JsonElement branch : allOf) {
				if (branch.isJsonObject()) {
					collectRequired(branch.getAsJsonObject(), out);
				}
			}
		}
	}
}
