package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.testmodules.v1;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.abstracts.AbstractApiInvalidContractTermTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.payroll.preparePortabilityRequest.PreparePayrollPortabilityRequestWithProposingCompanyCnpj;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.payroll.preparePortabilityRequest.PreparePayrollPortabilityRequestWithDiffCompanyCnpj;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.payroll.preparePortabilityRequest.PreparePayrollPortabilityRequestWithDifferentInstalmentPeriodicity;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.payroll.preparePortabilityRequest.PreparePayrollPortabilityRequestWithGreaterContractAmount;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.payroll.preparePortabilityRequest.PreparePayrollPortabilityRequestWithLongerTerm;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.payroll.v1.ensureErrorResponse.EnsureErrorResponseCodeFieldWasValorDivergente;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "payroll-credit-portability_api_contract-invalid-terms_test-module_v1",
	displayName = "payroll-credit-portability_api_contract-invalid-terms_test-module_v1",
	summary = """
		Ensure that a portability request is rejected when the proposed contract data is inconsistent with the original contract, such as an inconsistent creditor companyCnpj, an invalid instalment periodicity, a proposed term greater than the original, or a proposed contract amount greater than the original outstanding balance.This test requires the user to have at least one data.productSubTypeCategory = 'CONSIGNADO_SIAPE' contract with portability-eligibility status as DISPONIVEL and isEligible as 'TRUE'.

		- Call the POST /consents endpoint with 'Credit Operations' permission group(s)
		- Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
		- Redirect the user to authorize consent
		- Call the GET /consents/{consentId} endpoint
		- Expect 200 - Validate Response and ensure status is AUTHORISED
		- Call the GET Loans Contracts endpoint
		- Expect 200 - Validate the response and retrieve all contractIds with productSubTypeCategory as CONSIGNADO_SIAPE and companyCnpj [1]
		- Call GET /credit-operations/{contractId}/portability-eligibility for each contractId until one is found with status “DISPONIVEL” and isEligible as 'TRUE' is found.

		**1 - Validate the 'CAMPO_INCONSISTENTE' scenario**

		- Call the GET Loans Contracts/{contractId} endpoint
		- Expect 200 - Validate the response and retrieve instalmentPeriodicity [2]
		- Call the GET Loans Contracts/{contractId}/scheduled-instalments endpoint
		- Expect 200 - Validate the response and retrieve dueInstalments [3]
		- Call the GET Loans Contracts/{contractId}/payments endpoint
		- Expect 200 - Validate the response and retrieve contractOutstandingBalance [4]
		- Call the POST /portabilities endpoint, sending the following values:
		  - data.institution.creditor.companyCnpj ≠ different from original companyCnpj [1]
		  - instalmentPeriodicity = original instalmentPeriodicity [2]
		  - proposedContract.totalNumberOfInstalments = original dueInstalments [3]
		  - contractAmount = original contractOutstandingBalance [4]
		- Expect 422 - Validate the response and expected error code as 'CAMPO_INCONSISTENTE'

		**1.1 - Validate the 'CAMPO_INCONSISTENTE'**

		- Call the GET Loans Contracts/{contractId} endpoint
		- Expect 200 - Validate the response and retrieve instalmentPeriodicity [2]
		- Call the GET Loans Contracts/{contractId}/scheduled-instalments endpoint
		- Expect 200 - Validate the response and retrieve dueInstalments [3]
		- Call the GET Loans Contracts/{contractId}/payments endpoint
		- Expect 200 - Validate the response and retrieve contractOutstandingBalance [4]
		- Call the POST /portabilities endpoint, sending the following values:
		  - data.institution.creditor.companyCnpj = data.institution.proposing.companyCnpj [1]
		  - instalmentPeriodicity = original instalmentPeriodicity [2]
		  - proposedContract.totalNumberOfInstalments = original dueInstalments [3]
		  - contractAmount = original contractOutstandingBalance [4]
		- Expect 422 - Validate the response and expected error code as 'CAMPO_INCONSISTENTE'

		**2 - Validate the 'PERIODICIDADE_INVALIDA' scenario**

		- Call the POST /portabilities endpoint, sending the following values:
		  - data.institution.creditor.companyCnpj = original companyCnpj [1]
		  - instalmentPeriodicity ≠ different from original instalmentPeriodicity [2]
		  - proposedContract.totalNumberOfInstalments = original dueInstalments [3]
		  - contractAmount = original contractOutstandingBalance [4]
		- Expect 422 - Validate the response and expect error code as 'PERIODICIDADE_INVALIDA'

		**3 - Validate the 'PRAZO_ACIMA_LIMITE' scenario**

		- Call the POST /portabilities endpoint, sending the following values:
		  - data.institution.creditor.companyCnpj = original companyCnpj [1]
		  - instalmentPeriodicity = original instalmentPeriodicity [2]
		  - proposedContract.totalNumberOfInstalments > grater then original dueInstalments [3]
		  - contractAmount = original contractOutstandingBalance [4]
		- Expect 422 - Validate the response and expected error code as 'PRAZO_ACIMA_LIMITE'

		**4 - Validate the 'VALOR_DIVERGENTE' scenario**

		- Call the POST /portabilities endpoint, sending the following values:
		  - data.institution.creditor.companyCnpj = original companyCnpj [1]
		  - instalmentPeriodicity = original instalmentPeriodicity [2]
		  - proposedContract.totalNumberOfInstalments = original dueInstalments [3]
		  - contractAmount > greater then original contractOutstandingBalance [4]
		- Expect 422 - Validate the response and expected error code as 'VALOR_DIVERGENTE'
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
public class PayrollCreditPortabilityApiInvalidContractTermTestModuleV1 extends AbstractApiInvalidContractTermTestModule {

	@Override
	protected Class<? extends Condition> getLastErrorResponseValidator() {
		return EnsureErrorResponseCodeFieldWasValorDivergente.class;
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
	protected Class<? extends Condition> getPortabilityRequestPreparer() {
		return switch (requestType()) {
			case "different_company_cnpj" -> PreparePayrollPortabilityRequestWithDiffCompanyCnpj.class;
			case "proposing_company_cnpj" -> PreparePayrollPortabilityRequestWithProposingCompanyCnpj.class;
			case "different_periodicity" -> PreparePayrollPortabilityRequestWithDifferentInstalmentPeriodicity.class;
			case "longer_term" -> PreparePayrollPortabilityRequestWithLongerTerm.class;
			default -> PreparePayrollPortabilityRequestWithGreaterContractAmount.class;
		};
	}
}
