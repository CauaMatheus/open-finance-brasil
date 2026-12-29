package net.openid.conformance.extensions.scheduling;

import com.google.gson.JsonObject;
import net.openid.conformance.testmodule.TestModule;

import java.time.ZonedDateTime;
import java.util.Map;

public class ScheduleTarget {


	private final String id = java.util.UUID.randomUUID().toString();
	private final String parentTestModuleName;
	private final String parentTestModuleId;
	private String childTestModuleName;
	private final JsonObject parentConfig;
	private final Map<String, String> variant;
	private final Map tokenInfo;
	private TestModule.Result parentTestResult = TestModule.Result.UNKNOWN;
	private ZonedDateTime executionTime;
	private String executedSegment;
	private String selfScheduleDescription = "";
	private final Integer waitTimeMs;
	private final Integer maxAttempts;

	public ScheduleTarget(String parentTestModuleId, String parentTestModuleName, String childTestModuleName, JsonObject parentConfig, Map<String, String> variant, Map tokenInfo) {
		this(parentTestModuleId, parentTestModuleName, childTestModuleName, parentConfig, variant, tokenInfo, null, null);
	}

	public ScheduleTarget(String parentTestModuleId, String parentTestModuleName, String childTestModuleName, JsonObject parentConfig, Map<String, String> variant, Map tokenInfo, Integer waitTimeMs, Integer maxAttempts) {
		this.parentTestModuleName = parentTestModuleName;
		this.parentTestModuleId = parentTestModuleId;
		this.childTestModuleName = childTestModuleName;
		this.parentConfig = parentConfig;
		this.variant = variant;
		this.tokenInfo = tokenInfo;
		this.waitTimeMs = waitTimeMs;
		this.maxAttempts = maxAttempts;
	}

	public Map getTokenInfo() {
		return tokenInfo;
	}

	public Map<String, String> getVariant() {
		return variant;
	}

	public JsonObject getParentConfig() {
		return parentConfig;
	}

	public String getParentTestModuleName() {
		return parentTestModuleName;
	}

	public String getParentTestModuleId() {
		return parentTestModuleId;
	}

	public String getChildTestModuleName() {
		return childTestModuleName;
	}

	public TestModule.Result getParentTestResult() {
		return parentTestResult;
	}

	public ZonedDateTime getExecutionTime() {
		return executionTime;
	}

	public void setChildTestModuleName(String childTestModuleName) {
		this.childTestModuleName = childTestModuleName;
	}

	public void setExecutionTime(ZonedDateTime executionTime) {
		this.executionTime = executionTime;
	}

	public void setParentTestResult(TestModule.Result parentTestResult) {
		this.parentTestResult = parentTestResult;
	}

	public String getExecutedSegment() {
		return executedSegment;
	}

	public void setExecutedSegment(String executedSegment) {
		this.executedSegment = executedSegment;
	}

	public String getSelfScheduleDescription() {
		return selfScheduleDescription;
	}

	public void setSelfScheduleDescription(String selfScheduleDescription) {
		this.selfScheduleDescription = selfScheduleDescription == null ? "" : selfScheduleDescription;
	}

	public Integer getWaitTimeMs() {
		return waitTimeMs;
	}

	public Integer getMaxAttempts() {
		return maxAttempts;
	}

	public boolean isParentSuccessful() {
		return isSuccessfulResult(parentTestResult);
	}

	public static boolean isSuccessfulResult(TestModule.Result result) {
		return switch (result) {
			case PASSED, REVIEW, WARNING -> true;
			default -> false;
		};
	}

	@Override
	public String toString() {
		return "ScheduleTarget{" +
			"parentTestModuleName='" + parentTestModuleName + '\'' +
			", parentTestModuleId='" + parentTestModuleId + '\'' +
			", childTestModuleName='" + childTestModuleName + '\'' +
			'}';
	}

	public String getId() {
		return id;
	}
}
