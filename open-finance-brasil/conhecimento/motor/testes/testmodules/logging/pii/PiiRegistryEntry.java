package net.openid.conformance.openbanking_brasil.testmodules.logging.pii;

import java.time.Instant;
import java.util.Locale;

/**
 * A registry entry, unique by path. API and FORM entries redact; the distinction is shown in the
 * UI and checked on write, and matching ignores it. WHITELIST entries exempt their path from a
 * broader rule. A deep entry also masks the values it sees wherever else they appear in the
 * test's log. Provenance is copied from the change log for display.
 */
public record PiiRegistryEntry(String path, Type type, boolean deep,
							   String createdBy, Instant createdAt,
							   String lastEditedBy, Instant lastEditedAt) {

	public enum Type {
		API, FORM, WHITELIST;

		public String json() {
			return name().toLowerCase(Locale.ROOT);
		}

		public static Type parse(String type) {
			for (Type candidate : values()) {
				if (candidate.json().equals(type)) {
					return candidate;
				}
			}
			return null;
		}
	}

	public PiiRegistryEntry {
		deep = type != Type.WHITELIST && deep;
	}

	public PiiRegistryEntry(String path, Type type, boolean deep, String createdBy, Instant createdAt) {
		this(path, type, deep, createdBy, createdAt, null, null);
	}
}
