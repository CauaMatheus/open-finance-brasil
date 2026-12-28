package net.openid.conformance.openbanking_brasil.testmodules.v2.consents.simplifiedConsents.v3;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3.GetConsentOASValidatorV3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3.PostConsentOASValidatorV3;
import net.openid.conformance.openbanking_brasil.testmodules.v2.consents.simplifiedConsents.AbstractConsentApiExtensionInvalidStatusTestModule;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "consents_api_extension-invalid-status_test-module_v3",
	displayName = "consents_api_extension-invalid-status_test-module_v3",
	summary = """
		Ensure an extension cannot be done if consent is at AWAITING_AUTHORISATION status

		- Call the POST Consents Endpoint with expirationDateTime as current time + 5 minutes
		- Expects 201 - Validate Response
		- Call the GET Consents
		- Expects 200 - Validate Response and check if the status is AWAITING_AUTHORISATION
		- Call the POST Extends Endpoint with expirationDateTime as  D+365, and all required headers
		- Expects 401 or 403 - Validate Error Message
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
public class ConsentApiExtensionInvalidStatusTestModuleV3 extends AbstractConsentApiExtensionInvalidStatusTestModule {

	@Override
	protected Class<? extends Condition> validatePostConsentResponse() {
		return PostConsentOASValidatorV3.class;
	}

	@Override
	protected Class<? extends Condition> validateGetConsentEndpointResponse() {
		return GetConsentOASValidatorV3.class;
	}





}
