package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n4;

import net.openid.conformance.logging.ApiName;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.AbstractPostConsentOASValidator;

@ApiName("Post Consent V3-4")
public class PostConsentOASValidatorV3n4 extends AbstractPostConsentOASValidator {

	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/openBanking/consents/swagger-consents-3.4.0.yml";
	}
}
