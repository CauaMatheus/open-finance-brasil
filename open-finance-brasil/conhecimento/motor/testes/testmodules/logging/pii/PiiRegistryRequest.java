package net.openid.conformance.openbanking_brasil.testmodules.logging.pii;

import net.openid.conformance.openbanking_brasil.testmodules.logging.pii.PiiRegistryChange.Operation;
import net.openid.conformance.openbanking_brasil.testmodules.logging.pii.PiiRegistryWriteService.Submission;

import java.time.Instant;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

/**
 * A registry change awaiting a second administrator. {@code submissions} are kept as submitted and
 * revalidated at accept; {@code operations} are their validation at submit, for display, path
 * queries and finishing an interrupted accept. Only the status, answer, version, replacedBy and
 * superseded ever change.
 */
public record PiiRegistryRequest(String id, long baseVersion, Actor author, String reason, Instant submittedAt,
								 List<Submission> submissions, List<Operation> operations,
								 Status status, Answer answer, Long version, String replaces, String replacedBy,
								 Superseded superseded) {

	public enum Status {
		PENDING, APPLYING, ACCEPTED, REFUSED, WITHDRAWN, REPLACED, SUPERSEDED;

		public String json() {
			return name().toLowerCase(Locale.ROOT);
		}

		public static Status parse(String status) {
			for (Status candidate : values()) {
				if (candidate.json().equals(status)) {
					return candidate;
				}
			}
			return null;
		}
	}

	/** {@code name} is for display; identity is {@code sub} and {@code iss}. */
	public record Actor(String sub, String iss, String name) {

		public boolean same(Actor other) {
			return other != null && Objects.equals(sub, other.sub) && Objects.equals(iss, other.iss);
		}
	}

	/** The approver while applying and once accepted, otherwise whoever closed the request. */
	public record Answer(Actor by, String reason, Instant at) {
	}

	/** Closed, unanswered, by the change {@code version} that touched one of its paths; {@code request} applied it, if any. */
	public record Superseded(long version, String request, Instant at) {
	}

	/** Every path and newPath the operations touch. */
	public Set<String> paths() {
		return PiiRegistryChange.paths(operations);
	}

	/** Null while no one has answered it and it is not superseded. */
	public Instant closedAt() {
		if (superseded != null) {
			return superseded.at();
		}
		return Optional.ofNullable(answer).map(Answer::at).orElse(null);
	}

	PiiRegistryRequest with(Status status, Answer answer, Long version, String replacedBy) {
		return with(status, answer, version, replacedBy, superseded);
	}

	PiiRegistryRequest with(Status status, Answer answer, Long version, String replacedBy, Superseded superseded) {
		return new PiiRegistryRequest(id, baseVersion, author, reason, submittedAt, submissions, operations,
			status, answer, version, replaces, replacedBy, superseded);
	}
}
