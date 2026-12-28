package net.openid.conformance.openbanking_brasil.testmodules.logging.pii;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * The rules and whitelist at one registry version, indexed for matching. Immutable: the registry
 * publishes a new instance per change, and a running test keeps the one it started with.
 */
public final class PiiSnapshot {

	private final long version;
	private final List<PiiRule> rules;
	private final List<PiiRule> whitelist;
	private final RuleIndex ruleIndex = new RuleIndex();
	private final RuleIndex whitelistIndex = new RuleIndex();

	private PiiSnapshot(long version, List<PiiRule> rules, List<PiiRule> whitelist) {
		this.version = version;
		this.rules = List.copyOf(rules);
		this.whitelist = List.copyOf(whitelist);
		this.rules.forEach(ruleIndex::add);
		this.whitelist.forEach(whitelistIndex::add);
	}

	public static PiiSnapshot of(long version, Collection<PiiRegistryEntry> entries) {
		List<PiiRule> rules = new ArrayList<>();
		List<PiiRule> whitelist = new ArrayList<>();
		entries.forEach(entry -> (entry.type() == PiiRegistryEntry.Type.WHITELIST ? whitelist : rules)
			.add(new PiiRule(entry)));
		return new PiiSnapshot(version, rules, whitelist);
	}

	public long getVersion() {
		return version;
	}

	public List<PiiRule> getRules() {
		return rules;
	}

	public List<PiiRule> getWhitelist() {
		return whitelist;
	}

	/**
	 * The rule under which {@code path} is redacted, or null. The longest matching rule wins; a
	 * matching whitelist entry exempts the path whatever its length.
	 */
	public PiiRule match(String path) {
		// hot path, every leaf of every entry: reject on the last segment before splitting
		String terminal = path.substring(path.lastIndexOf('.') + 1).toLowerCase(Locale.ROOT);
		if (!ruleIndex.hasCandidates(terminal)) {
			return null;
		}
		String[] candidate = PiiRule.lowerSegments(path);
		PiiRule rule = ruleIndex.longestMatch(terminal, candidate);
		if (rule == null) {
			return null;
		}
		// no length comparison needed: every whitelist entry is covered by a shorter rule,
		// see PiiRegistryWriteService.invariantViolations
		return whitelistIndex.longestMatch(terminal, candidate) == null ? rule : null;
	}

	/** Rules grouped by last segment, plus one group for rules ending in {@code *}, consulted on every lookup. */
	private static final class RuleIndex {

		private final Map<String, List<PiiRule>> byTerminal = new HashMap<>();
		private final List<PiiRule> anyTerminal = new ArrayList<>();

		void add(PiiRule rule) {
			String[] segments = rule.getSegments();
			String terminal = segments[segments.length - 1];
			(terminal.equals("*") ? anyTerminal : byTerminal.computeIfAbsent(terminal, k -> new ArrayList<>()))
				.add(rule);
		}

		boolean hasCandidates(String terminal) {
			return !anyTerminal.isEmpty() || byTerminal.containsKey(terminal);
		}

		PiiRule longestMatch(String terminal, String... candidate) {
			PiiRule best = longestMatch(byTerminal.getOrDefault(terminal, List.of()), null, candidate);
			return longestMatch(anyTerminal, best, candidate);
		}

		private static PiiRule longestMatch(List<PiiRule> rules, PiiRule best, String... candidate) {
			for (PiiRule rule : rules) {
				if ((best == null || rule.length() > best.length()) && rule.matches(candidate)) {
					best = rule;
				}
			}
			return best;
		}
	}
}
