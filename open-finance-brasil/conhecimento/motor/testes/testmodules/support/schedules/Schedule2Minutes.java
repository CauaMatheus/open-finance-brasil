package net.openid.conformance.openbanking_brasil.testmodules.support.schedules;

import com.google.gson.JsonObject;
import net.openid.conformance.testmodule.Environment;

import java.time.ZonedDateTime;
import java.util.Optional;

public class Schedule2Minutes extends AbstractScheduleConfiguration {

	@Override
	public void modifyConfiguration(JsonObject parentConfig, Environment env) {
		parentConfig.addProperty("consent_id", Optional.ofNullable(env.getString("consent_id")).orElseThrow(() -> error("consent_id is null")));
		parentConfig.addProperty("payment_id", Optional.ofNullable(env.getString("paymentId")).orElseThrow(() -> error("paymentId is null")));
		parentConfig.addProperty("refresh_token", Optional.ofNullable(env.getString("refresh_token")).orElseThrow(() -> error("refresh_token is null")));
		log("set schedule configuration", args("parentConfig", parentConfig));
	}

	@Override
	public ZonedDateTime getExecutionDate() {

		return ZonedDateTime.now().plusMinutes(2);
	}

	@Override
	protected boolean shouldCheckForRefreshTokenInEnv(Environment env) {
		return false;
	}
}
