package net.openid.conformance.openbanking_brasil.testmodules.logging.pii;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.openid.conformance.openbanking_brasil.testmodules.logging.pii.PiiRegistryWriteService.Result;
import net.openid.conformance.openbanking_brasil.testmodules.logging.pii.PiiRegistryWriteService.Submission;
import net.openid.conformance.openbanking_brasil.testmodules.logging.pii.PiiRegistryWriteService.Success;
import net.openid.conformance.testmodule.OIDFJSON;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.TreeSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

/**
 * Applies each seed file of the {@link PiiConfig} at most once. A seed's change record is written
 * even when every operation was skipped, and a seed with a change record is never applied again, so
 * seeds set defaults without overriding later administration. {@link #verify} fails boot unless the
 * seeds, in order, apply whole to an empty store. {@link #apply} then goes through the write service
 * like an admin edit, minus the operations later administration makes validation reject; those
 * failures are logged and skipped.
 */
class PiiRegistrySeeder {

	private static final Logger log = LoggerFactory.getLogger(PiiRegistrySeeder.class);

	private static final Pattern INDEXED_ERROR = Pattern.compile("^operations\\[(\\d+)]: ");

	private final PiiRegistryStore store;
	private final PiiRegistry registry;
	private final PiiRegistryWriteService writeService;
	private final Path seedsDir;
	/** Fails on the first seed or operation that does not apply, instead of skipping it. */
	private final boolean strict;

	PiiRegistrySeeder(PiiRegistryStore store, PiiRegistry registry, PiiConfig config) {
		this(store, registry, config.getSeeds(), false);
	}

	PiiRegistrySeeder(PiiRegistryStore store, PiiRegistry registry, Path seedsDir, boolean strict) {
		this.store = store;
		this.registry = registry;
		// seeding runs inside the piiRegistry bean factory, so the write service bean does not exist yet
		this.writeService = PiiRegistryWriteService.forSeeds(store, registry);
		this.seedsDir = seedsDir;
		this.strict = strict;
	}

	/** Applies the seeds, in order, to an empty in-memory store; throws unless every operation applies. */
	void verify() {
		InMemoryPiiRegistryStore empty = new InMemoryPiiRegistryStore();
		PiiRegistrySeeder dryRun = new PiiRegistrySeeder(empty, new PiiRegistry(empty.snapshot(), List.of(), PiiCensusSkips.none()),
			seedsDir, true);
		for (Path seed : seedFiles()) {
			dryRun.apply(seed);
		}
	}

	void apply() {
		try {
			for (Path seed : seedFiles()) {
				apply(seed);
			}
			registry.swap(store.snapshot());
		} catch (Exception e) {
			log.error("PII registry seeding failed; boot continues on the persisted registry", e);
		}
	}

	/** Listed with java.nio: a ConfigMap mount is a tree of symlinks. */
	private List<Path> seedFiles() {
		try (Stream<Path> files = Files.list(seedsDir)) {
			return files
				.filter(file -> file.getFileName().toString().endsWith(".json") && Files.isRegularFile(file))
				.sorted(Comparator.comparing(file -> file.getFileName().toString()))
				.toList();
		} catch (IOException e) {
			throw new IllegalStateException("Unable to list the PII registry seeds in " + seedsDir.toAbsolutePath(), e);
		}
	}

	private void apply(Path seed) {
		String id = seed.getFileName().toString().replaceAll("\\.json$", "");
		String editedBy = "seed:" + id;
		try {
			if (store.changeExists(editedBy)) {
				return;
			}
			JsonObject file = read(seed);
			String reason = OIDFJSON.getString(file.get("reason"));
			List<Submission> submissions = dropRejected(id, submissions(id, file));
			if (submissions.isEmpty()) {
				store.insertChange(new PiiRegistryChange(store.bumpVersion(), editedBy, reason, Instant.now(), List.of()));
			} else {
				Result result = writeService.edit(store.version(), submissions, reason, editedBy);
				if (!(result instanceof Success)) {
					throw new IllegalStateException("validated seed was not applied: " + result);
				}
			}
			log.info("PII registry seed {} recorded {} operations", id, submissions.size());
		} catch (IOException | RuntimeException e) {
			if (strict) {
				throw new IllegalStateException("Invalid PII registry seed " + seed.toAbsolutePath() + ": " + e.getMessage(), e);
			}
			log.error("PII registry seed {} failed and was skipped", id, e);
		}
	}

	private static JsonObject read(Path seed) throws IOException {
		JsonElement json;
		try (Reader in = Files.newBufferedReader(seed, StandardCharsets.UTF_8)) {
			json = JsonParser.parseReader(in);
		}
		if (!json.isJsonObject()) {
			throw new IllegalStateException("expected a JSON object");
		}
		JsonObject file = json.getAsJsonObject();
		JsonElement reason = file.get("reason");
		if (reason == null || !reason.isJsonPrimitive() || !reason.getAsJsonPrimitive().isString()
			|| OIDFJSON.getString(reason).isBlank()) {
			throw new IllegalStateException("'reason' must be a non-blank string");
		}
		if (!(file.get("operations") instanceof JsonArray operations)
			|| !operations.asList().stream().allMatch(JsonElement::isJsonObject)) {
			throw new IllegalStateException("'operations' must be an array of objects");
		}
		return file;
	}

	private List<Submission> submissions(String id, JsonObject file) {
		Gson gson = new Gson();
		List<Submission> submissions = new ArrayList<>();
		for (JsonElement element : file.getAsJsonArray("operations")) {
			Submission submission = gson.fromJson(element, Submission.class);
			if (submission.newPath() != null) {
				if (strict) {
					throw new IllegalStateException("'" + submission.path() + "' renames - seeds only establish baseline entries");
				}
				log.error("PII registry seed {} renames '{}', op skipped - seeds only establish baseline entries",
					id, submission.path());
				continue;
			}
			submissions.add(submission);
		}
		return submissions;
	}

	/**
	 * Re-validates until clean, dropping the ops each pass attributes an error to. An error with no
	 * op attribution cannot be resolved by dropping, so it fails the seed.
	 */
	private List<Submission> dropRejected(String id, List<Submission> submissions) {
		List<Submission> survivors = new ArrayList<>(submissions);
		while (!survivors.isEmpty()) {
			List<String> errors = writeService.validateDraft(survivors).errors();
			if (errors.isEmpty()) {
				break;
			}
			if (strict) {
				throw new IllegalStateException(String.join("; ", errors));
			}
			TreeSet<Integer> rejected = new TreeSet<>(Comparator.reverseOrder());
			for (String error : errors) {
				Matcher indexed = INDEXED_ERROR.matcher(error);
				if (!indexed.find()) {
					throw new IllegalStateException(error);
				}
				int index = Integer.parseInt(indexed.group(1));
				log.error("PII registry seed {} operation {} '{}' skipped: {}", id, survivors.get(index).op(),
					survivors.get(index).path(), error.substring(indexed.end()));
				rejected.add(index);
			}
			rejected.forEach(index -> survivors.remove((int) index));
		}
		return survivors;
	}
}
