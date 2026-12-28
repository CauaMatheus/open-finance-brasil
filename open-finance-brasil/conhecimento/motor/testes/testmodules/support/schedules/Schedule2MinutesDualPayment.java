package net.openid.conformance.openbanking_brasil.testmodules.support.schedules;

import com.google.gson.JsonObject;
import net.openid.conformance.testmodule.Environment;

import java.time.ZonedDateTime;
import java.util.Optional;

public class Schedule2MinutesDualPayment extends AbstractScheduleConfiguration {

	@Override
	public void modifyConfiguration(JsonObject parentConfig, Environment env) {
		parentConfig.addProperty("consent_id", Optional.ofNullable(env.getString("consent_id")).orElseThrow(() -> error("consent_id is null")));
		parentConfig.addProperty("payment_id1", Optional.ofNullable(env.getString("payment_id1")).orElseThrow(() -> error("payment_id1 is null")));
		parentConfig.addProperty("payment_id2", Optional.ofNullable(env.getString("payment_id2")).orElseThrow(() -> error("payment_id2 is null")));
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