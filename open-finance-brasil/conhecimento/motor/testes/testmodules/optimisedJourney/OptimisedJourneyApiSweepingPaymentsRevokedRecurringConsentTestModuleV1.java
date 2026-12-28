package net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.automaticPayments;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.abstractModule.AbstractOptimisedJourneyApiSweepingPaymentsCoreTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.CallPatchAutomaticPaymentsConsentsEndpointSequence;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.CreatePatchRecurringPaymentsConsentsForRejectionRequestBody;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.CreatePatchRecurringPaymentsConsentsForRevocationWithoutRiskSignalsRequestBody;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.revocationReason.EnsureRecurringPaymentsConsentsRevocationReasonWasRevogadoUsuario;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.revokedBy.EnsureRecurringPaymentsConsentsRevokedByUsuario;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.consentRejectionValidation.EnsureConsentAspspRevoked;
import net.openid.conformance.openbanking_brasil.testmodules.support.optimisedJourney.EnsureJourneyObjectIsPresent;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentConsentStatus.EnsurePaymentConsentStatusWasAuthorised;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentConsentStatus.EnsurePaymentConsentStatusWasRevoked;
import net.openid.conformance.openbanking_brasil.testmodules.v2.payments.webhook.EnsureConsentStatusWasRejected;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "optimised-journey_sweeping_revoked-recurring-consent_test-module-v1",
	displayName = "optimised-journey_sweeping_revoked-recurring-consent_test-module-v1",
	summary = """
		Validate that revoking the payments consent updates both resources correctly while journey remains populated.

		- Create a Consent with the complete set of the accounts permission group ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ"), and set journey.isLinked to true.
		- Expect 201 — Validate the response and retrieve consentId.
		- Call the POST recurring-consents endpoint with sweeping accounts fields sending journey.isLinked
		- Expect 201
		- Call the GET recurring-consents endpoint
		- Expect 200 — Ensure status as AWAITING_AUTHORISATION
		- Call PAR endpoint including consentId and recurringConsentId
		- Expect 201 — Retrieve request_uri
		- Redirect the user to authorize the Consent using the provided request_uri
		- Expect a Successful authorization with an authorization code created
		- Call the GET recurring-consents endpoint
		- Expect 200 — Ensure status is AUTHORISED
		- Call the GET /consents endpoint.
		- Expect 200 — Ensure status is AUTHORISED, the journey.isLinked is set to True and journey.linkId contains recurring-consents Id (URN)
		- Call GET /recurring-consents/{recurringConsentId}.
		- Expect 200 — Ensure status is AUTHORISED, the journey.isLinked is set to True and journey.linkId contains the data-consent Id (URN), retrieve debtorAccount.number
		- Call PATCH /recurring-consents/{recurringConsentId}
		- Expect 200
		- Call GET /recurring-consents/{recurringConsentId}
		- Expect 200 — ensure status = REVOKED, revokedBy = USUARIO, reason = "REVOGADO_USUARIO", journey is present.
		- Call GET /consents
		- Expect 200 — ensure status = REJECTED, rejectedBy = USER, reason = "CUSTOMER_MANUALLY_REVOKED", journey is present.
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
		"resource.creditorName"
	}
)

public class OptimisedJourneyApiSweepingPaymentsRevokedRecurringConsentTestModuleV1 extends AbstractOptimisedJourneyApiSweepingPaymentsCoreTestModule {

	@Override
	protected void performPostAuthorizationFlow() {
		fetchConsentToCheckStatus("recurring-consent","AUTHORISED", new EnsurePaymentConsentStatusWasAuthorised());

		checkAuthorisationForConsentsEndpoint("consents");
		useClientCredentialsAccessToken();
		checkAuthorisationForConsentsEndpoint("recurring-consents");

		executeFurtherTestSteps();
	}

	@Override
	protected void executeFurtherTestSteps() {
		saveAuthorizationCode();
		patchRecurringConsents();
		fetchConsentToCheckStatus("recurring-consents", "REVOKED", new EnsurePaymentConsentStatusWasRevoked());
		validateRevokedConsent();
		fetchConsentToCheckStatus("consents", "REJECTED", new EnsureConsentStatusWasRejected());
		callAndContinueOnFailure(EnsureConsentAspspRevoked.class, Condition.ConditionResult.FAILURE);
		callAndStopOnFailure(EnsureJourneyObjectIsPresent.class);
		fireTestFinished();
	}

	protected void patchRecurringConsents() {
		useClientCredentialsAccessToken();
		runInBlock("Call PATCH recurring-consent endpoint", () -> {
			call(new CallPatchAutomaticPaymentsConsentsEndpointSequence()
					.replace(CreatePatchRecurringPaymentsConsentsForRejectionRequestBody.class,
							condition(CreatePatchRecurringPaymentsConsentsForRevocationWithoutRiskSignalsRequestBody.class)));
		});
	}

	protected void validateRevokedConsent() {
		callAndContinueOnFailure(EnsureRecurringPaymentsConsentsRevokedByUsuario.class, Condition.ConditionResult.FAILURE);
		callAndContinueOnFailure(EnsureRecurringPaymentsConsentsRevocationReasonWasRevogadoUsuario.class, Condition.ConditionResult.FAILURE);
		callAndStopOnFailure(EnsureJourneyObjectIsPresent.class);
	}
}
