package net.openid.conformance.openbanking_brasil.testmodules.support.schedules;

import com.google.gson.JsonObject;
import net.openid.conformance.testmodule.Environment;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Optional;

public class Schedule3Days5AMBRL extends AbstractScheduleConfiguration {

	@Override
	public void modifyConfiguration(JsonObject parentConfig, Environment env) {
		parentConfig.addProperty("consent_id", Optional.ofNullable(env.getString("consent_id")).orElseThrow(() -> error("consent_id is null")));
		parentConfig.addProperty("payment_id1", Optional.ofNullable(env.getString("payment_id1")).orElseThrow(() -> error("payment_id1 is null")));
		parentConfig.addProperty("payment_id2", Optional.ofNullable(env.getString("payment_id2")).orElseThrow(() -> error("payment_id2 is null")));
		Optional.ofNullable(env.getString("enrollment_id")).ifPresent(id -> parentConfig.addProperty("enrollment_id", id));
		log("set schedule configuration", args("parentConfig", parentConfig));
	}

	@Override
	public ZonedDateTime getExecutionDate() {
		return ZonedDateTime.now(ZoneId.of("America/Sao_Paulo")).plusDays(3).withHour(5).withMinute(0).withSecond(0).withNano(0);
	}

	@Override
	protected boolean shouldCheckForRefreshTokenInEnv(Environment env) {
		return false;
	}
}

