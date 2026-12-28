package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.fvp.open.v1n1;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.ContractCreditPortabilityStatusEnum;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.EnsurePortabilityEligibleIsTrue;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.abstracts.AbstractCreditPortabilityAdditionalPathTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.CheckContractHasWarranty;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.PreparePortabilityRequestV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.GetCreditPortabilityAccountDataOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.GetCreditPortabilityEligibilityOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.GetCreditPortabilityIdentificationOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.PatchCreditPortabilityIdentificationOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.PostCreditPortabilitiesOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.PostCreditPortabilityIdentificationPaymentOASValidatorV1n1;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "fvp-credit-portability_api_received-portability-with_warranty_test-module_v1-1",
	displayName = "fvp-credit-portability_api_received-portability-with_warranty_test-module_v1-1",
	summary = """
		Ensure that a portability request reaches status "RECEIVED".

		This test requires the user to have at least one CREDITO_PESSOAL_SEM_CONSIGNACAO contract with a linked warranty and portability-eligibility status as DISPONIVEL and isEligible as 'TRUE'.

		- Call the POST /consents endpoint with 'Credit Operations' permission group(s)
		- Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
		- Redirect the user to authorize consent
		- Call the GET /consents/{consentId} endpoint
		- Expect 200 - Validate Response and ensure status is AUTHORISED
		- Call the GET /resources endpoint
		- Expects a 200 or 202 - Validate Response
		  - If 202 is returned:
		    - Start polling up to 5 minutes until 200 status is returned
		    - Expect 200 - Validate Response
		- Call the GET Loans Contracts endpoint
		- Expect 200 - Validate the response and retrieve all contractIds with productSubType as CREDITO_PESSOAL_SEM_CONSIGNACAO and companyCnpj [1]
		- Call GET Loans - /contracts/{contractId}/warranties for each contractId, saving the contracts that have a warranty.
		- Expect 200 - Validate the response and ensure the contract is linked to a warranty
		- Call GET /credit-operations/{contractId}/portability-eligibility for each contractId until one is found with status "DISPONIVEL" and isEligible as 'TRUE'
		- Call the GET Loans Contracts/{contractId} endpoint
		- Expect 200 - Validate the response, ensure interestRates contains at least one entry with taxType=NOMINAL and taxPeriodicity=AA and at least one entry with taxType=EFETIVA and taxPeriodicity=AA, and retrieve instalmentPeriodicity [2]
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
		- Expect 200 - Validate the response according to the specification and data.status equals RECEIVED
		- Call the PATCH /portabilities/{portabilityId}/cancel endpoint sending rejectedBy as 'USUARIO' and reason.type as 'CANCELADO_PELO_CLIENTE'
		- Expect 200 - Validate the response according to the specification
		- Call the GET /portabilities/{portabilityId} endpoint
		- Expect 200 - Validate the response and ensure the status field is equal to "CANCELLED" and statusReason.reasonType is 'CANCELADO_PELO_CLIENTE'
		- Call DELETE /consents/{consentId} endpoint
		- Expect 204 - Validate the response
		""",
	profile = OBBProfile.OBB_PROFILE,
	configurationFields = {
		"resource.consentUrl",
		"resource.consentId",
		"client.client_id",
		"client.jwks",
		"client.org_jwks",
		"server.discoveryUrl",
		"server.authorisationServerId"
	}
)
public class FvpCreditPortabilityApiReceivedPortabilityWithWarrantyTestModuleV1n1 extends AbstractCreditPortabilityAdditionalPathTestModule {


	@Override
	protected boolean enableCreateClientCredentialsToken() {
		return true;
	}

	@Override
	protected String getPollPortabilityIdFinalStatus() {
		return ContractCreditPortabilityStatusEnum.CANCELLED.toString();
	}

	@Override
	protected boolean enablePaymentFlowAndExtractContractOutstandingBalance() { return true; }

	@Override
	protected boolean enableGetPortabilityIdStatus() {
		return true;
	}

	@Override
	protected void executeFinalSteps() {
		performPatchPortabilityCancellation();
		performGetPortabilityId();
		validateGetPortabilityIdResponseAndStatusCancelled();
	}

	@Override
	protected void handleNoEligibleContractFoundEvent() {
		callAndContinueOnFailure(EnsurePortabilityEligibleIsTrue.class, Condition.ConditionResult.FAILURE);
		fireTestFinished();
	}

	@Override
	protected void handleNoSupportedPeriodicityContractFoundEvent() {
		handleNoEligibleContractFoundEvent();
	}

	@Override
	protected boolean enableFvpCompanyDataInPortabilityRequest() {
		return true;
	}

	@Override
	protected boolean enableResourcesApiV3Polling() {
		return true;
	}

	@Override
	public void cleanup() {
		deletePortabilityIfExists();
		super.cleanup();
	}

	@Override
	protected Class<? extends OpenApiValidator> setGetCreditPortabilityEligibilityOASValidator() {
		return GetCreditPortabilityEligibilityOASValidatorV1n1.class;
	}

	@Override
	protected Class<? extends OpenApiValidator> setPostCreditPortabilityPortabilitiesOASValidator() {
		return PostCreditPortabilitiesOASValidatorV1n1.class;
	}

	@Override
	protected Class<? extends OpenApiValidator> setGetCreditPortabilityAccountDataOASValidator() {
		return GetCreditPortabilityAccountDataOASValidatorV1n1.class;
	}

	@Override
	protected Class<? extends OpenApiValidator> setPostCreditPortabilityIdentificationPaymentOASValidator() {
		return PostCreditPortabilityIdentificationPaymentOASValidatorV1n1.class;
	}

	@Override
	protected Class<? extends OpenApiValidator> setPatchCreditPortabilityIdentificationOASValidator() {
		return PatchCreditPortabilityIdentificationOASValidatorV1n1.class;
	}

	@Override
	protected Class<? extends OpenApiValidator> setGetCreditPortabilityIdentificationDataOASValidator() {
		return GetCreditPortabilityIdentificationOASValidatorV1n1.class;
	}

	@Override
	protected boolean requiresWarrantyCheck() {
		return true;
	}

	@Override
	protected Class<? extends Condition> validateContractWarranty() {
		return CheckContractHasWarranty.class;
	}

	@Override
	protected boolean requiresInterestRatesCheck() {
		return true;
	}

	@Override
	protected Class<? extends Condition> getCreditPortabilityRequestPreparer() {
		return PreparePortabilityRequestV1n1.class;
	}
}
