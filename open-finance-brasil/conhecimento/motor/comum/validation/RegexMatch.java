package net.openid.conformance.validation;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

public class RegexMatch implements Match {

	private static final Map<String, Pattern> PATTERN_CACHE = new ConcurrentHashMap<>();

	private final Pattern pattern;

	private RegexMatch(String regex) {
		this.pattern = PATTERN_CACHE.computeIfAbsent(regex, Pattern::compile);
	}

	@Override
	public boolean matches(String value) {
		return pattern.matcher(value).matches();
	}

	@Override
	public boolean matches(Number value) {
		return matches(String.valueOf(value));
	}

	@Override
	public String toString() {
		return "Pattern: " + pattern.pattern();
	}

	public static Match regex(String pattern) {
		return new RegexMatch(pattern);
	}
}
