package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n4;

import net.openid.conformance.logging.ApiName;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.AbstractPostConsentExtendsOASValidator;

@ApiName("Post Consent Extends V3-4")
public class PostConsentExtendsOASValidatorV3n4 extends AbstractPostConsentExtendsOASValidator {

	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/openBanking/consents/swagger-consents-3.4.0.yml";
	}
}
