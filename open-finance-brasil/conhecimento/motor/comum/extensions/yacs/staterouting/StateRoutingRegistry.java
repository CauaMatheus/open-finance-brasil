package net.openid.conformance.extensions.yacs.staterouting;

import net.openid.conformance.runner.TestRunnerSupport;
import org.springframework.scheduling.annotation.Scheduled;

import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class StateRoutingRegistry {

	private final ConcurrentHashMap<String, String> testIdsByState = new ConcurrentHashMap<>();
	private final TestRunnerSupport support;

	public StateRoutingRegistry(TestRunnerSupport support) {
		this.support = support;
	}

	public void register(String state, String testId) {
		String registeredTestId = testIdsByState.putIfAbsent(state, testId);
		if (registeredTestId != null && !registeredTestId.equals(testId)) {
			throw new StateRoutingCollisionException("State is already registered to another running test");
		}
	}

	Optional<String> testIdFor(String state) {
		return Optional.ofNullable(state)
			.map(testIdsByState::get)
			.filter(testId -> isRunningOrForget(state, testId));
	}

	private boolean isRunningOrForget(String state, String testId) {
		if (support.hasTestId(testId)) {
			return true;
		}
		testIdsByState.remove(state, testId);
		return false;
	}

	Set<String> testIdsWithRegisteredState() {
		return Set.copyOf(testIdsByState.values());
	}

	@Scheduled(fixedRateString = "300000")
	public void evictEndedTests() {
		testIdsByState.values().removeIf(testId -> !support.hasTestId(testId));
	}
}
