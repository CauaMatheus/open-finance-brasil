package net.openid.conformance.openbanking_brasil.testmodules.logging.pii;

import net.openid.conformance.openbanking_brasil.testmodules.logging.pii.PiiRegistryRequest.Actor;
import net.openid.conformance.openbanking_brasil.testmodules.logging.pii.PiiRegistryRequest.Answer;
import net.openid.conformance.openbanking_brasil.testmodules.logging.pii.PiiRegistryRequest.Status;
import net.openid.conformance.openbanking_brasil.testmodules.logging.pii.PiiRegistryRequest.Superseded;
import net.openid.conformance.openbanking_brasil.testmodules.logging.pii.PiiRegistryWriteService.Draft;
import net.openid.conformance.openbanking_brasil.testmodules.logging.pii.PiiRegistryWriteService.Submission;
import net.openid.conformance.openbanking_brasil.testmodules.logging.pii.PiiRegistryWriteService.Success;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.OptionalLong;
import java.util.Set;
import java.util.UUID;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Registry changes as requests: an administrator submits one, another accepts or refuses it. A
 * pending request is superseded once a later change touches one of its paths ({@link #supersededBy});
 * {@link #supersede} closes those after every write and at boot. A request left applying by a
 * failed write or a crash is finished before the next write, and by {@link #recover} at boot.
 */
public class PiiRegistryRequestService {

	private static final Logger log = LoggerFactory.getLogger(PiiRegistryRequestService.class);

	static final Set<Status> OPEN = EnumSet.of(Status.PENDING, Status.APPLYING);

	/** Shown in the history in their own right; an accepted request shows through its change. */
	static final Set<Status> CLOSED = EnumSet.of(Status.REFUSED, Status.WITHDRAWN, Status.REPLACED, Status.SUPERSEDED);

	private static final Set<Status> APPLIED = EnumSet.of(Status.APPLYING, Status.ACCEPTED);

	public sealed interface Result {
	}

	public record Submitted(PiiRegistryRequest request) implements Result {
	}

	/** {@code superseded}: the ids of the pending requests the change closed. */
	public record Accepted(long version, List<String> superseded) implements Result {
	}

	public record Refused() implements Result {
	}

	public record Withdrawn() implements Result {
	}

	public record Rejected(List<String> errors) implements Result {
	}

	public record Conflict(long currentVersion) implements Result {
	}

	public record SupersededBy(List<ChangeRef> changes) implements Result {
	}

	public record NotFound() implements Result {
	}

	public record NotPending(Status status) implements Result {
	}

	public record OwnRequest() implements Result {
	}

	public record NotAuthor() implements Result {
	}

	/** A committed change and the {@code paths} it shares with a request. */
	public record ChangeRef(long version, String editedBy, Instant at, List<String> paths) {
	}

	/** Another open request and the {@code paths} it shares with this one. */
	public record Collision(PiiRegistryRequest other, List<String> paths) {
	}

	/** {@code supersededBy}, {@code errors} and {@code collisions} are null unless the request is open. */
	public record View(PiiRegistryRequest request, List<ChangeRef> supersededBy, List<String> errors,
					   List<Collision> collisions) {
	}

	public record Pending(long currentVersion, List<View> requests) {
	}

	/** {@code changedSince}: the committed changes after the request's base version, newest first. */
	public record Detail(long currentVersion, View request, List<HistoryEntry> changedSince) {
	}

	/** A committed change with the request it applied, if any, or a closed request with no change. */
	public record HistoryEntry(Instant at, PiiRegistryChange change, PiiRegistryRequest request) {
	}

	private final PiiRegistryStore store;
	/** Also the lock: validation followed by a write must not interleave with another writer. */
	private final PiiRegistryWriteService writeService;

	public PiiRegistryRequestService(PiiRegistryStore store, PiiRegistryWriteService writeService) {
		this.store = store;
		this.writeService = writeService;
	}

	/** {@code replaces} names a pending request of the same author, closed as replaced by this one. */
	public Result submit(long baseVersion, List<Submission> submissions, String reason, Actor author, String replaces) {
		synchronized (writeService) {
			finishApplying();
			Optional<PiiRegistryRequest> replaced = Optional.ofNullable(replaces).flatMap(store::request);
			if (replaces != null) {
				if (replaced.isEmpty()) {
					return new NotFound();
				}
				if (!replaced.get().author().same(author)) {
					return new NotAuthor();
				}
				if (replaced.get().status() != Status.PENDING) {
					return new NotPending(replaced.get().status());
				}
			}
			Draft draft = writeService.validateDraft(submissions);
			// a stale draft refreshes before its errors are worth showing
			if (draft.version() != baseVersion) {
				return new Conflict(draft.version());
			}
			if (!draft.errors().isEmpty()) {
				return new Rejected(draft.errors());
			}
			Instant now = Instant.now();
			String id = UUID.randomUUID().toString();
			// closed first, so an interrupted replacement never leaves both requests approvable
			if (replaced.isPresent() && !store.transition(replaces, Status.PENDING,
				replaced.get().with(Status.REPLACED, new Answer(author, null, now), null, id))) {
				return notPending(replaces);
			}
			PiiRegistryRequest request = new PiiRegistryRequest(id, baseVersion, author, reason, now,
				List.copyOf(submissions), draft.operations(), Status.PENDING, null, null, replaces, null, null);
			try {
				store.insertRequest(request);
			} catch (RuntimeException failure) {
				replaced.ifPresent(old -> reopen(old, id, failure));
				throw failure;
			}
			return new Submitted(request);
		}
	}

	/**
	 * Puts back a request closed for a replacement that was never stored, so it links nowhere. A
	 * failed insert may still have landed, so only a replacement known to be missing reopens it.
	 */
	private void reopen(PiiRegistryRequest old, String replacement, RuntimeException failure) {
		try {
			if (store.request(replacement).isEmpty() && !store.transition(old.id(), Status.REPLACED, old)) {
				log.error("PII registry request {} stays replaced by {}, which was not stored", old.id(), replacement);
			}
		} catch (RuntimeException alsoFailed) {
			failure.addSuppressed(alsoFailed);
		}
	}

	/**
	 * Applies the request. {@code reviewedVersion} is the registry version the approver reviewed it
	 * against; a moved base version alone does not supersede it, a later change to one of its paths
	 * does. The pending requests the change supersedes are closed.
	 */
	public Result accept(String id, long reviewedVersion, String reason, Actor approver) {
		synchronized (writeService) {
			finishApplying();
			Optional<PiiRegistryRequest> found = store.request(id);
			if (found.isEmpty()) {
				return new NotFound();
			}
			PiiRegistryRequest request = found.get();
			if (request.status() != Status.PENDING) {
				return new NotPending(request.status());
			}
			if (request.author().same(approver)) {
				return new OwnRequest();
			}
			long version = store.version();
			if (reviewedVersion != version) {
				return new Conflict(version);
			}
			List<ChangeRef> supersededBy = supersededBy(request, store.changesSince(request.baseVersion()));
			if (!supersededBy.isEmpty()) {
				// a sweep missed it: record it now
				supersede();
				return new SupersededBy(supersededBy);
			}
			List<String> errors = writeService.validateDraft(request.submissions()).errors();
			if (!errors.isEmpty()) {
				return new Rejected(errors);
			}
			PiiRegistryRequest applying = request.with(Status.APPLYING, new Answer(approver, reason, Instant.now()), null, null);
			if (!store.transition(id, Status.PENDING, applying)) {
				return notPending(id);
			}
			if (settle(applying, writeService.edit(version, applying.submissions(), applying.reason(),
				applying.author().name(), applying.id())) instanceof Success success) {
				return new Accepted(success.version(), supersede());
			}
			// validated above under the writers' lock, so only another process can have moved the registry
			return new Conflict(store.version());
		}
	}

	public Result refuse(String id, String reason, Actor by) {
		synchronized (writeService) {
			finishApplying();
			Optional<PiiRegistryRequest> found = store.request(id);
			if (found.isEmpty()) {
				return new NotFound();
			}
			PiiRegistryRequest request = found.get();
			if (request.status() != Status.PENDING) {
				return new NotPending(request.status());
			}
			if (request.author().same(by)) {
				return new OwnRequest();
			}
			return close(request, Status.REFUSED, new Answer(by, reason, Instant.now()), new Refused());
		}
	}

	/** Author only; {@code reason} may be null. */
	public Result withdraw(String id, String reason, Actor by) {
		synchronized (writeService) {
			finishApplying();
			Optional<PiiRegistryRequest> found = store.request(id);
			if (found.isEmpty()) {
				return new NotFound();
			}
			PiiRegistryRequest request = found.get();
			if (request.status() != Status.PENDING) {
				return new NotPending(request.status());
			}
			if (!request.author().same(by)) {
				return new NotAuthor();
			}
			return close(request, Status.WITHDRAWN, new Answer(by, reason, Instant.now()), new Withdrawn());
		}
	}

	/** Finishes every request left applying, logging the ones the store fails on. Runs at boot, before the seeds. */
	void recover() {
		synchronized (writeService) {
			for (PiiRegistryRequest request : store.requests(EnumSet.of(Status.APPLYING), null)) {
				try {
					finish(request);
				} catch (RuntimeException e) {
					log.error("PII registry request {} left applying could not be recovered", request.id(), e);
				}
			}
		}
	}

	/**
	 * Closes each pending request {@link #supersededBy} a change as superseded, citing the earliest
	 * such change, and returns their ids. A failure is logged; the requests it missed still read as
	 * superseded and cannot be accepted.
	 */
	List<String> supersede() {
		synchronized (writeService) {
			List<String> superseded = new ArrayList<>();
			try {
				List<PiiRegistryRequest> pending = store.requests(EnumSet.of(Status.PENDING), null);
				if (pending.isEmpty()) {
					return superseded;
				}
				List<PiiRegistryChange> changes = store.changesSince(
					pending.stream().mapToLong(PiiRegistryRequest::baseVersion).min().getAsLong());
				Instant now = Instant.now();
				for (PiiRegistryRequest request : pending) {
					OptionalLong first = supersededBy(request, changes).stream().mapToLong(ChangeRef::version).min();
					if (first.isEmpty()) {
						continue;
					}
					String by = changes.stream().filter(change -> change.version() == first.getAsLong())
						.map(PiiRegistryChange::requestId).filter(Objects::nonNull).findFirst().orElse(null);
					// a concurrent withdraw or edit by the author wins
					if (store.transition(request.id(), Status.PENDING, request.with(Status.SUPERSEDED, null, null, null,
						new Superseded(first.getAsLong(), by, now)))) {
						superseded.add(request.id());
					}
				}
			} catch (RuntimeException e) {
				log.error("Closing the superseded PII registry requests failed", e);
			}
			return superseded;
		}
	}

	/** Called under the lock before any write, so nothing is accepted while a request is half applied. */
	private void finishApplying() {
		List<PiiRegistryRequest> stranded = store.requests(EnumSet.of(Status.APPLYING), null);
		stranded.forEach(this::finish);
		if (!stranded.isEmpty()) {
			supersede();
		}
	}

	/**
	 * Accepted with the version of its change record when one exists. Otherwise its operations are
	 * written again as validated at submit, keeping their before-images: no later change touched
	 * their paths and nothing else wrote since accept validated them. One that a later change
	 * superseded is logged and pending again.
	 */
	private void finish(PiiRegistryRequest request) {
		Optional<PiiRegistryChange> change = store.changeForRequest(request.id());
		if (change.isPresent()) {
			// its commit may have failed after writing, before the live registry took the change
			writeService.reload();
			store.transition(request.id(), Status.APPLYING,
				request.with(Status.ACCEPTED, request.answer(), change.get().version(), null));
			return;
		}
		List<ChangeRef> supersededBy = supersededBy(request, store.changesSince(request.baseVersion()));
		if (!supersededBy.isEmpty()) {
			// applying it would override the later change
			log.error("PII registry request {} left applying was superseded by {} and is pending again",
				request.id(), supersededBy);
			store.transition(request.id(), Status.APPLYING, request.with(Status.PENDING, null, null, null));
			return;
		}
		PiiRegistryWriteService.Result result = settle(request, writeService.commit(store.version(),
			request.operations(), request.reason(), request.author().name(), request.id()));
		if (!(result instanceof Success)) {
			log.error("PII registry request {} left applying could not be written and is pending again: {}",
				request.id(), result);
		}
	}

	/** Records the write of a request marked applying: accepted on success, otherwise pending again with no answer. */
	private PiiRegistryWriteService.Result settle(PiiRegistryRequest applying, PiiRegistryWriteService.Result result) {
		PiiRegistryRequest next = result instanceof Success success
			? applying.with(Status.ACCEPTED, applying.answer(), success.version(), null)
			: applying.with(Status.PENDING, null, null, null);
		store.transition(applying.id(), Status.APPLYING, next);
		return result;
	}

	private Result close(PiiRegistryRequest request, Status status, Answer answer, Result closed) {
		return store.transition(request.id(), Status.PENDING, request.with(status, answer, null, null))
			? closed
			: notPending(request.id());
	}

	private NotPending notPending(String id) {
		return new NotPending(store.request(id).map(PiiRegistryRequest::status).orElse(null));
	}

	/* ---- reads ---- */

	/** The open requests, newest first. */
	public Pending pending() {
		// read first, so an approver's reviewedVersion never covers a change their view did not
		long version = store.version();
		List<PiiRegistryRequest> open = store.requests(OPEN, null);
		long since = open.stream().mapToLong(PiiRegistryRequest::baseVersion).min().orElse(version);
		List<PiiRegistryChange> changes = store.changesSince(since);
		return new Pending(version, open.stream().map(request -> view(request, open, changes)).toList());
	}

	public Optional<Detail> detail(String id) {
		long version = store.version();
		return store.request(id).map(request -> {
			List<PiiRegistryChange> changes = store.changesSince(request.baseVersion());
			View view = OPEN.contains(request.status())
				? view(request, store.requests(OPEN, null), changes)
				: new View(request, null, null, null);
			List<HistoryEntry> changedSince = changes.stream()
				.map(change -> entry(change, requestId -> store.request(requestId).orElse(null))).toList();
			return new Detail(version, view, changedSince);
		});
	}

	/**
	 * Committed changes and closed requests, newest first. A non-null {@code path} restricts them to
	 * those with an operation whose path or newPath equals it.
	 */
	public List<HistoryEntry> history(String path) {
		Map<String, PiiRegistryRequest> applied = store.requests(APPLIED, path).stream()
			.collect(Collectors.toMap(PiiRegistryRequest::id, Function.identity()));
		List<HistoryEntry> entries = new ArrayList<>();
		store.changes(path).forEach(change -> entries.add(entry(change, applied::get)));
		store.requests(CLOSED, path).forEach(request -> entries.add(new HistoryEntry(request.closedAt(), null, request)));
		entries.sort(Comparator.comparing(HistoryEntry::at).reversed());
		return entries;
	}

	private static HistoryEntry entry(PiiRegistryChange change, Function<String, PiiRegistryRequest> requests) {
		return new HistoryEntry(change.at(), change,
			Optional.ofNullable(change.requestId()).map(requests).orElse(null));
	}

	private View view(PiiRegistryRequest request, List<PiiRegistryRequest> open, List<PiiRegistryChange> changes) {
		// one applying may be half written, so validating it again would only report its own writes
		List<String> errors = request.status() == Status.APPLYING
			? List.of()
			: writeService.validateDraft(request.submissions()).errors();
		return new View(request, supersededBy(request, changes), errors, collisions(request, open));
	}

	/**
	 * The changes that supersede the request: committed after its base version and touching one of
	 * its paths, its own change aside.
	 */
	static List<ChangeRef> supersededBy(PiiRegistryRequest request, List<PiiRegistryChange> changes) {
		Set<String> paths = request.paths();
		List<ChangeRef> superseding = new ArrayList<>();
		for (PiiRegistryChange change : changes) {
			if (change.version() <= request.baseVersion() || request.id().equals(change.requestId())) {
				continue;
			}
			List<String> shared = shared(paths, change.paths());
			if (!shared.isEmpty()) {
				superseding.add(new ChangeRef(change.version(), change.editedBy(), change.at(), shared));
			}
		}
		return superseding;
	}

	private static List<Collision> collisions(PiiRegistryRequest request, List<PiiRegistryRequest> open) {
		Set<String> paths = request.paths();
		return open.stream()
			.filter(other -> !other.id().equals(request.id()))
			.map(other -> new Collision(other, shared(paths, other.paths())))
			.filter(collision -> !collision.paths().isEmpty())
			.toList();
	}

	private static List<String> shared(Set<String> paths, Set<String> others) {
		return paths.stream().filter(others::contains).toList();
	}
}
