package net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.fvp.enrollments;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.AddFAPIAuthDateToResourceEndpointRequest;
import net.openid.conformance.condition.client.AddFAPIInteractionIdToResourceEndpointRequest;
import net.openid.conformance.condition.client.AddIpV4FapiCustomerIpAddressToResourceEndpointRequest;
import net.openid.conformance.condition.client.CallProtectedResource;
import net.openid.conformance.condition.client.CheckForDateHeaderInResourceResponse;
import net.openid.conformance.condition.client.CheckForFAPIInteractionIdInResourceResponse;
import net.openid.conformance.condition.client.CreateEmptyResourceEndpointRequestHeaders;
import net.openid.conformance.condition.client.CreateRandomFAPIInteractionId;
import net.openid.conformance.condition.client.EnsureResourceResponseReturnedJsonContentType;
import net.openid.conformance.condition.client.SetConsentsScopeOnTokenEndpointRequest;
import net.openid.conformance.condition.client.SetPaymentsScopeOnTokenEndpointRequest;
import net.openid.conformance.openbanking_brasil.testmodules.account.PrepareUrlForAccountsRoot;
import net.openid.conformance.openbanking_brasil.testmodules.account.PrepareUrlForFetchingAccountBalances;
import net.openid.conformance.openbanking_brasil.testmodules.support.AccountSelector;
import net.openid.conformance.openbanking_brasil.testmodules.support.CallConsentEndpointWithBearerTokenAnyHttpMethod;
import net.openid.conformance.openbanking_brasil.testmodules.support.ClearContentTypeHeaderForResourceEndpointRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.ClearRequestObjectFromEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.EnsureOnlyOneAccountIdWasReturned;
import net.openid.conformance.openbanking_brasil.testmodules.support.PrepareToDeleteConsent;
import net.openid.conformance.openbanking_brasil.testmodules.support.PrepareToFetchConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.createRequestBody.CreatePatchEnrollmentsRequestBodyToRequestEntityClaims;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.prepareRejectionOrRevocationReasonForPatchRequest.PrepareRevocationReasonRevogadoManualmenteForPatchRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.prepareTo.PrepareToPatchEnrollments;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.PostEnrollmentsResourceSteps;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.consentRejectionValidation.EnsureConsentAspspRevoked;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetAccountsV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.ensureEnrollmentStatusWas.EnsureEnrollmentStatusWasAuthorised;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas200;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas401or403;
import net.openid.conformance.openbanking_brasil.testmodules.support.optimisedJourney.EnsureJourneyObjectIsPresent;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.RenewClientCredentialsAccessTokenSteps;
import net.openid.conformance.openbanking_brasil.testmodules.v2.payments.webhook.EnsureConsentStatusWasRejected;
import net.openid.conformance.sequence.ConditionSequence;

public abstract class AbstractFvpOptimisedJourneyEnrollmentsRevokedConsentPaymentsTestModule extends AbstractFvpOptimisedJourneyEnrollmentsPaymentTestModule {

	private boolean isAccountBalanceCall = false;

	@Override
	protected void requestProtectedResource() {
		saveAuthorizationCode();
		super.requestProtectedResource();
	}

	@Override
	protected void executeTestSteps() {
		super.executeTestSteps();
		performConsentRevocation();
		executePaymentFlow();
	}

