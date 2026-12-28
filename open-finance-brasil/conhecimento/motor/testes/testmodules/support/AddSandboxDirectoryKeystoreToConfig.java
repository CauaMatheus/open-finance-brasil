package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.gson.JsonElement;
import org.apache.commons.lang3.StringUtils;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

import java.util.Map;

public class AddSandboxDirectoryKeystoreToConfig extends AbstractCondition {

	@Override
	@PreEnvironment(required = "config")
	@PostEnvironment(required = "config")
	public Environment evaluate(Environment env) {
		JsonElement configuredKeystoreElement = env.getElementFromObject("config", "directory.keystore");
		String configuredKeystore = configuredKeystoreElement == null ? null
			: getStringFromEnvironment(env, "config", "directory.keystore", "Directory Keystore base in test configuration");
		if (StringUtils.isNotBlank(configuredKeystore)) {
			logSuccess("directory.keystore is already present in the configuration and was left unchanged",
				Map.of("keystore", configuredKeystore));
			return env;
		}

		JsonObject config = env.getObject("config");
		JsonElement directoryElement = config.get("directory");
		if (directoryElement != null && !directoryElement.isJsonObject()) {
			throw error("The 'Directory' section in the test configuration is not a JSON object",
				args("directory", directoryElement));
		}
		JsonObject directory;
		if (directoryElement == null) {
			directory = new JsonObject();
			config.add("directory", directory);
		} else {
			directory = directoryElement.getAsJsonObject();
		}
		directory.addProperty("keystore", SetDirectoryInfo.BRAZIL_SANDBOX_DIRECTORY_KEYSTORE);

		logSuccess("directory.keystore was not provided and was set to the sandbox directory keystore",
			Map.of("keystore", SetDirectoryInfo.BRAZIL_SANDBOX_DIRECTORY_KEYSTORE));
		return env;
	}
}
