package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n4;

import net.openid.conformance.logging.ApiName;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.AbstractGetConsentOASValidator;

@ApiName("Get Consent V3-4")
public class GetConsentOASValidatorV3n4 extends AbstractGetConsentOASValidator {

	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/openBanking/consents/swagger-consents-3.4.0.yml";
	}
}
