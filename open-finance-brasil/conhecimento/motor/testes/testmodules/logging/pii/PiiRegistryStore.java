package net.openid.conformance.openbanking_brasil.testmodules.logging.pii;

import net.openid.conformance.openbanking_brasil.testmodules.logging.pii.PiiRegistryRequest.Status;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.Set;

/**
 * Persistence of entries, change records, requests and the version counter. Each method is a single
 * document operation and safe to repeat; callers sequence them. Boolean results say whether a
 * document was written.
 */
public interface PiiRegistryStore {

	List<PiiRegistryEntry> entries();

	/** 0 before the first change. */
	long version();

	/** Increments the version only if it equals {@code baseVersion}. */
	boolean casBump(long baseVersion);

	long bumpVersion();

	boolean insertEntry(PiiRegistryEntry entry);

	boolean removeEntry(String path);

	boolean updateEntry(String path, PiiRegistryEntry.Type type, boolean deep, String editedBy, Instant at);

	/** Moves the entry and sets type, deep and edit provenance in one write; creation provenance is kept. */
	boolean renameEntry(String path, String newPath, PiiRegistryEntry.Type type, boolean deep,
						String editedBy, Instant at);

	void insertChange(PiiRegistryChange change);

	boolean changeExists(String editedBy);

	/**
	 * Change records, newest first. A non-null {@code path} restricts them to those with an
	 * operation whose path or newPath equals it.
	 */
	List<PiiRegistryChange> changes(String path);

	/** Change records with a version greater than {@code version}, newest first. */
	List<PiiRegistryChange> changesSince(long version);

	Optional<PiiRegistryChange> changeForRequest(String requestId);

	void insertRequest(PiiRegistryRequest request);

	Optional<PiiRegistryRequest> request(String id);

	/**
	 * Requests in one of {@code statuses}, newest first. A non-null {@code path} restricts them to
	 * those with an operation whose path or newPath equals it.
	 */
	List<PiiRegistryRequest> requests(Set<Status> statuses, String path);

	/** Replaces the status, answer, version, replacedBy and superseded only if the stored status is still {@code from}. */
	boolean transition(String id, Status from, PiiRegistryRequest updated);

	default PiiSnapshot snapshot() {
		return PiiSnapshot.of(version(), entries());
	}
}
