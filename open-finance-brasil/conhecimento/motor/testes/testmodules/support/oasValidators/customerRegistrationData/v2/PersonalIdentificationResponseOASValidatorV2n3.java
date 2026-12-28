package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.customerRegistrationData.v2;

import net.openid.conformance.logging.ApiName;

@ApiName("Natural Person Identity V2.3.0")
public class PersonalIdentificationResponseOASValidatorV2n3 extends AbstractPersonalIdentificationResponseOASValidator {

	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/openBanking/customers/swagger-customers-2.3.0.yml";
	}
}
