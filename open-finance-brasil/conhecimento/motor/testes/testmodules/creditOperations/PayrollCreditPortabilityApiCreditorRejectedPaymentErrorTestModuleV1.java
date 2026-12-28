package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.testmodules.v1;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.CheckPortabilityStatusWasPaymentIssue;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.EnsureContractStatusWasAcceptedSettlementCompleted;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.EnsureContractStatusWasAcceptedSettlementInProgress;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.EnsureContractStatusWasPaymentIssue;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.abstracts.AbstractCreditPortabilityAdditionalPathTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.EnsureContractRejectionReasonWasDivergenciaDePagamentoEfetuado;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.PreparePortabilityPaymentRequestWithAmountGreaterThanCTB;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas200;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas202;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "payroll-credit-portability_api_creditor-rejected-payment-error_test-module_v1",
	displayName = "payroll-credit-portability_api_creditor-rejected-payment-error_test-module_v1",
	summary = """
		Ensure that the portability is rejected by the creditor if the incorrect payment is not corrected.

		This test requires the user to have at least one data.productSubTypeCategory = 'CONSIGNADO_SIAPE' contract with concurrent-management status as DISPONIVEL and isEligible as 'TRUE'.

		**This test also requires action from the tester:**

		It will poll for 10 minutes, waiting for the portability status transition to ACCEPTED_SETTLEMENT_IN_PROGRESS.

		It will poll for 10 minutes, waiting for the portability status transition to ACCEPTED_SETTLEMENT_COMPLETED.

		It will poll for 10 minutes, waiting for the portability status transition to PAYMENT_ISSUE

		It will poll for 10 minutes, waiting for the portability status transition to REJECTED statusReason.reasonType as DIVERGENCIA_DE_PAGAMENTO_EFETUADO

		- Call the POST /consents endpoint with 'Credit Operations' permission group(s)
		- Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
		- Redirect the user to authorize consent
		- Call the GET /consents/{consentId} endpoint
		- Expect 200 - Validate Response and ensure status is AUTHORISED
		- Call the GET Loans Contracts API
		- Expect 200 - Validate the response and retrieve all contractIds with productSubTypeCategory as CONSIGNADO_SIAPE and companyCnpj [1]
		- Call GET /credit-operations/{contractId}/portability-eligibility for each contractId until one is found with status DISPONIVEL and isEligible equal to 'TRUE'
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
		- Expect 200 - Validate the response and ensure the status field is equal to ACCEPTED_SETTLEMENT_IN_PROGRESS
		- Call the GET /portabilities/{portabilityId}/account-data endpoint
		- Expect 200 - Validate the response
		- Call the POST /portabilities/{portabilityId}/payment, including payment details and setting:
		  - paymentAmount > original contractOutstandingBalance [4]
		- Expect 202 - Validate the response according to the specification
		- POLL the GET /portabilities/{portabilityId} for up to 10 minutes while the status is ACCEPTED_SETTLEMENT_IN_PROGRESS
		- Expect 200 - Validate the response and ensure the status is ACCEPTED_SETTLEMENT_COMPLETED
		- POLL the GET /portabilities/{portabilityId} for up to 10 minutes while the status is ACCEPTED_SETTLEMENT_COMPLETED
		- Expect 200 - Validate the response and ensure the status is PAYMENT_ISSUE
		- POLL the GET /portabilities/{portabilityId} for up to 10 minutes while the status is PAYMENT_ISSUE
		- Expect 200 - Validate the response and ensure the status field is equal to REJECTED and statusReason.reasonType as DIVERGENCIA_DE_PAGAMENTO_EFETUADO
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
public class PayrollCreditPortabilityApiCreditorRejectedPaymentErrorTestModuleV1 extends AbstractCreditPortabilityAdditionalPathTestModule {

	@Override
	protected boolean enablePostPortabibilityPayment() {
		return true;
	}

	@Override
	protected Class<? extends Condition> getExpectedPortabilityPaymentResponseCode() {
		return EnsureResourceResponseCodeWas202.class;
	}

	@Override
	protected boolean enableCreateClientCredentialsToken() {
		return true;
	}

	@Override
	protected boolean enableGetAccount() {
		return true;
	}

	@Override
	protected boolean enablePaymentFlowAndExtractContractOutstandingBalance() {
		return true;
	}

	@Override
	protected boolean enablePollingGetPortabilityId() {
		return true;
	}

	@Override
	protected Class<? extends Condition> ensureFinalStatusAfterPolling() {
		return EnsureContractStatusWasAcceptedSettlementInProgress.class;
	}

	@Override
	protected boolean enablePollingGetPortabilityIdAfterPayment() {
		return true;
	}

	@Override
	protected String getPollPortabilityPaymentStatus() {
		return "ACCEPTED_SETTLEMENT_COMPLETED";
	}

	@Override
	protected Class<? extends Condition> ensurePollFinalStatusAfterPayment() {
		return EnsureContractStatusWasAcceptedSettlementCompleted.class;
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
	protected void executeFinalSteps() {
		performPollingGetPortabilityIdWhileStatusAcceptedSettlementCompleted();
		performSecondPollingGetPortabilityIdWhileStatusIs();
	}

	@Override
	protected void ensureFinalStatusReasonAfterSecondPolling() {
		callAndStopOnFailure(EnsureContractRejectionReasonWasDivergenciaDePagamentoEfetuado.class);
	}

	@Override
	protected void validateResponseAndEnsureStatusAndStatusReason() {
		runInBlock("Expect 200 - Validate the response and ensure the status is PAYMENT_ISSUE", () -> {
			callAndContinueOnFailure(getCreditPortabilityIdentificationOASValidator(), Condition.ConditionResult.FAILURE);
			callAndStopOnFailure(EnsureResourceResponseCodeWas200.class);
			callAndStopOnFailure(EnsureContractStatusWasPaymentIssue.class);
		});
	}

	@Override
	protected String getSecondPollPortabilityIdFinalStatus() {
		return "REJECTED and statusReason.reasonType as DIVERGENCIA_DE_PAGAMENTO_EFETUADO";
	}

	@Override
	protected void getPortabilityPaymentRequestPreparer() {
		callAndStopOnFailure(PreparePortabilityPaymentRequestWithAmountGreaterThanCTB.class);
	}

	@Override
	protected String getExpectedPortabilityPaymentAmount() {
		return "greater than";
	}

	@Override
	protected String getPortabilitySecondPollingStatusDescription() {
		return "PAYMENT_ISSUE";
	}

	@Override
	protected Class<? extends Condition> getStatusPollStatusConditionTwo() {
		return CheckPortabilityStatusWasPaymentIssue.class;
	}
}
