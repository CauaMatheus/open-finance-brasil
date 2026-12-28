package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.testmodules.v1;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.ContractCreditPortabilityEligibilityStatusEnum;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.abstracts.AbstractCreditPortabilityCorePathTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.loans.PrepareUrlForFetchingLoanContractInstallmentsResource;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetLoansV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas422;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.ensureErrorResponse.EnsureErrorResponseCodeFieldWasContratoNaoElegivel;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.ensureErrorResponse.EnsureErrorResponseCodeFieldWasEmAndamento;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "payroll-credit-portability_api_contract-invalid-status_test-module_v1",
	displayName = "payroll-credit-portability_api_contract-invalid-status_test-module_v1",
	summary = """
		Ensure that a portability request is rejected when the contract's concurrent-management status is EM_ANDAMENTO.

		This test requires the user to have at least two data.productSubTypeCategory = CONSIGNADO_SIAPE contracts, one with portability-eligibility status as 'EM_ANDAMENTO' and isEligible as 'TRUE', and another with isEligible as 'FALSE'.

		- Call the POST /consents endpoint with 'Credit Operations' permission group(s)
		- Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
		- Redirect the user to authorize consent
		- Call the GET /consents/{consentId} endpoint
		- Expect 200 - Validate Response and ensure status is AUTHORISED
		- Call the GET Loans Contracts endpoint
		- Expect 200 - Validate the response and retrieve all contractIds with productSubTypeCategory as CONSIGNADO_SIAPE and companyCnpj [1]
		- Call GET /credit-operations/{contractId}/portability-eligibility for each contractId until one is found with status “EM_ANDAMENTO” and isEligible as 'TRUE'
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
		- Expect 422 - Validate the response and expect error code as 'EM_ANDAMENTO'
		- Call GET /credit-operations/{contractId}/portability-eligibility for each contractId until one is found with isEligible as 'FALSE'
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
		- Expect 422 - Validate the response and expect error code as 'CONTRATO_NAO_ELEGIVEL'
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
public class PayrollCreditPortabilityApiContractInvalidStatusTestModuleV1 extends AbstractCreditPortabilityCorePathTestModule {

	@Override
	protected Class<? extends Condition> getExpectedPostPortabilityResponseCode() {
		return EnsureResourceResponseCodeWas422.class;
	}

	@Override
	protected boolean shouldExtractPortabilityId() {
		return false;
	}

	@Override
	protected String getExpectedPortabilityEligibilityStatus() {
		return ContractCreditPortabilityEligibilityStatusEnum.EM_ANDAMENTO.name();
	}

	@Override
	protected void requestProtectedResource() {
		env.putString("expected_portability_error_code", "EM_ANDAMENTO");
		super.requestProtectedResource();

		env.putBoolean("expected_portability_isEligible", false);
		env.putBoolean("onlyIsEligibleCheck", true);
		searchForEligibleContractAndSave();

		callAndStopOnFailure(GetLoansV2Endpoint.class);
		callAndStopOnFailure(PrepareUrlForFetchingLoanContractInstallmentsResource.class);
		preCallProtectedResource("GET Loans Contracts/{contractId}/scheduled-instalments");
		eventLog.startBlock("Expect 200 - Validate the GET Loans Contracts/{contractId}/scheduled-instalments response");
		call(validateGetLoansContract());
		eventLog.endBlock();
		executePaymentFlowAndExtractContractOutstandingBalance();
		eventLog.endBlock();

		env.putString("expected_portability_error_code", "CONTRATO_NAO_ELEGIVEL");
		performPortabilityRequestFlow(getPortabilityRequestTitle(), shouldExtractPortabilityId());
	}

	@Override
	protected void validatePortabilityResponseParticularSteps() {
		var expectedErrorCode = env.getString("expected_portability_error_code");
		if (expectedErrorCode.equals("EM_ANDAMENTO")) {
			validateErrorResponseCode(EnsureErrorResponseCodeFieldWasEmAndamento.class);
		} else if (expectedErrorCode.equals("CONTRATO_NAO_ELEGIVEL")) {
			validateErrorResponseCode(EnsureErrorResponseCodeFieldWasContratoNaoElegivel.class);
		} else {
			throw new IllegalStateException("Unexpected error code: " + expectedErrorCode);
		}
	}

	@Override
	protected boolean enablePaymentFlowAndExtractContractOutstandingBalance() {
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

}
