package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.testmodules.v1n1;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.ContractCreditPortabilityStatusEnum;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.EnsureContractRejectionReasonWasCanceladoPeloCliente;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.abstracts.AbstractCreditPortabilityAdditionalPathTestModule;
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
	testName = "credit-portability_api_cancelled-portability_test-module_v1-1",
	displayName = "credit-portability_api_cancelled-portability_test-module_v1-1",
	summary = """
		**Versioning**

		  - produtos\\portabilidadeDeCredito\\creditoPessoalSemConsignacao\\swaggers\\1.1.0-rc.1.yaml

		**Scenario: Ensure that a portability request reaches status CANCELLED.**

		  - Ensure that an unsecured personal credit portability request is cancelled by the user and reaches status CANCELLED with reason CANCELADO_PELO_CLIENTE.

		**Preconditions**

		  - The system will poll for 10 minutes, waiting for the portability status transition to CANCELLED.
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
		<summary><strong>3. Retrieve available contracts</strong></summary>

		  - The contract without a warranty must be the same one that will be used to start the portability.

		```
		GET /loans/contracts
		```

		**Expected result:**

		  - `status_code = 200`

		**Store:**

		  - `All contracts with productSubType = CREDITO_PESSOAL_SEM_CONSIGNACAO`

		</details>

		<details>
		<summary><strong>4. Retrieve warranties for each contract</strong></summary>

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
		<summary><strong>9. Create portability request</strong></summary>

		**Request body:**

		  - `institution.creditor.companyCnpj = companyCnpj`
		  - `instalmentPeriodicity = instalmentPeriodicity`
		  - `proposedContract.totalNumberOfInstalments = dueInstalments`
		  - `contractAmount = contractOutstandingBalance`

		```
		POST /portabilities
		```

		**Expected result:**

		  - `HTTP Status = 202`

		**Store:**

		  - `portabilityId`

		</details>

		<details>
		<summary><strong>10. Cancel portability request</strong></summary>

		  - Cancel the portability while the status is still RECEIVED or PENDING.

		**Request body:**

		  - `rejectedBy = USUARIO`
		  - `reason.type = CANCELADO_PELO_CLIENTE`

		```
		PATCH /portabilities/{portabilityId}/cancel
		```

		**Expected result:**

		  - `status_code = 200`

		</details>

		<details>
		<summary><strong>11. Retrieve cancelled portability</strong></summary>

		  - Call the GET for 10 minutes while the portability status is `status = RECEIVED or PENDING`
		  - The final state of the portability at this step must be `status = CANCELLED`

		```
		GET /portabilities/{portabilityId}
		```

		**Expected result:**

		  - `status_code = 200`
		  - `status = CANCELLED`
		  - `statusReason.reasonType = CANCELADO_PELO_CLIENTE`
		  - `rejection.rejectedBy = USUARIO`
		  - `rejection.reason.type = CANCELADO_PELO_CLIENTE`

		</details>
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
public class CreditPortabilityApiCancelledPortabilityTestModuleV1n1 extends AbstractCreditPortabilityAdditionalPathTestModule {

	@Override
	protected boolean requiresWarrantyCheck() {
		return true;
	}

	@Override
	protected boolean requiresInterestRatesCheck() {
		return true;
	}

	@Override
	protected boolean enablePollingGetPortabilityId() {
		return true;
	}

	@Override
	protected boolean enablePatchPortabilityCancellation() {
		return true;
	}

	@Override
	protected boolean enableCreateClientCredentialsToken() {
		return true;
	}

	@Override
	protected String getPollPortabilityIdFinalStatus() {
		return ContractCreditPortabilityStatusEnum.CANCELLED.toString();
	}

	@Override
	protected void ensureFinalStatusReasonAfterPolling() {
		callAndContinueOnFailure(EnsureContractRejectionReasonWasCanceladoPeloCliente.class,
			Condition.ConditionResult.FAILURE);
	}

	@Override
	protected boolean enablePaymentFlowAndExtractContractOutstandingBalance() { return true; }

	@Override
	protected Class<? extends OpenApiValidator> setGetCreditPortabilityEligibilityOASValidator() {
		return GetCreditPortabilityEligibilityOASValidatorV1n1.class;
	}

	@Override
	protected Class<? extends OpenApiValidator> setPostCreditPortabilityPortabilitiesOASValidator() {
		return PostCreditPortabilitiesOASValidatorV1n1.class;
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
}
