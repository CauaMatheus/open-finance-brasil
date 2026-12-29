package net.openid.conformance.openbanking_brasil.specLoader;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import java.util.List;

// Walks an (already-inlined) OpenAPI schema along a JSON Pointer. Object steps descend into properties,
// '*'/integer steps into items, and oneOf/anyOf/allOf match inside the first branch that resolves
// without consuming a segment.
final class SchemaWalk {

	private SchemaWalk() {}

	// Empty pointer means the root, which always exists.
	static boolean pointerExistsInSchema(JsonObject rootSchema, String pointer) {
		if (pointer == null || pointer.isEmpty()) {
			return true;
		}
		return node(rootSchema, pointer) != null;
	}

	// The sub-schema object at the pointer, or null if it does not resolve to an object.
	static JsonObject schemaAt(JsonObject rootSchema, String pointer) {
		JsonElement n = node(rootSchema, pointer);
		return (n != null && n.isJsonObject()) ? n.getAsJsonObject() : null;
	}

	private static JsonElement node(JsonObject rootSchema, String pointer) {
		if (rootSchema == null) {
			return null;
		}
		if (pointer == null || pointer.isEmpty()) {
			return rootSchema;
		}
		String[] segs = pointer.substring(1).split("/", -1);
		return walk(rootSchema, segs, 0);
	}

	private static JsonElement walk(JsonElement node, String[] segs, int i) {
		if (i >= segs.length) {
			return node;
		}
		if (node == null || !node.isJsonObject()) {
			return null;
		}
		JsonObject obj = node.getAsJsonObject();
		String seg = segs[i];

		// Resolve combinators: the first branch in which the segment resolves wins.
		for (String comb : List.of("oneOf", "anyOf")) {
			JsonElement combEl = obj.get(comb);
			if (combEl != null && combEl.isJsonArray()) {
				for (JsonElement branch : combEl.getAsJsonArray()) {
					JsonElement r = walk(branch, segs, i);
					if (r != null) {
						return r;
					}
				}
			}
		}
		JsonElement allOfEl = obj.get("allOf");
		if (allOfEl != null && allOfEl.isJsonArray()) {
			for (JsonElement branch : allOfEl.getAsJsonArray()) {
				JsonElement r = walk(branch, segs, i);
				if (r != null) {
					return r;
				}
			}
		}

		boolean isArrayStep = "*".equals(seg) || isInt(seg);
		if (isArrayStep) {
			JsonElement items = obj.get("items");
			if (items == null) {
				return null;
			}
			return walk(items, segs, i + 1);
		}

		JsonElement props = obj.get("properties");
		if (props != null && props.isJsonObject()) {
			JsonElement child = props.getAsJsonObject().get(seg);
			if (child != null) {
				return walk(child, segs, i + 1);
			}
		}
		return null;
	}

	private static boolean isInt(String s) {
		if (s.isEmpty()) {
			return false;
		}
		for (int j = 0; j < s.length(); j++) {
			if (!Character.isDigit(s.charAt(j))) {
				return false;
			}
		}
		return true;
	}
}
