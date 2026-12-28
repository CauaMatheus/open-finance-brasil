package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n3;

import net.openid.conformance.logging.ApiName;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.AbstractGetConsentOASValidator;

@ApiName("Get Consent V3-3-1")
public class GetConsentOASValidatorV3n3 extends AbstractGetConsentOASValidator {
	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/openBanking/consents/swagger-consents-3.3.1.yml";
	}
}
