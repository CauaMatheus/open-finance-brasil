package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n4;

import net.openid.conformance.logging.ApiName;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.AbstractGetConsentExtensionsOASValidator;

@ApiName("Get Consent Extensions V3-4")
public class GetConsentExtensionsOASValidatorV3n4 extends AbstractGetConsentExtensionsOASValidator {

	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/openBanking/consents/swagger-consents-3.4.0.yml";
	}
}
