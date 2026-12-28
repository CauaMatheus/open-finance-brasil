package net.openid.conformance.openbanking_brasil.testmodules.logging.pii;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.yaml.snakeyaml.Yaml;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.Comparator;
import java.util.Deque;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

/**
 * Every property path declared in the packaged swaggers, grouped by API title. Request and
 * success-response bodies are also attributed to their endpoint and message, each path with the
 * versions declaring it. Versions listed in {@link PiiCensusSkips} are counted but not parsed.
 * Used by the report and the preview; redaction never consults it.
 */
class PiiCensus {

	private static final Logger log = LoggerFactory.getLogger(PiiCensus.class);

	private static final int MAX_DEPTH = 20;

	static final String REQUEST = "REQUEST";

	private static final Set<String> METHODS =
		Set.of("get", "put", "post", "delete", "patch", "head", "options", "trace");

	/** Request body first, then response status codes ascending. */
	private static final Comparator<String> MESSAGE_ORDER =
		Comparator.comparing((String label) -> !REQUEST.equals(label)).thenComparing(Comparator.naturalOrder());

	/** Numeric segments compare as numbers; a release sorts before its pre-releases. */
	static final Comparator<String> VERSION_ORDER = PiiCensus::compareVersions;

	private static final Api NO_API = new Api(Map.of());

	/** The APIs with at least one loaded version, by title. */
	private final Map<String, Api> apisByTitle = new TreeMap<>();

	/** Every packaged API, fully skipped ones included. */
	private final Map<String, Versions> versionsByTitle = new TreeMap<>();

	private int swaggerFileCount;
	private int skippedSwaggerFileCount;

	/** The API's versions, sorted in {@link #VERSION_ORDER}. */
	record Versions(Set<String> loaded, Set<String> skipped) {

		Versions() {
			this(new TreeSet<>(VERSION_ORDER), new TreeSet<>(VERSION_ORDER));
		}
	}

	record Endpoint(String path, String method) implements Comparable<Endpoint> {

		@Override
		public int compareTo(Endpoint other) {
			int byPath = path.compareTo(other.path);
			return byPath != 0 ? byPath : method.compareTo(other.method);
		}
	}

	/** One request or success-response body: property path -> the versions declaring it, sorted. */
	record Message(Map<String, Set<String>> fields) {

		Message() {
			this(new TreeMap<>());
		}

		void declare(String field, String version) {
			fields.computeIfAbsent(field, k -> new TreeSet<>(VERSION_ORDER)).add(version);
		}
	}

	/** An endpoint's messages by label, in {@link #MESSAGE_ORDER}. */
	record Messages(Map<String, Message> byLabel) {

		Messages() {
			this(new TreeMap<>(MESSAGE_ORDER));
		}

		Message message(String label) {
			return byLabel.computeIfAbsent(label, k -> new Message());
		}
	}

	/** An API's endpoints, sorted. */
	record Api(Map<Endpoint, Messages> endpoints) {

		Api() {
			this(new TreeMap<>());
		}

		Messages messages(Endpoint endpoint) {
			return endpoints.computeIfAbsent(endpoint, k -> new Messages());
		}

		/** Readers get a view; the census adds through {@link #messages}. */
		@Override
		public Map<Endpoint, Messages> endpoints() {
			return Collections.unmodifiableMap(endpoints);
		}
	}

	PiiCensus(List<String> locationPatterns, PiiCensusSkips skips) {
		long start = System.currentTimeMillis();
		PathMatchingResourcePatternResolver resolver = new PathMatchingResourcePatternResolver();
		for (String pattern : locationPatterns) {
			try {
				for (Resource resource : resolver.getResources(pattern)) {
					collect(resource, skips);
				}
			} catch (IOException e) {
				throw new IllegalStateException("Unable to scan swagger files at " + pattern, e);
			}
		}
		log.info("PII census collected {} APIs from {} swaggers in {}ms, skipped {} superseded swaggers",
			apisByTitle.size(), swaggerFileCount, System.currentTimeMillis() - start, skippedSwaggerFileCount);
		skips.stale(versionsByTitle).forEach(entry -> log.warn("PII census skip '{}' names no packaged swagger", entry));
	}

	/** Titles of the APIs with at least one loaded version, sorted. */
	Set<String> getTitles() {
		return Collections.unmodifiableSet(apisByTitle.keySet());
	}

	/** The API's endpoints and the fields each message declares; empty when nothing was loaded for the title. */
	Api api(String title) {
		return apisByTitle.getOrDefault(title, NO_API);
	}

	/** Every packaged API by title, sorted, fully skipped ones included. */
	Map<String, Versions> getVersions() {
		return Collections.unmodifiableMap(versionsByTitle);
	}

	Set<String> loadedVersions(String title) {
		return Optional.ofNullable(versionsByTitle.get(title))
			.map(versions -> Collections.unmodifiableSet(versions.loaded())).orElse(Set.of());
	}

	int getSwaggerFileCount() {
		return swaggerFileCount;
	}

	int getSkippedSwaggerFileCount() {
		return skippedSwaggerFileCount;
	}

