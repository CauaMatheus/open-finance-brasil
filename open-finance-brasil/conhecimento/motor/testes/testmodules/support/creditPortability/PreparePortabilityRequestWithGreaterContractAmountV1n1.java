package net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability;

import net.openid.conformance.testmodule.Environment;

public class PreparePortabilityRequestWithGreaterContractAmountV1n1 extends AbstractPreparePortabilityRequest {

	@Override
	protected String getContractOutstandingBalance(Environment env) {
		double balance = Double.parseDouble(env.getString("contract_outstanding_balance"));
		env.putString("contract_outstanding_balance", String.format("%.2f",balance+5));
		return env.getString("contract_outstanding_balance");
	}
}
