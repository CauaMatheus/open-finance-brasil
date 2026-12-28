package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.customerRegistrationData.v2;

import net.openid.conformance.logging.ApiName;

@ApiName("Business Identification V2.3.0")
public class BusinessIdentificationResponseOASValidatorV2n3 extends AbstractBusinessIdentificationOASValidator {

	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/openBanking/customers/swagger-customers-2.3.0.yml";
	}
}
