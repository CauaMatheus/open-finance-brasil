package net.openid.conformance.openbanking_brasil.specLoader;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

import java.util.ArrayList;
import java.util.List;

// Mutates a JsonObject body using dot syntax. Implicit growth on `set`:
// missing intermediate object keys are created as objects; missing intermediate
// array indices grow the array, padding with empty objects.
@SuppressWarnings("PMD.CompareObjectsWithEquals") // identity checks are intentional
public final class RequestBodyEditor {

	private final JsonObject body;

	public RequestBodyEditor(JsonObject body) {
		this.body = body;
	}

	public JsonObject body() {
		return body;
	}

	public void set(String dotPath, String value) {
		setElement(dotPath, value == null ? JsonNull.INSTANCE : new JsonPrimitive(value));
	}

	public void set(String dotPath, Number value) {
		setElement(dotPath, value == null ? JsonNull.INSTANCE : new JsonPrimitive(value));
	}

	public void set(String dotPath, boolean value) {
		setElement(dotPath, new JsonPrimitive(value));
	}

	public void set(String dotPath, JsonElement value) {
		setElement(dotPath, value == null ? JsonNull.INSTANCE : value);
	}

	public void remove(String dotPath) {
		List<DotPath.Segment> segments = DotPath.parse(dotPath);
		applyRemove(body, segments, 0);
	}

	public void setArraySize(String dotPath, int size) {
		if (size < 0) {
			throw new IllegalArgumentException("size must be >= 0");
		}
		List<DotPath.Segment> segments = DotPath.parse(dotPath);
		List<JsonElement> targets = resolve(body, segments, 0, true);
		for (JsonElement target : targets) {
			if (!target.isJsonArray()) {
				throw new IllegalStateException("setArraySize target is not an array: " + dotPath);
			}
			JsonArray arr = target.getAsJsonArray();
			while (arr.size() < size) {
				arr.add(new JsonObject());
			}
			while (arr.size() > size) {
				arr.remove(arr.size() - 1);
			}
		}
	}

	public boolean has(String dotPath) {
		List<DotPath.Segment> segments = DotPath.parse(dotPath);
		List<JsonElement> targets = resolve(body, segments, 0, false);
		return !targets.isEmpty();
	}

	public JsonElement get(String dotPath) {
		List<DotPath.Segment> segments = DotPath.parse(dotPath);
		List<JsonElement> targets = resolve(body, segments, 0, false);
		return targets.isEmpty() ? null : targets.get(0);
	}

	private void setElement(String dotPath, JsonElement value) {
		List<DotPath.Segment> segments = DotPath.parse(dotPath);
		applySet(body, segments, 0, value);
	}

	private void applySet(JsonElement node, List<DotPath.Segment> segments, int index, JsonElement value) {
		DotPath.Segment seg = segments.get(index);
		boolean last = index == segments.size() - 1;

		if (seg.kind == DotPath.SegmentKind.OBJECT_KEY) {
			if (!node.isJsonObject()) {
				throw new IllegalStateException("expected object at segment '" + seg.key + "', got " + describe(node));
			}
			JsonObject obj = node.getAsJsonObject();
			if (last) {
				obj.add(seg.key, value);
				return;
			}
			JsonElement existing = obj.get(seg.key);
			JsonElement next = ensureContainer(existing, segments.get(index + 1));
			if (existing != next) {
				obj.add(seg.key, next);
			}
			applySet(next, segments, index + 1, value);
			return;
		}

		if (seg.kind == DotPath.SegmentKind.ARRAY_INDEX) {
			if (!node.isJsonArray()) {
				throw new IllegalStateException("expected array at index " + seg.index + ", got " + describe(node));
			}
			JsonArray arr = node.getAsJsonArray();
			while (arr.size() <= seg.index) {
				arr.add(new JsonObject());
			}
			if (last) {
				arr.set(seg.index, value);
				return;
			}
			JsonElement existing = arr.get(seg.index);
			JsonElement next = ensureContainer(existing, segments.get(index + 1));
			if (existing != next) {
				arr.set(seg.index, next);
			}
			applySet(next, segments, index + 1, value);
			return;
		}

		// Wildcard: apply to every existing item. No growth here — wildcard semantics
		// say "all current items".
		if (!node.isJsonArray()) {
			throw new IllegalStateException("expected array for wildcard, got " + describe(node));
		}
		JsonArray arr = node.getAsJsonArray();
		for (int i = 0; i < arr.size(); i++) {
			if (last) {
				arr.set(i, value.deepCopy());
				continue;
			}
			JsonElement existing = arr.get(i);
			JsonElement next = ensureContainer(existing, segments.get(index + 1));
			if (existing != next) {
				arr.set(i, next);
			}
			applySet(next, segments, index + 1, value);
		}
	}

