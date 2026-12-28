package net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.payroll.preparePortabilityRequest;

import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.AbstractPreparePortabilityRequest;

public class PreparePayrollPortabilityRequest extends AbstractPreparePortabilityRequest {

	@Override
	protected boolean isPayrollCreditPortability() {
		return true;
	}
}

