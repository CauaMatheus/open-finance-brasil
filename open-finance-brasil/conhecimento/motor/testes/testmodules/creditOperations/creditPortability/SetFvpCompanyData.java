package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

public class SetFvpCompanyData extends AbstractCondition {
	public static final String PROPOSING_COMPANY_CNPJ_ENV_KEY = "proposingCompanyCnpj";
	public static final String PROPOSING_COMPANY_NAME_ENV_KEY = "proposingCompanyName";
	public static final String CREDITOR_COMPANY_NAME_ENV_KEY = "creditorCompanyName";

	@Override
	@PreEnvironment(required = "authorisation_server")
	@PostEnvironment(strings = PROPOSING_COMPANY_CNPJ_ENV_KEY)
	public Environment evaluate(Environment env) {
		env.putString(PROPOSING_COMPANY_CNPJ_ENV_KEY, "32402502000135");
		env.putString(PROPOSING_COMPANY_NAME_ENV_KEY, "QI Sociedade de Credito Direto SA");

		var authServerObj = env.getObject("authorisation_server");

		if (authServerObj.has("CustomerFriendlyName")) {
			String customerFriendlyName = OIDFJSON.getString(authServerObj.get("CustomerFriendlyName"));
			env.putString(CREDITOR_COMPANY_NAME_ENV_KEY, customerFriendlyName);
		}

		logSuccess("proposingCompanyCnpj set successfully",
			args(PROPOSING_COMPANY_CNPJ_ENV_KEY, env.getString(PROPOSING_COMPANY_CNPJ_ENV_KEY)));
		logSuccess("proposingCompanyName set successfully",
			args(PROPOSING_COMPANY_NAME_ENV_KEY, env.getString(PROPOSING_COMPANY_NAME_ENV_KEY)));
		logSuccess("creditorCompanyName set successfully",
			args(CREDITOR_COMPANY_NAME_ENV_KEY, env.getString(CREDITOR_COMPANY_NAME_ENV_KEY)));

		return env;
	}
}

