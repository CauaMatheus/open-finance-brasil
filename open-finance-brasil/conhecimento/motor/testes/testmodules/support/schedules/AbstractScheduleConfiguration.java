package net.openid.conformance.openbanking_brasil.testmodules.support.schedules;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.extensions.SpringContext;
import net.openid.conformance.extensions.scheduling.ScheduleTarget;
import net.openid.conformance.extensions.scheduling.TestModuleSchedulingService;
import net.openid.conformance.testmodule.Environment;
import org.springframework.beans.factory.NoSuchBeanDefinitionException;

import java.time.ZonedDateTime;
import java.util.Optional;

public abstract class AbstractScheduleConfiguration extends AbstractCondition {


	@Override
	public final Environment evaluate(Environment env) {
		try {
			TestModuleSchedulingService service = getSchedulingService();
			Optional<ScheduleTarget> scheduleConfig = service.getScheduleConfig(getTestId());
			scheduleConfig.ifPresentOrElse(config -> {
					if (shouldCheckForRefreshTokenInEnv(env)) {
						addOriginalRefreshTokenFromConfigIfExists(env);
					}
					if (shouldSelfSchedule()) {
						int countIteration = increaseCountIteration(env);
						service.switchToSelfSchedule(getTestId(), countIteration);
					}
					modifyConfiguration(config.getParentConfig(), env);
					ZonedDateTime executionDate = getExecutionDate();
					service.setExecutionTime(getTestId(), executionDate);
					log("Schedule request prepared. The follow-up test will only be scheduled if this test completes with a PASSED, REVIEW or WARNING result.", args(
						"executionTime", executionDate.toString(),
						"executionTime (UTC)", executionDate.toInstant().toString(),
						"scheduledTestName", config.getChildTestModuleName()
					));
				},
				() -> {
					throw error("No schedule configuration found for test", args("testId", getTestId()));
				}
			);
		} catch (NoSuchBeanDefinitionException e) {
			log("Scheduling is disabled, skipping");
		}
		return env;
	}

	protected boolean shouldSelfSchedule() {
		return false;
	}

	private void addOriginalRefreshTokenFromConfigIfExists(Environment env) {
		JsonObject config = env.getObject("config");
		if (!config.has("refresh_token")) {
			return;
		}
		String refreshToken = env.getString("config", "refresh_token");
		env.putString("refresh_token", refreshToken);
		log("Added original refresh token from config to env", args("refresh_token", refreshToken));
	}

	protected boolean shouldCheckForRefreshTokenInEnv(Environment env) {
		try {
			String refreshToken = env.getString("refresh_token");
			return refreshToken == null;
		} catch (Exception e) {
			return true;
		}
	}

	public abstract void modifyConfiguration(JsonObject parentConfig, Environment env);

	public abstract ZonedDateTime getExecutionDate();


	private TestModuleSchedulingService getSchedulingService() {
		return SpringContext.getBean(TestModuleSchedulingService.class);
	}

	private int increaseCountIteration(Environment env) {
		String countIterationStr = env.getString("count_iteration");
		int countIteration;

		try {
			countIteration = Integer.parseInt(countIterationStr);
		} catch (NumberFormatException e) {
			throw error("countIteration environment variable is not a valid integer",
				args("count_iteration", countIterationStr));
		}

		int newCountIteration = countIteration + 1;
		String newCountIterationStr = Integer.toString(newCountIteration);
		env.putString("count_iteration", newCountIterationStr);

		logSuccess("countIteration increased successfully",
			args("previous_countIteration", countIterationStr, "new_countIteration", newCountIterationStr));

		return newCountIteration;
	}
}
