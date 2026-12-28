package net.openid.conformance.openbanking_brasil.testmodules.logging.pii;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.openid.conformance.openbanking_brasil.testmodules.logging.pii.PiiCensus.Versions;
import net.openid.conformance.testmodule.OIDFJSON;

import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * Swagger versions the census leaves out: superseded releases YACS no longer validates against.
 * Keyed by {@code info.title}; the value lists {@code info.version}s, or is {@code "*"} for the
 * whole API. Titles and versions are compared ignoring whitespace and zero-width characters.
 * Part of the {@link PiiConfig}; an entry naming no packaged swagger is stale, logged and ignored.
 */
final class PiiCensusSkips {

	private static final Pattern IGNORED = Pattern.compile("[\\s\\u200B-\\u200D\\uFEFF]");

	/** normalised title -> normalised versions; empty means every version */
	private final Map<String, Set<String>> byTitle;

	private PiiCensusSkips(Map<String, Set<String>> byTitle) {
		this.byTitle = byTitle;
	}

	static PiiCensusSkips none() {
		return new PiiCensusSkips(Map.of());
	}

	static PiiCensusSkips load(Path file) {
		if (!Files.isRegularFile(file)) {
			throw new IllegalStateException("PII census skips file " + file.toAbsolutePath() + " does not exist");
		}
		try (Reader in = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
			return parse(JsonParser.parseReader(in).getAsJsonObject());
		} catch (IOException | RuntimeException e) {
			throw new IllegalStateException("Invalid PII census skips file " + file.toAbsolutePath() + ": " + e.getMessage(), e);
		}
	}

	static PiiCensusSkips parse(JsonObject json) {
		Map<String, Set<String>> byTitle = new HashMap<>();
		json.entrySet().forEach(entry -> {
			if (byTitle.put(normalise(entry.getKey()), versions(entry.getKey(), entry.getValue())) != null) {
				throw new IllegalStateException("duplicate title " + entry.getKey());
			}
		});
		return new PiiCensusSkips(byTitle);
	}

	private static Set<String> versions(String title, JsonElement value) {
		if (isString(value) && "*".equals(OIDFJSON.getString(value))) {
			return Set.of();
		}
		if (!value.isJsonArray() || value.getAsJsonArray().isEmpty()) {
			throw new IllegalStateException(title + ": expected \"*\" or a non-empty array of versions");
		}
		Set<String> versions = new HashSet<>();
		for (JsonElement element : value.getAsJsonArray()) {
			String version = isString(element) ? normalise(OIDFJSON.getString(element)) : "";
			if (version.isEmpty() || "*".equals(version) || !versions.add(version)) {
				throw new IllegalStateException(title + ": invalid or redundant version " + element);
			}
		}
		return versions;
	}

	private static boolean isString(JsonElement element) {
		return element.isJsonPrimitive() && element.getAsJsonPrimitive().isString();
	}

	boolean skips(String title, String version) {
		Set<String> versions = byTitle.get(normalise(title));
		return versions != null && (versions.isEmpty() || versions.contains(normalise(version)));
	}

	/** The skipped titles, and versions of a title, that {@code packaged} (by title) does not have. */
	List<String> stale(Map<String, Versions> packaged) {
		Map<String, Set<String>> versionsByTitle = new HashMap<>();
		packaged.forEach((title, versions) -> versionsByTitle.put(normalise(title),
			versions.skipped().stream().map(PiiCensusSkips::normalise).collect(Collectors.toSet())));
		List<String> stale = new ArrayList<>();
		byTitle.forEach((title, versions) -> {
			Set<String> skipped = versionsByTitle.get(title);
			if (skipped == null) {
				stale.add(title);
				return;
			}
			versions.stream().filter(version -> !skipped.contains(version)).sorted()
				.forEach(version -> stale.add(title + " " + version));
		});
		return stale;
	}

	static String normalise(String text) {
		return IGNORED.matcher(text).replaceAll("");
	}
}
