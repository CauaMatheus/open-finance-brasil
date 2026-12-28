package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.testmodules.v1n1;


import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.CheckPortabilityStatusWasAcceptedSettlementCompleted;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.ContractCreditPortabilityStatusEnum;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.EnsureContractStatusWasAcceptedSettlementInProgress;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.abstracts.AbstractCreditPortabilityAdditionalPathTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.CheckContractHasWarranty;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.PreparePortabilityRequestV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas202;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.GetCreditPortabilityAccountDataOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.GetCreditPortabilityEligibilityOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.GetCreditPortabilityIdentificationOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.PatchCreditPortabilityIdentificationOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.PostCreditPortabilitiesOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.PostCreditPortabilityIdentificationPaymentOASValidatorV1n1;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "credit-portability_api_portability-with_warranty_test-module_v1-1",
	displayName = "credit-portability_api_portability-with_warranty_test-module_v1-1",
	summary = """
		**Versioning**

		  - produtos\\portabilidadeDeCredito\\creditoPessoalSemConsignacao\\swaggers\\1.1.0-rc.1.yaml

		**Scenario: Ensure that a portability with a warranty successfully completes after settlement.**

		  - Ensure that a portability request with a warranty successfully reaches the 'PORTABILITY_COMPLETED' status after the settlement payment.

		**Preconditions**

		  - This test requires the user to have a product of type productSubType=CREDITO_PESSOAL_SEM_CONSIGNACAO
		  - At least one contract linked to a warranty in the /warranties endpoint
		  - At least one eligible and available contract in the /portability-eligibility endpoint Status=DISPONIVEL and isEligible=TRUE

		**Test Flow**

		<details>
		<summary><strong>1. Create Consent</strong></summary>

		  - The consent must be created with the required permissions.
		  - The consent must be authorized before initiating the portability.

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

		  - Redirect the user to authorize consent.

		**Request:**

		```
		GET /consents/{consentId}
		```

		**Expected result:**

		  - `status_code = 200`
		  - `status = AUTHORISED`

		</details>

		<details>
		<summary><strong>3. Retrieve available contracts</strong></summary>

		  - The contract with a warranty must be the same one used to initiate the portability.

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

		  - The contract with a warranty must be the same one used to initiate the portability.

		```
		GET /contracts/{contractId}/warranties
		```

		**Expected result:**

		  - `status_code = 200`
		  - `Validate that it contains contracts with warranties`

		**Store:**

		  - `All contracts with warranties`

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
		<summary><strong>6. Retrieve the Details of the Contract eligible for portability</strong></summary>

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
		<summary><strong>7. Retrieve Scheduled Instalments</strong></summary>

		```
		GET /loans/contracts/{contractId}/scheduled-instalments
		```

		**Expected result:**

		  - `status_code = 200`

		**Store:**

		  - `dueInstalments`

		</details>

		<details>
		<summary><strong>8. Retrieve Payment Information</strong></summary>

		```
		GET /loans/contracts/{contractId}/payments
		```

		**Expected result:**

		  - `status_code = 200`

		**Store:**

		  - `contractOutstandingBalance`

		</details>

		<details>
		<summary><strong>9. Create Portability Request</strong></summary>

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
		<summary><strong>10. Retrieve the created portability</strong></summary>

		  - Call the GET for 10 minutes while the contract state is `status = RECEIVED or PENDING`
		  - The final contract state at this step must be `status = ACCEPTED_SETTLEMENT_IN_PROGRESS`

		```
		GET /portabilities/{portabilityId}
		```

		**Expected result:**

		  - `status_code = 200`
		  - `status = ACCEPTED_SETTLEMENT_IN_PROGRESS`

		</details>

		<details>
		<summary><strong>11. Retrieve details for payment</strong></summary>

		```
		GET /portabilities/{portabilityId}/account-data
		```

		**Expected result:**

		  - `status_code = 200`

		**Store:**

		  - `ispb`
		  - `branchCode`
		  - `hasFinancialAgent`

		</details>

		<details>
		<summary><strong>12. Inform contract settlement</strong></summary>

		**Request body:**

		  - `paymentAmount = contractOutstandingBalance`

		```
		POST /portabilities/{portabilityId}/payment
		```

		**Expected result:**

		  - `HTTP Status = 202`

		</details>

		<details>
		<summary><strong>13. Retrieve portability</strong></summary>

		  - Call the GET for 10 minutes while the contract state is `status = ACCEPTED_SETTLEMENT_IN_PROGRESS`
		  - The final contract state at this step must be `status = ACCEPTED_SETTLEMENT_COMPLETED`

		```
		GET /portabilities/{portabilityId}
		```

		**Expected result:**

		  - `status_code = 200`
		  - `status = ACCEPTED_SETTLEMENT_COMPLETED`

		</details>

		<details>
		<summary><strong>14. Retrieve portability</strong></summary>

		  - Call the GET for 10 minutes while the contract state is `status = ACCEPTED_SETTLEMENT_COMPLETED`
		  - The final contract state at this step must be `status = PORTABILITY_COMPLETED`

		```
		GET /portabilities/{portabilityId}
		```

		**Expected result:**

		  - `status_code = 200`
		  - `status = PORTABILITY_COMPLETED`
		  - `loanSettlementInstruction.settlementDateTime = present`
		  - `loanSettlementInstruction.settlementAmount.amount = present`
		  - `loanSettlementInstruction.settlementAmount.currency = present`
		  - `loanSettlementInstruction.transactionId = present`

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
public class CreditPortabilityApiPortabilityWithWarrantyTestModuleV1n1 extends AbstractCreditPortabilityAdditionalPathTestModule {

	@Override
	protected boolean requiresWarrantyCheck() {
		return true;
	}

	@Override
	protected boolean requiresInterestRatesCheck() {
		return true;
	}

	@Override
	protected Class<? extends Condition> validateContractWarranty() {
		return CheckContractHasWarranty.class;
	}

	@Override
	protected boolean enablePaymentFlowAndExtractContractOutstandingBalance() { return true; }

	@Override
	protected Class<? extends Condition> ensureFinalStatusAfterPolling() {
		return EnsureContractStatusWasAcceptedSettlementInProgress.class;
	}

	@Override
	protected Class<? extends Condition> getPollStatusConditionAfterPayment() {
		return CheckPortabilityStatusWasAcceptedSettlementCompleted.class;
	}

	@Override
	protected boolean enablePollingGetPortabilityId() {
		return true;
	}

	@Override
	protected boolean enableGetAccount() {
		return true;
	}

	@Override
	protected boolean enableCreateClientCredentialsToken() {
		return true;
	}

	@Override
	protected String getPollPortabilityPaymentTitle() {
		return ContractCreditPortabilityStatusEnum.ACCEPTED_SETTLEMENT_COMPLETED.toString();
	}

	@Override
	protected boolean enablePostPortabibilityPayment() {
		return true;
	}

	@Override
	protected Class<? extends Condition> getExpectedPortabilityPaymentResponseCode() {
		return EnsureResourceResponseCodeWas202.class;
	}

	@Override
	protected boolean enablePollingGetPortabilityIdAfterPayment() {
		return true;
	}

	@Override
	protected boolean enablePollingGetPortabilityAfterPostPayment() {
		return true;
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
	protected Class<? extends OpenApiValidator> setGetCreditPortabilityIdentificationDataOASValidator() {
		return GetCreditPortabilityIdentificationOASValidatorV1n1.class;
	}

	@Override
	protected Class<? extends Condition> getCreditPortabilityRequestPreparer() {
		return PreparePortabilityRequestV1n1.class;
	}

	@Override
	protected Class<? extends OpenApiValidator> setPatchCreditPortabilityIdentificationOASValidator() {
		return PatchCreditPortabilityIdentificationOASValidatorV1n1.class;
	}
}
