package net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.payroll.preparePortabilityRequest;

import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.AbstractPreparePortabilityRequest;

public class PreparePayrollPortabilityRequestWithLongerTerm extends AbstractPreparePortabilityRequest {

	@Override
	protected Integer setProposedTotalNumberOfInstalments(Integer originalValue) {
			return originalValue + 5;
	}

	@Override
	protected boolean isPayrollCreditPortability() {
		return true;
	}
}
