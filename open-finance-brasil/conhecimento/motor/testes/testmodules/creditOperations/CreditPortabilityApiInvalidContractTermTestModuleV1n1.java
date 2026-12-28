package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.testmodules.v1n1;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.abstracts.AbstractApiInvalidContractTermTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.PreparePortabilityRequestWithDiffCompanyCnpjV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.PreparePortabilityRequestWithDifferentInstalmentPeriodicityV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.PreparePortabilityRequestWithGreaterContractAmountV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.PreparePortabilityRequestWithLongerTermV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.ensureErrorResponse.EnsureErrorResponseCodeFieldWasNaoInformado;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.GetCreditPortabilityAccountDataOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.GetCreditPortabilityEligibilityOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.GetCreditPortabilityIdentificationOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.PatchCreditPortabilityIdentificationOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.PostCreditPortabilitiesOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.PostCreditPortabilityIdentificationPaymentOASValidatorV1n1;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "credit-portability_api_invalid-contract-terms_test-module_v1-1",
	displayName = "credit-portability_api_invalid-contract-terms_test-module_v1-1",
	summary = """
		**Versioning**

		  - produtos\\portabilidadeDeCredito\\creditoPessoalSemConsignacao\\swaggers\\1.1.0-rc.1.yaml

		**Scenario: Ensure that a portability request is rejected when the proposed contract terms are invalid.**

		  - Ensure that the POST /portabilities endpoint returns HTTP 422 for the CAMPO_INCONSISTENTE, PERIODICIDADE_INVALIDA, PRAZO_ACIMA_LIMITE and NAO_INFORMADO scenarios.

		**Preconditions**

		  - This test requires the user to have a product of type productSubType=CREDITO_PESSOAL_SEM_CONSIGNACAO
		  - At least one contract without a warranty on the /warranties endpoint
		  - At least one eligible and available contract on the /portability-eligibility endpoint with Status=DISPONIVEL and isEligible=TRUE

		**Test Flow**

		<details>
		<summary><strong>1. Create Consent</strong></summary>

		**Permission groups:**

		  - `Credit Operations`

		**Request body:**

		  - `permissions=[required permissions]`
		  - `loggedUser.document.identification = user's cpf`
		  - `loggedUser.document.rel = "CPF"`

		```
		POST /consents
		```

		**Expected result:**

		  - `HTTP Status = 201`
		  - `status = AWAITING_AUTHORISATION`
		  - `businessEntity = not present in the response`

		**Store:**

		  - `consentId`

		</details>

		<details>
		<summary><strong>2. Authorize Consent</strong></summary>

		  - Redirect the user to authorize the consent.

		```
		GET /consents/{consentId}
		```

		**Expected result:**

		  - `status_code = 200`
		  - `status = AUTHORISED`

		</details>

		<details>
		<summary><strong>3. Retrieve available contracts</strong></summary>

		```
		GET /loans/contracts
		```

		**Expected result:**

		  - `status_code = 200`

		**Store:**

		  - `All contracts with productSubType = CREDITO_PESSOAL_SEM_CONSIGNACAO`

		</details>

		<details>
		<summary><strong>4. Retrieve warranties of each contract</strong></summary>

		```
		GET /contracts/{contractId}/warranties
		```

		**Expected result:**

		  - `status_code = 200`
		  - `Validate that it contains contracts without warranties`

		**Store:**

		  - `All contracts without warranties`

		</details>

		<details>
		<summary><strong>5. Retrieve a contract eligible for portability</strong></summary>

		```
		GET /credit-operations/{contractId}/portability-eligibility
		```

		**Expected result:**

		  - `status_code = 200`
		  - `Find a contract with status=DISPONIVEL and isEligible=TRUE`

		**Store:**

		  - `contractId`
		  - `companyCnpj`

		</details>

		<details>
		<summary><strong>6. Retrieve details of the eligible contract</strong></summary>

		```
		GET /loans/contracts/{contractId}
		```

		**Expected result:**

		  - `status_code = 200`
		  - `Validate that the contract contains a taxType=NOMINAL with taxPeriodicity=AA`
		  - `Validate that the contract contains a taxType=EFETIVA with taxPeriodicity=AA`

		**Store:**

		  - `instalmentPeriodicity`
		  - `companyCnpj`

		</details>

		<details>
		<summary><strong>7. Retrieve scheduled instalments</strong></summary>

		```
		GET /loans/contracts/{contractId}/scheduled-instalments
		```

		**Expected result:**

		  - `status_code = 200`

		**Store:**

		  - `dueInstalments`

		</details>

		<details>
		<summary><strong>8. Retrieve payment information</strong></summary>

		```
		GET /loans/contracts/{contractId}/payments
		```

		**Expected result:**

		  - `status_code = 200`

		**Store:**

		  - `contractOutstandingBalance`

		</details>

		<details>
		<summary><strong>9. Validate CAMPO_INCONSISTENTE error — creditor CNPJ different from the original</strong></summary>

		  - Send the companyCnpj different from the one returned by the loans API.

		**Request body:**

		  - `institution.creditor.companyCnpj ≠ companyCnpj of the original contract`
		  - `instalmentPeriodicity = instalmentPeriodicity`
		  - `proposedContract.totalNumberOfInstalments = dueInstalments`
		  - `contractAmount = contractOutstandingBalance`

		```
		POST /portabilities
		```

		**Expected result:**

		  - `HTTP Status = 422`
		  - `errors[0].code = CAMPO_INCONSISTENTE`

		</details>

		<details>
		<summary><strong>10. Validate PERIODICIDADE_INVALIDA error — periodicity different from the original</strong></summary>

		  - Send instalmentPeriodicity different from the periodicity of the original contract.

		**Request body:**

		  - `institution.creditor.companyCnpj = companyCnpj`
		  - `instalmentPeriodicity ≠ instalmentPeriodicity of the original contract`
		  - `proposedContract.totalNumberOfInstalments = dueInstalments`
		  - `contractAmount = contractOutstandingBalance`

		```
		POST /portabilities
		```

		**Expected result:**

		  - `HTTP Status = 422`
		  - `errors[0].code = PERIODICIDADE_INVALIDA`

		</details>

		<details>
		<summary><strong>11. Validate PRAZO_ACIMA_LIMITE error — term greater than the original</strong></summary>

		  - Send totalNumberOfInstalments greater than the dueInstalments of the original contract.

		**Request body:**

		  - `institution.creditor.companyCnpj = companyCnpj`
		  - `instalmentPeriodicity = instalmentPeriodicity`
		  - `proposedContract.totalNumberOfInstalments > dueInstalments of the original contract`
		  - `contractAmount = contractOutstandingBalance`

		```
		POST /portabilities
		```

		**Expected result:**

		  - `HTTP Status = 422`
		  - `errors[0].code = PRAZO_ACIMA_LIMITE`

		</details>

		<details>
		<summary><strong>12. Validate NAO_INFORMADO error — contractAmount greater than the outstanding balance</strong></summary>

		  - Send contractAmount greater than the contractOutstandingBalance of the original contract.

		**Request body:**

		  - `institution.creditor.companyCnpj = companyCnpj`
		  - `instalmentPeriodicity = instalmentPeriodicity`
		  - `proposedContract.totalNumberOfInstalments = dueInstalments`
		  - `contractAmount > contractOutstandingBalance of the original contract`

		```
		POST /portabilities
		```

		**Expected result:**

		  - `HTTP Status = 422`
		  - `errors[0].code = NAO_INFORMADO`

		</details>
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
public class CreditPortabilityApiInvalidContractTermTestModuleV1n1 extends AbstractApiInvalidContractTermTestModule {

	@Override
	protected boolean requiresWarrantyCheck() {
		return true;
	}

	@Override
	protected boolean requiresInterestRatesCheck() {
		return true;
	}

	@Override
	protected Class<? extends Condition> getLastErrorResponseValidator() {
		return EnsureErrorResponseCodeFieldWasNaoInformado.class;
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
	protected Class<? extends Condition> getDiffCompanyCnpjPreparer() {
		return PreparePortabilityRequestWithDiffCompanyCnpjV1n1.class;
	}

	@Override
	protected Class<? extends Condition> getDifferentInstalmentPeriodicityPreparer() {
		return PreparePortabilityRequestWithDifferentInstalmentPeriodicityV1n1.class;
	}

	@Override
	protected Class<? extends Condition> getLongerTermPreparer() {
		return PreparePortabilityRequestWithLongerTermV1n1.class;
	}

	@Override
	protected Class<? extends Condition> getGreaterContractAmountPreparer() {
		return PreparePortabilityRequestWithGreaterContractAmountV1n1.class;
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
}
