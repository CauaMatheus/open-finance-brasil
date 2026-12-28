package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.testmodules.v1;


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
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.PreparePortabilityRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas403;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.ScopesAndPermissionsBuilder;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFCategoryEnum;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFScopesEnum;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "credit-portability_api_invalid-consent_test-module_v1",
	displayName = "credit-portability_api_invalid-consent_test-module_v1",
	summary = """
		Ensure that the portabilities APIs cannot be called with a permission different then Loans.

		- Call the POST /consents endpoint with 'Credit Operations' permission group(s)
		- Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
		- Redirect the user to authorize consent
		- Call the GET /consents/{consentId} endpoint
		- Expect 201 - Validate Response and ensure status is AUTHORISED
		- Call the GET Loans Contracts endpoint
		- Expect 200 - Validate the response and retrieve all contractIds with productSubType as CREDITO_PESSOAL_SEM_CONSIGNACAO and companyCnpj [1]
		- Call GET /credit-operations/{contractId}/portability-eligibility with valid x-fapi-interaction-id, for each contractId until one is found with status "DISPONIVEL" and isEligible equal to 'TRUE'
		- Call the GET Loans Contracts/{contractId} endpoint
		- Expect 200 - Validate the response and retrieve instalmentPeriodicity [2]
		- Call the GET Loans Contracts/{contractId}/scheduled-instalments endpoint
		- Expect 200 - Validate the response and retrieve dueInstalments [3]
		- Call the GET Loans Contracts/{contractId}/payments endpoint
		- Expect 200 - Validate the response and retrieve contractOutstandingBalance [4]
		- Call the POST /portabilities endpoint, using the following values from the original contract:
		  - data.institution.creditor.companyCnpj = original companyCnpj [1]
		  - instalmentPeriodicity = original instalmentPeriodicity [2]
		  - proposedContract.totalNumberOfInstalments = original dueInstalments [3]
		  - contractAmount = original contractOutstandingBalance [4]
		- Expect 202 - Validate the response

		**1- Validate different permissions error in GET portability-eligibility endpoint**

		- Create a consent with all the permissions needed to access the Customer Personal or the Customer Business API ("CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ", "CUSTOMERS_PERSONAL_ADITTIONALINFO_READ", "RESOURCES_READ") or ("CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ", "CUSTOMERS_BUSINESS_ADITTIONALINFO_READ", "RESOURCES_READ")
		- Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
		- Redirect the user to authorize consent
		- Call the GET /consents/{consentId} endpoint
		- Expect 201 - Validate Response and ensure status is AUTHORISED
		- Call GET /credit-operations/{contractId}/portability-eligibility endpoint sending:
		  - Authorization = token linked to the consent with customer permissions
		- Expect a 403 - Validate error message

		**2- Validate the Behavior in POST/GET/PATCH portabilities endpoints**

		- Call the POST /portabilities endpoint using token linked to the consent with customer permissions and sending:
		  - data.institution.creditor.companyCnpj = original companyCnpj [1]
		  - instalmentPeriodicity = original instalmentPeriodicity [2]
		  - proposedContract.totalNumberOfInstalments = original dueInstalments [3]
		  - contractAmount = original contractOutstandingBalance [4]
		  - Authorization = token linked to the consent with customer permissions
		- Expect a 403 - Validate error message
		- Call the GET /portabilities/{portabilityId} endpoint sending:
		  - Authorization = token linked to the consent with customer permissions
		- Expect 403 - Validate error message
		- Call the PATCH /portabilities/{portabilityId}/cancel endpoint sending:
		  - Authorization = token linked to the consent with customer permissions
		- Expect 403 - Validate error message

		**3- Validate the Behavior in GET account-data endpoint**

		- Call the GET portabilities/{portabilityId}/account-data sending:
		  - Authorization = token linked to the consent with customer permissions
		- Expect 403 - Validate error message

		**4- Validate the Behavior in POST payment endpoint**

		- Call the POST /portabilities/{portabilityId}/payment endpoint sending:
		  - Authorization = token linked to the consent with customer permissions
		- Expect 403 - Validate error message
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
public class CreditPortabilityApiInvalidConsentTestModuleV1 extends AbstractCreditPortabilityInvalidConsentTestModule {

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
			true, SetProtectedResourceUrlToCreditPortabilityPortabilitiesEndpoint.class, PreparePortabilityRequest.class,
			true, EnsureResourceResponseCodeWas403.class
		);

		callAndStopOnFailure(LoadConsentsAccessToken.class);

		callGetCreditPortabilityEndpoint("Calling GET /portabilities/{portabilityId} endpoint using token linked to the consent with customer permissions",
			SetProtectedResourceUrlToCreditPortabilityStatus.class,
			EnsureResourceResponseCodeWas403.class
		);

		callPostPatchCreditPortabilityEndpoint("Calling PATCH /portabilities/{portabilityId}/cancel endpoint using token linked to the consent with customer permissions",
			false, SetProtectedResourceUrlToCreditPortabilityCancelEndpoint.class, PreparePortabilityCancellationWithReason.class,
			true, EnsureResourceResponseCodeWas403.class
		);

		callGetCreditPortabilityEndpoint("Calling GET portabilities/{portabilityId}/account-data endpoint using token linked to the consent with customer permissions",
			SetProtectedResourceUrlToCreditPortabilityAccountData.class,
			EnsureResourceResponseCodeWas403.class
		);

		callPostPatchCreditPortabilityEndpoint("Calling POST /portabilities/{portabilityId}/payment endpoint using token linked to the consent with customer permissions",
			true, SetProtectedResourceUrlToCreditPortabilityPaymentEndpoint.class, PreparePortabilityPaymentRequestWithAmountEqualToCTB.class,
			false, EnsureResourceResponseCodeWas403.class
		);
	}
}