	private void collect(Resource resource, PiiCensusSkips skips) {
		try (InputStream in = resource.getInputStream()) {
			Map<String, Object> spec = new Yaml().load(in);
			String title = title(spec);
			String version = version(spec, resource);
			Versions versions = versionsByTitle.computeIfAbsent(title, k -> new Versions());
			if (skips.skips(title, version)) {
				skippedSwaggerFileCount++;
				versions.skipped().add(version);
				return;
			}
			swaggerFileCount++;
			versions.loaded().add(version);
			Api api = apisByTitle.computeIfAbsent(title, k -> new Api());
			if (spec.get("paths") instanceof Map<?, ?> pathItems) {
				pathItems.forEach((httpPath, pathItem) ->
					collectPathItem(spec, String.valueOf(httpPath), pathItem, version, api));
			}
		} catch (IOException | RuntimeException e) {
			throw new IllegalStateException("Unable to parse swagger " + resource, e);
		}
	}

	private static String title(Map<String, Object> spec) {
		if (spec.get("info") instanceof Map<?, ?> info && info.get("title") instanceof String title) {
			return title.strip();
		}
		throw new IllegalStateException("swagger has no info.title");
	}

	/** {@code info.version}, or the file name when the swagger has none. */
	private static String version(Map<String, Object> spec, Resource resource) {
		if (spec.get("info") instanceof Map<?, ?> info && info.get("version") != null) {
			return String.valueOf(info.get("version")).strip();
		}
		return resource.getFilename();
	}

	private void collectPathItem(Map<String, Object> spec, String httpPath, Object pathItem, String version, Api api) {
		if (!(pathItem instanceof Map<?, ?> operations)) {
			return;
		}
		operations.forEach((method, operation) -> {
			if (!(operation instanceof Map<?, ?> op)) {
				return;
			}
			Messages messages = messagesOf(httpPath, String.valueOf(method), api);
			collectContent(spec, resolve(spec, op.get("requestBody")), REQUEST, version, messages);
			if (resolve(spec, op.get("responses")) instanceof Map<?, ?> responses) {
				responses.forEach((status, response) ->
					collectContent(spec, resolve(spec, response), String.valueOf(status), version, messages));
			}
		});
	}

	/** The endpoint's messages, or null when {@code method} is not an HTTP method: such path-item members contribute paths but no endpoint. */
	private static Messages messagesOf(String httpPath, String method, Api api) {
		if (!METHODS.contains(method.toLowerCase(Locale.ROOT))) {
			return null;
		}
		return api.messages(new Endpoint(httpPath, method.toUpperCase(Locale.ROOT)));
	}

	private void collectContent(Map<String, Object> spec, Object holder, String label, String version,
								Messages messages) {
		if (!(holder instanceof Map<?, ?> map) || !(map.get("content") instanceof Map<?, ?> content)) {
			return;
		}
		Set<String> fields = new TreeSet<>();
		for (Object mediaType : content.values()) {
			if (mediaType instanceof Map<?, ?> media) {
				walk(spec, media.get("schema"), "", new ArrayDeque<>(), 0, fields);
			}
		}
		if (messages != null && !fields.isEmpty() && catalogued(label)) {
			Message message = messages.message(label);
			fields.forEach(field -> message.declare(field, version));
		}
	}

	private static int compareVersions(String a, String b) {
		String[] left = a.split("\\.");
		String[] right = b.split("\\.");
		for (int i = 0; i < Math.min(left.length, right.length); i++) {
			int order = left[i].matches("\\d+") && right[i].matches("\\d+")
				? Long.compare(Long.parseLong(left[i]), Long.parseLong(right[i]))
				: left[i].compareToIgnoreCase(right[i]);
			if (order != 0) {
				return order;
			}
		}
		int byLength = Integer.compare(left.length, right.length);
		return byLength != 0 ? byLength : a.compareTo(b);
	}

	/** Only request and 2xx bodies are attributed to endpoints; other responses contribute paths only. */
	private static boolean catalogued(String label) {
		return REQUEST.equals(label) || label.startsWith("2");
	}

	private void walk(Map<String, Object> spec, Object node, String path,
					  Deque<String> refStack, int depth, Set<String> fields) {
		if (!(node instanceof Map<?, ?> schema) || depth > MAX_DEPTH) {
			return;
		}
		if (schema.get("$ref") instanceof String ref) {
			if (refStack.contains(ref)) {
				return;
			}
			refStack.push(ref);
			walk(spec, resolveRef(spec, ref), path, refStack, depth, fields);
			refStack.pop();
			return;
		}
		for (String composite : List.of("allOf", "oneOf", "anyOf")) {
			if (schema.get(composite) instanceof List<?> parts) {
				parts.forEach(part -> walk(spec, part, path, refStack, depth, fields));
			}
		}
		if (schema.get("properties") instanceof Map<?, ?> properties) {
			properties.forEach((name, child) -> {
				String childPath = path.isEmpty() ? name.toString() : path + "." + name;
				fields.add(childPath);
				walk(spec, child, childPath, refStack, depth + 1, fields);
			});
		}
		// array items contribute no path segment
		walk(spec, schema.get("items"), path, refStack, depth, fields);
	}

	private static Object resolve(Map<String, Object> spec, Object node) {
		if (node instanceof Map<?, ?> map && map.get("$ref") instanceof String ref) {
			return resolveRef(spec, ref);
		}
		return node;
	}

	private static Object resolveRef(Map<String, Object> spec, String ref) {
		if (!ref.startsWith("#/")) {
			throw new IllegalStateException("non-local $ref " + ref);
		}
		Object node = spec;
		for (String part : ref.substring(2).split("/")) {
			if (!(node instanceof Map<?, ?> map)) {
				return null;
			}
			node = map.get(part.replace("~1", "/").replace("~0", "~"));
		}
		return node;
	}
}
