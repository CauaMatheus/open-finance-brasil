package net.openid.conformance.openbanking_brasil.testmodules.logging.pii;

import net.openid.conformance.openbanking_brasil.testmodules.logging.pii.PiiRegistryChange.Op;
import net.openid.conformance.openbanking_brasil.testmodules.logging.pii.PiiRegistryChange.Operation;
import net.openid.conformance.openbanking_brasil.testmodules.logging.pii.PiiRegistryChange.Operation.Was;
import net.openid.conformance.openbanking_brasil.testmodules.logging.pii.PiiRegistryEntry.Type;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.stream.Stream;

/**
 * Applies accepted requests and seeds; administrators reach it only through {@link PiiRegistryRequestService}.
 *
 * <p>An edit is validated as a whole: each operation's shape, then the registry invariants on the
 * state the batch would produce. Application increments the version with a compare-and-swap
 * against the version the client edited, writes entries in the order given by
 * {@link #failClosedPhase}, records the change and publishes the new snapshot.
 */
public class PiiRegistryWriteService {

	static final Pattern PATH_SEGMENT = Pattern.compile("\\*|[A-Za-z0-9_-]+");

	/** Generous next to the deepest catalogued path; a longer one matches nothing and only clutters the registry. */
	static final int MAX_PATH_LENGTH = 200;


	/** An operation as the client submitted it. {@code newPath} moves the entry and is only valid on edit. */
	public record Submission(String op, String path, String type, Boolean deep, String newPath) {
	}

	public sealed interface Result {
	}

	public record Success(long version) implements Result {
	}

	public record Conflict(long currentVersion) implements Result {
	}

	public record Rejected(List<String> errors) implements Result {
	}

	record Violation(String path, String otherPath, String message) {
	}

	/** A batch validated against one read of the store. {@code operations} excludes submissions that failed shape validation. */
	record Draft(long version, List<Operation> operations, Map<String, PiiRegistryEntry> existing,
				 Map<String, PiiRegistryEntry> tentative, List<String> errors) {
	}

	private final PiiRegistryStore store;
	private final PiiRegistry registry;
	/** Seeds accept an operation the store already satisfies; requests reject it as changing nothing. */
	private final boolean acceptsSatisfied;

	public PiiRegistryWriteService(PiiRegistryStore store, PiiRegistry registry) {
		this(store, registry, false);
	}

	private PiiRegistryWriteService(PiiRegistryStore store, PiiRegistry registry, boolean acceptsSatisfied) {
		this.store = store;
		this.registry = registry;
		this.acceptsSatisfied = acceptsSatisfied;
	}

	static PiiRegistryWriteService forSeeds(PiiRegistryStore store, PiiRegistry registry) {
		return new PiiRegistryWriteService(store, registry, true);
	}

	synchronized Result edit(long baseVersion, List<Submission> submissions, String reason, String editedBy) {
		return edit(baseVersion, submissions, reason, editedBy, null);
	}

	synchronized Result edit(long baseVersion, List<Submission> submissions, String reason, String editedBy,
							 String requestId) {
		// synchronized and the only writer in the process, so the entries read during validation
		// are still current at the compare-and-swap
		Draft draft = validateDraft(submissions);
		if (!draft.errors().isEmpty()) {
			return new Rejected(draft.errors());
		}
		return commit(baseVersion, draft.operations(), reason, editedBy, requestId);
	}

