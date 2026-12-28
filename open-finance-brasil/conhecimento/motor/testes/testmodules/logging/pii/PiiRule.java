package net.openid.conformance.openbanking_brasil.testmodules.logging.pii;

import java.util.Locale;

/**
 * Matches paths against one entry. A path matches when its last segments equal the entry's
 * segments position by position; {@code *} in the entry stands for any single segment and
 * comparison ignores case. A path with fewer segments than the entry never matches.
 */
public final class PiiRule {

	private final PiiRegistryEntry entry;
	private final String[] segments;

	public PiiRule(PiiRegistryEntry entry) {
		this.entry = entry;
		this.segments = lowerSegments(entry.path());
	}

	boolean matches(String... lowerCandidate) {
		return covers(segments, lowerCandidate);
	}

	/** Whether {@code rule} covers {@code candidate}: aligned on the last segment, each segment of {@code rule} equals its counterpart or is {@code *}. Both are lowercased. */
	static boolean covers(String[] rule, String... candidate) {
		if (rule.length > candidate.length) {
			return false;
		}
		int offset = candidate.length - rule.length;
		for (int i = 0; i < rule.length; i++) {
			if (!rule[i].equals("*") && !rule[i].equals(candidate[offset + i])) {
				return false;
			}
		}
		return true;
	}

	static String[] lowerSegments(String path) {
		String[] segments = path.split("\\.");
		for (int i = 0; i < segments.length; i++) {
			segments[i] = segments[i].toLowerCase(Locale.ROOT);
		}
		return segments;
	}

	public String getPath() {
		return entry.path();
	}

	public boolean isDeep() {
		return entry.deep();
	}

	public PiiRegistryEntry.Type getType() {
		return entry.type();
	}

	public PiiRegistryEntry getEntry() {
		return entry;
	}

	public int length() {
		return segments.length;
	}

	String[] getSegments() {
		return segments;
	}

	@Override
	public String toString() {
		return entry.path();
	}
}
