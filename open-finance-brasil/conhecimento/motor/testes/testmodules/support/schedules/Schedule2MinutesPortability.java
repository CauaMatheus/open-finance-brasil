package net.openid.conformance.openbanking_brasil.testmodules.support.schedules;

import com.google.gson.JsonObject;
import net.openid.conformance.testmodule.Environment;

import java.util.Optional;

public class Schedule2MinutesPortability extends Schedule2Minutes {

	@Override
	public void modifyConfiguration(JsonObject parentConfig, Environment env) {
		parentConfig.addProperty("consent_id", Optional.ofNullable(env.getString("consent_id")).orElseThrow(() -> error("consent_id is null")));
		parentConfig.addProperty("portability_id", Optional.ofNullable(env.getString("portability_id")).orElseThrow(() -> error("portability_id is null")));
		parentConfig.addProperty("client_id", Optional.ofNullable(env.getString("client_id")).orElseThrow(() -> error("client_id is null")));
		parentConfig.addProperty("refresh_token", Optional.ofNullable(env.getString("refresh_token")).orElseThrow(() -> error("refresh_token is null")));
		parentConfig.addProperty("count_iteration", Optional.ofNullable(env.getString("count_iteration")).orElseThrow(() -> error("count_iteration is null")));
		parentConfig.addProperty("contractId", Optional.ofNullable(env.getString("contractId")).orElseThrow(() -> error("contractId is null")));
		log("set schedule configuration", args("parentConfig", parentConfig));
	}
}