	/** Writes operations validated earlier as they are; safe to repeat over the entries an interrupted commit wrote. */
	synchronized Result commit(long baseVersion, List<Operation> validated, String reason, String editedBy,
							   String requestId) {
		// a replay was validated before the store last moved, so its end state is checked again
		Map<String, PiiRegistryEntry> existing = new HashMap<>();
		store.entries().forEach(entry -> existing.put(entry.path(), entry));
		List<String> violations = invariantViolations(tentativeState(existing, validated).values(), existing.values())
			.stream().map(Violation::message).toList();
		if (!violations.isEmpty()) {
			return new Rejected(violations);
		}
		if (!store.casBump(baseVersion)) {
			return new Conflict(store.version());
		}
		long version = baseVersion + 1;

		Instant now = Instant.now();
		List<Operation> operations = new ArrayList<>(validated);
		operations.sort(Comparator.comparing(PiiRegistryWriteService::failClosedPhase));
		operations.forEach(operation -> apply(operation, editedBy, now));
		store.insertChange(new PiiRegistryChange(version, editedBy, reason, now, List.copyOf(operations), requestId));
		registry.swap(store.snapshot());
		return new Success(version);
	}

	/** Loads the store into the live registry, for a commit that failed after its writes. */
	synchronized void reload() {
		registry.swap(store.snapshot());
	}

	/** Validation alone; the preview uses it as well. */
	synchronized Draft validateDraft(List<Submission> submissions) {
		Map<String, PiiRegistryEntry> existing = new HashMap<>();
		store.entries().forEach(entry -> existing.put(entry.path(), entry));
		List<String> errors = new ArrayList<>();
		List<Operation> operations = validate(submissions, existing, errors);
		Map<String, PiiRegistryEntry> tentative = tentativeState(existing, operations);
		if (errors.isEmpty()) {
			attribute(invariantViolations(tentative.values(), existing.values()), submissions, errors);
		}
		return new Draft(store.version(), List.copyOf(operations), existing, tentative, List.copyOf(errors));
	}

	/* ---- structural validation ---- */

	private List<Operation> validate(List<Submission> submissions, Map<String, PiiRegistryEntry> existing,
									 List<String> errors) {
		if (submissions == null || submissions.isEmpty()) {
			errors.add("at least one operation is required");
			return List.of();
		}
		List<Operation> operations = new ArrayList<>();
		Set<String> batchPaths = new HashSet<>();
		for (int i = 0; i < submissions.size(); i++) {
			if (submissions.get(i) == null) {
				errors.add("operations[" + i + "]: operation is required");
				continue;
			}
			Operation operation = validate(submissions.get(i), i, existing, batchPaths, errors);
			if (operation != null) {
				operations.add(operation);
			}
		}
		return operations;
	}

	private Operation validate(Submission submission, int index, Map<String, PiiRegistryEntry> existing,
							   Set<String> batchPaths, List<String> errors) {
		String at = "operations[" + index + "]: ";
		Op op = Op.parse(submission.op());
		if (op == null) {
			errors.add(at + "unknown op '" + submission.op() + "' - expected add, remove or edit");
			return null;
		}
		String path = submission.path();
		if (!validPath(path)) {
			errors.add(at + "invalid path '" + path + "' - a dot path of name or * segments");
			return null;
		}
		// an entry the registry already holds stays removable whatever length it was accepted at
		boolean removingHeld = op == Op.REMOVE && existing.containsKey(path);
		if (!removingHeld && tooLong(at, path, errors)) {
			return null;
		}
		String newPath = submission.newPath();
		if (newPath != null) {
			if (op != Op.EDIT) {
				errors.add(at + "newPath is only valid on edit");
				return null;
			}
			if (!validPath(newPath)) {
				errors.add(at + "invalid newPath '" + newPath + "' - a dot path of name or * segments");
				return null;
			}
			if (tooLong(at, newPath, errors)) {
				return null;
			}
			if (newPath.equals(path)) {
				errors.add(at + "newPath equals path - omit it to keep the path");
				return null;
			}
		}
		Type type = Type.parse(submission.type());
		if (type == null) {
			errors.add(at + "unknown type '" + submission.type() + "' - expected api, form or whitelist");
			return null;
		}
		boolean deep = Boolean.TRUE.equals(submission.deep());
		if (type == Type.WHITELIST && deep && op != Op.REMOVE) {
			errors.add(at + "a whitelist entry cannot also deep-mask");
			return null;
		}
		// a rename holds both of its paths for the whole batch
		if (!batchPaths.add(path)) {
			errors.add(at + "duplicate operation for '" + path + "' in this edit");
			return null;
		}
		if (newPath != null && !batchPaths.add(newPath)) {
			errors.add(at + "duplicate operation for '" + newPath + "' in this edit");
			return null;
		}
		PiiRegistryEntry current = existing.get(path);
		// a seed accepts an operation the store already satisfies, so a seed interrupted
		// mid-application reaches the intended state with a complete change record when run again;
		// apply() writes nothing for it
		boolean satisfied = satisfies(current, type, deep);
		switch (op) {
			case ADD -> {
				if (current != null && !(satisfied && acceptsSatisfied)) {
					errors.add(at + "'" + path + "' already exists as " + current.type().json()
						+ " (deep=" + current.deep() + ")" + (satisfied ? "" : " - use edit"));
					return null;
				}
				return new Operation(Op.ADD, path, type, deep);
			}
			case REMOVE -> {
				if (current == null && !acceptsSatisfied) {
					errors.add(at + "'" + path + "' does not exist");
					return null;
				}
				// record what is removed, not what the client described
				return current == null
					? new Operation(Op.REMOVE, path, type, false)
					: new Operation(Op.REMOVE, path, current.type(), current.deep());
			}
			case EDIT -> {
				if (newPath != null) {
					return validateRename(at, path, newPath, type, deep, current, existing, errors);
				}
				if (current == null) {
					errors.add(at + "'" + path + "' does not exist");
					return null;
				}
				if (satisfied && !acceptsSatisfied) {
					errors.add(at + "'" + path + "' is already " + type.json() + " (deep=" + deep + ") - nothing to change");
					return null;
				}
				return new Operation(Op.EDIT, path, type, deep, new Was(current.type(), current.deep()));
			}
		}
		return null;
	}

