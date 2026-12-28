package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2;

import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2.AbstractRecurringConsentOASValidatorV2;

public abstract class AbstractRecurringConsentOASValidatorV2n2 extends AbstractRecurringConsentOASValidatorV2 {

	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/openBanking/automatic-payments/swagger-automatic-payments-2.2.1.yml";
	}
}

