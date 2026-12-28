package net.openid.conformance.openbanking_brasil.testmodules.support.schedules;

import com.google.gson.JsonObject;
import net.openid.conformance.testmodule.Environment;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Optional;

public class Schedule3Days extends AbstractScheduleConfiguration {

	@Override
	public void modifyConfiguration(JsonObject parentConfig, Environment env) {
		parentConfig.addProperty("consent_id", Optional.ofNullable(env.getString("consent_id")).orElseThrow(() -> error("consent_id is null")));
		parentConfig.addProperty("payment_id", Optional.ofNullable(env.getString("paymentId")).orElseThrow(() -> error("paymentId is null")));
		parentConfig.addProperty("refresh_token", Optional.ofNullable(env.getString("refresh_token")).orElseThrow(() -> error("refresh_token is null")));
		Optional.ofNullable(env.getString("enrollment_id")).ifPresent(id -> parentConfig.addProperty("enrollment_id", id));
		log("set schedule configuration", args("parentConfig", parentConfig));
	}

	@Override
	public ZonedDateTime getExecutionDate() {
		return ZonedDateTime.now(ZoneId.of("America/Sao_Paulo")).plusDays(3).withHour(21).withMinute(0).withSecond(0).withNano(0);
	}
}