	private static boolean satisfies(PiiRegistryEntry entry, Type type, boolean deep) {
		return entry != null && entry.type() == type && entry.deep() == deep;
	}

	private static boolean tooLong(String at, String path, List<String> errors) {
		if (path.length() <= MAX_PATH_LENGTH) {
			return false;
		}
		errors.add(at + "path is " + path.length() + " characters - at most " + MAX_PATH_LENGTH + " are accepted");
		return true;
	}

	/**
	 * A move must keep one path within the other: the new path covers the old (broadening) or the
	 * old covers the new (narrowing). Any other move is a remove and an add.
	 */
	private Operation validateRename(String at, String path, String newPath, Type type, boolean deep,
									 PiiRegistryEntry current, Map<String, PiiRegistryEntry> existing,
									 List<String> errors) {
		if (!broadens(path, newPath) && !broadens(newPath, path)) {
			errors.add(at + "a path edit must broaden or narrow: '" + newPath
				+ "' neither contains nor is contained by '" + path + "'");
			return null;
		}
		PiiRegistryEntry target = existing.get(newPath);
		// seeds never rename, so no rename is ever accepted as already satisfied
		if (current == null) {
			errors.add(at + "'" + path + "' does not exist");
			return null;
		}
		if (target != null) {
			errors.add(at + "newPath '" + newPath + "' already exists");
			return null;
		}
		return new Operation(Op.EDIT, path, type, deep, new Was(current.type(), current.deep()), newPath);
	}

	/* ---- whole-state invariants ---- */

	static Map<String, PiiRegistryEntry> tentativeState(Map<String, PiiRegistryEntry> existing,
														List<Operation> operations) {
		Map<String, PiiRegistryEntry> tentative = new LinkedHashMap<>(existing);
		for (Operation operation : operations) {
			switch (operation.op()) {
				case ADD, EDIT -> {
					String path = Optional.ofNullable(operation.newPath()).orElse(operation.path());
					tentative.remove(operation.path());
					tentative.put(path, new PiiRegistryEntry(path, operation.type(), operation.deep(), null, null));
				}
				case REMOVE -> tentative.remove(operation.path());
			}
		}
		return tentative;
	}

