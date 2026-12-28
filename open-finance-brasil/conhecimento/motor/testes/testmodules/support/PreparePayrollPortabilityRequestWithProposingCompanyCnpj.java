package net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.payroll.preparePortabilityRequest;

import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.AbstractPreparePortabilityRequest;
import net.openid.conformance.testmodule.Environment;

public class PreparePayrollPortabilityRequestWithProposingCompanyCnpj extends AbstractPreparePortabilityRequest {

	@Override
	protected String getCompanyCnpj(Environment env) {
		String proposingCnpj = env.getString("proposingCompanyCnpj");
		if (proposingCnpj != null && !proposingCnpj.isEmpty()) {
			return proposingCnpj;
		}
		return super.getCompanyCnpj(env);
	}

	@Override
	protected boolean isPayrollCreditPortability() {
		return true;
	}
}
