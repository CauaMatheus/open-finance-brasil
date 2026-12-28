package net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.fvp.automaticPayments;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.CallProtectedResource;
import net.openid.conformance.condition.client.SetConsentsScopeOnTokenEndpointRequest;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.automaticPayments.OptimisedJourneyApiSweepingPaymentsRevokedConsentTestModuleV1;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddJWTAcceptHeader;
import net.openid.conformance.openbanking_brasil.testmodules.support.ChuckWarning;
import net.openid.conformance.openbanking_brasil.testmodules.support.CleanBrazilIds;
import net.openid.conformance.openbanking_brasil.testmodules.support.LoadOldValues;
import net.openid.conformance.openbanking_brasil.testmodules.support.SaveOldValues;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.CreatePatchRecurringPaymentsConsentsForRejectionRequestBody;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.CreatePatchRecurringPaymentsConsentsForRevocationWithoutRiskSignalsRequestBody;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.SetRecurringPaymentsScopeOnTokenEndpointRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas200;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentStatus.EnsurePaymentStatusWasAcsc;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentStatus.EnsureSettledPaymentDebtorAndCreditorIspbAreDifferent;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.paymentCheckPollStatus.CheckPaymentPollStatusRcvdOrAccpOrAcpdV2;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.CallPatchAutomaticPaymentsConsentsEndpointSequence;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.RenewClientCredentialsAccessTokenSteps;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.ValidateSelfEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.warningMessages.TestTimedOut;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "fvp-optimised-journey_sweeping_revoked-consent_payments_test-module-v1",
	displayName = "fvp-optimised-journey_sweeping_revoked-consent_payments_test-module-v1",
	summary = """
		Validate that a fully authorised recurring-consent remains authorised after the data consent is manually revoked, and that data access (balances) is blocked thereafter, while the journey remains populated. After revocation, validate that a payment can still be successfully executed.

		This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

		- Creates a Consent with the complete set of the accounts permission group ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ"), and set journey.isLinked to true.
		- Expect 201 — Validate the response and retrieve consentId.
		- Call the POST recurring-consents endpoint with sweeping accounts fields sending journey.isLinked as True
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
		- Call the POST Token endpoint with the refresh_token grant
		- Call the GET /resources endpoint using the refresh_token
		- Expects a 200 or 202 - Validate Response
		- If 200 is returned, ensure there is only one resource
		- If 202 is returned:
		- Start polling up to 5 minutes until 200 status is returned - Ensure there is only one resource
		- Renew the refresh_token
		- Call GET /accounts — Ensure there is only one accountId and retrieve it
		- Call the POST Token endpoint with the client_credentials grant to renew the consents and recurring-payments tokens
		- Call DELETE /consents/{consentId}
		- Expect 204
		- Call GET /consents
		- Expect 200 — ensure status = REJECTED, rejectedBy = USER, reason = "CUSTOMER_MANUALLY_REVOKED" and journey is present.
		- Call GET /recurring-consents/{recurringConsentId}
		- Expect 200 — ensure status = AUTHORISED and journey is present.
		- Call GET /balances
		- Expect 401 or 403
		- Call the POST recurring-payments endpoint with the amount set to 1.00 BRL sending creditor information as provided in test plan configuration.
		- Expect 201
		- Poll the GET recurring-payments endpoint with the PaymentID Created while payment status is RCVD, ACCP or ACPD
		- Expect Accepted state (ACSC) — Validate Response
		""",
	profile = OBBProfile.OBB_PROFILE_PROD_FVP,
	configurationFields = {
		"server.authorisationServerId",
		"client.client_id",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"resource.loggedUserIdentification",
		"resource.businessEntityIdentification",
		"resource.creditorAccountIspb",
		"resource.creditorAccountIssuer",
		"resource.creditorAccountNumber",
		"resource.creditorAccountAccountType",
		"resource.creditorName"
	}
)
public class FvpOptimisedJourneySweepingRevokedConsentPaymentsTestModuleV1 extends OptimisedJourneyApiSweepingPaymentsRevokedConsentTestModuleV1 {

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		callAndStopOnFailure(CleanBrazilIds.class, Condition.ConditionResult.FAILURE);
		super.onConfigure(config, baseUrl);
	}

	@Override
	public void cleanup() {
		useClientCredentialsAccessToken();
		call(new CallPatchAutomaticPaymentsConsentsEndpointSequence()
			.replace(CreatePatchRecurringPaymentsConsentsForRejectionRequestBody.class,
				condition(CreatePatchRecurringPaymentsConsentsForRevocationWithoutRiskSignalsRequestBody.class)));
	}

	@Override
	protected void executeFurtherTestSteps() {
		call(new RenewClientCredentialsAccessTokenSteps(addTokenEndpointClientAuthentication,
			SetConsentsScopeOnTokenEndpointRequest.class, "consents_access_token"));
		call(new RenewClientCredentialsAccessTokenSteps(addTokenEndpointClientAuthentication,
			SetRecurringPaymentsScopeOnTokenEndpointRequest.class, "old_access_token"));
		super.executeFurtherTestSteps();
		// Restore auth code token — LoadConsentsAccessToken in deleteConsent() overwrote direct access_token
		env.mapKey("access_token", "authorization_code_access_token");
		callPaymentsEndpoint();
		env.unmapKey("access_token");
		// GET recurring-payments requires client credentials token
		useClientCredentialsAccessToken();
		pollPaymentStatusUntilAcsc();
	}

	protected void pollPaymentStatusUntilAcsc() {
		eventLog.startBlock("Poll GET recurring-payments until ACSC");
		repeatSequence(this::getPaymentPollSequence)
			.untilTrue("payment_proxy_check_for_reject")
			.trailingPause(30)
			.times(5)
			.onTimeout(sequenceOf(
				condition(TestTimedOut.class),
				condition(ChuckWarning.class)))
			.run();
		callAndStopOnFailure(EnsurePaymentStatusWasAcsc.class);
		callAndStopOnFailure(EnsureSettledPaymentDebtorAndCreditorIspbAreDifferent.class);
		eventLog.endBlock();
	}

	protected ConditionSequence getPaymentPollSequence() {
		return new ValidateSelfEndpoint()
			.replace(CallProtectedResource.class, sequenceOf(
				condition(AddJWTAcceptHeader.class),
				condition(CallProtectedResource.class)
			))
			.skip(SaveOldValues.class, "Not saving old values")
			.skip(LoadOldValues.class, "Not loading old values")
			.insertAfter(EnsureResourceResponseCodeWas200.class, condition(CheckPaymentPollStatusRcvdOrAccpOrAcpdV2.class));
	}
}