	/**
	 * The conditions every committed state meets: no rule covers another rule, no whitelist entry
	 * covers another whitelist entry, and every whitelist entry is covered by a strictly shorter
	 * rule. {@link PiiSnapshot#match} depends on the third. An untouched whitelist entry that a rule
	 * in {@code existing} covered and none in {@code entries} does is blamed on that rule.
	 */
	static List<Violation> invariantViolations(Collection<PiiRegistryEntry> entries,
											   Collection<PiiRegistryEntry> existing) {
		List<PiiRegistryEntry> rules = new ArrayList<>();
		List<PiiRegistryEntry> whitelist = new ArrayList<>();
		entries.forEach(entry -> (entry.type() == Type.WHITELIST ? whitelist : rules).add(entry));
		List<Violation> violations = new ArrayList<>();
		subsumptions(rules, "rule", violations);
		subsumptions(whitelist, "whitelist entry", violations);
		for (PiiRegistryEntry exemption : whitelist) {
			String[] segments = PiiRule.lowerSegments(exemption.path());
			if (covering(rules, segments).findAny().isPresent()) {
				continue;
			}
			List<PiiRegistryEntry> lost = existing.contains(exemption) ? covering(existing, segments).toList() : List.of();
			if (lost.isEmpty()) {
				violations.add(new Violation(exemption.path(), null, "whitelist entry '" + exemption.path()
					+ "' exempts nothing: no rule with fewer path segments covers it. Add the broader rule first,"
					+ " or exempt a path under an existing rule."));
			}
			lost.forEach(rule -> violations.add(new Violation(exemption.path(), rule.path(), "rule '" + rule.path()
				+ "' would no longer cover whitelist entry '" + exemption.path() + "', leaving it exempting nothing."
				+ " Remove that entry in the same change, or keep the rule.")));
		}
		return violations;
	}

	/** The rules among {@code entries} with fewer segments than {@code segments} that cover it. */
	private static Stream<PiiRegistryEntry> covering(Collection<PiiRegistryEntry> entries, String... segments) {
		return entries.stream().filter(entry -> entry.type() != Type.WHITELIST).filter(rule -> {
			String[] own = PiiRule.lowerSegments(rule.path());
			return own.length < segments.length && PiiRule.covers(own, segments);
		});
	}

	private static void subsumptions(List<PiiRegistryEntry> bucket, String label, List<Violation> violations) {
		List<String[]> segments = bucket.stream().map(entry -> PiiRule.lowerSegments(entry.path())).toList();
		for (int i = 0; i < bucket.size(); i++) {
			for (int j = 0; j < bucket.size(); j++) {
				if (i != j && PiiRule.covers(segments.get(i), segments.get(j))) {
					// the covering entry may be one the batch introduces; attribute() names that operation
					violations.add(new Violation(bucket.get(j).path(), bucket.get(i).path(),
						label + " '" + bucket.get(j).path() + "' would be covered by "
							+ label + " '" + bucket.get(i).path() + "'"));
				}
			}
		}
	}

	/**
	 * A dot path of name or {@code *} segments. Checked a segment at a time: matching the whole path
	 * with a repeated group recurses once per segment and overflows the stack on a deep path.
	 */
	static boolean validPath(String path) {
		if (path == null || path.isEmpty()) {
			return false;
		}
		for (String segment : path.split("\\.", -1)) {
			if (!PATH_SEGMENT.matcher(segment).matches()) {
				return false;
			}
		}
		return true;
	}

	/** Whether {@code to} covers every path {@code from} covers. Paths differing only in case cover each other. */
	static boolean broadens(String from, String to) {
		return PiiRule.covers(PiiRule.lowerSegments(to), PiiRule.lowerSegments(from));
	}

