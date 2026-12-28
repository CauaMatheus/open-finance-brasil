package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.testmodules.v1n1;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.CheckPortabilityStatusWasAcceptedSettlementCompleted;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.ContractCreditPortabilityStatusEnum;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.EnsureContractStatusWasAcceptedSettlementInProgress;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.EnsureContractStatusWasPaymentIssue;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.abstracts.AbstractCreditPortabilityAdditionalPathTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.PreparePortabilityPaymentRequestWithAmountLowerThanCTB;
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
	testName = "credit-portability_api_portability-invalid-payment_test-module_v1-1",
	displayName = "credit-portability_api_portability-invalid-payment_test-module_v1-1",
	summary = """
		**Versioning**

		  - produtos\\portabilidadeDeCredito\\creditoPessoalSemConsignacao\\swaggers\\1.1.0-rc.1.yaml

		**Scenario: Ensure that a portability request reaches the PAYMENT_ISSUE status when a payment discrepancy is identified by the creditor institution.**

		  - Ensure that, when a payment is informed with a value lower than the contract's outstanding balance, the portability transitions to the PAYMENT_ISSUE status after the creditor identifies the inconsistency.

		**Preconditions**

		  - The system will poll for 10 minutes waiting for the status transitions: ACCEPTED_SETTLEMENT_IN_PROGRESS → ACCEPTED_SETTLEMENT_COMPLETED → PAYMENT_ISSUE.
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
		<summary><strong>10. Wait for the portability to reach ACCEPTED_SETTLEMENT_IN_PROGRESS</strong></summary>

		  - Call the GET for 10 minutes while the status is `status = RECEIVED or PENDING`
		  - The final state in this step must be `status = ACCEPTED_SETTLEMENT_IN_PROGRESS`

		```
		GET /portabilities/{portabilityId}
		```

		**Expected result:**

		  - `status_code = 200`
		  - `status = ACCEPTED_SETTLEMENT_IN_PROGRESS`

		</details>

		<details>
		<summary><strong>11. Fetch bank data for settlement</strong></summary>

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
		<summary><strong>12. Inform a payment with a value lower than the outstanding balance</strong></summary>

		  - Send a paymentAmount lower than the contractOutstandingBalance to simulate a payment discrepancy.

		**Request body:**

		  - `paymentAmount < contractOutstandingBalance`

		```
		POST /portabilities/{portabilityId}/payment
		```

		**Expected result:**

		  - `HTTP Status = 202`

		</details>

		<details>
		<summary><strong>13. Wait for the transition to ACCEPTED_SETTLEMENT_COMPLETED</strong></summary>

		  - Call the GET for 10 minutes while the status is `status = ACCEPTED_SETTLEMENT_IN_PROGRESS`
		  - The final state in this step must be `status = ACCEPTED_SETTLEMENT_COMPLETED`

		```
		GET /portabilities/{portabilityId}
		```

		**Expected result:**

		  - `status_code = 200`
		  - `status = ACCEPTED_SETTLEMENT_COMPLETED`

		</details>

		<details>
		<summary><strong>14. Wait for the transition to PAYMENT_ISSUE</strong></summary>

		  - Call the GET for 10 minutes while the status is `status = ACCEPTED_SETTLEMENT_COMPLETED`
		  - The final state in this step must be `status = PAYMENT_ISSUE`

		```
		GET /portabilities/{portabilityId}
		```

		**Expected result:**

		  - `status_code = 200`
		  - `status = PAYMENT_ISSUE`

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
public class CreditPortabilityApiPortabilityInvalidPaymentTestModuleV1n1 extends AbstractCreditPortabilityAdditionalPathTestModule {

	@Override
	protected boolean requiresWarrantyCheck() {
		return true;
	}

	@Override
	protected boolean requiresInterestRatesCheck() {
		return true;
	}

	@Override
	protected Class<? extends Condition> ensurePollFinalStatusAfterPayment() {
		return EnsureContractStatusWasPaymentIssue.class;
	}

	@Override
	protected void getPortabilityPaymentRequestPreparer() {
		callAndStopOnFailure(PreparePortabilityPaymentRequestWithAmountLowerThanCTB.class);
	}

	@Override
	protected Class<? extends Condition> ensureFinalStatusAfterPolling() {
		return EnsureContractStatusWasAcceptedSettlementInProgress.class;
	}

	@Override
	protected boolean enablePollingGetPortabilityId() {
		return true;
	}

	@Override
	protected boolean enablePostPortabibilityPayment() {
		return true;
	}

	@Override
	protected boolean enableCreateClientCredentialsToken() {
		return true;
	}

	@Override
	protected boolean enablePollingGetPortabilityIdAfterPayment() {
		return true;
	}

	@Override
	protected boolean enableGetAccount() {
		return true;
	}

	@Override
	protected String getExpectedPortabilityPaymentAmount() {
		return "lower";
	}

	@Override
	protected Class<? extends Condition> getExpectedPortabilityPaymentResponseCode() {
		return EnsureResourceResponseCodeWas202.class;
	}

	@Override
	protected String getPollPortabilityPaymentStatus() {
		return "PAYMENT_ISSUE";
	}

	@Override
	protected boolean enablePaymentFlowAndExtractContractOutstandingBalance() {
		return true;
	}

	@Override
	protected String getPollPortabilityPaymentTitle() {
		return ContractCreditPortabilityStatusEnum.ACCEPTED_SETTLEMENT_COMPLETED.toString();
	}

	@Override
	protected Class<? extends Condition> getPollStatusConditionAfterPayment() {
		return CheckPortabilityStatusWasAcceptedSettlementCompleted.class;
	}

	@Override
	protected boolean enablePollingGetPortabilityAfterPostPayment() { return  true; }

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
