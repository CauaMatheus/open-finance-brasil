package net.openid.conformance.openbanking_brasil.testmodules.logging.pii;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import net.openid.conformance.testmodule.OIDFJSON;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Redacts one log entry in place. A value at a registered path is replaced by its mask; a value
 * under a deep-masking entry is also replaced wherever it appears in the entry's strings. A string
 * containing JSON is redacted as JSON. A JWS is decoded so its claims can be redacted, and its
 * signature is dropped.
 */
public class PiiRedactor {

	public static final String MASK = "***";

	// the log page renders verifiable_jws as a compact JWS string; a decoded value goes under another key
	private static final String VERIFIABLE_JWS = "verifiable_jws";
	private static final String REDACTED_JWS = "redacted_jws";

	private static final Pattern JWS_PATTERN =
		Pattern.compile("^(e[yw][a-zA-Z0-9_-]+)\\.([a-zA-Z0-9_-]*)\\.([a-zA-Z0-9_-]+)(\\.([a-zA-Z0-9_-]+)\\.([a-zA-Z0-9_-]+))?$");

	/** A compact JWS inside a longer string, such as a bearer token in a header value. */
	private static final Pattern EMBEDDED_JWS_PATTERN =
		Pattern.compile("(?<![A-Za-z0-9_-])e[yw][A-Za-z0-9_-]{8,}(?:\\.[A-Za-z0-9_-]+){2,4}(?![A-Za-z0-9_-])");

	private final PiiRegistry registry;
	private final PiiDeepMaskSet deepMaskSet;
	private final PiiMask mask;

	public PiiRedactor(PiiRegistry registry, PiiDeepMaskSet deepMaskSet, PiiMask mask) {
		this.registry = registry;
		this.deepMaskSet = deepMaskSet;
		this.mask = mask;
	}

	public void redact(String testId, JsonObject entry) {
		collect(testId, entry, "");
		deepMask(deepMaskSet.deepMaskValues(testId), entry);
	}

	public void redact(String testId, Map<String, Object> entry) {
		collect(testId, entry, "");
		List<PiiDeepMaskSet.Value> values = deepMaskSet.deepMaskValues(testId);
		if (!values.isEmpty()) {
			entry.replaceAll((key, value) -> deepMaskValue(values, value));
		}
	}

	public String redactMessage(String testId, String msg) {
		return deepMaskText(deepMaskSet.deepMaskValues(testId), maskEmbeddedJws(msg));
	}

	// pass 1: mask registered paths and collect deep-masking values

	private void collect(String testId, JsonObject object, String path) {
		for (String key : List.copyOf(object.keySet())) {
			JsonElement redacted = collect(testId, object.get(key), childPath(path, key));
			if (VERIFIABLE_JWS.equals(key) && isFullJws(object.get(key))) {
				object.remove(key);
				object.add(REDACTED_JWS, redacted);
			} else {
				object.add(key, redacted);
			}
		}
	}

	private JsonElement collect(String testId, JsonElement value, String path) {
		if (value == null || value.isJsonNull()) {
			return value;
		}
		if (value.isJsonObject()) {
			collect(testId, value.getAsJsonObject(), path);
			return value;
		}
		if (value.isJsonArray()) {
			JsonArray redacted = new JsonArray();
			value.getAsJsonArray().forEach(element -> redacted.add(collect(testId, element, path)));
			return redacted;
		}
		// numbers at a registered path are masked as well; booleans never are
		if (value.getAsJsonPrimitive().isBoolean()) {
			return value;
		}
		String mask = seed(testId, OIDFJSON.forceConversionToString(value), path);
		if (mask != null) {
			return new JsonPrimitive(mask);
		}
		if (!isString(value)) {
			return value;
		}
		return collectInString(testId, OIDFJSON.getString(value));
	}

	private void collect(String testId, Map<String, Object> map, String path) {
		for (String key : List.copyOf(map.keySet())) {
			Object redacted = collect(testId, map.get(key), childPath(path, key));
			if (VERIFIABLE_JWS.equals(key) && isFullJws(map.get(key))) {
				map.remove(key);
				map.put(REDACTED_JWS, redacted);
			} else {
				map.put(key, redacted);
			}
		}
	}

	private Object collect(String testId, Object value, String path) {
		if (value instanceof Map<?, ?> map) {
			// lists, and the maps inside them, are shared with the test environment (see MapCopy.deepCopy); copy before mutating
			Map<String, Object> copy = new LinkedHashMap<>();
			map.forEach((key, entry) -> copy.put(String.valueOf(key), entry));
			collect(testId, copy, path);
			return copy;
		}
		if (value instanceof Collection<?> collection) {
			// conditions log Sets as well as Lists (see GetAuthServerFromParticipantsEndpoint)
			List<Object> redacted = new ArrayList<>();
			collection.forEach(element -> redacted.add(collect(testId, element, path)));
			return sameKind(collection, redacted);
		}
		if (value instanceof JsonElement element) {
			// shared with the environment as well
			return collect(testId, element.deepCopy(), path);
		}
		if (value instanceof String text) {
			String mask = seed(testId, text, path);
			if (mask != null) {
				return mask;
			}
			JsonElement redacted = collectInString(testId, text);
			return isString(redacted) ? OIDFJSON.getString(redacted) : redacted;
		}
		if (value != null) {
			String mask = seed(testId, String.valueOf(value), path);
			if (mask != null) {
				return mask;
			}
		}
		return value;
	}

	/** The mask for {@code value} if {@code path} is registered, else null. Under a deep-masking entry the value also joins the test's deep-mask set. */
	private String seed(String testId, String value, String path) {
		PiiRule rule = registry.match(testId, path);
		if (rule == null) {
			return null;
		}
		String mask = this.mask.of(testId, value.strip());
		if (rule.isDeep()) {
			deepMaskSet.add(testId, value, mask, rule.getPath());
		}
		return mask;
	}

