package net.openid.conformance.openbanking_brasil.testmodules.support.yacs;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.DictHomologKeys;
import net.openid.conformance.testmodule.Environment;

public class AddContractDebtorProdValuesToConfig extends AbstractCondition {

	@Override
	@PreEnvironment(required = "config")
	public Environment evaluate(Environment env) {
		env.putString("config", "resource.contractDebtorName", DictHomologKeys.PROXY_PRODUCTION_NAME);
		env.putString("config", "resource.contractDebtorIdentification", DictHomologKeys.PROXY_CNPJ_INITIATOR);
		logSuccess("Contract debtor production values were added to the config",
			args("contractDebtorName", DictHomologKeys.PROXY_PRODUCTION_NAME,
				"contractDebtorIdentification", DictHomologKeys.PROXY_CNPJ_INITIATOR));
		return env;
	}
}
