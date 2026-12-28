package net.openid.conformance.openbanking_brasil.testmodules.support.schedules;

import com.google.gson.JsonObject;
import net.openid.conformance.testmodule.Environment;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Optional;

public class Schedule1Day7PMBRL extends AbstractScheduleConfiguration {

	@Override
	public void modifyConfiguration(JsonObject parentConfig, Environment env) {
		parentConfig.addProperty("enrollment_id", Optional.ofNullable(env.getString("enrollment_id")).orElseThrow(() -> error("enrollment_id is null")));
		parentConfig.addProperty("client_id", Optional.ofNullable(resolveClientId(env)).orElseThrow(() -> error("client_id is null")));
		parentConfig.addProperty("refresh_token", Optional.ofNullable(env.getString("refresh_token")).orElseThrow(() -> error("refresh_token is null")));

		JsonObject credential = Optional.ofNullable(env.getObject("fido_keys_jwk")).orElseThrow(() -> error("fido_keys_jwk is null"));
		parentConfig.add("credential", credential.deepCopy());

		parentConfig.addProperty("user_id", Optional.ofNullable(env.getString("user_id")).orElseThrow(() -> error("user_id is null")));

		log("Schedule configuration set", args("fields", "enrollment_id, client_id, refresh_token, credential, user_id"));
	}

	private String resolveClientId(Environment env) {
		String clientId = env.getString("client_id");
		return clientId != null ? clientId : env.getString("client", "client_id");
	}

	@Override
	public ZonedDateTime getExecutionDate() {
		return ZonedDateTime.now(ZoneId.of("America/Sao_Paulo")).plusDays(1).withHour(19).withMinute(0).withSecond(0).withNano(0);
	}
}