	private void applyRemove(JsonElement node, List<DotPath.Segment> segments, int index) {
		DotPath.Segment seg = segments.get(index);
		boolean last = index == segments.size() - 1;

		if (seg.kind == DotPath.SegmentKind.OBJECT_KEY) {
			if (!node.isJsonObject()) {
				return;
			}
			JsonObject obj = node.getAsJsonObject();
			if (last) {
				obj.remove(seg.key);
				return;
			}
			JsonElement child = obj.get(seg.key);
			if (child == null) {
				return;
			}
			applyRemove(child, segments, index + 1);
			return;
		}

		if (seg.kind == DotPath.SegmentKind.ARRAY_INDEX) {
			if (!node.isJsonArray()) {
				return;
			}
			JsonArray arr = node.getAsJsonArray();
			if (seg.index >= arr.size()) {
				return;
			}
			if (last) {
				arr.remove(seg.index);
				return;
			}
			applyRemove(arr.get(seg.index), segments, index + 1);
			return;
		}

		if (!node.isJsonArray()) {
			return;
		}
		JsonArray arr = node.getAsJsonArray();
		if (last) {
			while (arr.size() > 0) {
				arr.remove(arr.size() - 1);
			}
			return;
		}
		for (JsonElement child : arr) {
			applyRemove(child, segments, index + 1);
		}
	}

	private List<JsonElement> resolve(JsonElement node, List<DotPath.Segment> segments, int index, boolean autoGrow) {
		List<JsonElement> out = new ArrayList<>();
		DotPath.Segment seg = segments.get(index);
		boolean last = index == segments.size() - 1;

		if (seg.kind == DotPath.SegmentKind.OBJECT_KEY) {
			if (!node.isJsonObject()) {
				return out;
			}
			JsonObject obj = node.getAsJsonObject();
			JsonElement child = obj.get(seg.key);
			if (child == null) {
				if (!autoGrow) {
					return out;
				}
				child = last ? new JsonArray() : ensureContainer(null, segments.get(index + 1));
				obj.add(seg.key, child);
			}
			if (last) {
				out.add(child);
				return out;
			}
			return resolve(child, segments, index + 1, autoGrow);
		}

		if (seg.kind == DotPath.SegmentKind.ARRAY_INDEX) {
			if (!node.isJsonArray()) {
				return out;
			}
			JsonArray arr = node.getAsJsonArray();
			if (autoGrow) {
				while (arr.size() <= seg.index) {
					arr.add(new JsonObject());
				}
			} else if (seg.index >= arr.size()) {
				return out;
			}
			JsonElement child = arr.get(seg.index);
			if (last) {
				out.add(child);
				return out;
			}
			return resolve(child, segments, index + 1, autoGrow);
		}

		if (!node.isJsonArray()) {
			return out;
		}
		JsonArray arr = node.getAsJsonArray();
		for (JsonElement child : arr) {
			if (last) {
				out.add(child);
				continue;
			}
			out.addAll(resolve(child, segments, index + 1, autoGrow));
		}
		return out;
	}

	private JsonElement ensureContainer(JsonElement existing, DotPath.Segment nextSeg) {
		boolean wantArray = nextSeg.kind == DotPath.SegmentKind.ARRAY_INDEX
			|| nextSeg.kind == DotPath.SegmentKind.ARRAY_WILDCARD;
		if (wantArray) {
			if (existing != null && existing.isJsonArray()) {
				return existing;
			}
			return new JsonArray();
		}
		if (existing != null && existing.isJsonObject()) {
			return existing;
		}
		return new JsonObject();
	}

	private String describe(JsonElement el) {
		if (el == null) {
			return "null";
		}
		if (el.isJsonObject()) {
			return "object";
		}
		if (el.isJsonArray()) {
			return "array";
		}
		if (el.isJsonNull()) {
			return "json-null";
		}
		return "primitive";
	}
}
