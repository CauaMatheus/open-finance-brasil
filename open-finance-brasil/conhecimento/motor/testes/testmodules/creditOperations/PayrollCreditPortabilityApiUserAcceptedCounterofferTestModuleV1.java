package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.testmodules.v1;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.CheckPortabilityStatusWasPending;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.CheckPortabilityStatusWasRcvd;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.ContractCreditPortabilityStatusEnum;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.abstracts.AbstractCreditPortabilityAdditionalPathTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.EnsureContractStatusWasPending;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "payroll-credit-portability_api_user-accepted-counteroffer_test-module_v1",
	displayName = "payroll-credit-portability_api_user-accepted-counteroffer_test-module_v1",
	summary = """
		Ensure that a portability request reaches status "REJECTED".

		This test requires the user to have at least one data.productSubTypeCategory = 'CONSIGNADO_SIAPE' contract with concurrent-management status as DISPONIVEL and isEligible as 'TRUE'.

		This test also requires action from the tester. It will poll for 10 minutes, waiting for the portability status transition to "PENDING".

		- Call the POST /consents endpoint with 'Credit Operations' permission group(s)
		- Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
		- Redirect the user to authorize consent
		- Call the GET /consents/{consentId} endpoint
		- Expect 200 - Validate Response and ensure status is AUTHORISED
		- Call the GET Loans Contracts endpoint
		- Expect 200 - Validate the response and retrieve all contractIds with productSubTypeCategory as CONSIGNADO_SIAPE and companyCnpj [1]
		- Call GET /credit-operations/{contractId}/portability-eligibility for each contractId until one is found with status "DISPONIVEL" and isEligible is 'TRUE'
		- Call the GET Loans Contracts/{contractId} endpoint
		- Expect 200 - Validate the response and retrieve instalmentPeriodicity [2]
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
		- POLL the GET /portabilities/{portabilityId} for up to 10 minutes while the status is RECEIVED
		- Expect 200 - Validate the response according to the specification and check data.status equals one of PENDING
		- POLL the GET /portabilities/{portabilityId} for up to 10 minutes while the status is PENDING
		- Expect 200 - Validate the response and ensure the status field is equal to "REJECTED" and data.rejection.rejectedBy as 'CREDORA' and statusReason.reasonType is 'RETENCAO_DO_CLIENTE'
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
public class PayrollCreditPortabilityApiUserAcceptedCounterofferTestModuleV1 extends AbstractCreditPortabilityAdditionalPathTestModule {

	@Override
	protected Class<? extends Condition> ensureFinalStatusAfterPolling() {
		return EnsureContractStatusWasPending.class;
	}

	@Override
	protected boolean enableCreateClientCredentialsToken() {
		return true;
	}

	@Override
	protected boolean enablePaymentFlowAndExtractContractOutstandingBalance() { return true; }

	@Override
	protected String getPollPortabilityIdFinalStatus() {
		return ContractCreditPortabilityStatusEnum.PENDING.toString();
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
	protected void executeFinalSteps(){
		performPollingGetPortabilityIdUntilStatus();
//		callAndStopOnFailure(EnsureContractStatusWasPending.class);
		performPollingGetPortabilityIdWhilePending();
	}

	@Override
	protected String getPortabilityPollingStatusDescription() {
		return "RECEIVED";
	}

	@Override
	protected Class<? extends Condition> getStatusPollStatusCondition() {
		return CheckPortabilityStatusWasRcvd.class;
	}

	@Override
	protected Class<? extends Condition> getStatusPollStatusConditionAfterPostPayment() {
		return CheckPortabilityStatusWasPending.class;
	}

}
