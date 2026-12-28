package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.testmodules.v1n1;


import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.abstracts.AbstractCreditPortabilityInvalidTokenTestModule;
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
	testName = "credit-portability_api_invalid-token_test-module_v1-1",
	displayName = "credit-portability_api_invalid-token_test-module_v1-1",
	summary = """
		**Versioning**

		  - produtos\\portabilidadeDeCredito\\creditoPessoalSemConsignacao\\swaggers\\1.1.0-rc.1.yaml

		**Scenario: Ensure that the portability endpoints cannot be called with the incorrect grant type.**

		  - Ensure that all portability API endpoints reject requests made with the wrong grant type, validating that endpoints requiring authorization_code reject client_credentials and vice versa.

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

		**Store:**

		  - `All contracts without warranties`

		</details>

		<details>
		<summary><strong>5. Validate error on GET /portability-eligibility with client_credentials token</strong></summary>

		  - The /portability-eligibility endpoint requires authorization_code. Sending with client_credentials must be rejected.

		**Permission groups:**

		  - `Authorization = token with client_credentials grant`

		```
		GET /credit-operations/{contractId}/portability-eligibility
		```

		**Expected result:**

		  - `HTTP Status = 401 or 403`

		</details>

		<details>
		<summary><strong>6. Retrieve eligible contract with the correct authorization_code token</strong></summary>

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
		<summary><strong>7. Retrieve details of the eligible contract</strong></summary>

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
		<summary><strong>8. Retrieve scheduled instalments</strong></summary>

		```
		GET /loans/contracts/{contractId}/scheduled-instalments
		```

		**Expected result:**

		  - `status_code = 200`

		**Store:**

		  - `dueInstalments`

		</details>

		<details>
		<summary><strong>9. Retrieve payment information</strong></summary>

		```
		GET /loans/contracts/{contractId}/payments
		```

		**Expected result:**

		  - `status_code = 200`

		**Store:**

		  - `contractOutstandingBalance`

		</details>

		<details>
		<summary><strong>10. Validate error on POST /portabilities with client_credentials token</strong></summary>

		  - The POST /portabilities endpoint requires authorization_code. Sending with client_credentials must be rejected.

		**Request body:**

		  - `institution.creditor.companyCnpj = companyCnpj`
		  - `instalmentPeriodicity = instalmentPeriodicity`
		  - `proposedContract.totalNumberOfInstalments = dueInstalments`
		  - `contractAmount = contractOutstandingBalance`
		  - `Authorization = token with client_credentials grant`

		```
		POST /portabilities
		```

		**Expected result:**

		  - `HTTP Status = 401 or 403`

		</details>

		<details>
		<summary><strong>11. Create portability with the correct authorization_code token</strong></summary>

		**Request body:**

		  - `institution.creditor.companyCnpj = companyCnpj`
		  - `instalmentPeriodicity = instalmentPeriodicity`
		  - `proposedContract.totalNumberOfInstalments = dueInstalments`
		  - `contractAmount = contractOutstandingBalance`
		  - `Authorization = token with authorization_code grant`

		```
		POST /portabilities
		```

		**Expected result:**

		  - `HTTP Status = 202`

		**Store:**

		  - `portabilityId`

		</details>

		<details>
		<summary><strong>12. Validate error on GET /portabilities/{portabilityId} with authorization_code token</strong></summary>

		  - The GET /portabilities/{portabilityId} endpoint requires client_credentials. Sending with authorization_code must be rejected.

		**Permission groups:**

		  - `Authorization = token with authorization_code grant`

		```
		GET /portabilities/{portabilityId}
		```

		**Expected result:**

		  - `HTTP Status = 401 or 403`

		</details>

		<details>
		<summary><strong>13. Validate error on PATCH /portabilities/{portabilityId}/cancel with authorization_code token</strong></summary>

		**Permission groups:**

		  - `Authorization = token with authorization_code grant`

		```
		PATCH /portabilities/{portabilityId}/cancel
		```

		**Expected result:**

		  - `HTTP Status = 401 or 403`

		</details>

		<details>
		<summary><strong>14. Validate error on GET /portabilities/{portabilityId}/account-data with authorization_code token</strong></summary>

		**Permission groups:**

		  - `Authorization = token with authorization_code grant`

		```
		GET /portabilities/{portabilityId}/account-data
		```

		**Expected result:**

		  - `HTTP Status = 401 or 403`

		</details>

		<details>
		<summary><strong>15. Validate error on POST /portabilities/{portabilityId}/payment with authorization_code token</strong></summary>

		**Permission groups:**

		  - `Authorization = token with authorization_code grant`

		```
		POST /portabilities/{portabilityId}/payment
		```

		**Expected result:**

		  - `HTTP Status = 401 or 403`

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
public class CreditPortabilityApiInvalidTokenTestModuleV1n1 extends AbstractCreditPortabilityInvalidTokenTestModule {

	@Override
	protected boolean requiresWarrantyCheck() {
		return true;
	}

	@Override
	protected boolean requiresInterestRatesCheck() {
		return true;
	}

	@Override
	protected String getPortabilityRequestTitle() {
		return "Calling POST /portabilities endpoint with authorization_code grant and the parameters as specified in the test description";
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
