package net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.abstractModule;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.AddFAPIAuthDateToResourceEndpointRequest;
import net.openid.conformance.condition.client.AddFAPIInteractionIdToResourceEndpointRequest;
import net.openid.conformance.condition.client.ClearAcceptHeaderForResourceEndpointRequest;
import net.openid.conformance.condition.client.CreateEmptyResourceEndpointRequestHeaders;
import net.openid.conformance.condition.client.CreateRandomFAPIInteractionId;
import net.openid.conformance.condition.client.FAPIBrazilAddExpirationToConsentRequest;
import net.openid.conformance.condition.client.FAPIBrazilOpenBankingCreateConsentRequest;
import net.openid.conformance.condition.client.SetProtectedResourceUrlToSingleResourceEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.abstractModule.AbstractCompleteEnrollmentsApiEnrollmentTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.CallConsentEndpointWithBearerTokenAnyHttpMethod;
import net.openid.conformance.openbanking_brasil.testmodules.support.ClearContentTypeHeaderForResourceEndpointRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.ClearRequestObjectFromEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.EnsureOnlyOneResourceIdWithStatusAvailable;
import net.openid.conformance.openbanking_brasil.testmodules.support.EnsureResponseDoesNotHaveLinks;
import net.openid.conformance.openbanking_brasil.testmodules.support.PrepareToFetchConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.SaveAccessToken;
import net.openid.conformance.openbanking_brasil.testmodules.support.SaveConsentsAccessToken;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetAccountsV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetEnrollmentsV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.v3.GetConsentV3Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.v3.GetResourcesV3Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.ExtractFidoRegistrationOptionsChallenge;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.ExtractUserIdFromFidoRegistrationOptionsResponse;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.FAPIBrazilAddEnrollmentIdToClientScope;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.SignEnrollmentsRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.editRequestBody.EditEnrollmentsRequestBodyToAddEnrollmentNameVinculoJSR;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.ensureEnrollmentStatusWas.AbstractEnsureEnrollmentStatusWas;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.ensureEnrollmentStatusWas.EnsureEnrollmentStatusWasAwaitingRiskSignals;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureConsentResponseCodeWas200;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas200;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas200or202;
import net.openid.conformance.openbanking_brasil.testmodules.support.optimisedJourney.AddJourneyIsLinkedToConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.optimisedJourney.AddJourneyObjectToConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.optimisedJourney.AddPaymentsToClientScope;
import net.openid.conformance.openbanking_brasil.testmodules.support.optimisedJourney.EnsureJourneyObjectIsPresent;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentConsentStatus.AbstractEnsurePaymentConsentStatusWas;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentConsentStatus.EnsurePaymentConsentStatusWasAuthorised;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.ScopesAndPermissionsBuilder;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFPermissionsEnum;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFScopesEnum;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.PostEnrollmentsSteps;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.ResourceApiV2PollingSteps;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.sequence.client.OpenBankingBrazilPreAuthorizationSteps;
import net.openid.conformance.testmodule.TestFailureException;
import org.springframework.http.HttpStatus;

import java.util.Optional;

/**
 * This Abstract Class performs the following test steps:
 * • Creates a Consent with the complete set of the accounts permission group ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ"), and set isLinked to true.
 * • Expect 201 response — Retrieve consentId.
 * • GET a SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
 * • Call the POST enrollments endpoint sending the enrollmentName as "Vinculo JSR" and sending journey.isLinked as True and linkId containing data-consent Id (URN)
 * • Expect a 201 response — Check if the status is "AWAITING_RISK_SIGNALS"
 * • Call the POST Risk Signals endpoint sending the appropriate signals
 * • Expect a 204 response
 * • Call the GET enrollments endpoint
 * • Expect a 200 response — Check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
 * • Call PAR endpoint including consentId and enrollmentId
 * • Expect 201 — Retrieve request_uri
 * • Redirect the user to authorize the Consent using the provided request_uri
 * • Expect a Successful authorization with an authorization code created
 * • Call GET /enrollments/{enrollmentId}.
 * • Expect 200 — Ensure status is AWAITING_ENROLLMENT, the journey.isLinked is set to True and journey.linkId contains data-consent Id (URN)
 * • Call the POST fido-registration-options endpoint
 * • Expect a 201 response — Extract the challenge
 * • Create the FIDO Credentials and create the attestationObject
 * • Call the POST fido-registration endpoint, sending the compliant attestationObject, with the origin extracted on the SSA at the ClientDataJson.origin
 * • Expect a 204 response
 * • Call the GET enrollments endpoint
 * • Expect a 200 response — Check if the status is "AUTHORISED"
 * • Call the GET /consents endpoint.
 * • Expect 200 — Ensure status is AUTHORISED, the journey.isLinked is set to True and journey.linkId contains enrollment Id (URN)
 */

