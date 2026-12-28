package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.testmodules.v1;

import net.openid.conformance.condition.client.CreatePortabilityRequestEntityClaims;
import net.openid.conformance.condition.client.SetResourceMethodToPost;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.abstracts.AbstractCreditPortabilityCorePathTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.SetProtectedResourceUrlToPayrollCreditPortabilityPortabilitiesEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.payroll.preparePortabilityRequest.PreparePayrollPortabilityRequestWithoutDigitalSignatureProof;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetPayrollCreditPortabilityV1Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas422;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.payroll.PostPayrollCreditPortabilityPortabilitiesOASValidatorV1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.ensureErrorResponse.EnsureErrorResponseCodeFieldWasSemEvidenciaAssinatura;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "payroll-credit-portability_api_contract-no-sign_test-module_v1",
	displayName = "payroll-credit-portability_api_contract-no-sign_test-module_v1",
	summary = """
		Ensure that a portability request is rejected if required request parameters are missing or sent incorrectly.

		This test requires the user to have at least one data.productSubTypeCategory = 'CONSIGNADO_SIAPE' contract with portability-eligibility status as DISPONIVEL and isEligible as 'TRUE'.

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
		  - Not including /data/proposedContract/digitalSignatureProof field
		- Expect 422 - Validate the response and expect error code as SEM_EVIDENCIA_ASSINATURA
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
public class PayrollCreditPortabilityApiContractNoSignTestModuleV1 extends AbstractCreditPortabilityCorePathTestModule {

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
		runInBlock("Call POST /portabilities endpoint without including /data/proposedContract/digitalSignatureProof", () -> {
			call(callEndpointStepOneSequence());
			callAndStopOnFailure(GetPayrollCreditPortabilityV1Endpoint.class);
			callAndStopOnFailure(SetResourceMethodToPost.class);
			callAndStopOnFailure(SetProtectedResourceUrlToPayrollCreditPortabilityPortabilitiesEndpoint.class);
			callAndStopOnFailure(PreparePayrollPortabilityRequestWithoutDigitalSignatureProof.class);
			callAndStopOnFailure(CreatePortabilityRequestEntityClaims.class);
			call(callEndpointStepTwoSequence());
			validateStep(EnsureResourceResponseCodeWas422.class, PostPayrollCreditPortabilityPortabilitiesOASValidatorV1.class);
			validateErrorResponseCode(EnsureErrorResponseCodeFieldWasSemEvidenciaAssinatura.class);
		});
	}

	@Override
	protected boolean enablePortabilityRequest() {
		return false;
	}

	@Override
	protected boolean enablePaymentFlowAndExtractContractOutstandingBalance() { return true; }
}
