package net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.automaticPayments;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.CallProtectedResource;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.abstractModule.AbstractOptimisedJourneyApiSweepingPaymentsCoreTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.ChuckWarning;
import net.openid.conformance.openbanking_brasil.testmodules.support.LoadOldValues;
import net.openid.conformance.openbanking_brasil.testmodules.support.SaveOldValues;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas200;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.AddJWTAcceptHeaderRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentStatus.EnsurePaymentStatusWasAcsc;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentStatus.EnsureSettledPaymentDebtorAndCreditorIspbAreDifferent;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.paymentCheckPollStatus.CheckPaymentPollStatusRcvdOrAccpOrAcpdV2;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.ValidateSelfEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.warningMessages.TestTimedOut;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;


@PublishTestModule(
	testName = "optimised-journey_sweeping_payments-core_test-module-v1",
	displayName = "optimised-journey_sweeping_payments-core_test-module-v1",
	summary = """
		Ensure an optimised journey can be executed successfully with automatic payments API sweeping payment, and that account balance can be checked afterwards.

		This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

		- Create a Consent with the following set of the accounts permission group ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ"), and set journey.isLinked to true.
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
		- Call GET  /accounts/{accountId}/balances specifying the accountId
		- Expect a 200 response — Retrieve original availableAmount.amount
		- Call the POST recurring-payments endpoint with the amount set to 1.00 BRL sending creditor information as provided in test plan configuration.
		- Expect 201
		- Poll the GET recurring-payments endpoint until ACSC
		- Call GET  /accounts/{accountId}/balances specifying the accountId one more time, 10 minutes after the payment has been completed.
		- Expect a 200 response — Validate that new availableAmount.amount = original availableAmount.amount - 1.00 BRL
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
public class OptimisedJourneyApiSweepingPaymentsCoreTestModuleV1 extends AbstractOptimisedJourneyApiSweepingPaymentsCoreTestModule {

	@Override
	protected void executeFurtherTestSteps() {
		callAccountBalanceEndpoint();
		callPaymentsEndpoint();
		pollRecurringPaymentUntilAcsc();
		userAuthorisationCodeAccessToken();
		performPollingGetAccountBalanceUntilAmountUpdate();
	}

	protected void pollRecurringPaymentUntilAcsc() {
		eventLog.startBlock("Poll GET recurring-payments/{recurringPaymentId} until ACSC");
		repeatSequence(this::getRecurringPaymentPollSequence)
			.untilTrue("payment_proxy_check_for_reject")
			.trailingPause(30)
			.times(20)
			.onTimeout(sequenceOf(
				condition(TestTimedOut.class),
				condition(ChuckWarning.class)))
			.run();
		callAndContinueOnFailure(EnsurePaymentStatusWasAcsc.class, Condition.ConditionResult.FAILURE);
		callAndContinueOnFailure(EnsureSettledPaymentDebtorAndCreditorIspbAreDifferent.class, Condition.ConditionResult.FAILURE);
		eventLog.endBlock();
	}

	protected ConditionSequence getRecurringPaymentPollSequence() {
		return new ValidateSelfEndpoint()
			.replace(CallProtectedResource.class, sequenceOf(
				condition(AddJWTAcceptHeaderRequest.class),
				condition(CallProtectedResource.class)
			))
			.skip(SaveOldValues.class, "Not saving old values")
			.skip(LoadOldValues.class, "Not loading old values")
			.insertAfter(EnsureResourceResponseCodeWas200.class, condition(CheckPaymentPollStatusRcvdOrAccpOrAcpdV2.class));
	}
}