public class AbstractOptimisedJourneyEnrollmentsCoreTestModule extends AbstractCompleteEnrollmentsApiEnrollmentTestModule {

	@Override
	protected ConditionSequence getConsentAndResourceEndpointSequence() {
		return sequenceOf(condition(GetConsentV3Endpoint.class),
			condition(GetEnrollmentsV2Endpoint.class),
			condition(GetAccountsV2Endpoint.class)
		);
	}

	@Override
	protected Class<? extends Condition> addPaymentConsentRequestBodyToConfig() {
		return FAPIBrazilOpenBankingCreateConsentRequest.class;
	}

	@Override
	protected void performPreAuthorizationSteps() {
		ScopesAndPermissionsBuilder scopesAndPermissionsBuilder = new ScopesAndPermissionsBuilder(env,eventLog);
		scopesAndPermissionsBuilder.addPermissions(
				OPFPermissionsEnum.ACCOUNTS_READ,
				OPFPermissionsEnum.ACCOUNTS_BALANCES_READ,
				OPFPermissionsEnum.RESOURCES_READ,
				OPFPermissionsEnum.ACCOUNTS_OVERDRAFT_LIMITS_READ)
			.addScopes(
				OPFScopesEnum.ACCOUNTS,
				OPFScopesEnum.RESOURCES,
				OPFScopesEnum.OPEN_ID)
			.build();
		call(createOBBPreauthSteps().insertAfter(FAPIBrazilAddExpirationToConsentRequest.class,
			condition(AddJourneyIsLinkedToConsentRequest.class)));
		env.putString("data_consent_id",env.getString("consent_id"));
		callAndStopOnFailure(SaveConsentsAccessToken.class);
		super.performPreAuthorizationSteps();
	}

	@Override
	protected ConditionSequence createOBBPreauthSteps() {
		return new OpenBankingBrazilPreAuthorizationSteps(isSecondClient(), false, addTokenEndpointClientAuthentication, false, false, false, false);
	}

	@Override
	protected PostEnrollmentsSteps createPostEnrollmentsSteps() {
		return (PostEnrollmentsSteps) super.createPostEnrollmentsSteps()
			.insertBefore(SignEnrollmentsRequest.class, sequenceOf(
				condition(EditEnrollmentsRequestBodyToAddEnrollmentNameVinculoJSR.class),
				condition(AddJourneyObjectToConsentRequest.class)))
			.insertAfter(FAPIBrazilAddEnrollmentIdToClientScope.class, condition(AddPaymentsToClientScope.class));
	}

	@Override
	protected void postAndValidateEnrollments() {
		env.mapKey("consent_endpoint_request", "resource_request_entity_claims");
		createPostEnrollments();
		env.unmapKey("consent_endpoint_request");
		callAndStopOnFailure(SaveAccessToken.class);
		runInBlock("Validate enrollments response", () ->
			callAndContinueOnFailure(EnsureEnrollmentStatusWasAwaitingRiskSignals.class, Condition.ConditionResult.FAILURE));
	}

	@Override
	protected void checkStatusAfterAuthorization() {
		super.checkStatusAfterAuthorization();
		env.mapKey("consent_endpoint_response_full","resource_endpoint_response_full");
		callAndContinueOnFailure(EnsureJourneyObjectIsPresent.class, Condition.ConditionResult.FAILURE);
		env.unmapKey("consent_endpoint_response_full");
	}

	@Override
	protected void postAndValidateFidoRegistrationOptions() {
		userAuthorisationCodeAccessToken();
		runInBlock("Post fido-registration-options - Expects 201", () -> {
			call(createPostFidoRegistrationOptionsSteps());
		});
		runInBlock("Validate fido-registration-options response", () -> {
			callAndContinueOnFailure(EnsureResponseDoesNotHaveLinks.class, Condition.ConditionResult.FAILURE);
			callAndStopOnFailure(ExtractFidoRegistrationOptionsChallenge.class);
			callAndStopOnFailure(ExtractUserIdFromFidoRegistrationOptionsResponse.class);
		});
	}

