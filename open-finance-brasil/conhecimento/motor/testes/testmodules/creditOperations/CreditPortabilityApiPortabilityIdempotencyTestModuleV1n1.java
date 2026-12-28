package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.testmodules.v1n1;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.abstracts.AbstractCreditPortabilityIdempotencyTestModule;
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
	testName = "credit-portability_api_portability-idempotency_test-module_v1-1",
	displayName = "credit-portability_api_portability-idempotency_test-module_v1-1",
	summary = """
		**Versioning**

		  - produtos\\portabilidadeDeCredito\\creditoPessoalSemConsignacao\\swaggers\\1.1.0-rc.1.yaml

		**Scenario: Ensure that the POST /portabilities endpoint honours idempotency through the x-idempotency-key.**

		  - Ensure that the same idempotency key with the same payload returns the original response, and that the same key with a different payload is rejected with the ERRO_IDEMPOTENCIA code.

		**Preconditions**

		  - This test requires the user to have a product of type productSubType=CREDITO_PESSOAL_SEM_CONSIGNACAO
		  - At least one contract without a warranty link at the /warranties endpoint
		  - At least one eligible and available contract at the /portability-eligibility endpoint with Status=DISPONIVEL and isEligible=TRUE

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
		<summary><strong>3. Fetch available contracts</strong></summary>

		```
		GET /loans/contracts
		```

		**Expected result:**

		  - `status_code = 200`

		**Store:**

		  - `All contracts with productSubType = CREDITO_PESSOAL_SEM_CONSIGNACAO`

		</details>

		<details>
		<summary><strong>4. Fetch warranties of each contract</strong></summary>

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
		<summary><strong>5. Find a contract eligible for portability</strong></summary>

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
		<summary><strong>6. Fetch details of the eligible contract</strong></summary>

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
		<summary><strong>7. Fetch scheduled instalments</strong></summary>

		```
		GET /loans/contracts/{contractId}/scheduled-instalments
		```

		**Expected result:**

		  - `status_code = 200`

		**Store:**

		  - `dueInstalments`

		</details>

		<details>
		<summary><strong>8. Fetch payments information</strong></summary>

		```
		GET /loans/contracts/{contractId}/payments
		```

		**Expected result:**

		  - `status_code = 200`

		**Store:**

		  - `contractOutstandingBalance`

		</details>

		<details>
		<summary><strong>9. Create portability request with x-idempotency-key</strong></summary>

		**Request body:**

		  - `institution.creditor.companyCnpj = companyCnpj`
		  - `instalmentPeriodicity = instalmentPeriodicity`
		  - `proposedContract.totalNumberOfInstalments = dueInstalments`
		  - `contractAmount = contractOutstandingBalance`
		  - `x-idempotency-key = chaveIdempotencia`

		```
		POST /portabilities
		```

		**Expected result:**

		  - `HTTP Status = 202`

		**Store:**

		  - `portabilityId`
		  - `chaveIdempotencia`

		</details>

		<details>
		<summary><strong>10. Repeat the call with the same key and the same payload</strong></summary>

		  - Reuse exactly the same x-idempotency-key and the same payload from the previous step.

		**Request body:**

		  - `institution.creditor.companyCnpj = companyCnpj`
		  - `instalmentPeriodicity = instalmentPeriodicity`
		  - `proposedContract.totalNumberOfInstalments = dueInstalments`
		  - `contractAmount = contractOutstandingBalance`
		  - `x-idempotency-key = chaveIdempotencia (same as the previous step)`

		```
		POST /portabilities
		```

		**Expected result:**

		  - `HTTP Status = 202`
		  - `portabilityId = portabilityId (same as the original response)`

		</details>

		<details>
		<summary><strong>11. Repeat the call with the same key and a different payload</strong></summary>

		  - Reuse the same x-idempotency-key but with a different payload (e.g. a different contractAmount).

		**Request body:**

		  - `institution.creditor.companyCnpj = companyCnpj`
		  - `instalmentPeriodicity = instalmentPeriodicity`
		  - `proposedContract.totalNumberOfInstalments = dueInstalments`
		  - `contractAmount ≠ original contractOutstandingBalance`
		  - `x-idempotency-key = chaveIdempotencia (same as the previous steps)`

		```
		POST /portabilities
		```

		**Expected result:**

		  - `HTTP Status = 422`
		  - `errors[0].code = ERRO_IDEMPOTENCIA`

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
public class CreditPortabilityApiPortabilityIdempotencyTestModuleV1n1 extends AbstractCreditPortabilityIdempotencyTestModule {

	@Override
	protected boolean requiresWarrantyCheck() {
		return true;
	}

	@Override
	protected boolean requiresInterestRatesCheck() {
		return true;
	}

	@Override
	protected boolean enablePaymentFlowAndExtractContractOutstandingBalance() {
		return true;
	}

	@Override
	protected boolean shouldExtractPortabilityId() {
		return false;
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
	protected Class<? extends Condition> getCreditPortabilityRequestPreparer() {
		return PreparePortabilityRequestV1n1.class;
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
