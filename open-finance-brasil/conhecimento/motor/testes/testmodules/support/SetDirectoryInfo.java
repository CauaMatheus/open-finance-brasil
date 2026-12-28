package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.testmodule.Environment;

public class SetDirectoryInfo extends AbstractCondition {

	public static final String BRAZIL_SANDBOX_DIRECTORY_DISCOVERY_URL = "https://auth.sandbox.directory.openbankingbrasil.org.br/.well-known/openid-configuration";
	public static final String BRAZIL_SANDBOX_DIRECTORY_API_BASE = "https://matls-api.sandbox.directory.openbankingbrasil.org.br/";
	public static final String BRAZIL_SANDBOX_DIRECTORY_KEYSTORE = "https://keystore.sandbox.directory.openbankingbrasil.org.br/";

	@Override
	public Environment evaluate(Environment env) {

		var config = env.getObject("config");
		JsonObject directoryObj = new JsonObject();
		directoryObj.addProperty("discoveryUrl", BRAZIL_SANDBOX_DIRECTORY_DISCOVERY_URL);
		directoryObj.addProperty("client_id", env.getString("config", "directory.client_id"));
		directoryObj.addProperty("apibase", BRAZIL_SANDBOX_DIRECTORY_API_BASE);
		directoryObj.addProperty("keystore", BRAZIL_SANDBOX_DIRECTORY_KEYSTORE);
		config.add("directory", directoryObj);

		logSuccess("Directory info added to config", args("directoryObj", directoryObj));

		return env;
	}
}
