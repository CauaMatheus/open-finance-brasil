package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.testmodules.v1;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.abstracts.AbstractCreditPortabilityAdditionalPathTestModule;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "payroll-credit-portability_api_user-cancelled-portability_test-module_v1",
	displayName = "payroll-credit-portability_api_user-cancelled-portability_test-module_v1",
	summary = """
		Ensure that a portability is canceled by the customer after it has been created.

		This test requires the user to have at least one CONSIGNADO_SIAPE contract with portability-eligibility status as DISPONIVEL and isEligible as 'TRUE'.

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
		- Call the GET /portabilities/{portabilityId} endpoint
		- Expect 200 - Validate the response and ensure the status field is equal to "RECEIVED"
		- Call the PATCH /portabilities/{portabilityId}/cancel endpoint sending rejectedBy as 'USUARIO' and reason.type as 'CANCELADO_PELO_CLIENTE'
		- Expect 200 - Validate the response according to the specification
		- Call the GET /portabilities/{portabilityId} endpoint
		- Expect 200 - Validate the response and ensure the status field is equal to "CANCELLED" and statusReason.reasonType is 'CANCELADO_PELO_CLIENTE'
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
public class PayrollCreditPortabilityApiUserCancelledPortabilityTestModuleV1 extends AbstractCreditPortabilityAdditionalPathTestModule {

	@Override
	protected boolean enableCreateClientCredentialsToken() {
		return true;
	}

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
	protected void executeFinalSteps(){
		performGetPortabilityId();
		validateGetPortabilityIdResponseAndStatusReceived();
		performPatchPortabilityCancellation();
		performGetPortabilityId();
		validateGetPortabilityIdResponseAndStatusCancelled();
	}
}
