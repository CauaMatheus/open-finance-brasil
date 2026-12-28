package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.testmodules.v1;


import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.CheckPortabilityStatusWasRcvd;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.ContractCreditPortabilityStatusEnum;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.abstracts.AbstractCreditPortabilityCorePathTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.EnsureContractStatusWasPending;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "payroll-credit-portability_api_user-cancelled-counteroffer_test-module_v1",
	displayName = "payroll-credit-portability_api_user-cancelled-counteroffer_test-module_v1",
	summary = """
		Ensure that a portability request can be successfully created. This test requires the user to have at least one data.productSubTypeCategory = 'CONSIGNADO_SIAPE' contract with portability-eligibility status as DISPONIVEL and isEligible as 'TRUE'.

		- Call the POST /consents endpoint with 'Credit Operations' permission group(s)
		- Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
		- Redirect the user to authorize consent
		- Call the GET /consents/{consentId} endpoint
		- Expect 200 - Validate Response and ensure status is AUTHORISED
		- Call the GET Loans Contracts endpoint
		- Expect 200 - Validate the response and retrieve all contractIds with productSubTypeCategory as CONSIGNADO_SIAPE and companyCnpj [1]
		- Call GET /credit-operations/{contractId}/portability-eligibility for each contractId until one is found with status “DISPONIVEL” and isEligible as 'TRUE' is found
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
		- Expect 202 - Validate the response
		- POLL the GET /portabilities/{portabilityId} for up to 10 minutes while the status is 'RECEIVED'
		- Expect 200 - Validate the response according to the specification and check data.status equals one of 'PENDING'
		- Call the PATCH /portabilities/{portabilityId}/cancel endpoint sending rejectedBy as 'USUARIO' and reason.type as 'CANCELADO_PELO_CLIENTE'
		- Expect 200 - Validate the response according to the specification'
		- Call the GET /portabilities/{portabilityId} endpoint
		- Expect 200 - Validate the response and ensure the status field is equal to 'CANCELLED' and data.rejection.rejectedBy as 'USUARIO' and statusReason.reasonType is 'CANCELADO_PELO_CLIENTE'
		""",
	profile = OBBProfile.OBB_PROFILE,
	configurationFields = {
		"server.discoveryUrl",
		"client.client_id",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"directory.discoveryUrl",
		"resource.brazilCpf"
	}
)
public class PayrollCreditPortabilityApiUserCancelledCounterofferTestModuleV1 extends AbstractCreditPortabilityCorePathTestModule {

	@Override
	protected boolean enablePaymentFlowAndExtractContractOutstandingBalance() { return true; }

	@Override
	protected String getProductSubType() {
		return "CONSIGNADO_SIAPE";
	}

	@Override
	protected boolean isPayrollCreditPortability() {
		return true;
	}

	@Override
	protected void executeParticularTestSteps(){
		useClientCredentialsAccessToken();
		performPollingGetPortabilityIdUntilStatus();
		performPatchPortabilityCancellation();
		performGetPortabilityId();
		validateGetPortabilityIdResponseAndStatusCancelled();
	}

	@Override
	protected String getPollPortabilityIdFinalStatus() {
		return ContractCreditPortabilityStatusEnum.PENDING.toString();
	}

	@Override
	protected Class<? extends Condition> ensureFinalStatusAfterPolling() {
		return EnsureContractStatusWasPending.class;
	}

	@Override
	protected boolean enableCreateClientCredentialsToken() {
		return true;
	}

	@Override
	protected String getPortabilityPollingStatusDescription() {
		return "RECEIVED";
	}

	@Override
	protected Class<? extends Condition> getStatusPollStatusCondition() {
		return CheckPortabilityStatusWasRcvd.class;
	}
}