	protected void performConsentRevocation() {
		makeRefreshTokenCall();
		performResourcesApiV3Polling();
		makeRefreshTokenCall();
		saveAuthorizationCode();
		call(new RenewClientCredentialsAccessTokenSteps(addTokenEndpointClientAuthentication,
			SetConsentsScopeOnTokenEndpointRequest.class, "consents_access_token"));
		call(new RenewClientCredentialsAccessTokenSteps(addTokenEndpointClientAuthentication,
			SetPaymentsScopeOnTokenEndpointRequest.class, "old_access_token"));
		env.mapKey("access_token", "authorization_code_access_token");
		callAndStopOnFailure(GetAccountsV2Endpoint.class);
		callAccountApiEndpoint("Call Accounts API");
		callAndContinueOnFailure(EnsureOnlyOneAccountIdWasReturned.class, Condition.ConditionResult.FAILURE);
		callAndStopOnFailure(AccountSelector.class);
		env.unmapKey("access_token");
		env.mapKey("access_token", "consents_access_token");
		deleteConsent();
		fetchConsentToCheckStatus("REJECTED", new EnsureConsentStatusWasRejected());
		callAndContinueOnFailure(EnsureConsentAspspRevoked.class, Condition.ConditionResult.FAILURE);
		callAndStopOnFailure(EnsureJourneyObjectIsPresent.class);
		getAndValidateEnrollmentsStatus(new EnsureEnrollmentStatusWasAuthorised(), "AUTHORISED");
		env.mapKey("consent_endpoint_response_full", "resource_endpoint_response_full");
		callAndStopOnFailure(EnsureJourneyObjectIsPresent.class);
		env.unmapKey("consent_endpoint_response_full");
		env.mapKey("access_token", "authorization_code_access_token");
		callAccountApiEndpoint("Call Accounts Balances API");
		userAuthorisationCodeAccessToken();
	}

	protected void deleteConsent() {
		eventLog.startBlock("Deleting consent");
		callAndContinueOnFailure(PrepareToFetchConsentRequest.class, Condition.ConditionResult.FAILURE);
		callAndContinueOnFailure(PrepareToDeleteConsent.class, Condition.ConditionResult.FAILURE);
		callAndStopOnFailure(CreateEmptyResourceEndpointRequestHeaders.class);
		callAndStopOnFailure(AddFAPIAuthDateToResourceEndpointRequest.class);
		callAndStopOnFailure(CreateRandomFAPIInteractionId.class);
		callAndStopOnFailure(AddFAPIInteractionIdToResourceEndpointRequest.class, "FAPI1-BASE-6.2.2-5");
		callAndContinueOnFailure(CallConsentEndpointWithBearerTokenAnyHttpMethod.class, Condition.ConditionResult.FAILURE);
		eventLog.endBlock();
	}

	@Override
	public void cleanup() {
		useClientCredentialsAccessToken();
		callAndStopOnFailure(PrepareRevocationReasonRevogadoManualmenteForPatchRequest.class);
		call(new PostEnrollmentsResourceSteps(
			new PrepareToPatchEnrollments(),
			CreatePatchEnrollmentsRequestBodyToRequestEntityClaims.class,
			true));
	}

	protected void callAccountApiEndpoint(String title) {
		callAndStopOnFailure(ClearRequestObjectFromEnvironment.class);
		callAndStopOnFailure(ClearContentTypeHeaderForResourceEndpointRequest.class);
		if (!isAccountBalanceCall) {
			callAndStopOnFailure(PrepareUrlForAccountsRoot.class);
			isAccountBalanceCall = true;
			runInBlock(title, () -> call(getPreCallProtectedResourceSequence()));
		} else {
			callAndStopOnFailure(PrepareUrlForFetchingAccountBalances.class);
			runInBlock(title, () -> call(getPreCallProtectedResourceSequence()
				.replace(EnsureResourceResponseCodeWas200.class,
					condition(EnsureResourceResponseCodeWas401or403.class))));
		}
	}

	protected ConditionSequence getPreCallProtectedResourceSequence() {
		return sequenceOf(
			condition(CreateEmptyResourceEndpointRequestHeaders.class),
			condition(AddFAPIAuthDateToResourceEndpointRequest.class),
			condition(AddIpV4FapiCustomerIpAddressToResourceEndpointRequest.class),
			condition(CreateRandomFAPIInteractionId.class),
			condition(AddFAPIInteractionIdToResourceEndpointRequest.class),
			condition(CallProtectedResource.class),
			condition(EnsureResourceResponseCodeWas200.class),
			condition(CheckForDateHeaderInResourceResponse.class),
			condition(CheckForFAPIInteractionIdInResourceResponse.class),
			condition(EnsureResourceResponseReturnedJsonContentType.class)
		);
	}
}
