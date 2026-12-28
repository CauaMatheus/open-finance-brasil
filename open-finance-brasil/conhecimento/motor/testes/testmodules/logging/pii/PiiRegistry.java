package net.openid.conformance.openbanking_brasil.testmodules.logging.pii;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;

import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

/**
 * The registry state the process reads from: the current {@link PiiSnapshot}, replaced by the
 * write path after each committed change, and one pinned snapshot per running test.
 *
 * <p>Paths are dot-separated property names from the root of a logged payload, without array
 * indices. Matching compares trailing segments only, so one entry covers a field wherever its
 * payload appears: logged directly, embedded in a test configuration or inside decoded JWS claims.
 */
public class PiiRegistry {

	static final List<String> SWAGGER_PATTERNS =
		List.of("classpath*:swagger/**/*.yml", "classpath*:swagger/**/*.yaml");

	/**
	 * A test is redacted under the snapshot current when it first logged, for its whole run. The
	 * expiry only bounds memory and exceeds the time a test can stay runnable (the waiting-test
	 * timeout in {@code InMemoryTestRunnerSupport}). A test whose pin has expired uses the current
	 * snapshot.
	 */
	private static final long PIN_EXPIRY_HOURS = 8;

	private volatile PiiSnapshot snapshot;
	private final Cache<String, PiiSnapshot> pins;
	private final Supplier<PiiCensus> census;

	public PiiRegistry(PiiSnapshot snapshot, PiiConfig config) {
		this(snapshot, SWAGGER_PATTERNS, PiiCensusSkips.load(config.getCensusSkips()));
	}

	/**
	 * The registry a deployment boots into; an invalid config throws before the store is written.
	 * Requests a crash left applying are finished before the seeds, which validate against their result;
	 * the pending requests their changes supersede are closed last.
	 */
	public static PiiRegistry boot(PiiRegistryStore store, PiiConfig config) {
		PiiRegistry registry = new PiiRegistry(store.snapshot(), config);
		PiiRegistrySeeder seeder = new PiiRegistrySeeder(store, registry, config);
		seeder.verify();
		PiiRegistryRequestService requests = new PiiRegistryRequestService(store, new PiiRegistryWriteService(store, registry));
		requests.recover();
		seeder.apply();
		requests.supersede();
		return registry;
	}

	PiiRegistry(PiiSnapshot snapshot, List<String> swaggerPatterns, PiiCensusSkips skips) {
		this.snapshot = snapshot;
		List<String> patterns = List.copyOf(swaggerPatterns);
		this.census = Suppliers.memoize(() -> new PiiCensus(patterns, skips));
		this.pins = CacheBuilder.newBuilder()
			.expireAfterAccess(PIN_EXPIRY_HOURS, TimeUnit.HOURS)
			.maximumSize(10000)
			.build();
	}

	/** Matches under the snapshot pinned to {@code testId}, pinning the current one on first call. */
	public PiiRule match(String testId, String path) {
		return pinned(testId).match(path);
	}

	private PiiSnapshot pinned(String testId) {
		try {
			return pins.get(testId, () -> snapshot);
		} catch (ExecutionException e) {
			throw new IllegalStateException(e);
		}
	}

	/** Pinned tests are unaffected. */
	public void swap(PiiSnapshot next) {
		this.snapshot = next;
	}

	public PiiSnapshot getCurrent() {
		return snapshot;
	}

	/** Parsed on first use and kept for the life of the process; the swaggers ship inside the jar and cannot change. */
	PiiCensus getCensus() {
		return census.get();
	}
}
