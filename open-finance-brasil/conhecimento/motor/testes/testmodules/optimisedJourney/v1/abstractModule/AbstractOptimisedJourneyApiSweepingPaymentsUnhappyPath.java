package net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.abstractModule;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.CheckMatchingCallbackParameters;
import net.openid.conformance.openbanking_brasil.testmodules.support.ValidateStateInAuthorizationResponse;
import net.openid.conformance.condition.client.RejectAuthCodeInAuthorizationEndpointResponse;
import net.openid.conformance.condition.client.RejectStateInUrlQueryForHybridFlow;
import net.openid.conformance.condition.client.ValidateIssIfPresentInAuthorizationResponse;
import net.openid.conformance.openbanking_brasil.testmodules.support.CheckAuthorizationEndpointHasError;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.rejectedBy.EnsureRecurringPaymentsConsentsRejectedByDetentora;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.rejectionReason.EnsureRecurringPaymentsConsentsRejectionReasonWasFluxoNaoSuportadoProduto;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.consentRejectionValidation.EnsureConsentInternalSecurityRevoked;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentConsentStatus.EnsurePaymentConsentStatusWasRejected;

/**
 * * This Abstract Class performs the following test steps:
 * • Creates a Consent with the complete set of the accounts permission group ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ"), and set journey.isLinked to true.
 * • Expect 201 — Validate the response and retrieve consentId.
 * • Call the POST recurring-consents endpoint with sweeping accounts fields sending journey.isLinked as True and journey.linkId containing data-consent Id (URN)
 * • Expect 201
 * • Call the GET recurring-consents endpoint
 * • Expect 200 — Ensure status as AWAITING_AUTHORISATION
 * • Call PAR endpoint including consentId and recurringConsentId
 * • Expect 201 — Retrieve request_uri
 *  	• Redirect the user to authorize the Consent using the provided request_uri
 * 		• Expect failure and an authorization code is not created
 * 		• Call GET /consents
 * 		• Expect 200 — ensure status = REJECTED, rejectedBy = ASPSP, reason = \"INTERNAL_SECURITY_REASON\"
 * 		• Call GET /recurring-consents/{recurringConsentId}
 * 		• Expect 200 — ensure status = REJECTED, rejectedBy = DETENTORA, reason = \"FLUXO_NAO_SUPORTADO_PRODUTO\"
 */

public abstract class AbstractOptimisedJourneyApiSweepingPaymentsUnhappyPath extends AbstractOptimisedJourneyApiSweepingPaymentsCoreTestModule {

	@Override
	protected void onAuthorizationCallbackResponse() {
		callAndContinueOnFailure(CheckMatchingCallbackParameters.class, Condition.ConditionResult.FAILURE);
		callAndContinueOnFailure(RejectStateInUrlQueryForHybridFlow.class, Condition.ConditionResult.FAILURE, "OIDCC-3.3.2.5");
		callAndStopOnFailure(ValidateStateInAuthorizationResponse.class, "OIDCC-3.2.2.5", "JARM-4.4-2");
		callAndContinueOnFailure(ValidateIssIfPresentInAuthorizationResponse.class, Condition.ConditionResult.WARNING, "OAuth2-iss-2");
		callAndStopOnFailure(CheckAuthorizationEndpointHasError.class);
		callAndStopOnFailure(RejectAuthCodeInAuthorizationEndpointResponse.class);
		performPostAuthorizationFlow();
	}

	@Override
	protected void performPostAuthorizationFlow() {
		fetchConsentToCheckStatus("consents", "REJECTED", new EnsurePaymentConsentStatusWasRejected());
		callAndStopOnFailure(EnsureConsentInternalSecurityRevoked.class);
		useClientCredentialsAccessToken();
		fetchConsentToCheckStatus("recurring-consents", "REJECTED", new EnsurePaymentConsentStatusWasRejected());
		callAndStopOnFailure(EnsureRecurringPaymentsConsentsRejectedByDetentora.class);
		callAndStopOnFailure(EnsureRecurringPaymentsConsentsRejectionReasonWasFluxoNaoSuportadoProduto.class);
		fireTestFinished();
	}
}
