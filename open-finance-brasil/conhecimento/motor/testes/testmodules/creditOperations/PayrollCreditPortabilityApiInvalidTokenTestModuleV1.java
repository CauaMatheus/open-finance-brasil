package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.testmodules.v1;


import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.abstracts.AbstractCreditPortabilityInvalidTokenTestModule;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "payroll-credit-portability_api_invalid-token_test-module_v1",
	displayName = "payroll-credit-portability_api_invalid-token_test-module_v1",
	summary = """
		Ensure that the portabilities endpoints cannot be called using the incorrect token grant type.

		This test requires the user to have at least one data.productSubTypeCategory = 'CONSIGNADO_SIAPE' contract with concurrent-management status as DISPONIVEL and isEligible as 'TRUE'.

		- Call the POST /consents endpoint with 'Credit Operations' permission group(s)
		- Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
		- Redirect the user to authorize consent
		- Call the GET /consents/{consentId} endpoint
		- Expect 200 - Validate Response and ensure status is AUTHORISED

		**1- Validate the Behavior in GET portability-eligibility endpoint**

		- Call the GET Loans Contracts endpoint
		- Expect 200 - Validate the response and retrieve all contractIds with productSubTypeCategory as CONSIGNADO_SIAPE and companyCnpj [1]
		- Call GET /credit-operations/{contractId}/portability-eligibility sending Authorization as token with client_credentials grant
		- Expect a 401 or 403 - Validate error message
		- Call GET /credit-operations/{contractId}/portability-eligibility with authorization_code grant, for each contractId until one is found with status "DISPONIVEL" and isEligible equal to 'TRUE'
		- Call the GET Loans Contracts/{contractId} endpoint
		- Expect 200 - Validate the response and retrieve instalmentPeriodicity [2]
		- Call the GET Loans Contracts/{contractId}/scheduled-instalments endpoint
		- Expect 200 - Validate the response and retrieve dueInstalments [3]
		- Call the GET Loans Contracts/{contractId}/payments endpoint
		- Expect 200 - Validate the response and retrieve contractOutstandingBalance [4]

		**2- Validate the Behavior in POST/GET/PATCH portabilities endpoints**

		- Call the POST /portabilities endpoint, sending the following values:
		  - data.institution.creditor.companyCnpj = original companyCnpj [1]
		  - instalmentPeriodicity = original instalmentPeriodicity [2]
		  - proposedContract.totalNumberOfInstalments = original dueInstalments [3]
		  - contractAmount = original contractOutstandingBalance [4]
		  - Authorization = token with client_credentials grant
		- Expect 401 or 403 - Validate error message
		- Call the POST /portabilities endpoint, sending the following values:
		  - data.institution.creditor.companyCnpj = original companyCnpj [1]
		  - instalmentPeriodicity = original instalmentPeriodicity [2]
		  - proposedContract.totalNumberOfInstalments = original dueInstalments [3]
		  - contractAmount = original contractOutstandingBalance [4]
		  - Authorization = token with authorization_code grant
		- Expect 202 - Validate the response according to the specification
		- Call the GET /portabilities/{portabilityId} endpoint sending Authorization as token with authorization_code grant
		- Expect 401 or 403 - Validate error message
		- Call the PATCH /portabilities/{portabilityId}/cancel endpoint sending Authorization as token with authorization_code grant
		- Expect 401 or 403 - Validate error message

		**3- Validate the Behavior in GET account-data endpoint**

		- Call the GET portabilities/{portabilityId}/account-data endpoint sending Authorization as token with authorization_code grant
		- Expect 401 or 403 - Validate error message

		**4- Validate the Behavior in POST payment endpoint**

		- Call the POST /portabilities/{portabilityId}/payment sending Authorization as token with authorization_code grant
		- Expect 401 or 403 - Validate error message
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
public class PayrollCreditPortabilityApiInvalidTokenTestModuleV1 extends AbstractCreditPortabilityInvalidTokenTestModule {

	@Override
	protected String getPortabilityRequestTitle() {
		return "Calling POST /portabilities endpoint with authorization_code grant and the parameters as specified in the test description";
	}

	@Override
	protected String getProductSubType() {
		return "CONSIGNADO_SIAPE";
	}

	@Override
	protected boolean isPayrollCreditPortability() {
		return true;
	}
}
