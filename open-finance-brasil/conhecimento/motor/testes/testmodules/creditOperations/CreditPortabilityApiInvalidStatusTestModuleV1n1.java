package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.testmodules.v1n1;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.ContractCreditPortabilityEligibilityStatusEnum;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.abstracts.AbstractCreditPortabilityCorePathTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.loans.PrepareUrlForFetchingLoanContractInstallmentsResource;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetLoansV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.PreparePortabilityRequestV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas422;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.ensureErrorResponse.EnsureErrorResponseCodeFieldWasContratoNaoElegivel;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.ensureErrorResponse.EnsureErrorResponseCodeFieldWasEmAndamento;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.GetCreditPortabilityAccountDataOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.GetCreditPortabilityEligibilityOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.GetCreditPortabilityIdentificationOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.PatchCreditPortabilityIdentificationOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.PostCreditPortabilitiesOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.PostCreditPortabilityIdentificationPaymentOASValidatorV1n1;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "credit-portability_api_invalid-status_test-module_v1-1",
	displayName = "credit-portability_api_invalid-status_test-module_v1-1",
	summary = """
		**Versioning**

		  - produtos\\portabilidadeDeCredito\\creditoPessoalSemConsignacao\\swaggers\\1.1.0-rc.1.yaml

		**Scenario: Ensure that a portability request is rejected when the contract has status EM_ANDAMENTO or is not eligible.**

		  - Ensure that the POST /portabilities endpoint returns HTTP 422 with the errors EM_ANDAMENTO and CONTRATO_NAO_ELEGIVEL when the contract already has a portability in progress or is not eligible for portability.

		**Preconditions**

		  - This test requires the user to have at least two contracts of type productSubType=CREDITO_PESSOAL_SEM_CONSIGNACAO
		  - One contract with portability-eligibility status=EM_ANDAMENTO and isEligible=TRUE
		  - Another contract with isEligible=FALSE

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
		<summary><strong>5. Retrieve contract with status EM_ANDAMENTO and isEligible=TRUE</strong></summary>

		  - Iterate through the contracts until finding one with status=EM_ANDAMENTO and isEligible=TRUE.

		```
		GET /credit-operations/{contractId}/portability-eligibility
		```

		**Expected result:**

		  - `status_code = 200`
		  - `isEligible = TRUE`
		  - `status = EM_ANDAMENTO`

		**Store:**

		  - `contractIdEmAndamento`
		  - `companyCnpj`

		</details>

		<details>
		<summary><strong>6. Retrieve details of the EM_ANDAMENTO contract</strong></summary>

		```
		GET /loans/contracts/{contractIdEmAndamento}
		```

		**Expected result:**

		  - `status_code = 200`
		  - `Validate that the contract contains a taxType=NOMINAL with taxPeriodicity=AA`
		  - `Validate that the contract contains a taxType=EFETIVA with taxPeriodicity=AA`

		**Store:**

		  - `instalmentPeriodicity`

		</details>

		<details>
		<summary><strong>7. Retrieve scheduled instalments of the EM_ANDAMENTO contract</strong></summary>

		```
		GET /loans/contracts/{contractIdEmAndamento}/scheduled-instalments
		```

		**Expected result:**

		  - `status_code = 200`

		**Store:**

		  - `dueInstalments`

		</details>

		<details>
		<summary><strong>8. Retrieve payment information of the EM_ANDAMENTO contract</strong></summary>

		```
		GET /loans/contracts/{contractIdEmAndamento}/payments
		```

		**Expected result:**

		  - `status_code = 200`

		**Store:**

		  - `contractOutstandingBalance`

		</details>

		<details>
		<summary><strong>9. Validate EM_ANDAMENTO error when attempting to create portability</strong></summary>

		**Request body:**

		  - `institution.creditor.companyCnpj = companyCnpj`
		  - `instalmentPeriodicity = instalmentPeriodicity`
		  - `proposedContract.totalNumberOfInstalments = dueInstalments`
		  - `contractAmount = contractOutstandingBalance`

		```
		POST /portabilities
		```

		**Expected result:**

		  - `HTTP Status = 422`
		  - `errors[0].code = EM_ANDAMENTO`

		</details>

		<details>
		<summary><strong>10. Retrieve contract with isEligible=FALSE</strong></summary>

		  - Iterate through the contracts until finding one with isEligible=FALSE.

		```
		GET /credit-operations/{contractId}/portability-eligibility
		```

		**Expected result:**

		  - `status_code = 200`
		  - `isEligible = FALSE`

		**Store:**

		  - `contractIdInelegivel`

		</details>

		<details>
		<summary><strong>11. Retrieve details of the ineligible contract</strong></summary>

		```
		GET /loans/contracts/{contractIdInelegivel}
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
		<summary><strong>12. Retrieve scheduled instalments of the ineligible contract</strong></summary>

		```
		GET /loans/contracts/{contractIdInelegivel}/scheduled-instalments
		```

		**Expected result:**

		  - `status_code = 200`

		**Store:**

		  - `dueInstalments`

		</details>

		<details>
		<summary><strong>13. Retrieve payment information of the ineligible contract</strong></summary>

		```
		GET /loans/contracts/{contractIdInelegivel}/payments
		```

		**Expected result:**

		  - `status_code = 200`

		**Store:**

		  - `contractOutstandingBalance`

		</details>

		<details>
		<summary><strong>14. Validate CONTRATO_NAO_ELEGIVEL error when attempting to create portability</strong></summary>

		**Request body:**

		  - `institution.creditor.companyCnpj = companyCnpj`
		  - `instalmentPeriodicity = instalmentPeriodicity`
		  - `proposedContract.totalNumberOfInstalments = dueInstalments`
		  - `contractAmount = contractOutstandingBalance`

		```
		POST /portabilities
		```

		**Expected result:**

		  - `HTTP Status = 422`
		  - `errors[0].code = CONTRATO_NAO_ELEGIVEL`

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
public class CreditPortabilityApiInvalidStatusTestModuleV1n1 extends AbstractCreditPortabilityCorePathTestModule {

	@Override
	protected boolean requiresWarrantyCheck() {
		return true;
	}

	@Override
	protected boolean requiresInterestRatesCheck() {
		return true;
	}

	@Override
	protected Class<? extends Condition> getExpectedPostPortabilityResponseCode() {
		return EnsureResourceResponseCodeWas422.class;
	}

	@Override
	protected boolean shouldExtractPortabilityId() {
		return false;
	}

	@Override
	protected String getExpectedPortabilityEligibilityStatus() {
		return ContractCreditPortabilityEligibilityStatusEnum.EM_ANDAMENTO.name();
	}

	@Override
	protected void requestProtectedResource() {
		env.putString("expected_portability_error_code", "EM_ANDAMENTO");
		super.requestProtectedResource();

		env.putBoolean("expected_portability_isEligible", false);
		env.putBoolean("onlyIsEligibleCheck", true);
		searchForEligibleContractAndSave();

		callAndStopOnFailure(GetLoansV2Endpoint.class);
		callAndStopOnFailure(PrepareUrlForFetchingLoanContractInstallmentsResource.class);
		preCallProtectedResource("GET Loans Contracts/{contractId}/scheduled-instalments");
		eventLog.startBlock("Expect 200 - Validate the GET Loans Contracts/{contractId}/scheduled-instalments response");
		call(validateGetLoansContract());
		eventLog.endBlock();
		executePaymentFlowAndExtractContractOutstandingBalance();
		eventLog.endBlock();

		env.putString("expected_portability_error_code", "CONTRATO_NAO_ELEGIVEL");
		performPortabilityRequestFlow(getPortabilityRequestTitle(), shouldExtractPortabilityId());
	}

	@Override
	protected void validatePortabilityResponseParticularSteps() {
		var expectedErrorCode = env.getString("expected_portability_error_code");
		if (expectedErrorCode.equals("EM_ANDAMENTO")) {
			validateErrorResponseCode(EnsureErrorResponseCodeFieldWasEmAndamento.class);
		} else if (expectedErrorCode.equals("CONTRATO_NAO_ELEGIVEL")) {
			validateErrorResponseCode(EnsureErrorResponseCodeFieldWasContratoNaoElegivel.class);
		} else {
			throw new IllegalStateException("Unexpected error code: " + expectedErrorCode);
		}
	}

	@Override
	protected boolean enablePaymentFlowAndExtractContractOutstandingBalance() {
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
