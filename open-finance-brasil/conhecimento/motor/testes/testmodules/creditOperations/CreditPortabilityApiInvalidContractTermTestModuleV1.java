package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.testmodules.v1;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.abstracts.AbstractApiInvalidContractTermTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.ensureErrorResponse.EnsureErrorResponseCodeFieldWasNaoInformado;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "credit-portability_api_invalid-contract-terms_test-module_v1",
	displayName = "credit-portability_api_invalid-contract-terms_test-module_v1",
	summary = """
		Ensure that a portability request is rejected when the proposed term is greater than the original contract term. This test requires the user to have at least one CREDITO_PESSOAL_CLEAN contract with portability-eligibility status as DISPONIVEL and isEligible as 'TRUE'.

		- Call the POST /consents endpoint with 'Credit Operations' permission group(s)
		- Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
		- Redirect the user to authorize consent
		- Call the GET /consents/{consentId} endpoint
		- Expect 201 - Validate Response and ensure status is AUTHORISED
		- Call the GET Loans Contracts endpoint
		- Expect 200 - Validate the response and retrieve all contractIds with productSubType as CREDITO_PESSOAL_SEM_CONSIGNACAO and companyCnpj [1]
		- Call GET /credit-operations/{contractId}/portability-eligibility for each contractId until one is found with status “DISPONIVEL” and isEligible as 'TRUE' is found.
		- Call the GET Loans Contracts/{contractId} endpoint
		- Expect 200 - Validate the response and retrieve instalmentPeriodicity [2]
		- Call the GET Loans Contracts/{contractId}/scheduled-instalments endpoint
		- Expect 200 - Validate the response and retrieve dueInstalments [3]
		- Call the GET Loans Contracts/{contractId}/payments endpoint
		- Expect 200 - Validate the response and retrieve contractOutstandingBalance [4]

		**1 - Validate the 'CAMPO_INCONSISTENTE' scenario**

		- Call the POST /portabilities endpoint, sending the following values:
		  - data.institution.creditor.companyCnpj ≠ different from original companyCnpj [1]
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

		**4 - Validate the 'NAO_INFORMADO' scenario**

		- Call the POST /portabilities endpoint, sending the following values:
		  - data.institution.creditor.companyCnpj = original companyCnpj [1]
		  - instalmentPeriodicity = original instalmentPeriodicity [2]
		  - proposedContract.totalNumberOfInstalments = original dueInstalments [3]
		  - contractAmount > grater then original contractOutstandingBalance [4]
		- Expect 422 - Validate the response and expected error code as 'NAO_INFORMADO'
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
public class CreditPortabilityApiInvalidContractTermTestModuleV1 extends AbstractApiInvalidContractTermTestModule {

	@Override
	protected Class<? extends Condition> getLastErrorResponseValidator() {
		return EnsureErrorResponseCodeFieldWasNaoInformado.class;
	}
}
