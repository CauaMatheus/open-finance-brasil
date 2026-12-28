package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1;

import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;

public abstract class AbstractCreditPortabilityOASValidatorV1n1 extends OpenApiValidator {

	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/openBanking/creditPortability/swagger-credit-portability-1.1.0.yml";
	}
}
