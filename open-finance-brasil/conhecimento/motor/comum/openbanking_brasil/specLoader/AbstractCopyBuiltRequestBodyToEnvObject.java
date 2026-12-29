package net.openid.conformance.openbanking_brasil.specLoader;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

// Bridges a spec-built body into the env object an existing call/sign sequence serialises - see README.md
// section 7. Subclasses name the target key and re-declare the environment annotations, which cannot carry
// a value that varies per subclass.
public abstract class AbstractCopyBuiltRequestBodyToEnvObject extends AbstractCondition {

	protected abstract String getTargetEnvKey();

	@Override
	@PreEnvironment(required = AbstractBuildRequest.ENV_REQUEST_KEY)
	public Environment evaluate(Environment env) {
		JsonElement body = env.getElementFromObject(AbstractBuildRequest.ENV_REQUEST_KEY, "body");
		if (body == null || !body.isJsonObject()) {
			throw error("The built request has no JSON body to copy",
				args("request", env.getObject(AbstractBuildRequest.ENV_REQUEST_KEY)));
		}

		JsonObject copy = body.getAsJsonObject().deepCopy();
		env.putObject(getTargetEnvKey(), copy);

		logSuccess("Copied the spec-built request body into the environment",
			args("target", getTargetEnvKey(), getTargetEnvKey(), copy));

		return env;
	}
}
