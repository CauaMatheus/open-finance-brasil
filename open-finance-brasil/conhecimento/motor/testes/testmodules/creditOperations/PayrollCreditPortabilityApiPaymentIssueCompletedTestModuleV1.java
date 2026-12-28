package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.testmodules.v1;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.SetResourceMethodToPost;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.CheckPortabilityStatusWasAcceptedSettlementCompleted;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.CheckPortabilityStatusWasAcceptedSettlementInProgress;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.CheckPortabilityStatusWasAwaitingContractDischarge;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.CheckPortabilityStatusWasPaymentIssue;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.CheckPortabilityStatusWasRcvdOrPndg;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.EnsureContractStatusWasAcceptedSettlementCompleted;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.EnsureContractStatusWasAcceptedSettlementInProgress;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.EnsureContractStatusWasPaymentIssue;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.EnsureContractStatusWasPortabilityCompleted;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.abstracts.AbstractCreditPortabilityCorePathTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.EnsureContractStatusWasAwaitingContractDischarge;
import net.openid.conformance.openbanking_brasil.testmodules.support.ClearContentTypeHeaderForResourceEndpointRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.ClearRequestObjectFromEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.PreparePortabilityPaymentRequestWithAmountEqualToCTB;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.PreparePortabilityPaymentRequestWithAmountGreaterThanCTB;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas202;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "payroll-credit-portability_api_payment-issue-completed_test-module_v1",
	displayName = "payroll-credit-portability_api_payment-issue-completed_test-module_v1",
	summary = """
		Ensure the success of the credit portability journey with adjusted payment.

		This test requires the user to have at least one data.productSubTypeCategory = 'CONSIGNADO_SIAPE' contract with portability-eligibility status as DISPONIVEL and isEligible as 'TRUE'.

		**This test also requires action from the tester:**

		It will poll for 10 minutes, waiting for the portability status transition to ACCEPTED_SETTLEMENT_IN_PROGRESS.

		It will poll for 10 minutes, waiting for the portability status transition to ACCEPTED_SETTLEMENT_COMPLETED.

		It will poll for 10 minutes, waiting for the portability status transition to PAYMENT_ISSUE.

		It will poll for 10 minutes, waiting for the portability status transition to ACCEPTED_SETTLEMENT_COMPLETED.

		It will poll for 10 minutes, waiting for the portability status transition to PORTABILITY_COMPLETED

		- Call the POST /consents endpoint with 'Credit Operations' permission group(s)
		- Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
		- Redirect the user to authorize consent
		- Call the GET /consents/{consentId} endpoint
		- Expect 200 - Validate Response and ensure status is AUTHORISED
		- Call the GET Loans Contracts endpoint
		- Expect 200 - Validate the response and retrieve all contractIds with productSubTypeCategory as CONSIGNADO_SIAPE and companyCnpj [1]
		- Call GET /credit-operations/{contractId}/portability-eligibility for each contractId until one is found with status “DISPONIVEL” and isEligible is 'TRUE'
		- Call the GET Loans Contracts/{contractId} endpoint
		- Expect 200 - Validate the response retrieve instalmentPeriodicity [2]
		- Call the GET Loans Contracts/{contractId}/scheduled-instalments endpoint
		- Expect 200 - Validate the response and retrieve dueInstalments [3]
		- Call the GET Loans Contracts/{contractId}/payments endpoint
		- Expect 200 - Validate the response and retrieve contractOutstandingBalance [4]
		- Call the POST /portabilities endpoint, sending the following values:
		  - data.institution.creditor.companyCnpj = original companyCnpj [1]
		  - instalmentPeriodicity = original instalmentPeriodicity [2]
		  - proposedContract.totalNumberOfInstalments = original dueInstalments [3]
		  - contractAmount = original contractOutstandingBalance [4]
		- Expect 202 - Validate the response according to the specification
		- POLL the GET /portabilities/{portabilityId} for up to 2 minutes while the status is RECEIVED or PENDING
		- Expect 200 - Validate the response and ensure the status field is equal to ACCEPTED_SETTLEMENT_IN_PROGRESS
		- Call the GET /portabilities/{portabilityId}/account-data endpoint
		- Expect 200 - Validate the response
		- Call the POST /portabilities/{portabilityId}/payment, including payment details and setting:
		  - paymentAmount greater than original contractOutstandingBalance [4]
		- Expect 202 - Validate the response according to the specification
		- POLL the GET /portabilities/{portabilityId} for up to 4 minutes while the status is ACCEPTED_SETTLEMENT_IN_PROGRESS
		- Expect 200 - Validate the response and ensure the status is ACCEPTED_SETTLEMENT_COMPLETED
		- POLL the GET /portabilities/{portabilityId} for up to 4 minutes while the status is ACCEPTED_SETTLEMENT_COMPLETED
		- Expect 200 - Validate the response and ensure the status is PAYMENT_ISSUE
		- Call the POST /portabilities/{portabilityId}/payment, including payment details and setting:
		  - paymentAmount equal to original contractOutstandingBalance [4]
		- Expect 202 - Validate the response according to the specification
		- POLL the GET /portabilities/{portabilityId} for up to 3 minutes while the status is PAYMENT_ISSUE
		- Expect 200 - Validate the response and ensure the status is ACCEPTED_SETTLEMENT_COMPLETED
		- POLL the GET /portabilities/{portabilityId} for up to 9 minutes while the status is ACCEPTED_SETTLEMENT_COMPLETED
		- Expect 200 - Validate the response and ensure the status is AWAITING_CONTRACT_DISCHARGE
		- POLL the GET /portabilities/{portabilityId} for up to 9 minutes while the status is AWAITING_CONTRACT_DISCHARGE
		- Expect 200 - Validate the response and ensure the status field is equal to PORTABILITY_COMPLETED
		""",
	profile = OBBProfile.OBB_PROFILE,
	configurationFields = {
		"resource.consentUrl",
		"resource.consentId",
		"client.client_id",
		"client.jwks",
		"client.org_jwks",
		"server.discoveryUrl"
	}
)
public class PayrollCreditPortabilityApiPaymentIssueCompletedTestModuleV1 extends AbstractCreditPortabilityCorePathTestModule {



