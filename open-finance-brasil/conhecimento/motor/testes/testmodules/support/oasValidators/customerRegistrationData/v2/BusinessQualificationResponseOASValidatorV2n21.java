package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.customerRegistrationData.v2;

import net.openid.conformance.logging.ApiName;

@ApiName("Business Qualification V2.2.1")
public class BusinessQualificationResponseOASValidatorV2n21 extends AbstractBusinessQualificationResponseOASValidator {

	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/openBanking/customers/swagger-customers-2.2.1.yml";
	}
}
