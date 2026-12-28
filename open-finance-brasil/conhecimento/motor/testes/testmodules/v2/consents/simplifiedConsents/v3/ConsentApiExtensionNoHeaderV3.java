package net.openid.conformance.openbanking_brasil.testmodules.v2.consents.simplifiedConsents.v3;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureConsentResponseCodeWas201;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3.GetConsentExtensionsOASValidatorV3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3.GetConsentOASValidatorV3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3.PostConsentExtendsOASValidatorV3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3.PostConsentOASValidatorV3;
import net.openid.conformance.openbanking_brasil.testmodules.v2.consents.simplifiedConsents.AbstractConsentApiExtensionNoHeader;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "consents_api_extension-security_test-module_v3",
	displayName = "consents_api_extension-security_test-module_v3",
	summary = """
		Ensure a consent cannot be extended if required header are not sent

		- Call the POST Consents Endpoint with expirationDateTime as current time + 5 minutes
		- Expects 201 - Validate Response
		- Redirect the user to authorize the consent
		- Call the POST Token Endpoint Using the Authorization Code Grant
		- Expects 201 - Validate if the refresh token sent back is not JWT
		- Call the GET Consents
		- Expects 200 - Validate Response and check if the status is AUTHORISED
		- Call the POST Extends Endpoint with expirationDateTime as  D+365, and do not send the x-fapi-customer-ip-address header
		- Expects 400 - Validate Error Message
		- Call the POST Extends Endpoint a Client Credentials Token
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
public class ConsentApiExtensionNoHeaderV3 extends AbstractConsentApiExtensionNoHeader {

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

	@Override
	public ConditionSequence getPostConsentExtensionSequence() {
		ConditionSequence postConsentExtensionSequence = super.getPostConsentExtensionSequence();
		if(isWithCustomerIpHeader){
			postConsentExtensionSequence
				.insertAfter(EnsureConsentResponseCodeWas201.class,condition(setPostConsentExtensionValidator()));
		}
		return postConsentExtensionSequence;
	}
}
