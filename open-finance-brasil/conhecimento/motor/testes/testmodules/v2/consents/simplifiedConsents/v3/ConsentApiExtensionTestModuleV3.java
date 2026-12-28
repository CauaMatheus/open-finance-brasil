package net.openid.conformance.openbanking_brasil.testmodules.v2.consents.simplifiedConsents.v3;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3.GetConsentExtensionsOASValidatorV3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3.GetConsentOASValidatorV3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3.PostConsentExtendsOASValidatorV3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3.PostConsentOASValidatorV3;
import net.openid.conformance.openbanking_brasil.testmodules.v2.consents.simplifiedConsents.AbstractConsentApiExtensionTestModule;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "consents_api_extension-core_test-module_v3",
	displayName = "consents_api_extension-core_test-module_v3",
	summary = """
		Ensure a consent can be extended after it is created

		- Call the POST Consents Endpoint with expirationDateTime as current time + 5 minutes
		- Expects 201 - Validate Response
		- Redirect the user to authorize the consent
		- Call the POST Token Endpoint Using the Authorization Code Grant
		- Expects 201 - Validate if the refresh token sent back is not JWT
		- Call the GET Consents
		- Expects 200 - Validate Response and check if the status is AUTHORISED
		- Call the POST Extends Endpoint with expirationDateTime as  D+365, and all required headers
		- Expects 201 - Validate Response and check if statusUpdateDateTime is after the POSt Extends request, and if expirationDateTime has been updated to the same expirationDateTime sent on the request
		- Call the GET Extends Endpoint
		- Expects 200 - Validate Response, check if there is only one item on the data object  and that the expirationDateTime is as requested previously and if totalPages and totalRecords are being sent
		- Call the GET Consents Endpoint
		- Expects 200 - Validate if the expirationDateTime is equal to D+365
		- Set the Test to wait for 120 seconds
		- Call the GET Resources Endpoint with the initally obtained Refresh Token
		- Expects 200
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
public class ConsentApiExtensionTestModuleV3 extends AbstractConsentApiExtensionTestModule {

	@Override
	protected Class<? extends Condition> setGetConsentValidator() {
		return GetConsentOASValidatorV3.class;
	}

	@Override
	protected Class<? extends Condition> setConsentCreationValidation() {
		return PostConsentOASValidatorV3.class;
	}

	@Override
	protected Class<? extends Condition> setPostConsentExtensionValidator() {
		return PostConsentExtendsOASValidatorV3.class;
	}

	@Override
	protected Class<? extends Condition> setGetConsentExtensionValidator() {
		return GetConsentExtensionsOASValidatorV3.class;
	}

}
