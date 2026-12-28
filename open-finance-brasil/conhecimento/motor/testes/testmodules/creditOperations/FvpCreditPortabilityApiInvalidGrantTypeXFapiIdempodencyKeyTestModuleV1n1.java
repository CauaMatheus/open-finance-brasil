package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.fvp.open.v1n1;


import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.CheckForFAPIInteractionIdInResourceResponse;
import net.openid.conformance.condition.client.EnsureMatchingFAPIInteractionId;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.abstracts.AbstractCreditPortabilityXFapiTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.PreparePortabilityRequestV1n1;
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
	testName = "fvp-credit-portability_api_invalid_grant_type_invalid_x-fapi_invalid_idempodency_test-module_v1-1",
	displayName = "fvp-credit-portability_api_invalid_grant_type_invalid_x-fapi_invalid_idempodency_test-module_v1-1",
	summary = """
		Ensure that the x-fapi-interaction-id is required at the request for all endpoints.

		Ensure that the portabilities endpoints cannot be called using the incorrect token grant type.

		Ensure that the [POST] portabilities endpoints cannot be called using x-idempotency-key already used.

		- Call the POST /consents endpoint with 'Credit Operations' permission group(s)
		- Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
		- Redirect the user to authorize consent
		- Call the GET /consents/{consentId} endpoint
		- Expect 200 - Validate Response and ensure status is AUTHORISED

		**1 - Validate the Behavior in GET portability-eligibility endpoint**

		- Call the GET Loans Contracts endpoint
		- Expect 200 - Validate the response and retrieve all contractIds with productSubType as CREDITO_PESSOAL_SEM_CONSIGNACAO and companyCnpj [1]

		**1.1 - Validate x-fapi-interaction-id**

		- Call GET /credit-operations/{contractId}/portability-eligibility without the x-fapi-interaction-id
		- Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
		- Call GET /credit-operations/{contractId}/portability-eligibility with an invalid x-fapi-interaction-id
		- Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back

		**1.2 - Validate Grant**

		- Call GET /credit-operations/{contractId}/portability-eligibility sending Authorization as token with client_credentials grant
		- Expect a 401 or 403 - Validate error message

		**1.3 - Happy Path**

		- Call GET /credit-operations/{contractId}/portability-eligibility with authorization_code grant, for each contractId until one is found with status "DISPONIVEL" and isEligible equal to 'TRUE'
		- Call the GET Loans Contracts/{contractId} endpoint
		- Expect 200 - Validate the response and retrieve instalmentPeriodicity [2]
		- Call the GET Loans Contracts/{contractId}/scheduled-instalments endpoint
		- Expect 200 - Validate the response and retrieve dueInstalments [3]
		- Call the GET Loans Contracts/{contractId}/payments endpoint
		- Expect 200 - Validate the response and retrieve contractOutstandingBalance [4]

		**2 - Validate the Behavior in POST/GET/PATCH portabilities endpoints**

		**2.1 - Validate x-fapi-interaction-id**

		- Call the POST /portabilities endpoint without the x-fapi-interaction-id
		- Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
		- Call the POST /portabilities endpoint with an invalid x-fapi-interaction-id
		- Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back

		**2.2 - Validate Grant Type**

		- Call the POST /portabilities endpoint, sending the following values:
		  - data.institution.creditor.companyCnpj = original companyCnpj [1]
		  - data.proposing.creditor.companyCnpj = FVP CNPJ
		  - instalmentPeriodicity = original instalmentPeriodicity [2]
		  - proposedContract.totalNumberOfInstalments = original dueInstalments [3]
		  - contractAmount = original contractOutstandingBalance [4]
		  - Authorization = token with client_credentials grant
		  - Expects 401 or 403 - Validate error message

		**2.3 - Happy Path**

		- Call the POST /portabilities endpoint, sending the following values:
		  - data.institution.creditor.companyCnpj = original companyCnpj [1]
		  - data.proposing.creditor.companyCnpj = FVP CNPJ
		  - instalmentPeriodicity = original instalmentPeriodicity [2]
		  - proposedContract.totalNumberOfInstalments = original dueInstalments [3]
		  - contractAmount = original contractOutstandingBalance [4]
		  - valid x-fapi-interaction-id
		  - valid grant type
		  - Expect 202 - Validate the response according to the specification and ensure x-fapi-interaction-id is the same one sent back

		**2.4 - Validate Idempotency-Key**

		- Call the POST /portabilities endpoint sending the same idempotency key but different payload from previous request
		- Expect 422 - Validate the response expect errors code as 'ERRO_IDEMPOTENCIA'

		**2.5 - Validate x-fapi-interaction-id**

		- Call the Get /portabilities/{portabilityId} endpoint without the x-fapi-interaction-id
		- Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
		- Call the Get /portabilities/{portabilityId} endpoint with an invalid x-fapi-interaction-id
		- Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
		- Call the PATCH /portabilities/{portabilityId}/cancel endpoint without the x-fapi-interaction-id
		- Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
		- Call the PATCH /portabilities/{portabilityId}/cancel endpoint with an invalid x-fapi-interaction-id
		- Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back

		**2.6 - Validate Grant**

		- Call the Get /portabilities/{portabilityId} endpoint sending Authorization as token with authorization_code grant
		- Expects 401 or 403 - Validate error message
		- Call the PATCH /portabilities/{portabilityId}/cancel endpoint sending Authorization as token with authorization_code grant
		- Expects 401 or 403 - Validate error message

		**3 - Validate the Behavior in GET account-data endpoint**

		**3.1 - Validate Grant**

		- Call the GET portabilities/{portabilityId}/account-data endpoint sending Authorization as token with authorization_code grant
		- Expects 401 or 403 - Validate error message

		**3.2 - Validate x-fapi-interaction-id**

		- Call the GET portabilities/{portabilityId}/account-data endpoint without the x-fapi-interaction-id
		- Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
		- Call the GET portabilities/{portabilityId}/account-data endpoint with an invalid x-fapi-interaction-id
		- Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back

		**4 - Cancel Portability**

		- Call the PATCH /portabilities/{portabilityId}/cancel endpoint sending rejectedBy as 'USUARIO' and reason.type as 'CANCELADO_PELO_CLIENTE'
		- Expect 200 - Validate the response according to the specification
		- Call the GET /portabilities/{portabilityId} endpoint
		- Expect 200 - Validate the response and ensure the status field is equal to "CANCELLED" and statusReason.reasonType is 'CANCELADO_PELO_CLIENTE'
		- Call DELETE /consents/{consentId} endpoint
		- Expect 204 - Validate the response
		""",
	profile = OBBProfile.OBB_PROFILE,
	configurationFields = {
		"server.discoveryUrl",
		"server.authorisationServerId",
		"client.client_id",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"directory.discoveryUrl",
		"resource.brazilCpf"
	}
)
public class FvpCreditPortabilityApiInvalidGrantTypeXFapiIdempodencyKeyTestModuleV1n1 extends AbstractCreditPortabilityXFapiTestModule {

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
	protected void executeFinalSteps() {
		performPatchPortabilityCancellation();
		performGetPortabilityId();
		validateGetPortabilityIdResponseAndStatusCancelled();
	}

	@Override
	protected boolean enableValidateGrant() {
		return true;
	}

	@Override
	protected void stepsBeforeGettingPortabilityEligibility() {
		saveAuthorizationCode();
		createClientCredentialsToken();
		validateGrantPortabilityEligibilityEndpoint();
		env.mapKey("access_token", "authorization_code_access_token");
	}

	@Override
	protected boolean enableFvpCompanyDataInPortabilityRequest() {
		return true;
	}

	@Override
	public void cleanup() {
		deletePortabilityIfExists();
		super.cleanup();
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
