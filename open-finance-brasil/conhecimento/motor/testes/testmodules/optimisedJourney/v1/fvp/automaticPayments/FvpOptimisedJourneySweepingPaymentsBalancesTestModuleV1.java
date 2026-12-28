package net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.fvp.automaticPayments;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.account.PrepareUrlForFetchingAccountBalances;
import net.openid.conformance.openbanking_brasil.testmodules.account.PrepareUrlForFetchingAccountLimits;
import net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.automaticPayments.OptimisedJourneyApiSweepingPaymentsCoreTestModuleV1;
import net.openid.conformance.openbanking_brasil.testmodules.support.ChuckWarning;
import net.openid.conformance.openbanking_brasil.testmodules.support.CleanBrazilIds;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.CreatePatchRecurringPaymentsConsentsForRejectionRequestBody;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.CreatePatchRecurringPaymentsConsentsForRevocationWithoutRiskSignalsRequestBody;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.SetRecurringPaymentsScopeOnTokenEndpointRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentConsentStatus.EnsurePaymentConsentStatusWasRevoked;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentStatus.EnsurePaymentStatusWasAcsc;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.CallPatchAutomaticPaymentsConsentsEndpointSequence;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.RenewClientCredentialsAccessTokenSteps;
import net.openid.conformance.openbanking_brasil.testmodules.support.warningMessages.AvailableAmountUpdatePollingTimeout;
import net.openid.conformance.openbanking_brasil.testmodules.support.warningMessages.TestTimedOut;
import net.openid.conformance.openbanking_brasil.testmodules.v2.GenerateRefreshAccessTokenSteps;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.ClientAuthType;

@PublishTestModule(
	testName = "fvp-optimised-journey_sweeping_payments-balances_test-module-v1",
	displayName = "fvp-optimised-journey_sweeping_payments-balances_test-module-v1",
	summary = """
		Ensure an optimised journey can be executed successfully with automatic payments API sweeping payment, and that account balance can be checked afterwards.

		This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

		- Creates a Consent with the following set of the accounts permission group ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ"), and set journey.isLinked to true.
		- Expect 201 — Validate the response and retrieve consentId.
		- Call the POST recurring-consents endpoint with sweeping accounts fields sending journey.isLinked as True and journey.linkId containing data-consent Id (URN)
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
		- Expect a 200 or 202 - Validate Response
		- If 200 is returned, ensure there is only one resource
		- If 202 is returned:
		- Start polling up to 5 minutes until 200 status is returned - Ensure there is only one resource
		- Renew the refresh_token
		- Call GET /accounts — Ensure there is only one accountId and retrieve it.
		- Call GET /accounts/{accountId}/balances specifying the accountId
		- Expect a 200 response — Retrieve original availableAmount.amount
		- Call the POST Token endpoint with the client_credentials grant to renew the token used by GET recurring-payments
		- Call the POST recurring-payments endpoint with the amount set to 1.00 BRL sending creditor information as provided in test plan configuration.
		- Expect 201
		- Poll the GET recurring-payments endpoint until ACSC, renewing the client_credentials token every 5 attempts
		- Call the POST Token endpoint with the refresh_token grant
		- POLL the GET /accounts/{accountId}/balances for up to 5 minutes until availableAmount has decreased by 1.00 BRL
		- Expect a 200 response — Validate that new availableAmount.amount = original availableAmount.amount - 1.00 BRL
		- Call GET /accounts/{accountId}/overdraft-limits specifying the accountId
		- Expect a 200 response
		- Call the POST Token endpoint with the client_credentials grant to renew the token used by PATCH /recurring-consents
		- Call PATCH /recurring-consents/{recurringConsentId}
		- Expect 200 — Validate status equals revoked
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
public class FvpOptimisedJourneySweepingPaymentsBalancesTestModuleV1 extends OptimisedJourneyApiSweepingPaymentsCoreTestModuleV1 {

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		callAndStopOnFailure(CleanBrazilIds.class, Condition.ConditionResult.FAILURE);
		super.onConfigure(config, baseUrl);
	}

	@Override
	protected void executeFurtherTestSteps() {
		super.executeFurtherTestSteps();
		callAccountOverdraftLimitsEndpoint();
		patchRecurringConsents();
	}

	@Override
	protected void makeRefreshTokenCall() {
		userAuthorisationCodeAccessToken();
		super.makeRefreshTokenCall();
	}

	@Override
	protected void performPollingGetAccountBalanceUntilAmountUpdate() {
		makeRefreshTokenCall();
		eventLog.startBlock("POLL the GET accounts/{accountId}/balances for up to 5 minutes while the available amount is updated");
		addResourceOrConsentUrlToResourceObj("resourceUrl", env.getString("accounts_url"));
		repeatSequence(this::getPollingBalanceWithValidationSequence)
			.untilTrue("available_amount_update_check")
			.trailingPause(30)
			.times(11)
			.refreshSequence(() -> new GenerateRefreshAccessTokenSteps(getVariant(ClientAuthType.class)), 5)
			.onTimeout(sequenceOf(
				condition(AvailableAmountUpdatePollingTimeout.class),
				condition(ChuckWarning.class)))
			.run();
		eventLog.endBlock();
	}

	protected void callAccountOverdraftLimitsEndpoint() {
		eventLog.startBlock("Fetch Account Overdraft Limits");
		addResourceOrConsentUrlToResourceObj("resourceUrl", env.getString("accounts_url"));
		call(getAccountBalanceSequence()
			.replace(PrepareUrlForFetchingAccountBalances.class, condition(PrepareUrlForFetchingAccountLimits.class)));
		eventLog.endBlock();
	}

	@Override
	protected void callPaymentsEndpoint() {
		call(new RenewClientCredentialsAccessTokenSteps(addTokenEndpointClientAuthentication,
			SetRecurringPaymentsScopeOnTokenEndpointRequest.class, "old_access_token"));
		super.callPaymentsEndpoint();
	}

	@Override
	protected void pollRecurringPaymentUntilAcsc() {
		eventLog.startBlock("Poll GET recurring-payments/{recurringPaymentId} until ACSC");
		repeatSequence(this::getRecurringPaymentPollSequence)
			.untilTrue("payment_proxy_check_for_reject")
			.trailingPause(30)
			.times(20)
			.refreshSequence(this::renewRecurringPaymentsClientCredentialsToken, 5)
			.onTimeout(sequenceOf(
				condition(TestTimedOut.class),
				condition(ChuckWarning.class)))
			.run();
		callAndContinueOnFailure(EnsurePaymentStatusWasAcsc.class, Condition.ConditionResult.FAILURE);
		eventLog.endBlock();
	}

	protected ConditionSequence renewRecurringPaymentsClientCredentialsToken() {
		return sequenceOf(
			new RenewClientCredentialsAccessTokenSteps(addTokenEndpointClientAuthentication,
				SetRecurringPaymentsScopeOnTokenEndpointRequest.class, "old_access_token"),
			exec().mapKey("access_token", "old_access_token"));
	}

	protected void patchRecurringConsents() {
		call(renewRecurringPaymentsClientCredentialsToken());
		useClientCredentialsAccessToken();
		runInBlock("Call PATCH recurring-consent endpoint", () ->
			call(new CallPatchAutomaticPaymentsConsentsEndpointSequence()
				.replace(CreatePatchRecurringPaymentsConsentsForRejectionRequestBody.class,
					condition(CreatePatchRecurringPaymentsConsentsForRevocationWithoutRiskSignalsRequestBody.class))));
		fetchConsentToCheckStatus("recurring-consents", "REVOKED", new EnsurePaymentConsentStatusWasRevoked());
	}
}