	/** Redacts JSON or a JWS carried inside a string. */
	private JsonElement collectInString(String testId, String text) {
		if (JWS_PATTERN.matcher(text).matches()) {
			return decodeJws(testId, text);
		}
		JsonElement parsed = parseJsonStructure(text);
		if (parsed == null) {
			return new JsonPrimitive(maskEmbeddedJws(text));
		}
		return new JsonPrimitive(collect(testId, parsed, "").toString());
	}

	/** Replaces JWS tokens embedded in {@code text}. A string that is entirely a JWS is decoded instead. */
	private String maskEmbeddedJws(String text) {
		if (text == null) {
			return null;
		}
		return EMBEDDED_JWS_PATTERN.matcher(text).replaceAll(MASK);
	}

	private JsonObject decodeJws(String testId, String jws) {
		String[] parts = jws.split("\\.");
		JsonObject decoded = new JsonObject();
		decoded.add("header", decodeSegment(parts[0]));
		JsonElement claims = parts.length == 3 ? decodeSegment(parts[1]) : new JsonPrimitive(MASK);
		if (claims.isJsonObject()) {
			collect(testId, claims.getAsJsonObject(), "");
			decoded.add("claims", claims);
		} else {
			decoded.addProperty("claims", MASK);
		}
		decoded.addProperty("signature", MASK);
		return decoded;
	}

	private JsonElement decodeSegment(String segment) {
		try {
			String json = new String(Base64.getUrlDecoder().decode(segment), StandardCharsets.UTF_8);
			JsonElement parsed = JsonParser.parseString(json);
			return parsed.isJsonObject() ? parsed : new JsonPrimitive(MASK);
		} catch (IllegalArgumentException | JsonParseException e) {
			// not base64url JSON; whatever it carries is masked whole
			return new JsonPrimitive(MASK);
		}
	}

	private JsonElement parseJsonStructure(String text) {
		String trimmed = text.strip();
		if (!trimmed.startsWith("{") && !trimmed.startsWith("[")) {
			return null;
		}
		try {
			JsonElement parsed = JsonParser.parseString(trimmed);
			return parsed.isJsonObject() || parsed.isJsonArray() ? parsed : null;
		} catch (JsonParseException e) {
			// looks like JSON but is not; the caller treats the string as text
			return null;
		}
	}

	// pass 2: replace the test's deep-masking values in every string

	private JsonElement deepMask(List<PiiDeepMaskSet.Value> values, JsonElement value) {
		if (value == null || value.isJsonNull() || values.isEmpty()) {
			return value;
		}
		if (value.isJsonObject()) {
			JsonObject object = value.getAsJsonObject();
			for (String key : List.copyOf(object.keySet())) {
				object.add(key, deepMask(values, object.get(key)));
			}
			return value;
		}
		if (value.isJsonArray()) {
			JsonArray array = value.getAsJsonArray();
			for (int i = 0; i < array.size(); i++) {
				array.set(i, deepMask(values, array.get(i)));
			}
			return value;
		}
		return isString(value) ? new JsonPrimitive(deepMaskText(values, OIDFJSON.getString(value))) : value;
	}

	// every container here was created by pass 1
	@SuppressWarnings("unchecked")
	private Object deepMaskValue(List<PiiDeepMaskSet.Value> values, Object value) {
		if (value instanceof Map<?, ?> nested) {
			Map<String, Object> map = (Map<String, Object>) nested;
			map.replaceAll((key, child) -> deepMaskValue(values, child));
			return map;
		}
		if (value instanceof Collection<?> collection) {
			List<Object> items = new ArrayList<>();
			collection.forEach(element -> items.add(deepMaskValue(values, element)));
			return sameKind(collection, items);
		}
		if (value instanceof JsonElement element) {
			return deepMask(values, element);
		}
		if (value instanceof String text) {
			return deepMaskText(values, text);
		}
		return value;
	}

	private String deepMaskText(List<PiiDeepMaskSet.Value> values, String text) {
		if (text == null) {
			return null;
		}
		String masked = text;
		for (PiiDeepMaskSet.Value value : values) {
			Matcher matcher = value.pattern().matcher(masked);
			if (!matcher.find()) {
				continue;
			}
			// resume from the first match; replaceAll would rescan from the start
			StringBuilder out = new StringBuilder();
			do {
				matcher.appendReplacement(out, Matcher.quoteReplacement(value.mask()));
			} while (matcher.find());
			masked = matcher.appendTail(out).toString();
		}
		return masked;
	}

	// GsonArrayToBsonArrayConverter stringifies the maps inside a List but stores a Set as is; masking
	// can make two elements equal, and then only a List keeps them both
	private static Collection<Object> sameKind(Collection<?> source, List<Object> items) {
		if (!(source instanceof Set)) {
			return items;
		}
		Set<Object> set = new LinkedHashSet<>(items);
		return set.size() == items.size() ? set : items;
	}

	private static boolean isString(JsonElement element) {
		return element.isJsonPrimitive() && element.getAsJsonPrimitive().isString();
	}

	private static boolean isFullJws(JsonElement element) {
		return element != null && isString(element) && JWS_PATTERN.matcher(OIDFJSON.getString(element)).matches();
	}

	private static boolean isFullJws(Object value) {
		if (value instanceof JsonElement element) {
			return isFullJws(element);
		}
		return value instanceof String text && JWS_PATTERN.matcher(text).matches();
	}

	private static String childPath(String path, String key) {
		return path.isEmpty() ? key : path + "." + key;
	}
}
