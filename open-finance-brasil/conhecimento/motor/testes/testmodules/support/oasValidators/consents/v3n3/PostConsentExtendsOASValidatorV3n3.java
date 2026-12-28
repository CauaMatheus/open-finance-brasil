package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n3;

import net.openid.conformance.logging.ApiName;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.AbstractPostConsentExtendsOASValidator;

@ApiName("Post Consent Extends V3-3-1")
public class PostConsentExtendsOASValidatorV3n3 extends AbstractPostConsentExtendsOASValidator {
	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/openBanking/consents/swagger-consents-3.3.1.yml";
	}


}
