package net.openid.conformance.openbanking_brasil.testmodules.logging.pii;

import java.time.Instant;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/**
 * A committed change: who, when, why and the operations applied. An operation records the path
 * and flags it touched rather than referring to an entry, so the record stays meaningful after
 * the entry is removed. {@code requestId} names the accepted request, null for seeds and legacy changes.
 */
public record PiiRegistryChange(long version, String editedBy, String reason, Instant at,
								List<Operation> operations, String requestId) {

	public PiiRegistryChange(long version, String editedBy, String reason, Instant at, List<Operation> operations) {
		this(version, editedBy, reason, at, operations, null);
	}

	/** Every path and newPath the operations touch. */
	public Set<String> paths() {
		return paths(operations);
	}

	static Set<String> paths(List<Operation> operations) {
		Set<String> paths = new LinkedHashSet<>();
		for (Operation operation : operations) {
			paths.add(operation.path());
			if (operation.newPath() != null) {
				paths.add(operation.newPath());
			}
		}
		return paths;
	}

	public enum Op {
		ADD, REMOVE, EDIT;

		public String json() {
			return name().toLowerCase(Locale.ROOT);
		}

		public static Op parse(String op) {
			for (Op candidate : values()) {
				if (candidate.json().equals(op)) {
					return candidate;
				}
			}
			return null;
		}
	}

	/** {@code was} is the state an edit replaced, null for other ops. {@code newPath} is set only when an edit moves the entry. */
	public record Operation(Op op, String path, PiiRegistryEntry.Type type, boolean deep, Was was, String newPath) {

		public record Was(PiiRegistryEntry.Type type, boolean deep) {
		}

		public Operation(Op op, String path, PiiRegistryEntry.Type type, boolean deep) {
			this(op, path, type, deep, null, null);
		}

		public Operation(Op op, String path, PiiRegistryEntry.Type type, boolean deep, Was was) {
			this(op, path, type, deep, was, null);
		}
	}
}
