package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.testmodules.v1;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.CheckPortabilityStatusWasAcceptedSettlementCompleted;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.ContractCreditPortabilityStatusEnum;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.EnsureContractStatusWasAcceptedSettlementInProgress;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.EnsureContractStatusWasPaymentIssue;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.abstracts.AbstractCreditPortabilityAdditionalPathTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.PreparePortabilityPaymentRequestWithAmountLowerThanCTB;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas202;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "credit-portability_api_portability-invalid-payment_test-module_v1",
	displayName = "credit-portability_api_portability-invalid-payment_test-module_v1",
	summary = """
		Ensure that a portability request reaches status "PAYMENT_ISSUE" when a payment discrepancy is identified by the Creditor institution.

		This test requires the user to have at least one CREDITO_PESSOAL_CLEAN contract with concurrent-management status as DISPONIVEL and isEligible as 'TRUE'.

		This test also requires action from the tester. It will poll for 10 minutes, waiting for the portability status transition first to "ACCEPTED_SETTLEMENT_COMPLETED", and finally to "PAYMENT_ISSUE".

		- Call the POST /consents endpoint with 'Credit Operations' permission group(s)
		- Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
		- Redirect the user to authorize consent
		- Call the GET /consents/{consentId} endpoint
		- Expect 201 - Validate Response and ensure status is AUTHORISED
		- Call the GET Loans Contracts endpoint
		- Expect 200 - Validate the response and retrieve all contractIds with productSubType as CREDITO_PESSOAL_SEM_CONSIGNACAO and companyCnpj [1]
		- Call GET /credit-operations/{contractId}/portability-eligibility for each contractId until one is found with status "DISPONIVEL" and isEligible equal to 'TRUE'
		- Call the GET Loans Contracts/{contractId} endpoint
		- Expect 200 - Validate the response and retrieve instalmentPeriodicity [2]
		- Call the GET Loans Contracts/{contractId}/scheduled-instalments endpoint
		- Expect 200 - Validate the response and retrieve dueInstalments [3]
		- Call the GET Loans Contracts/{contractId}/payments endpoint
		- Expect 200 - Validate the response and retrieve contractOutstandingBalance [4]
		- Call the POST /portabilities endpoint using the following values:
		  - data.institution.creditor.companyCnpj = original companyCnpj [1]
		  - instalmentPeriodicity = original instalmentPeriodicity [2]
		  - proposedContract.totalNumberOfInstalments = original dueInstalments [3]
		  - contractAmount = original contractOutstandingBalance [4]
		- Expect 202 - Validate the response according to the specification
		- POLL the GET /portabilities/{portabilityId} for up to 10 minutes while the status is RECEIVED or PENDING
		- Expect 200 - Validate the response and ensure the status field is equal to "ACCEPTED_SETTLEMENT_IN_PROGRESS"
		- Call the GET /account-data endpoint
		- Expect 200 - Validate the response
		- Call the POST /portabilities/{portabilityId}/payment, including payment details and setting:
		  - paymentAmount < lower then original contractOutstandingBalance [4]
		- Expect 202 - Validate the response according to the specification
		- POLL the GET /portabilities/{portabilityId} for up to 10 minutes while the status is “ACCEPTED_SETTLEMENT_IN_PROGRESS”
		- Expect 200 - Validate the response and ensure the status field is equal to "ACCEPTED_SETTLEMENT_COMPLETED"
		- POLL the GET /portabilities/{portabilityId} for up to 10 minutes while the status is “ACCEPTED_SETTLEMENT_COMPLETED”
		- Expect 200 - Validate the response and ensure the status is "PAYMENT_ISSUE"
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
public class CreditPortabilityApiPortabilityInvalidPaymentTestModuleV1 extends AbstractCreditPortabilityAdditionalPathTestModule {

	@Override
	protected Class<? extends Condition> ensurePollFinalStatusAfterPayment() {
		return EnsureContractStatusWasPaymentIssue.class;
	}

	@Override
	protected void getPortabilityPaymentRequestPreparer() {
		callAndStopOnFailure(PreparePortabilityPaymentRequestWithAmountLowerThanCTB.class);
	}

	@Override
	protected Class<? extends Condition> ensureFinalStatusAfterPolling() {
		return EnsureContractStatusWasAcceptedSettlementInProgress.class;
	}

	@Override
	protected boolean enablePollingGetPortabilityId() {
		return true;
	}

	@Override
	protected boolean enablePostPortabibilityPayment() {
		return true;
	}

	@Override
	protected boolean enableCreateClientCredentialsToken() {
		return true;
	}

	@Override
	protected boolean enablePollingGetPortabilityIdAfterPayment() {
		return true;
	}

	@Override
	protected boolean enableGetAccount() {
		return true;
	}

	@Override
	protected String getExpectedPortabilityPaymentAmount() {
		return "lower";
	}

	@Override
	protected Class<? extends Condition> getExpectedPortabilityPaymentResponseCode() {
		return EnsureResourceResponseCodeWas202.class;
	}

	@Override
	protected String getPollPortabilityPaymentStatus() {
		return "PAYMENT_ISSUE";
	}

	@Override
	protected boolean enablePaymentFlowAndExtractContractOutstandingBalance() {
		return true;
	}

	@Override
	protected String getPollPortabilityPaymentTitle() {
		return ContractCreditPortabilityStatusEnum.ACCEPTED_SETTLEMENT_COMPLETED.toString();
	}

	@Override
	protected Class<? extends Condition> getPollStatusConditionAfterPayment() {
		return CheckPortabilityStatusWasAcceptedSettlementCompleted.class;
	}

	@Override
	protected boolean enablePollingGetPortabilityAfterPostPayment() { return  true; }

}
