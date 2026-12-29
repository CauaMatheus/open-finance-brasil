package net.openid.conformance.openbanking_brasil.specLoader;

import java.util.HashMap;
import java.util.Map;

// Records branch picks, identified by subschema `title` if present, else string index. Populate from
// selectBranches(): customize() runs after vanilla generation, so picks made there have no effect.
public final class OneOfBranchSelector {

	// Pointer (RFC 6901) -> branch key.
	private final Map<String, String> picks = new HashMap<>();

	public void pick(String dotPath, String branchKey) {
		if (branchKey == null) {
			throw new IllegalArgumentException("branchKey is null");
		}
		picks.put(DotPath.toPointer(dotPath), branchKey);
	}

	public String resolve(String pointer) {
		return picks.get(pointer);
	}

	public boolean isEmpty() {
		return picks.isEmpty();
	}
}
