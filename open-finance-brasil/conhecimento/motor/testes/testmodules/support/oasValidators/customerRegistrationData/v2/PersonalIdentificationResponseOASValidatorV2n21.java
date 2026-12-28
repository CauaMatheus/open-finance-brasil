package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.customerRegistrationData.v2;

import net.openid.conformance.logging.ApiName;

@ApiName("Natural Person Identity V2.2.1")
public class PersonalIdentificationResponseOASValidatorV2n21 extends AbstractPersonalIdentificationResponseOASValidator {

	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/openBanking/customers/swagger-customers-2.2.1.yml";
	}
}
