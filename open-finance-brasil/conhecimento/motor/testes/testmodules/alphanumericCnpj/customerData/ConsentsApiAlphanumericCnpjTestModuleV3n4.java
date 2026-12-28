package net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.customerData;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.AddFAPIAuthDateToResourceEndpointRequest;
import net.openid.conformance.condition.client.AddFAPIInteractionIdToResourceEndpointRequest;
import net.openid.conformance.condition.client.CreateEmptyResourceEndpointRequestHeaders;
import net.openid.conformance.condition.client.CreateRandomFAPIInteractionId;
import net.openid.conformance.condition.client.FAPIBrazilAddConsentIdToClientScope;
import net.openid.conformance.condition.client.FAPIBrazilAddExpirationToConsentRequest;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.specLoader.consents.BuildPostConsentExtendsRequest;
import net.openid.conformance.openbanking_brasil.specLoader.consents.BuildPostConsentsRequest;
import net.openid.conformance.openbanking_brasil.specLoader.consents.CopyBuiltRequestBodyToConsentEndpointRequest;
import net.openid.conformance.openbanking_brasil.specLoader.consents.LoadConsentsV3n4SpecInEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.AbstractAlphanumericCnpjTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.CallConsentEndpointWithBearerTokenAnyHttpMethod;
import net.openid.conformance.openbanking_brasil.testmodules.support.EnsureConfiguredBrazilCnpjIsAlphanumeric;
import net.openid.conformance.openbanking_brasil.testmodules.support.ExtractConsentIdFromResourceEndpointResponseFull;
import net.openid.conformance.openbanking_brasil.testmodules.support.LoadOldAccessToken;
import net.openid.conformance.openbanking_brasil.testmodules.support.PrepareToFetchConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.PrepareToPostConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.SaveAccessToken;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.SeedSemanticDocumentsForConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.ensureConsentStatusWas.EnsureConsentWasAuthorised;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.simplifiedConsents.AddCustomerUserAgentHeader;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.simplifiedConsents.AddDummyCustomerIpAddress;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.simplifiedConsents.CallConsentExtensionEndpointWithBearerTokenAnyMethod;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.simplifiedConsents.CreateExtensionRequestTimeDayPlus365;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.simplifiedConsents.PrepareToPostConsentExtension;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureConsentResponseCodeWas201;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas200;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n4.GetConsentOASValidatorV3n4;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n4.PostConsentExtendsOASValidatorV3n4;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n4.PostConsentOASValidatorV3n4;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFCategoryEnum;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.PermissionsEnum;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

import java.util.stream.Collectors;

@PublishTestModule(
	testName = "consents_api_alphanumeric_cnpj_test-module_v3-4-0",
	displayName = "consents_api_alphanumeric_cnpj_test-module_v3-4-0",
	summary = """
		Using a Software Statement from Open Finance Brasil - CNPJ Test org, register a new client on the target authorization server and perform an authorization flow. Note that this test overrides the 'alias' value in the configuration, so you may see your test being interrupted if other users are testing.

		The account holder must be a legal entity (PJ) with an alphanumeric CNPJ containing both letters and numbers.

		- Check that the brazilCnpj in the test configuration is an alphanumeric CNPJ: 12 characters that are digits or uppercase letters, with at least one letter, followed by 2 numeric check digits. Stop the test if it is missing, has numbers only or does not follow this pattern
		- Perform a DCR on the provided authorization server
		- Expect a successful registration granting the requested scopes
		- Call POST /consents with the CNPJ configured in businessEntity and a determinate expirationDateTime
		- Expect status 201
		- Save the generated consentId
		- Validate response
		- Redirect the user to authorize the consent
		- Call GET /consents/{consentId} with the saved consentId
		- Expect status 200
		- Validate the response and check if the status is AUTHORISED
		- Call POST /consents/{consentId}/extends with the saved consentId, extending the consent to a later determinate expiration date
		- Expect status 201
		- Validate response
		- Delete the registered client
		""",
	profile = OBBProfile.OBB_PROFIlE_PHASE2_VERSION3,
	configurationFields = {
		"server.discoveryUrl"
	}
)
@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"client.org_jwks",
	"resource.brazilPixPayment",
	"directory.client_id"
})
public class ConsentsApiAlphanumericCnpjTestModuleV3n4 extends AbstractAlphanumericCnpjTestModule {

	@Override
	protected void configureClient() {
		callAndStopOnFailure(EnsureConfiguredBrazilCnpjIsAlphanumeric.class);
		super.configureClient();
	}

	@Override
	protected String getModuleScope() {
		return "openid consents";
	}

