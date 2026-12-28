package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.common.base.Strings;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.DictHomologKeys;
import net.openid.conformance.testmodule.Environment;

public class InsertProdCpfValueToConfigIfAbsent extends AbstractCondition {
	@Override
	@PreEnvironment(required = "config")
	public Environment evaluate(Environment env) {
		String cpf = env.getString("config", "resource.brazilCpf");
		String cnpj = env.getString("config", "resource.brazilCnpj");
		if (Strings.isNullOrEmpty(cpf) && Strings.isNullOrEmpty(cnpj)) {
			env.putString("config", "resource.brazilCpf", DictHomologKeys.PROXY_PRODUCTION_CPF);
			logSuccess("'CPF' field was not provided in the test configuration - using the FVP production CPF",
				args("brazilCpf", DictHomologKeys.PROXY_PRODUCTION_CPF));
		} else {
			logSuccess("Using the CPF/CNPJ provided in the test configuration");
		}
		return env;
	}
}
