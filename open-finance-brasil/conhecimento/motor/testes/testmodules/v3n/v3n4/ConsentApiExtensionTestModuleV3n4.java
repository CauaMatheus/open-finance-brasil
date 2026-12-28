package net.openid.conformance.openbanking_brasil.testmodules.v3n.v3n4;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.AddFAPIAuthDateToResourceEndpointRequest;
import net.openid.conformance.condition.client.AddFAPIInteractionIdToResourceEndpointRequest;
import net.openid.conformance.condition.client.CreateRandomFAPIInteractionId;
import net.openid.conformance.condition.client.ExtractConsentIdFromConsentEndpointResponse;
import net.openid.conformance.condition.client.FAPIBrazilAddExpirationToConsentRequest;
import net.openid.conformance.condition.client.FAPIBrazilOpenBankingCreateConsentRequest;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.SaveConsentsAccessToken;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.validateVersionHeader.AbstractValidateVersionHeader;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.validateVersionHeader.ValidateVersionHeader3d4d0;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n4.GetConsentExtensionsOASValidatorV3n4;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n4.GetConsentOASValidatorV3n4;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n4.PostConsentExtendsOASValidatorV3n4;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n4.PostConsentOASValidatorV3n4;
import net.openid.conformance.openbanking_brasil.testmodules.v2.consents.simplifiedConsents.AbstractConsentApiExtensionTestModule;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.sequence.client.OpenBankingBrazilPreAuthorizationSteps;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "consents_api_extension-core_test-module_v3-4-0",
	displayName = "consents_api_extension-core_test-module",
	summary = """
		Ensure a consent can be extended after it is created

		- Call the POST Consents Endpoint with expirationDateTime as current time + 5 minutes
		- Expects 201 - Validate Response - Validate the presence of the x-v header with version 3.4.0
		- Redirect the user to authorize the consent
		- Call the POST Token Endpoint Using the Authorization Code Grant
		- Expects 200 - Validate if the refresh token sent back is not JWT
		- Call the GET Consents
		- Expects 200 - Validate Response and check if the status is AUTHORISED - Validate the presence of the x-v header with version 3.4.0
		- Call the POST Extends Endpoint with expirationDateTime as  D+365, and all required headers
		- Expects 201 - Validate Response and check if statusUpdateDateTime is after the POST Extends request, and if expirationDateTime has been updated to the same expirationDateTime sent on the request - Validate the presence of the x-v header with version 3.4.0
		- Call the GET Extends Endpoint
		- Expects 200 - Validate Response, check if there is only one item on the data object  and that the expirationDateTime is as requested previously and if totalPages and totalRecords are being sent - Validate the presence of the x-v header with version 3.4.0
		- Call the GET Consents Endpoint
		- Expects 200 - Validate if the expirationDateTime is equal to D+365 - Validate the presence of the x-v header with version 3.4.0
		- Set the Test to wait for 120 seconds
		- Call the GET Resources Endpoint with the initially obtained Refresh Token
		- Expects 200
		- Calls the DELETE Consents API. Calls the Consents API with the initially authorized Consent
		- Expects a 204 - Validate the presence of the x-v header with version 3.4.0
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
public class ConsentApiExtensionTestModuleV3n4 extends AbstractConsentApiExtensionTestModule {

	@Override
	protected Class<? extends Condition> setGetConsentValidator() {
		return GetConsentOASValidatorV3n4.class;
	}

	@Override
	protected Class<? extends Condition> setConsentCreationValidation() {
		return PostConsentOASValidatorV3n4.class;
	}

	@Override
	protected Class<? extends Condition> setPostConsentExtensionValidator() {
		return PostConsentExtendsOASValidatorV3n4.class;
	}

	@Override
	protected Class<? extends Condition> setGetConsentExtensionValidator() {
		return GetConsentExtensionsOASValidatorV3n4.class;
	}

	@Override
	protected boolean isNewerVersion() {
		return true;
	}

	@Override
	protected void requestProtectedResource() {
		super.requestProtectedResource();
		callDeleteConsents();
	}

	@Override
	protected ConditionSequence createOBBPreauthSteps() {
		env.mapKey("access_token", "client_credentials_token");
		OpenBankingBrazilPreAuthorizationSteps steps = (OpenBankingBrazilPreAuthorizationSteps) new OpenBankingBrazilPreAuthorizationSteps(false, false, addTokenEndpointClientAuthentication, false, false, false, false)
			.replace(FAPIBrazilOpenBankingCreateConsentRequest.class, condition(buildConsentRequestBody()).onFail(Condition.ConditionResult.FAILURE))
			.replace(FAPIBrazilAddExpirationToConsentRequest.class, condition(setConsentExpirationTime()).onFail(Condition.ConditionResult.FAILURE))
			.insertBefore(ExtractConsentIdFromConsentEndpointResponse.class, exec().mapKey("resource_endpoint_response", "consent_endpoint_response"))
			.insertBefore(ExtractConsentIdFromConsentEndpointResponse.class, condition(setConsentCreationValidation()).onFail(Condition.ConditionResult.FAILURE).dontStopOnFailure())
			.insertBefore(ExtractConsentIdFromConsentEndpointResponse.class, exec().unmapKey("resource_endpoint_response"))
			.insertBefore(ExtractConsentIdFromConsentEndpointResponse.class, condition(ValidateVersionHeader3d4d0.class).dontStopOnFailure().onFail(Condition.ConditionResult.FAILURE))
			.insertAfter(ExtractConsentIdFromConsentEndpointResponse.class, condition(SaveConsentsAccessToken.class))
			.insertAfter(AddFAPIAuthDateToResourceEndpointRequest.class, sequenceOf(condition(CreateRandomFAPIInteractionId.class), condition(AddFAPIInteractionIdToResourceEndpointRequest.class)));
		return steps;
	}

	@Override
	protected AbstractValidateVersionHeader validateVersionHeaderCondition() {
		return new ValidateVersionHeader3d4d0();
	}

	@Override
	public void callGetConsentEndpoint() {
		super.callGetConsentEndpoint();
		validateVersionHeader();
	}
}