	@Override
	protected void performAuthorizationFlow() {
		performClientCredentialsGrant();

		runInBlock("Validate POST /consents API response", () -> {
			env.putString(BuildPostConsentsRequest.CONSENT_PERMISSIONS_ENV_KEY,
				OPFCategoryEnum.ALL_BUSINESS_PHASE2.getPermissions().stream()
					.map(PermissionsEnum::getPermission)
					.sorted()
					.collect(Collectors.joining(" ")));
			callAndStopOnFailure(SeedSemanticDocumentsForConsentRequest.class);
			callAndStopOnFailure(LoadConsentsV3n4SpecInEnvironment.class);
			callAndStopOnFailure(BuildPostConsentsRequest.class);
			callAndStopOnFailure(CopyBuiltRequestBodyToConsentEndpointRequest.class);
			callAndStopOnFailure(FAPIBrazilAddExpirationToConsentRequest.class);
			callAndStopOnFailure(PrepareToPostConsentRequest.class);
			callAndStopOnFailure(CreateEmptyResourceEndpointRequestHeaders.class);
			callAndStopOnFailure(AddFAPIAuthDateToResourceEndpointRequest.class);
			callAndStopOnFailure(CreateRandomFAPIInteractionId.class);
			callAndStopOnFailure(AddFAPIInteractionIdToResourceEndpointRequest.class);
			callAndContinueOnFailure(CallConsentEndpointWithBearerTokenAnyHttpMethod.class, Condition.ConditionResult.FAILURE);
			callAndContinueOnFailure(EnsureConsentResponseCodeWas201.class, Condition.ConditionResult.FAILURE);
			env.putObject("resource_endpoint_response_full", env.getObject("consent_endpoint_response_full"));
			callAndContinueOnFailure(ExtractConsentIdFromResourceEndpointResponseFull.class, Condition.ConditionResult.FAILURE);
			callAndContinueOnFailure(PostConsentOASValidatorV3n4.class, Condition.ConditionResult.FAILURE);
			callAndStopOnFailure(FAPIBrazilAddConsentIdToClientScope.class);
		});

		performRedirectToAuthorize();
	}

	@Override
	protected void runTests() {
		runInBlock("Validate GET /consents/{consentId} response — status AUTHORISED", () -> {
			callAndStopOnFailure(SaveAccessToken.class);
			performClientCredentialsGrant();
			callAndStopOnFailure(PrepareToFetchConsentRequest.class);
			callAndStopOnFailure(CreateEmptyResourceEndpointRequestHeaders.class);
			callAndStopOnFailure(AddFAPIAuthDateToResourceEndpointRequest.class);
			callAndStopOnFailure(CreateRandomFAPIInteractionId.class);
			callAndStopOnFailure(AddFAPIInteractionIdToResourceEndpointRequest.class);
			callAndContinueOnFailure(CallConsentEndpointWithBearerTokenAnyHttpMethod.class, Condition.ConditionResult.FAILURE);
			env.putObject("resource_endpoint_response_full", env.getObject("consent_endpoint_response_full"));
			callAndContinueOnFailure(EnsureResourceResponseCodeWas200.class, Condition.ConditionResult.FAILURE);
			callAndContinueOnFailure(GetConsentOASValidatorV3n4.class, Condition.ConditionResult.FAILURE);
			callAndContinueOnFailure(EnsureConsentWasAuthorised.class, Condition.ConditionResult.FAILURE);
			callAndStopOnFailure(LoadOldAccessToken.class);
		});

		runInBlock("Validate POST /consents/{consentId}/extends API response", () -> {
			callAndStopOnFailure(PrepareToPostConsentExtension.class);
			callAndStopOnFailure(CreateExtensionRequestTimeDayPlus365.class);
			callAndStopOnFailure(BuildPostConsentExtendsRequest.class);
			callAndStopOnFailure(CopyBuiltRequestBodyToConsentEndpointRequest.class);
			callAndStopOnFailure(AddDummyCustomerIpAddress.class);
			callAndStopOnFailure(AddCustomerUserAgentHeader.class);
			callAndStopOnFailure(CreateRandomFAPIInteractionId.class);
			callAndStopOnFailure(AddFAPIInteractionIdToResourceEndpointRequest.class, "FAPI1-BASE-6.2.2-5");
			callAndContinueOnFailure(CallConsentExtensionEndpointWithBearerTokenAnyMethod.class, Condition.ConditionResult.FAILURE);
			env.putObject("resource_endpoint_response_full", env.getObject("consent_endpoint_response_full"));
			callAndContinueOnFailure(EnsureConsentResponseCodeWas201.class, Condition.ConditionResult.FAILURE);
			callAndContinueOnFailure(PostConsentExtendsOASValidatorV3n4.class, Condition.ConditionResult.FAILURE);
		});
	}
}
