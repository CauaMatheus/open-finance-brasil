package net.openid.conformance.openbanking_brasil.testmodules.logging.pii;

import net.openid.conformance.openbanking_brasil.testmodules.logging.pii.PiiRegistryRequest.Status;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

/** In-memory stand-in for the Mongo store: the seeds' dry run at boot, and tests. */
class InMemoryPiiRegistryStore implements PiiRegistryStore {

	final Map<String, PiiRegistryEntry> byPath = new LinkedHashMap<>();
	final List<PiiRegistryChange> changes = new ArrayList<>();
	final Map<String, PiiRegistryRequest> requests = new LinkedHashMap<>();
	long version;

	@Override
	public List<PiiRegistryEntry> entries() {
		return List.copyOf(byPath.values());
	}

	@Override
	public long version() {
		return version;
	}

	@Override
	public boolean casBump(long baseVersion) {
		if (version != baseVersion) {
			return false;
		}
		version++;
		return true;
	}

	@Override
	public long bumpVersion() {
		version++;
		return version;
	}

	@Override
	public boolean insertEntry(PiiRegistryEntry entry) {
		return byPath.putIfAbsent(entry.path(), entry) == null;
	}

	@Override
	public boolean removeEntry(String path) {
		return byPath.remove(path) != null;
	}

	@Override
	public boolean updateEntry(String path, PiiRegistryEntry.Type type, boolean deep, String editedBy, Instant at) {
		PiiRegistryEntry current = byPath.get(path);
		if (current == null) {
			return false;
		}
		byPath.put(path, new PiiRegistryEntry(path, type, deep,
			current.createdBy(), current.createdAt(), editedBy, at));
		return true;
	}

	@Override
	public boolean renameEntry(String path, String newPath, PiiRegistryEntry.Type type, boolean deep,
							   String editedBy, Instant at) {
		PiiRegistryEntry current = byPath.get(path);
		if (current == null || byPath.containsKey(newPath)) {
			return false;
		}
		byPath.remove(path);
		byPath.put(newPath, new PiiRegistryEntry(newPath, type, deep,
			current.createdBy(), current.createdAt(), editedBy, at));
		return true;
	}

	@Override
	public void insertChange(PiiRegistryChange change) {
		changes.add(change);
	}

	@Override
	public boolean changeExists(String editedBy) {
		return changes.stream().anyMatch(change -> change.editedBy().equals(editedBy));
	}

	@Override
	public List<PiiRegistryChange> changes(String path) {
		return changes.stream()
			.filter(change -> path == null
				|| change.operations().stream().anyMatch(operation ->
					operation.path().equals(path) || path.equals(operation.newPath())))
			.sorted(Comparator.comparingLong(PiiRegistryChange::version).reversed())
			.toList();
	}

	@Override
	public List<PiiRegistryChange> changesSince(long since) {
		return changes(null).stream().filter(change -> change.version() > since).toList();
	}

	@Override
	public Optional<PiiRegistryChange> changeForRequest(String requestId) {
		return changes.stream().filter(change -> requestId.equals(change.requestId())).findFirst();
	}

	@Override
	public void insertRequest(PiiRegistryRequest request) {
		requests.put(request.id(), request);
	}

	@Override
	public Optional<PiiRegistryRequest> request(String id) {
		return Optional.ofNullable(requests.get(id));
	}

	@Override
	public List<PiiRegistryRequest> requests(Set<Status> statuses, String path) {
		return requests.values().stream()
			.filter(request -> statuses.contains(request.status()))
			.filter(request -> path == null || request.paths().contains(path))
			.sorted(Comparator.comparing(PiiRegistryRequest::submittedAt).reversed())
			.toList();
	}

	@Override
	public boolean transition(String id, Status from, PiiRegistryRequest updated) {
		PiiRegistryRequest current = requests.get(id);
		if (current == null || current.status() != from) {
			return false;
		}
		requests.put(id, current.with(updated.status(), updated.answer(), updated.version(), updated.replacedBy(),
			updated.superseded()));
		return true;
	}
}
