package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.testmodules.v1;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.EnsureContractStatusWasAcceptedSettlementInProgress;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.EnsureContractStatusWasRejected;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.abstracts.AbstractCreditPortabilityAdditionalPathTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.EnsureContractRejectionReasonWasSaldoDevedorAtualizadoSubstancialmenteDivergente;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.EnsurePayrollCreditPortabilityIdRejectedByProponente;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.PreparePortabilityCancellationWithReasonSaldoDevedor;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas200;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "payroll-credit-portability_api_proposer-rejected_test-module_v1",
	displayName = "payroll-credit-portability_api_proposer-rejected_test-module_v1",
	summary = """
		Ensure that the portability can be rejected by the proponent when the contract settlement amount is above 15% of the original value

		This test requires the user to have at least one data.productSubTypeCategory = 'CONSIGNADO_SIAPE' contract with concurrent-management status as DISPONIVEL and isEligible as 'TRUE'.

		**This test also requires action from the tester:**

		It will poll for 10 minutes, waiting for the portability status transition to ACCEPTED_SETTLEMENT_IN_PROGRESS.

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
		- Call the PATCH /portabilities/{portabilityId}/cancel endpoint sending rejectedBy as PROPONENTE and reason.type as SALDO_DEVEDOR_ATUALIZADO_SUBSTANCIALMENTE_DIVERGENTE
		- Expect 200 - Validate the response according to the specification
		- Call the GET /portabilities/{portabilityId}
		- Expect 200 - Validate the response and ensure the status field is equal to REJECTED and data.rejection.rejectedBy as PROPONENTE and statusReason.reasonType as SALDO_DEVEDOR_ATUALIZADO_SUBSTANCIALMENTE_DIVERGENTE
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
public class PayrollCreditPortabilityApiProposerRejectedTestModuleV1 extends AbstractCreditPortabilityAdditionalPathTestModule {

	@Override
	protected boolean enableCreateClientCredentialsToken() {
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
	protected String getProductSubType() {
		return "CONSIGNADO_SIAPE";
	}

	@Override
	protected boolean isPayrollCreditPortability() {
		return true;
	}

	@Override
	protected void executeFinalSteps() {
		performPatchPortabilityCancellation();
		performGetPortabilityId();
		eventLog.startBlock("Expect 200 - Validate the response and ensure data.status equals REJECTED, rejectBy as PROPONENTE and reasonType as SALDO_DEVEDOR_ATUALIZADO_SUBSTANCIALMENTE_DIVERGENTE");
		callAndStopOnFailure(EnsureResourceResponseCodeWas200.class);
		callAndStopOnFailure(getCreditPortabilityIdentificationOASValidator());
		callAndStopOnFailure(EnsureContractStatusWasRejected.class);
		callAndStopOnFailure(EnsurePayrollCreditPortabilityIdRejectedByProponente.class);
		callAndStopOnFailure(EnsureContractRejectionReasonWasSaldoDevedorAtualizadoSubstancialmenteDivergente.class);
		eventLog.endBlock();
	}

	@Override
	protected Class<? extends Condition> getPortabilityCancelRequestPreparer() {
		return PreparePortabilityCancellationWithReasonSaldoDevedor.class;
	}
}