	@Override
	protected void executeTestSteps() {
		env.mapKey("access_token", "consents_access_token");
		fetchConsentToCheckStatus("AUTHORISED", new EnsurePaymentConsentStatusWasAuthorised());
		callAndStopOnFailure(EnsureJourneyObjectIsPresent.class);
		env.unmapKey("access_token");
	}

	@Override
	protected void getAndValidateEnrollmentsStatus(AbstractEnsureEnrollmentStatusWas ensureEnrollmentStatusWas, String statusName) {
		runInBlock("Get enrollment - Expects 200 " + statusName, () -> {
			fetchEnrollmentToCheckStatus(ensureEnrollmentStatusWas);
			callAndContinueOnFailure(EnsureResourceResponseCodeWas200.class, Condition.ConditionResult.FAILURE);
		});
	}

	protected void fetchConsentToCheckStatus(String status, AbstractEnsurePaymentConsentStatusWas statusCondition) {
		runInBlock(String.format("Checking the created consent - Expecting %s status", status), () -> {
			callAndStopOnFailure(CreateEmptyResourceEndpointRequestHeaders.class);
			callAndStopOnFailure(AddFAPIAuthDateToResourceEndpointRequest.class);
			callAndStopOnFailure(CreateRandomFAPIInteractionId.class);
			callAndStopOnFailure(AddFAPIInteractionIdToResourceEndpointRequest.class, "FAPI1-BASE-6.2.2-5");
			callAndStopOnFailure(ClearAcceptHeaderForResourceEndpointRequest.class);
			callAndStopOnFailure(PrepareToFetchConsentRequest.class);
			callAndStopOnFailure(CreateRandomFAPIInteractionId.class);
			callAndStopOnFailure(AddFAPIInteractionIdToResourceEndpointRequest.class, "FAPI1-BASE-6.2.2-5");
			callAndContinueOnFailure(CallConsentEndpointWithBearerTokenAnyHttpMethod.class, Condition.ConditionResult.FAILURE);
			callAndStopOnFailure(EnsureConsentResponseCodeWas200.class);
			callAndContinueOnFailure(statusCondition.getClass(), Condition.ConditionResult.FAILURE);
		});
	}

	protected void performResourcesApiV3Polling() {
		eventLog.startBlock("Call the GET /resources endpoint");
		callAndStopOnFailure(ClearRequestObjectFromEnvironment.class);
		callAndStopOnFailure(ClearContentTypeHeaderForResourceEndpointRequest.class);
		callAndStopOnFailure(GetResourcesV3Endpoint.class);
		callAndStopOnFailure(SetProtectedResourceUrlToSingleResourceEndpoint.class);

		ResourceApiV2PollingSteps pollingSteps = new ResourceApiV2PollingSteps(this::repeatSequence, 10, 4, false);
		runInBlock("Expects a 200 or 202 - Validate Response", () -> call(pollingSteps));

		callAndStopOnFailure(EnsureResourceResponseCodeWas200or202.class);

		int status = Optional.ofNullable(env.getInteger("resource_endpoint_response_full", "status"))
			.orElseThrow(() -> new TestFailureException(getId(), "Could not find resource_endpoint_response_full"));

		if (status == HttpStatus.ACCEPTED.value()) {
			eventLog.startBlock("If 202 is returned: Start polling up to 5 minutes until 200 status is returned");
			ResourceApiV2PollingSteps secondPollingSteps = new ResourceApiV2PollingSteps(this::repeatSequence, 30, 10, true);
			runInBlock("Expect 200 - Validate Response", () -> call(secondPollingSteps));
			callAndStopOnFailure(EnsureResourceResponseCodeWas200.class);
			eventLog.endBlock();
		}

		callAndContinueOnFailure(EnsureOnlyOneResourceIdWithStatusAvailable.class, Condition.ConditionResult.FAILURE);
		eventLog.endBlock();
	}

	@Override
	public void cleanup() {}

	@Override
	protected Class<? extends Condition> postFidoRegistrationOptionsValidator() {
		return null;
	}

	@Override
	protected Class<? extends Condition> postEnrollmentsValidator() {
		return null;
	}

	@Override
	protected Class<? extends Condition> getEnrollmentsValidator() {
		return null;
	}
}
