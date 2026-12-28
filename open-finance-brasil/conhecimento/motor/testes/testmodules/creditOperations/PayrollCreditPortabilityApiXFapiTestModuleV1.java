package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.testmodules.v1;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.CheckForFAPIInteractionIdInResourceResponse;
import net.openid.conformance.condition.client.EnsureMatchingFAPIInteractionId;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.abstracts.AbstractCreditPortabilityXFapiTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas400;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.OpenApiValidatorSequence;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "payroll-credit-portability_api_x-fapi_test-module_v1",
	displayName = "payroll-credit-portability_api_x-fapi_test-module_v1",
	summary = """
		Ensure that the x-fapi-interaction-id is correctly sent at the request for all endpoints.

		- Call the POST /consents endpoint with 'Credit Operations' permission group(s)
		- Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
		- Redirect the user to authorize consent
		- Call the GET /consents/{consentId} endpoint
		- Expect 200 - Validate Response and ensure status is AUTHORISED

		**1- Validate the Behavior in GET portability-eligibility endpoint**

		- Call the GET Loans Contracts endpoint
		- Expect 200 - Validate the response and retrieve all contractIds with productSubTypeCategory as CONSIGNADO_SIAPE and companyCnpj [1]
		- Call GET /credit-operations/{contractId}/portability-eligibility without the x-fapi-interaction-id
		- Expect 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
		- Call GET /credit-operations/{contractId}/portability-eligibility with an invalid x-fapi-interaction-id
		- Expect 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
		- Call GET /credit-operations/{contractId}/portability-eligibility with valid x-fapi-interaction-id, for each contractId until one is found with status "DISPONIVEL" and isEligible equal to 'TRUE'
		- Call the GET Loans Contracts/{contractId} endpoint
		- Expect 200 - Validate the response and retrieve instalmentPeriodicity [2]
		- Call the GET Loans Contracts/{contractId}/scheduled-instalments endpoint
		- Expect 200 - Validate the response and retrieve dueInstalments [3]
		- Call the GET Loans Contracts/{contractId}/payments endpoint
		- Expect 200 - Validate the response and retrieve contractOutstandingBalance [4]

		**2- Validate the Behavior in POST/GET/PATCH portabilities endpoints**

		- Call the POST /portabilities endpoint without the x-fapi-interaction-id
		- Expect 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
		- Call the POST /portabilities endpoint with an invalid x-fapi-interaction-id
		- Expect 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
		- Call the POST /portabilities endpoint, sending the following values:
		  - data.institution.creditor.companyCnpj = original companyCnpj [1]
		  - instalmentPeriodicity = original instalmentPeriodicity [2]
		  - proposedContract.totalNumberOfInstalments = original dueInstalments [3]
		  - contractAmount = original contractOutstandingBalance [4]
		  - valid x-fapi-interaction-id
		- Expect 202 - Validate the response according to the specification ensure x-fapi-interaction-id is the same one sent back
		- Call the GET /portabilities/{portabilityId} endpoint without the x-fapi-interaction-id
		- Expect 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
		- Call the GET /portabilities/{portabilityId} endpoint with an invalid x-fapi-interaction-id
		- Expect 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
		- Call the PATCH /portabilities/{portabilityId}/cancel endpoint without the x-fapi-interaction-id
		- Expect 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
		- Call the PATCH /portabilities/{portabilityId}/cancel endpoint with an invalid x-fapi-interaction-id
		- Expect 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back

		**3- Validate the Behavior in GET account-data endpoint**

		- Call the GET portabilities/{portabilityId}/account-data endpoint without the x-fapi-interaction-id
		- Expect 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
		- Call the GET portabilities/{portabilityId}/account-data endpoint with an invalid x-fapi-interaction-id
		- Expect 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back

		**4- Validate the Behavior in POST payment endpoint**

		- Call the POST /portabilities/{portabilityId}/payment without the x-fapi-interaction-id
		- Expect 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
		- Call the POST /portabilities/{portabilityId}/payment with an invalid x-fapi-interaction-id
		- Expect 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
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

public class PayrollCreditPortabilityApiXFapiTestModuleV1 extends AbstractCreditPortabilityXFapiTestModule {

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
	protected String getProductSubType() {
		return "CONSIGNADO_SIAPE";
	}

	@Override
	protected boolean isPayrollCreditPortability() {
		return true;
	}

	@Override
	protected void callGetLoansContract() {
		eventLog.startBlock("Validate the response and retrieve all contractIds with productSubTypeCategory as CONSIGNADO_SIAPE and companyCnpj");
		env.putString("productSubTypeCategory", getProductSubType());
	}

}
