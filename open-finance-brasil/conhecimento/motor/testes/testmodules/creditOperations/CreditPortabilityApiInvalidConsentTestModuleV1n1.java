package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.testmodules.v1n1;


import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.SetProtectedResourceUrlToCreditPortabilityAccountData;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.SetProtectedResourceUrlToCreditPortabilityCancelEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.SetProtectedResourceUrlToCreditPortabilityEligibility;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.SetProtectedResourceUrlToCreditPortabilityPaymentEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.SetProtectedResourceUrlToCreditPortabilityPortabilitiesEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.SetProtectedResourceUrlToCreditPortabilityStatus;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.abstracts.AbstractCreditPortabilityInvalidConsentTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.LoadConsentsAccessToken;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.PreparePortabilityCancellationWithReason;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.PreparePortabilityPaymentRequestWithAmountEqualToCTB;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.PreparePortabilityRequestV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas403;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.GetCreditPortabilityAccountDataOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.GetCreditPortabilityEligibilityOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.GetCreditPortabilityIdentificationOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.PatchCreditPortabilityIdentificationOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.PostCreditPortabilitiesOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.PostCreditPortabilityIdentificationPaymentOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.ScopesAndPermissionsBuilder;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFCategoryEnum;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFScopesEnum;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "credit-portability_api_invalid-consent_test-module_v1-1",
	displayName = "credit-portability_api_invalid-consent_test-module_v1-1",
	summary = """
		**Versioning**

		  - produtos\\portabilidadeDeCredito\\creditoPessoalSemConsignacao\\swaggers\\1.1.0-rc.1.yaml

		**Scenario: Ensure that the portability endpoints cannot be called with a permission different than Loans.**

		  - Ensure that all portabilities API endpoints reject requests made with tokens associated with consents that do not have the Loans (Credit Operations) permission.

		**Preconditions**

		  - This test requires the user to have a product of type productSubType=CREDITO_PESSOAL_SEM_CONSIGNACAO
		  - At least one contract without a warranty link on the /warranties endpoint
		  - At least one eligible and available contract on the /portability-eligibility endpoint with Status=DISPONIVEL and isEligible=TRUE

		**Test Flow**

		<details>
		<summary><strong>1. Create Consent with Credit Operations permission</strong></summary>

		**Permission groups:**

		  - `Credit Operations`

		**Request body:**

		  - `permissions=[required permissions]`
		  - `loggedUser.document.identification = user cpf`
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

		**Store:**

		  - `All contracts without warranties`

		</details>

		<details>
		<summary><strong>5. Fetch a contract eligible for portability</strong></summary>

		```
		GET /credit-operations/{contractId}/portability-eligibility
		```

		**Expected result:**

		  - `status_code = 200`
		  - `Find a contract with status=DISPONIVEL and isEligible=TRUE`

		**Store:**

		  - `contractId`
		  - `companyCnpj`
		  - `instalmentPeriodicity`
		  - `dueInstalments`
		  - `contractOutstandingBalance`
		  - `portabilityId (created earlier for the validations below)`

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
		<summary><strong>8. Fetch payment information</strong></summary>

		```
		GET /loans/contracts/{contractId}/payments
		```

		**Expected result:**

		  - `status_code = 200`

		**Store:**

		  - `contractOutstandingBalance`

		</details>

		<details>
		<summary><strong>9. Create portability with the correct permission to obtain portabilityId</strong></summary>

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
		<summary><strong>10. Create consent with Customers permissions (without Loans)</strong></summary>

		  - Create a consent with Customer Personal or Customer Business permissions, without the Loans permission.

		**Request body:**

		  - `permissions = ["CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ", "CUSTOMERS_PERSONAL_ADITTIONALINFO_READ", "RESOURCES_READ"]`

		```
		POST /consents
		```

		**Expected result:**

		  - `HTTP Status = 201`
		  - `status = AWAITING_AUTHORISATION`

		**Store:**

		  - `consentIdCustomer`
		  - `tokenCustomer`
		  - `clientCredentialsToken`

		</details>

		<details>
		<summary><strong>11. Authorize Customers consent</strong></summary>

		```
		GET /consents/{consentIdCustomer}
		```

		**Expected result:**

		  - `status_code = 200`
		  - `status = AUTHORISED`

		</details>

		<details>
		<summary><strong>12. Validate error on GET /portability-eligibility with Customers token</strong></summary>

		  - Use the token associated with the consent with Customers permissions.

		**Permission groups:**

		  - `Authorization = tokenCustomer`

		```
		GET /credit-operations/{contractId}/portability-eligibility
		```

		**Expected result:**

		  - `HTTP Status = 403`

		</details>

		<details>
		<summary><strong>13. Validate error on POST /portabilities with Customers token</strong></summary>

		**Request body:**

		  - `institution.creditor.companyCnpj = companyCnpj`
		  - `instalmentPeriodicity = instalmentPeriodicity`
		  - `proposedContract.totalNumberOfInstalments = dueInstalments`
		  - `contractAmount = contractOutstandingBalance`
		  - `Authorization = tokenCustomer`

		```
		POST /portabilities
		```

		**Expected result:**

		  - `HTTP Status = 403`

		</details>

		<details>
		<summary><strong>14. Validate error on GET /portabilities/{portabilityId} with Customers client_credentials</strong></summary>

		  - Use the client_credentials token used to create the Customers consent.

		**Permission groups:**

		  - `Authorization = clientCredentialsToken`

		```
		GET /portabilities/{portabilityId}
		```

		**Expected result:**

		  - `HTTP Status = 403`

		</details>

		<details>
		<summary><strong>15. Validate error on PATCH /portabilities/{portabilityId}/cancel with Customers client_credentials</strong></summary>

		**Permission groups:**

		  - `Authorization = clientCredentialsToken`

		```
		PATCH /portabilities/{portabilityId}/cancel
		```

		**Expected result:**

		  - `HTTP Status = 403`

		</details>

		<details>
		<summary><strong>16. Validate error on GET /portabilities/{portabilityId}/account-data with Customers client_credentials</strong></summary>

		**Permission groups:**

		  - `Authorization = clientCredentialsToken`

		```
		GET /portabilities/{portabilityId}/account-data
		```

		**Expected result:**

		  - `HTTP Status = 403`

		</details>

		<details>
		<summary><strong>17. Validate error on POST /portabilities/{portabilityId}/payment with Customers client_credentials</strong></summary>

		**Permission groups:**

		  - `Authorization = clientCredentialsToken`

		```
		POST /portabilities/{portabilityId}/payment
		```

		**Expected result:**

		  - `HTTP Status = 403`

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
public class CreditPortabilityApiInvalidConsentTestModuleV1n1 extends AbstractCreditPortabilityInvalidConsentTestModule {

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
	protected void prepareIncorrectPermissions() {
		ScopesAndPermissionsBuilder scopesAndPermissionsBuilder = new ScopesAndPermissionsBuilder(env, eventLog);
		String productType = env.getString("config", "consent.productType");
		OPFCategoryEnum category = productType.equals("business")
			? OPFCategoryEnum.BUSINESS_REGISTRATION_DATA
			: OPFCategoryEnum.PERSONAL_REGISTRATION_DATA;
		scopesAndPermissionsBuilder
			.addPermissionsBasedOnCategory(category)
			.addScopesBasedOnCategory(category)
			.addScopes(OPFScopesEnum.OPEN_ID)
			.build();
	}

	@Override
	protected void requestResourcesWithIncorrectPermissions() {
		saveAuthorizationCode();
		checkConsentAuthorisedStatus();

		callGetCreditPortabilityEndpoint("Calling GET /credit-operations/{contractId}/portability-eligibility endpoint using token linked to the consent with customer permissions",
			SetProtectedResourceUrlToCreditPortabilityEligibility.class,
			EnsureResourceResponseCodeWas403.class
		);

		callPostPatchCreditPortabilityEndpoint("Calling POST /portabilities endpoint using token linked to the consent with customer permissions",
			true, SetProtectedResourceUrlToCreditPortabilityPortabilitiesEndpoint.class, PreparePortabilityRequestV1n1.class,
			true, EnsureResourceResponseCodeWas403.class
		);

		callAndStopOnFailure(LoadConsentsAccessToken.class);

		callGetCreditPortabilityEndpoint("Calling GET /portabilities/{portabilityId} endpoint using a client_credentials token",
			SetProtectedResourceUrlToCreditPortabilityStatus.class,
			EnsureResourceResponseCodeWas403.class
		);

		callPostPatchCreditPortabilityEndpoint("Calling PATCH /portabilities/{portabilityId}/cancel endpoint using a client_credentials token",
			false, SetProtectedResourceUrlToCreditPortabilityCancelEndpoint.class, PreparePortabilityCancellationWithReason.class,
			true, EnsureResourceResponseCodeWas403.class
		);

		callGetCreditPortabilityEndpoint("Calling GET portabilities/{portabilityId}/account-data endpoint using a client_credentials token",
			SetProtectedResourceUrlToCreditPortabilityAccountData.class,
			EnsureResourceResponseCodeWas403.class
		);

		callPostPatchCreditPortabilityEndpoint("Calling POST /portabilities/{portabilityId}/payment endpoint using a client_credentials token",
			true, SetProtectedResourceUrlToCreditPortabilityPaymentEndpoint.class, PreparePortabilityPaymentRequestWithAmountEqualToCTB.class,
			false, EnsureResourceResponseCodeWas403.class
		);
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
