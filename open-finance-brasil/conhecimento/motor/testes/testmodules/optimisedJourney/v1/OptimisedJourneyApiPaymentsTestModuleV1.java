package net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.ExtractAccessTokenFromTokenResponse;
import net.openid.conformance.condition.client.FAPIBrazilAddConsentIdToClientScope;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.abstractModule.AbstractOptimisedJourneyApiSweepingPaymentsUnhappyPath;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddBrazilPixPaymentToTheResource;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddPaymentConsentRequestBodyToConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.LoadConsentsAccessToken;
import net.openid.conformance.openbanking_brasil.testmodules.support.ObtainAccessTokenWithClientCredentials;
import net.openid.conformance.openbanking_brasil.testmodules.support.ObtainPaymentsAccessTokenWithClientCredentials;
import net.openid.conformance.openbanking_brasil.testmodules.support.SaveConsentsAccessToken;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.consentRejectionValidation.EnsureConsentInternalSecurityRevoked;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.AbstractGetXFromAuthServer;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetPaymentConsentsV5Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.optimisedJourney.AddRecurringPaymentsToClientScope;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentConsentStatus.EnsurePaymentConsentStatusWasAwaitingAuthorisation;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.AddImmediatePurposeToConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentConsentStatus.EnsurePaymentConsentStatusWasRejected;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv3.WaitFor5Minutes;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv3.ensureConsentsRejection.EnsureConsentsRejectionReasonCodeWasTempoExpiradoAutorizacaoV3;
import net.openid.conformance.openbanking_brasil.testmodules.v2.payments.webhook.EnsureConsentStatusWasRejected;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.sequence.client.OpenBankingBrazilPreAuthorizationSteps;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "optimised-journey_payments_test-module-v1",
	displayName = "optimised-journey_payments_test-module-v1",
	summary = """
		Ensure an optimised journey cannot be executed with payments API.

		- Create a Consent with the complete set of the accounts permission group ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ"), and set journey.isLinked to true.
		- Expect 201 — Validate the response and retrieve consentId.
		- Call the POST payments consents endpoint
		- Expect 201
		- Call the GET payments consents endpoint
		- Expect 200 — Ensure status as AWAITING_AUTHORISATION
		- Call PAR endpoint including consentId and the payments consent ID
		- Expect 201 — Retrieve request_uri
		- Redirect the user to authorize the Consent using the provided request_uri
		- Expect failure and an authorization code is not created
		- Set the conformance Suite to sleep for 5 minutes
		- Call the GET payments consents endpoint
		- Expect 200 — Ensure status is REJECTED with reason set to "TEMPO_EXPIRADO_AUTORIZACAO".
		- Call the GET /consents endpoint.
		- Expect 200 — Ensure status is REJECTED with rejectedBy as ‘ASPSP’ and  reason is set to "INTERNAL_SECURITY_REASON".
		""",
	profile = OBBProfile.OBB_PROFILE,
	configurationFields = {
		"server.discoveryUrl",
		"client.client_id",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"resource.loggedUserIdentification",
		"resource.businessEntityIdentification",
		"resource.debtorAccountIspb",
		"resource.debtorAccountIssuer",
		"resource.debtorAccountNumber",
		"resource.debtorAccountType",
		"resource.creditorAccountIspb",
		"resource.creditorAccountIssuer",
		"resource.creditorAccountNumber",
		"resource.creditorAccountAccountType",
		"resource.creditorName",
		"resource.paymentAmount"
	}
)

public class OptimisedJourneyApiPaymentsTestModuleV1 extends AbstractOptimisedJourneyApiSweepingPaymentsUnhappyPath {

	@Override
	protected Class<? extends AbstractGetXFromAuthServer> getPaymentsConsentEndpoint() {
		return GetPaymentConsentsV5Endpoint.class;
	}

	@Override
	protected void addRecurringPaymentConsentRequestBodyToConfig() {
		callAndStopOnFailure(AddPaymentConsentRequestBodyToConfig.class);
		callAndStopOnFailure(AddBrazilPixPaymentToTheResource.class);
		callAndStopOnFailure(AddImmediatePurposeToConsentRequest.class);
	}

	@Override
	protected ConditionSequence createOBBPaymentsPreAuthSteps() {
		return new OpenBankingBrazilPreAuthorizationSteps(
			isSecondClient(), false, addTokenEndpointClientAuthentication,
			true, false, false, false)
			.insertAfter(FAPIBrazilAddConsentIdToClientScope.class,
				condition(AddRecurringPaymentsToClientScope.class));
	}

	@Override
	protected void checkAwaitingAuthorisationStatus() {
		fetchConsentToCheckStatus("payments-consent","AWAITING_AUTHORISATION",
			new EnsurePaymentConsentStatusWasAwaitingAuthorisation());
	}

	@Override
	protected void performPostAuthorizationFlow() {
		callAndStopOnFailure(WaitFor5Minutes.class);

		eventLog.startBlock("Obtain new payments-scoped client_credentials access token");
		call(new ObtainPaymentsAccessTokenWithClientCredentials(addTokenEndpointClientAuthentication));
		eventLog.endBlock();

		fetchConsentToCheckStatus("payments-consent","REJECTED", new EnsureConsentStatusWasRejected());
		callAndContinueOnFailure(EnsureConsentsRejectionReasonCodeWasTempoExpiradoAutorizacaoV3.class, Condition.ConditionResult.FAILURE);

		eventLog.startBlock("Obtain new consents-scoped client_credentials access token");
		call(new ObtainAccessTokenWithClientCredentials(addTokenEndpointClientAuthentication)
			.insertAfter(ExtractAccessTokenFromTokenResponse.class, condition(SaveConsentsAccessToken.class)));
		eventLog.endBlock();

		callAndStopOnFailure(LoadConsentsAccessToken.class);
		fetchConsentToCheckStatus("consents", "REJECTED", new EnsurePaymentConsentStatusWasRejected());
		callAndStopOnFailure(EnsureConsentInternalSecurityRevoked.class);
		fireTestFinished();
	}
}
