package net.openid.conformance.openbanking_brasil.testmodules.v2.consents.simplifiedConsents.v3n3;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3.PostConsentExtendsOASValidatorV3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n3.GetConsentExtensionsOASValidatorV3n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n3.GetConsentOASValidatorV3n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n3.PostConsentExtendsOASValidatorV3n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n3.PostConsentOASValidatorV3n3;
import net.openid.conformance.openbanking_brasil.testmodules.v2.consents.simplifiedConsents.AbstractConsentApiExtensionConsentRejectedTestModule;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "consents_api_extension-invalid-status-rejected_test-module_v3-3-1",
	displayName = "consents_api_extension-invalid-status-rejected_test-module_v3-3",
	summary = """
		Ensure an extension cannot be done if consent is at REJECTED status

		- Call the POST Consents Endpoint with expirationDateTime as current time + 2 minutes
		- Expects 201 - Validate Response
		- Redirect the user to authorize the consent
		- Call the GET Consents
		- Expects 200 - Validate Response and check if the status is AUTHORISED
		- Set the Conformance Suite sleep for two minutes
		- Call the GET Consents
		- Expects 200 - Validate Response and check if the status is REJECTED, and reason is CONSENT_MAX_DATE_REACHED
		- Call the POST Extends Endpoint with expirationDateTime as  D+365, and all required headers
		- Expects 401, 403 or 422 ESTADO_CONSENTIMENTO_INVALIDO - If 422, validate Error Message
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
public class ConsentApiExtensionConsentRejectedTestModuleV3n3 extends AbstractConsentApiExtensionConsentRejectedTestModule {

	@Override
	protected Class<? extends Condition> setPostConsentExtensionValidator() {
		return PostConsentExtendsOASValidatorV3n3.class;
	}

	@Override
	protected Class<? extends Condition> setGetConsentExtensionValidator() {
		return GetConsentExtensionsOASValidatorV3n3.class;
	}

	@Override
	protected Class<? extends Condition> setConsentCreationValidation() {
		return PostConsentOASValidatorV3n3.class;
	}

	@Override
	protected Class<? extends Condition> setGetConsentValidator() {
		return GetConsentOASValidatorV3n3.class;
	}

	@Override
	public ConditionSequence getPostConsentExtensionSequence() {
		return super.getPostConsentExtensionSequence()
			.replace(PostConsentExtendsOASValidatorV3.class, condition(setPostConsentExtensionValidator()).skipIfStringMissing("422_status"));
	}
}
