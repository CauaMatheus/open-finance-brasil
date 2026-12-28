package net.openid.conformance.openbanking_brasil.testmodules.logging.pii;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/**
 * Per test, the values seen under deep-masking entries, each with its mask and a pattern locating
 * it in text. Values shorter than {@link #MIN_LENGTH} are not kept: too short to find safely in
 * free text, they are masked at their path only.
 */
public class PiiDeepMaskSet {

	public static final int MIN_LENGTH = 6;

	/**
	 * Every string is scanned once per value, and the server under test decides how many distinct
	 * values appear at registered paths. Past the cap a value is still masked at its path, just
	 * not in free text. Concurrent adds may overshoot by a few.
	 */
	public static final int MAX_VALUES = 200;

	private static final Logger log = LoggerFactory.getLogger(PiiDeepMaskSet.class);

	public record Value(String value, String mask, Pattern pattern) {}

	// longest first, so a value containing another is replaced whole
	private static final Comparator<String> LONGEST_FIRST =
		Comparator.comparingInt(String::length).reversed().thenComparing(Comparator.naturalOrder());

	// bounds memory; access refreshes the timer, so a test that still logs keeps its set
	private static final long EXPIRY_HOURS = 1;

	private final Cache<String, ConcurrentMap<String, Value>> valuesByTestId;
	private final Set<String> cappedTestIds = ConcurrentHashMap.newKeySet();

	public PiiDeepMaskSet() {
		this.valuesByTestId = CacheBuilder.newBuilder()
			.expireAfterAccess(EXPIRY_HOURS, TimeUnit.HOURS)
			.maximumSize(10000)
			.build();
	}

	public void add(String testId, String value, String mask, String path) {
		if (testId == null || value == null || value.strip().length() < MIN_LENGTH) {
			return;
		}
		String stripped = value.strip();
		ConcurrentMap<String, Value> values = values(testId);
		if (values.size() >= MAX_VALUES && !values.containsKey(stripped)) {
			if (cappedTestIds.add(testId)) {
				log.warn("PII deep-mask set for test {} reached its cap of {} values seeded at {};"
					+ " further values are masked at their registry paths but not deep-masked from free text",
					testId, MAX_VALUES, path);
			}
			return;
		}
		// the pattern compiles once
		values.computeIfAbsent(stripped, v -> new Value(v, mask, pattern(v)));
	}

	private static final Pattern DIGIT_VALUE = Pattern.compile("[\\d.\\-/+ ]+");

	/**
	 * A numeric value must not touch another digit, so a number inside a longer number is not a
	 * hit, and it matches without case folding, which would cost per scanned character. Any other
	 * value must not touch a letter or digit and matches regardless of case.
	 */
	private static Pattern pattern(String value) {
		if (DIGIT_VALUE.matcher(value).matches()) {
			return Pattern.compile("(?<!\\d)" + Pattern.quote(value) + "(?!\\d)");
		}
		return Pattern.compile("(?<![\\p{L}\\p{N}])" + Pattern.quote(value) + "(?![\\p{L}\\p{N}])",
			Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE);
	}

	public List<Value> deepMaskValues(String testId) {
		return List.copyOf(values(testId).values());
	}

	private ConcurrentMap<String, Value> values(String testId) {
		try {
			return valuesByTestId.get(testId, () -> new ConcurrentSkipListMap<>(LONGEST_FIRST));
		} catch (ExecutionException e) {
			throw new IllegalStateException(e);
		}
	}
}
