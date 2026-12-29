package net.openid.conformance.extensions.scheduling;

record ScheduleWaitConfig(Integer waitTimeMs, Integer maxAttempts) {

	static Integer waitTimeMsOf(ScheduleWaitConfig config) {
		return config != null ? config.waitTimeMs() : null;
	}

	static Integer maxAttemptsOf(ScheduleWaitConfig config) {
		return config != null ? config.maxAttempts() : null;
	}
}
