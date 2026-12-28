package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.payroll;

import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;

public abstract class AbstractPayrollCreditPortabilityOASValidatorV1 extends OpenApiValidator {

	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/openBanking/creditPortability/payroll/swagger-payroll-credit-portability-1.0.0-rc.1.yml";
	}
}
