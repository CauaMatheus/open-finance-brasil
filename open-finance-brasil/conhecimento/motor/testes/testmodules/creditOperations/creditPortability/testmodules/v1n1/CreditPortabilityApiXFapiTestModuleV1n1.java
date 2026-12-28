package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.testmodules.v1n1;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.CheckForFAPIInteractionIdInResourceResponse;
import net.openid.conformance.condition.client.EnsureMatchingFAPIInteractionId;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.abstracts.AbstractCreditPortabilityXFapiTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.PreparePortabilityRequestV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas400;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.GetCreditPortabilityAccountDataOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.GetCreditPortabilityEligibilityOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.GetCreditPortabilityIdentificationOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.PatchCreditPortabilityIdentificationOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.PostCreditPortabilitiesOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.PostCreditPortabilityIdentificationPaymentOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.OpenApiValidatorSequence;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "credit-portability_api_x-fapi_test-module_v1-1",
	displayName = "credit-portability_api_x-fapi_test-module_v1-1",
	summary = """
		**Versioning**

		  - produtos\\portabilidadeDeCredito\\creditoPessoalSemConsignacao\\swaggers\\1.1.0-rc.1.yaml

		**Scenario: Ensure that the x-fapi-interaction-id is correctly sent at the requests for all endpoints.**

		  - Ensure that all portability API endpoints return HTTP 400 when the x-fapi-interaction-id is absent or invalid, and that the value sent is returned in the response when valid.

		**Preconditions**

		  - This test requires the user to have a product of type productSubType=CREDITO_PESSOAL_SEM_CONSIGNACAO
		  - At least one contract without a warranty at the /warranties endpoint
		  - At least one eligible and available contract at the /portability-eligibility endpoint with Status=DISPONIVEL and isEligible=TRUE

		**Test Flow**

		<details>
		<summary><strong>1. Create Consent</strong></summary>

		**Permission groups:**

		  - `Credit Operations`

		**Request body:**

		  - `loggedUser.document.identification = user's cpf`
		  - `loggedUser.document.rel = "CPF"`

		```
		POST /consents
		```

		**Expected result:**

		  - `HTTP Status = 201`
		  - `status = AWAITING_AUTHORISATION`

		**Store:**

		  - `consentId`

		</details>

		<details>
		<summary><strong>2. Authorize Consent</strong></summary>

		  - Redirect the user to authorize consent.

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
		<summary><strong>4. Retrieve warranties for each contract</strong></summary>

		```
		GET /contracts/{contractId}/warranties
		```

		**Expected result:**

		  - `status_code = 200`

		**Store:**

		  - `All contracts without warranties`

		</details>

		<details>
		<summary><strong>5. Validate error on GET /portability-eligibility without x-fapi-interaction-id</strong></summary>

		  - Make the call without the x-fapi-interaction-id header.

		```
		GET /credit-operations/{contractId}/portability-eligibility
		```

		**Expected result:**

		  - `HTTP Status = 400`
		  - `x-fapi-interaction-id present in the response`

		</details>

		<details>
		<summary><strong>6. Validate error on GET /portability-eligibility with invalid x-fapi-interaction-id</strong></summary>

		  - Make the call with an invalid value in the x-fapi-interaction-id header.

		```
		GET /credit-operations/{contractId}/portability-eligibility
		```

		**Expected result:**

		  - `HTTP Status = 400`
		  - `valid x-fapi-interaction-id present in the response`

		</details>

		<details>
		<summary><strong>7. Retrieve eligible contract with valid x-fapi-interaction-id</strong></summary>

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
		<summary><strong>8. Retrieve details of the eligible contract</strong></summary>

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
		<summary><strong>9. Retrieve scheduled instalments</strong></summary>

		```
		GET /loans/contracts/{contractId}/scheduled-instalments
		```

		**Expected result:**

		  - `status_code = 200`

		**Store:**

		  - `dueInstalments`

		</details>

		<details>
		<summary><strong>10. Retrieve payment information</strong></summary>

		```
		GET /loans/contracts/{contractId}/payments
		```

		**Expected result:**

		  - `status_code = 200`

		**Store:**

		  - `contractOutstandingBalance`

		</details>

		<details>
		<summary><strong>11. Validate error on POST /portabilities without x-fapi-interaction-id</strong></summary>

		**Request body:**

		  - `institution.creditor.companyCnpj = companyCnpj`
		  - `instalmentPeriodicity = instalmentPeriodicity`
		  - `proposedContract.totalNumberOfInstalments = dueInstalments`
		  - `contractAmount = contractOutstandingBalance`

		```
		POST /portabilities
		```

		**Expected result:**

		  - `HTTP Status = 400`
		  - `x-fapi-interaction-id present in the response`

		</details>

		<details>
		<summary><strong>12. Validate error on POST /portabilities with invalid x-fapi-interaction-id</strong></summary>

		**Request body:**

		  - `institution.creditor.companyCnpj = companyCnpj`
		  - `instalmentPeriodicity = instalmentPeriodicity`
		  - `proposedContract.totalNumberOfInstalments = dueInstalments`
		  - `contractAmount = contractOutstandingBalance`

		```
		POST /portabilities
		```

		**Expected result:**

		  - `HTTP Status = 400`
		  - `valid x-fapi-interaction-id present in the response`

		</details>

		<details>
		<summary><strong>13. Create portability with valid x-fapi-interaction-id</strong></summary>

		**Request body:**

		  - `institution.creditor.companyCnpj = companyCnpj`
		  - `instalmentPeriodicity = instalmentPeriodicity`
		  - `proposedContract.totalNumberOfInstalments = dueInstalments`
		  - `contractAmount = contractOutstandingBalance`
		  - `x-fapi-interaction-id = valid uuid`

		```
		POST /portabilities
		```

		**Expected result:**

		  - `HTTP Status = 202`
		  - `x-fapi-interaction-id in the response = same value sent`

		**Store:**

		  - `portabilityId`

		</details>

		<details>
		<summary><strong>14. Validate error on GET /portabilities/{portabilityId} without x-fapi-interaction-id</strong></summary>

		```
		GET /portabilities/{portabilityId}
		```

		**Expected result:**

		  - `HTTP Status = 400`
		  - `x-fapi-interaction-id present in the response`

		</details>

		<details>
		<summary><strong>15. Validate error on GET /portabilities/{portabilityId} with invalid x-fapi-interaction-id</strong></summary>

		```
		GET /portabilities/{portabilityId}
		```

		**Expected result:**

		  - `HTTP Status = 400`
		  - `valid x-fapi-interaction-id present in the response`

		</details>

		<details>
		<summary><strong>16. Validate error on PATCH /portabilities/{portabilityId}/cancel without x-fapi-interaction-id</strong></summary>

		```
		PATCH /portabilities/{portabilityId}/cancel
		```

		**Expected result:**

		  - `HTTP Status = 400`
		  - `x-fapi-interaction-id present in the response`

		</details>

		<details>
		<summary><strong>17. Validate error on PATCH /portabilities/{portabilityId}/cancel with invalid x-fapi-interaction-id</strong></summary>

		```
		PATCH /portabilities/{portabilityId}/cancel
		```

		**Expected result:**

		  - `HTTP Status = 400`
		  - `valid x-fapi-interaction-id present in the response`

		</details>

		<details>
		<summary><strong>18. Validate error on GET /portabilities/{portabilityId}/account-data without x-fapi-interaction-id</strong></summary>

		```
		GET /portabilities/{portabilityId}/account-data
		```

		**Expected result:**

		  - `HTTP Status = 400`
		  - `x-fapi-interaction-id present in the response`

		</details>

		<details>
		<summary><strong>19. Validate error on GET /portabilities/{portabilityId}/account-data with invalid x-fapi-interaction-id</strong></summary>

		```
		GET /portabilities/{portabilityId}/account-data
		```

		**Expected result:**

		  - `HTTP Status = 400`
		  - `valid x-fapi-interaction-id present in the response`

		</details>

		<details>
		<summary><strong>20. Validate error on POST /portabilities/{portabilityId}/payment without x-fapi-interaction-id</strong></summary>

		```
		POST /portabilities/{portabilityId}/payment
		```

		**Expected result:**

		  - `HTTP Status = 400`
		  - `x-fapi-interaction-id present in the response`

		</details>

		<details>
		<summary><strong>21. Validate error on POST /portabilities/{portabilityId}/payment with invalid x-fapi-interaction-id</strong></summary>

		```
		POST /portabilities/{portabilityId}/payment
		```

		**Expected result:**

		  - `HTTP Status = 400`
		  - `valid x-fapi-interaction-id present in the response`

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

public class CreditPortabilityApiXFapiTestModuleV1n1 extends AbstractCreditPortabilityXFapiTestModule {

	@Override
	protected boolean requiresWarrantyCheck() {
		return true;
	}

	@Override
	protected boolean requiresInterestRatesCheck() {
		return true;
	}

	@Override
	protected Class<? extends Condition> getExpectedPatchPortabilityResponseCode() {
		return EnsureResourceResponseCodeWas400.class;
	}

	@Override
	protected String getPortabilityRequestTitle() {
		return "Call the POST /portabilities endpoint with valid x-fapi-interaction-id and the parameters as specified in the test description";
	}

	@Override
	protected void validateStep(Class<? extends Condition> expectedStatusCode, Class<? extends OpenApiValidator> validatorClass) {
		runInBlock(String.format("Expect %s - Validate the response according to the specification & ensure x-fapi-interaction-id is the same one sent back", expectedStatusCode), () -> {
			call(new OpenApiValidatorSequence(expectedStatusCode, validatorClass));
			callAndContinueOnFailure(CheckForFAPIInteractionIdInResourceResponse.class, Condition.ConditionResult.FAILURE, "FAPI1-BASE-6.2.1-11");
			callAndStopOnFailure(EnsureMatchingFAPIInteractionId.class);
		});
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
	protected Class<? extends Condition> getCreditPortabilityRequestPreparer() {
		return PreparePortabilityRequestV1n1.class;
	}
}
