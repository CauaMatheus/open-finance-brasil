package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators;

import org.yaml.snakeyaml.Yaml;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import static java.lang.Thread.currentThread;

/**
 * Loads OpenAPI specs from the classpath. Specs are parsed once, deep-frozen and shared
 * across threads; any mutation attempt throws.
 */
public final class OpenApiSpecLoader {

	private static final Map<String, Map<String, Object>> SPEC_CACHE = new ConcurrentHashMap<>();

	private OpenApiSpecLoader() {
	}

	@SuppressWarnings("unchecked")
	public static Map<String, Object> load(String pathToOpenApiSpec) {
		return SPEC_CACHE.computeIfAbsent(pathToOpenApiSpec, path -> {
			InputStream in = currentThread().getContextClassLoader().getResourceAsStream(path);
			return (Map<String, Object>) deepUnmodifiable(new Yaml().load(in));
		});
	}

	private static Object deepUnmodifiable(Object node) {
		if (node instanceof Map<?, ?> map) {
			Map<Object, Object> copy = new LinkedHashMap<>(map.size());
			map.forEach((k, v) -> copy.put(k, deepUnmodifiable(v)));
			return Collections.unmodifiableMap(copy);
		}
		if (node instanceof List<?> list) {
			List<Object> copy = new ArrayList<>(list.size());
			list.forEach(v -> copy.add(deepUnmodifiable(v)));
			return Collections.unmodifiableList(copy);
		}
		return node;
	}
}
