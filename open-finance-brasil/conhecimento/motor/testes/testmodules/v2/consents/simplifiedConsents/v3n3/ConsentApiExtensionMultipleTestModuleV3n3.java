package net.openid.conformance.openbanking_brasil.testmodules.v2.consents.simplifiedConsents.v3n3;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n3.GetConsentExtensionsOASValidatorV3n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n3.GetConsentOASValidatorV3n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n3.PostConsentExtendsOASValidatorV3n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n3.PostConsentOASValidatorV3n3;
import net.openid.conformance.openbanking_brasil.testmodules.v2.consents.simplifiedConsents.AbstractConsentApiExtensionMultipleTestModule;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "consents_api_multiples-extensions_test-module_v3-3-1",
	displayName = "consents_api_multiples-extensions_test-module_v3-3",
	summary = """
		Ensure a consent can be extended multiple times

		- Call the POST Consents Endpoint with expirationDateTime as current time + 5 minutes
		- Expects 201 - Validate Response
		- Redirect the user to authorize the consent
		- Call the POST Token Endpoint Using the Authorization Code Grant
		- Expects 200 - Validate if the refresh token sent back is not JWT
		- Call the GET Consents
		- Expects 200 - Validate Response and check if the status is AUTHORISED
		- Call the POST Extends Endpoint with expirationDateTime as  D+90, and all required headers
		- Expects 201 - Validate Response
		- Call the POST Extends Endpoint with expirationDateTime as  D+180, and all required headers
		- Expects 201 - Validate Response
		- Call the POST Extends Endpoint without the expirationDateTime field
		- Expects 201 - Validate Response
		- Call the GET Extends Endpoint
		- Expects 200 - Validate Response, check if there are three items on the data object and that the expirationDateTime for them are as requested previously and if totalPages and totalRecords are being sent
		""",
	profile = OBBProfile.OBB_PROFILE,
	configurationFields = {
		"server.discoveryUrl",
		"client.client_id",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"directory.discoveryUrl",
		"resource.brazilCpf"
	}
)
@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"client.org_jwks", "resource.consentUrl","consent.productType"
})
public class ConsentApiExtensionMultipleTestModuleV3n3 extends AbstractConsentApiExtensionMultipleTestModule {

	@Override
	protected Class<? extends Condition> setGetConsentValidator() {
		return GetConsentOASValidatorV3n3.class;
	}

	@Override
	protected Class<? extends Condition> setConsentCreationValidation() {
		return PostConsentOASValidatorV3n3.class;
	}

	@Override
	protected Class<? extends Condition> setPostConsentExtensionValidator() {
		return PostConsentExtendsOASValidatorV3n3.class;
	}

	@Override
	protected Class<? extends Condition> setGetConsentExtensionValidator() {
		return GetConsentExtensionsOASValidatorV3n3.class;
	}
}
