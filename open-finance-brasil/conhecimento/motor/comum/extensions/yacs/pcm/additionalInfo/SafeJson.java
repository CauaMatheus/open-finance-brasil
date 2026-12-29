package net.openid.conformance.extensions.yacs.pcm.additionalInfo;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.testmodule.OIDFJSON;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

/**
 * Cursor for navigating untrusted JSON without ever throwing: a missing key, a JSON null or a
 * wrong type anywhere along the path just means an empty Optional at the end. {@link #first()},
 * {@link #firstIfArray()} and {@link #stringOrFirst()} absorb the Open Finance Brasil habit of
 * returning {@code data} as an object or an array depending on the endpoint.
 */
public final class SafeJson {

	private static final SafeJson EMPTY = new SafeJson(null);

	private final JsonElement element;

	private SafeJson(JsonElement element) {
		this.element = element == null || element.isJsonNull() ? null : element;
	}

	public static SafeJson of(JsonElement element) {
		return element == null ? EMPTY : new SafeJson(element);
	}

	public static SafeJson empty() {
		return EMPTY;
	}

	public SafeJson path(String... keys) {
		SafeJson current = this;
		for (String key : keys) {
			if (current.element == null || !current.element.isJsonObject()) {
				return EMPTY;
			}
			current = new SafeJson(current.element.getAsJsonObject().get(key));
		}
		return current;
	}

	/**
	 * Cursor on the first element when this is a non-empty array, empty otherwise. Open Finance
	 * Brasil endpoints return {@code data} as an object or an array depending on the endpoint.
	 */
	public SafeJson first() {
		if (element == null || !element.isJsonArray() || element.getAsJsonArray().isEmpty()) {
			return EMPTY;
		}
		return new SafeJson(element.getAsJsonArray().get(0));
	}

	/**
	 * This cursor when it is an object; the first array element when it is an array of objects.
	 * Open Finance Brasil endpoints return {@code data} as an object or an array depending on the endpoint.
	 */
	public SafeJson firstIfArray() {
		if (isObject()) {
			return this;
		}
		SafeJson f = first();
		return f.isObject() ? f : EMPTY;
	}

	public boolean exists() {
		return element != null;
	}

	public boolean isObject() {
		return element != null && element.isJsonObject();
	}

	public boolean isArray() {
		return element != null && element.isJsonArray();
	}

	public boolean has(String key) {
		return isObject() && element.getAsJsonObject().has(key)
			&& !element.getAsJsonObject().get(key).isJsonNull();
	}

	public Optional<String> string() {
		if (element == null || !element.isJsonPrimitive() || !element.getAsJsonPrimitive().isString()) {
			return Optional.empty();
		}
		return Optional.of(OIDFJSON.getString(element));
	}

	/** The string value at this cursor, or the first element's when this is an array of strings. */
	public Optional<String> stringOrFirst() {
		if (element != null && element.isJsonArray()) {
			return first().string();
		}
		return string();
	}

	/** Deliberately coerces the strings "true"/"false" to booleans for best-effort reporting. */
	public Optional<Boolean> bool() {
		if (element == null || !element.isJsonPrimitive()) {
			return Optional.empty();
		}
		if (element.getAsJsonPrimitive().isBoolean()) {
			return Optional.of(OIDFJSON.getBoolean(element));
		}
		if (element.getAsJsonPrimitive().isString()) {
			String s = OIDFJSON.getString(element);
			if ("true".equalsIgnoreCase(s) || "false".equalsIgnoreCase(s)) {
				return Optional.of(Boolean.parseBoolean(s));
			}
		}
		return Optional.empty();
	}

	public Optional<JsonObject> object() {
		return isObject() ? Optional.of(element.getAsJsonObject()) : Optional.empty();
	}

	public Optional<JsonArray> array() {
		return isArray() ? Optional.of(element.getAsJsonArray()) : Optional.empty();
	}

	public List<SafeJson> elements() {
		if (!isArray()) {
			return Collections.emptyList();
		}
		List<SafeJson> result = new ArrayList<>();
		for (JsonElement e : element.getAsJsonArray()) {
			result.add(new SafeJson(e));
		}
		return result;
	}
}
