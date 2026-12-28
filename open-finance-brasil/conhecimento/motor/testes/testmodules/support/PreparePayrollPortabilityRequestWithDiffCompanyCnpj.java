package net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.payroll.preparePortabilityRequest;

import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.AbstractPreparePortabilityRequest;
import net.openid.conformance.testmodule.Environment;

public class PreparePayrollPortabilityRequestWithDiffCompanyCnpj extends AbstractPreparePortabilityRequest {

	@Override
	protected String getCompanyCnpj(Environment env) {
		return "12345678901234";
	}

	@Override
	protected boolean isPayrollCreditPortability() {
		return true;
	}
}
