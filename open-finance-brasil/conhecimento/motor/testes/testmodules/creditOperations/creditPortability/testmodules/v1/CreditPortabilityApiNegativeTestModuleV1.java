package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.testmodules.v1;

import net.openid.conformance.condition.client.CreatePortabilityRequestEntityClaims;
import net.openid.conformance.condition.client.SetResourceMethodToPost;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.SetProtectedResourceUrlToCreditPortabilityPortabilitiesEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.abstracts.AbstractCreditPortabilityCorePathTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.PreparePortabilityRequestWithoutDigitalSignatureProof;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetCreditPortabilityV1Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas422;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1.PostCreditPortabilitiesOASValidatorV1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.ensureErrorResponse.EnsureErrorResponseCodeFieldWasSemEvidenciaAssinatura;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "credit-portability_api_negative_test-module_v1",
	displayName = "credit-portability_api_negative_test-module_v1",
	summary = """
		Ensure that a portability request is rejected if required request parameters are missing or sent incorrectly.

		This test requires the user to have at least one CREDITO_PESSOAL_CLEAN contract with portability-eligibility status as DISPONIVEL and isEligible as 'TRUE'.

		- Call the POST /consents endpoint with 'Credit Operations' permission group(s)
		- Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
		- Redirect the user to authorize consent
		- Call the GET /consents/{consentId} endpoint
		- Expect 201 - Validate Response and ensure status is AUTHORISED
		- Call the GET Loans Contracts endpoint
		- Expect 200 - Validate the response and retrieve all contractIds with productSubType as CREDITO_PESSOAL_SEM_CONSIGNACAO and companyCnpj [1]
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
public class CreditPortabilityApiNegativeTestModuleV1 extends AbstractCreditPortabilityCorePathTestModule {

	@Override
	protected void executeParticularTestSteps() {
		runInBlock("Call POST /portabilities endpoint without including /data/proposedContract/digitalSignatureProof", () -> {
			call(callEndpointStepOneSequence());
			callAndStopOnFailure(GetCreditPortabilityV1Endpoint.class);
			callAndStopOnFailure(SetResourceMethodToPost.class);
			callAndStopOnFailure(SetProtectedResourceUrlToCreditPortabilityPortabilitiesEndpoint.class);
			callAndStopOnFailure(PreparePortabilityRequestWithoutDigitalSignatureProof.class);
			callAndStopOnFailure(CreatePortabilityRequestEntityClaims.class);
			call(callEndpointStepTwoSequence());
			validateStep(EnsureResourceResponseCodeWas422.class, PostCreditPortabilitiesOASValidatorV1.class);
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