	@Override
	protected boolean enableCreateClientCredentialsToken() {
		return true;
	}

	@Override
	protected String getProductSubType() {
		return "CONSIGNADO_SIAPE";
	}

	@Override
	protected boolean isPayrollCreditPortability() {
		return true;
	}

	@Override
	protected void executeParticularTestSteps() {
		performPollingGetPortabilityIdWithTime(
			"for up to 2 minutes while the status is RECEIVED or PENDING",
			4,
			30,
			CheckPortabilityStatusWasRcvdOrPndg.class,
			"ACCEPTED_SETTLEMENT_IN_PROGRESS",
			EnsureContractStatusWasAcceptedSettlementInProgress.class);
		performGetAccount();
		performPostPortabilityIdPayment("greater than", PreparePortabilityPaymentRequestWithAmountGreaterThanCTB.class);
		performPollingGetPortabilityIdWithTime(
			"for up to 4 minutes while the status is ACCEPTED_SETTLEMENT_IN_PROGRESS",
			8,
			30,
			CheckPortabilityStatusWasAcceptedSettlementInProgress.class,
			"ACCEPTED_SETTLEMENT_COMPLETED",
			EnsureContractStatusWasAcceptedSettlementCompleted.class);
		performPollingGetPortabilityIdWithTime(
			"for up to 4 minutes while the status is ACCEPTED_SETTLEMENT_COMPLETED",
			8,
			30,
			CheckPortabilityStatusWasAcceptedSettlementCompleted.class,
			"PAYMENT_ISSUE",
			EnsureContractStatusWasPaymentIssue.class);
		performPostPortabilityIdPayment("equal", PreparePortabilityPaymentRequestWithAmountEqualToCTB.class);
		performPollingGetPortabilityIdWithTime(
			"for up to 3 minutes while the status is PAYMENT_ISSUE",
			6,
			30,
			CheckPortabilityStatusWasPaymentIssue.class,
			"ACCEPTED_SETTLEMENT_COMPLETED",
			EnsureContractStatusWasAcceptedSettlementCompleted.class);
		performPollingGetPortabilityIdWithTime(
			"for up to 9 minutes while the status is ACCEPTED_SETTLEMENT_COMPLETED",
			18,
			30,
			CheckPortabilityStatusWasAcceptedSettlementCompleted.class,
			"AWAITING_CONTRACT_DISCHARGE",
			EnsureContractStatusWasAwaitingContractDischarge.class);
		performPollingGetPortabilityIdWithTime(
			"for up to 9 minutes while the status is AWAITING_CONTRACT_DISCHARGE",
			18,
			30,
			CheckPortabilityStatusWasAwaitingContractDischarge.class,
			"PORTABILITY_COMPLETED",
			EnsureContractStatusWasPortabilityCompleted.class);
	}

	protected void performPostPortabilityIdPayment(String expectedAmount, Class<? extends Condition> conditionPaymentPreparer) {
		runInBlock(String.format("Call the POST /portabilities/{portabilityId}/paymentsetting paymentAmount %s to contractOutstandingBalance", expectedAmount), () -> {
			callAndStopOnFailure(ClearRequestObjectFromEnvironment.class);
			callAndStopOnFailure(ClearContentTypeHeaderForResourceEndpointRequest.class);
			call(callEndpointStepOneSequence());
			callAndStopOnFailure(getCreditPortabilityEndpointCondition());
			callAndStopOnFailure(SetResourceMethodToPost.class);
			callAndStopOnFailure(setResourceUrlToCreditPortabilityPaymentEndpoint());
			callAndStopOnFailure(conditionPaymentPreparer);
			call(callEndpointStepTwoSequence());
			validateStep(EnsureResourceResponseCodeWas202.class, getPostCreditPortabilityIdentificationPaymentOASValidator());
		});
	}

	@Override
	protected boolean enablePaymentFlowAndExtractContractOutstandingBalance() { return true; }
}
