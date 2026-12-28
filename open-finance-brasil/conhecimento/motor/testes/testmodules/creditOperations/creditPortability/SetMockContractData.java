package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.testmodule.Environment;

public class SetMockContractData extends AbstractCondition {
	public static final String CONTRACT_ID_ENV_KEY = "contractId";
	public static final String DUE_INSTALMENTS_ENV_KEY = "dueInstalments";
	public static final String COMPANY_CNPJ_ENV_KEY = "companyCnpj";
	public static final String CONTRACT_OUTSTANDING_BALANCE_ENV_KEY = "contract_outstanding_balance";


	@Override
	public Environment evaluate(Environment env) {
		env.putString(CONTRACT_ID_ENV_KEY,"41243252352");
		env.putString(DUE_INSTALMENTS_ENV_KEY,"2");
		env.putString(COMPANY_CNPJ_ENV_KEY,"42633707000185");
		env.putString(CONTRACT_OUTSTANDING_BALANCE_ENV_KEY,"14402.379");


		logSuccess("contractId set successfully",
			args(CONTRACT_ID_ENV_KEY, env.getString(CONTRACT_ID_ENV_KEY)));
		logSuccess("dueInstalments set successfully",
			args(DUE_INSTALMENTS_ENV_KEY, env.getString(DUE_INSTALMENTS_ENV_KEY)));
		logSuccess("companyCnpj set successfully",
			args(COMPANY_CNPJ_ENV_KEY, env.getString(COMPANY_CNPJ_ENV_KEY)));
		logSuccess("contractOutstandingBalance set successfully",
			args(CONTRACT_OUTSTANDING_BALANCE_ENV_KEY, env.getString(CONTRACT_OUTSTANDING_BALANCE_ENV_KEY)));

		return env;
	}
}

