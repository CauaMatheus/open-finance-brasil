package net.openid.conformance.openbanking_brasil.testmodules.v2.consents.simplifiedConsents.v3n;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n2.GetConsentExtensionsOASValidatorV3n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n2.GetConsentOASValidatorV3n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n2.PostConsentExtendsOASValidatorV3n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n2.PostConsentOASValidatorV3n2;
import net.openid.conformance.openbanking_brasil.testmodules.v2.consents.simplifiedConsents.AbstractConsentApiExtensionMultipleCondTestModule;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "consents_api_multiple-consents-extension-cond_test-module_v3-2",
	displayName = "consents_api_multiple-consents-extension-cond_test-module_v3-2",
	summary = """
		"Ensure a joint account cannot have consents extensions done. This test will only be executed if the field  Consent - Logged User CPF - Multiple Consents or  Consent - Business Entity CNPJ - Multiple Consents  is presented, otherwise it will be SKIPPED.

		- Check if the fields Consent - Logged User CPF - Multiple Consents or  Consent - Business Entity CNPJ - Multiple Consents are present. If it is not the test should be SKIPPED, otherwise it will run other steps
		- Call the POST Consents Endpoint with expirationDateTime as current time + 5 minutes
		- Expects 201 - Validate Response
		- Redirect the user to authorize the consent
		- Call the POST Token Endpoint Using the Authorization Code Grant
		- Expects 201 - Validate if the refresh token sent back is not JWT
		- Call the GET Consents
		- Expects 200 - Validate Response and check if the status is AUTHORISED
		- Call the POST Extends Endpoint with expirationDateTime as  D+365, and all required headers
		- Expects 422 DEPENDE_MULTIPLA_ALCADA - Validate Error Message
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
		"conditionalResources.brazilCpfJointAccount",
		"conditionalResources.brazilCnpjJointAccount",
		"resource.brazilCpf"
	}
)

@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"client.org_jwks", "resource.consentUrl","consent.productType"
})
public class ConsentApiExtensionMultipleCondTestModuleV3n extends AbstractConsentApiExtensionMultipleCondTestModule {

	@Override
	protected Class<? extends Condition> setGetConsentValidator() {
		return GetConsentOASValidatorV3n2.class;
	}

	@Override
	protected Class<? extends Condition> setConsentCreationValidation() {
		return PostConsentOASValidatorV3n2.class;
	}

	@Override
	protected Class<? extends Condition> setPostConsentExtensionValidator() {
		return PostConsentExtendsOASValidatorV3n2.class;
	}

	@Override
	protected Class<? extends Condition> setGetConsentExtensionValidator() {
		return GetConsentExtensionsOASValidatorV3n2.class;
	}

}