	private static void attribute(List<Violation> violations, List<Submission> submissions, List<String> errors) {
		Map<String, Integer> indexByPath = new HashMap<>();
		for (int i = 0; i < submissions.size(); i++) {
			indexByPath.putIfAbsent(submissions.get(i).path(), i);
			if (submissions.get(i).newPath() != null) {
				indexByPath.putIfAbsent(submissions.get(i).newPath(), i);
			}
		}
		for (Violation violation : violations) {
			Integer index = indexByPath.get(violation.path());
			if (index == null && violation.otherPath() != null) {
				index = indexByPath.get(violation.otherPath());
			}
			errors.add(Optional.ofNullable(index).map(i -> "operations[" + i + "]: ").orElse("") + violation.message()
				+ origin(violation.otherPath(), submissions));
		}
	}

	/** Names the operation introducing {@code path}, when the batch does. */
	private static String origin(String path, List<Submission> submissions) {
		if (path == null) {
			return "";
		}
		for (Submission submission : submissions) {
			if (path.equals(submission.newPath())) {
				return " ('" + path + "' is '" + submission.path() + "' renamed by this change)";
			}
			if (path.equals(submission.path()) && Op.ADD == Op.parse(submission.op())) {
				return " ('" + path + "' is added by this change)";
			}
		}
		return "";
	}

	/* ---- application ---- */

	/** Write order, most redacting first, so an interrupted batch never under-redacts. */
	enum Phase {
		/** Rule additions and rule edits that enable deep or broaden. */
		RAISE_REDACTION,
		/** Whitelist removals and narrowings. */
		TIGHTEN_EXEMPTION,
		/** Rule removals and rule edits that disable deep or narrow. */
		LOWER_REDACTION,
		/** Whitelist additions and broadenings. */
		WIDEN_EXEMPTION
	}

	/**
	 * Orders writes so that a batch interrupted at any point leaves the registry redacting at
	 * least as much as both its start and end states. Rules are added before whitelist entries
	 * and removed after them, so no intermediate state holds an exemption without a covering rule.
	 */
	static Phase failClosedPhase(Operation operation) {
		boolean whitelist = operation.type() == Type.WHITELIST;
		return switch (operation.op()) {
			case ADD -> whitelist ? Phase.WIDEN_EXEMPTION : Phase.RAISE_REDACTION;
			case REMOVE -> whitelist ? Phase.TIGHTEN_EXEMPTION : Phase.LOWER_REDACTION;
			case EDIT -> {
				Was was = operation.was();
				String newPath = operation.newPath();
				if (whitelist) {
					// a narrower exemption redacts more
					yield newPath != null && was.type() == Type.WHITELIST
						&& !broadens(operation.path(), newPath) ? Phase.TIGHTEN_EXEMPTION : Phase.WIDEN_EXEMPTION;
				}
				if (was.type() == Type.WHITELIST) {
					yield Phase.RAISE_REDACTION;
				}
				if (newPath != null) {
					// the move decides the phase even when deep also changes: a narrowing move in
					// RAISE_REDACTION could expose fields that a later addition covers again
					yield broadens(operation.path(), newPath) ? Phase.RAISE_REDACTION : Phase.LOWER_REDACTION;
				}
				yield operation.deep() && !was.deep() ? Phase.RAISE_REDACTION : Phase.LOWER_REDACTION;
			}
		};
	}

	private void apply(Operation operation, String editedBy, Instant at) {
		// insert and remove are idempotent; an edit is skipped only when its was already matches, so a
		// replayed edit stamps provenance again
		switch (operation.op()) {
			case ADD -> store.insertEntry(new PiiRegistryEntry(
				operation.path(), operation.type(), operation.deep(), editedBy, at));
			case REMOVE -> store.removeEntry(operation.path());
			case EDIT -> {
				if (operation.newPath() != null) {
					// matched by the old path, so a satisfied rename matches nothing
					store.renameEntry(operation.path(), operation.newPath(),
						operation.type(), operation.deep(), editedBy, at);
					return;
				}
				Was was = operation.was();
				if (was.type() != operation.type() || was.deep() != operation.deep()) {
					store.updateEntry(operation.path(), operation.type(), operation.deep(), editedBy, at);
				}
			}
		}
	}
}
