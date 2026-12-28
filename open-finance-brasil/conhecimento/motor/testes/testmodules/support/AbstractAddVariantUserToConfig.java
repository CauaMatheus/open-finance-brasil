package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import org.apache.commons.lang3.StringUtils;

/**
 * This class will replace "brazilCpf" and "brazilCnpj" with a variant configuration.
 */
public abstract class AbstractAddVariantUserToConfig extends AbstractCondition {
	@Override
	@PreEnvironment(required = "config")
	public Environment evaluate(Environment env) {
		String variantCpf = env.getString("config", String.format("resource.%s", getVariantUserKey()));

		if(StringUtils.isBlank(variantCpf)) {
			logSuccess("No variant user was informed, keeping the brazilCpf from the test configuration",
				args("field", getVariantUserKey(), "brazilCpf", env.getString("config", "resource.brazilCpf")));
			return env;
		}
		env.putString("config", "resource.brazilCpf", variantCpf);

		String variantCnpj = env.getString("config", String.format("resource.%s", getVariantBusinessKey()));
		if(StringUtils.isBlank(variantCnpj)) {
			// The participant informed a variant CPF, but not a variant CNPJ.
			// In that case, consider the test a personal one.
			JsonObject resource = env.getObject("config").get("resource").getAsJsonObject();
			resource.remove("brazilCnpj");
			logSuccess("Replaced the brazilCpf with the variant user and removed the brazilCnpj for a personal test",
				args("field", getVariantUserKey(), "brazilCpf", variantCpf));
			return env;
		}
		env.putString("config", "resource.brazilCnpj", variantCnpj);
		logSuccess("Replaced the brazilCpf and brazilCnpj with the variant business user",
			args("field", getVariantUserKey(), "brazilCpf", variantCpf, "brazilCnpj", variantCnpj));

		return env;
	}

	protected abstract String getVariantUserKey();

	protected abstract String getVariantBusinessKey();
}
