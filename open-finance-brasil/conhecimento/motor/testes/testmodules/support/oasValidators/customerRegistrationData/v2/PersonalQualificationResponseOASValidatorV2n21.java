package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.customerRegistrationData.v2;

import net.openid.conformance.logging.ApiName;

@ApiName("Natural Person Qualification V2.2.1")
public class PersonalQualificationResponseOASValidatorV2n21 extends AbstractPersonalQualificationResponseOASValidator {

	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/openBanking/customers/swagger-customers-2.2.1.yml";
	}
}
