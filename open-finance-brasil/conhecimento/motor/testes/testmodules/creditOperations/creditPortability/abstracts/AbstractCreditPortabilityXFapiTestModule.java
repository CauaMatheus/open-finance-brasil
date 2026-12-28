package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.abstracts;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.AddFAPIAuthDateToResourceEndpointRequest;
import net.openid.conformance.condition.client.AddFAPIInteractionIdToResourceEndpointRequest;
import net.openid.conformance.condition.client.AddIpV4FapiCustomerIpAddressToResourceEndpointRequest;
import net.openid.conformance.condition.client.CallProtectedResource;
import net.openid.conformance.condition.client.CheckForFAPIInteractionIdInResourceResponse;
import net.openid.conformance.condition.client.CreateEmptyResourceEndpointRequestHeaders;
import net.openid.conformance.condition.client.CreatePortabilityRequestEntityClaims;
import net.openid.conformance.condition.client.CreateRandomFAPIInteractionId;
import net.openid.conformance.condition.client.SetResourceMethodToPost;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.SetFvpCompanyData;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.SetProtectedResourceUrlToCreditPortabilityAccountData;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.SetProtectedResourceUrlToCreditPortabilityCancelEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.SetProtectedResourceUrlToCreditPortabilityEligibility;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.SetProtectedResourceUrlToCreditPortabilityStatus;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.loans.PrepareUrlForFetchingLoanContractInstallmentsResource;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.loans.PrepareUrlForLoansRoot;
import net.openid.conformance.openbanking_brasil.testmodules.support.ClearRequestObjectFromEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetResourceMethodToGet;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetResourceMethodToPatch;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.PreparePortabilityCancellationWithReason;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.PreparePortabilityPaymentRequestWithAmountLowerThanCTB;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetLoansV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas400;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas401or403;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.AddJWTAcceptHeaderRequest;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.OIDFJSON;

public abstract class AbstractCreditPortabilityXFapiTestModule extends AbstractCreditPortabilityAdditionalPathTestModule {

	@Override
	protected void requestProtectedResource() {
		if (isPayrollCreditPortability()) {
			env.putString("proposingCompanyCnpj", "98765432109876");
		}
		saveAuthorizationCode();
		checkConsentAuthorisedStatus();
		callAndStopOnFailure(PrepareUrlForLoansRoot.class);
		preCallProtectedResource("GET Loans Contracts API");
		callGetLoansContract();
		call(validateGetLoansContractList());
		eventLog.endBlock();

		if (requiresWarrantyCheck()) {
			getAndValidateWarranties();
		}

		JsonObject wrapper = env.getObject("contractIds");
		JsonArray contractIds = wrapper.getAsJsonArray("contractIds");
		env.putString("contractId", OIDFJSON.getString(contractIds.get(0)));

		validateGetPortabilityEligibilityEndpoint();
		executePaymentFlowAndExtractContractOutstandingBalance();
		if (enableValidateGrant()) {
			env.mapKey("access_token", "authorization_code_access_token");
		}
		if (enableFvpCompanyDataInPortabilityRequest()) {
			callAndStopOnFailure(SetFvpCompanyData.class);
		}
		validatePortabilitiesEndpoint();

		if (enableValidateGrant()) {
			env.mapKey("access_token", "authorization_code_access_token");
			validateGrantPortabilityIdEndpoint();
			validateGrantPatchPortabilityIdEndpoint();
			validateGrantGetAccountDataEndpoint();
			useClientCredentialsAccessToken();
		}

		validateGetAccountDataEndpoint();

		if (!enableValidateGrant()) {
			validatePostPaymentEndpoint();
		}
		executeFinalSteps();
	}

	protected void callGetLoansContract() {
		eventLog.startBlock("Validate the response and retrieve all contractIds with productSubType as CREDITO_PESSOAL_SEM_CONSIGNACAO and companyCnpj");
		env.putString("productSubType", "CREDITO_PESSOAL_SEM_CONSIGNACAO");
	}

	protected void validateGetPortabilityEligibilityEndpoint() {
		callAndStopOnFailure(getCreditPortabilityEndpointCondition());
		callAndStopOnFailure(SetResourceMethodToGet.class);
		callAndStopOnFailure(setProtectedResourceUrlCreditPortabilityEligibility());
		callGetResourceEndpointWithoutInteractionId("GET /credit-operations/{contractId}/portability-eligibility", getPortabilityEligibilityOASValidator());
		callGetResourceEndpointWithInvalidInteractionId("GET /credit-operations/{contractId}/portability-eligibility", getPortabilityEligibilityOASValidator());

		stepsBeforeGettingPortabilityEligibility();

		callAndStopOnFailure(CreateRandomFAPIInteractionId.class);
		callAndStopOnFailure(AddFAPIInteractionIdToResourceEndpointRequest.class, "FAPI1-BASE-6.2.2-5");
		defineExpectedEligibilityValues();
		searchForEligibleContractAndSave();

		callAndStopOnFailure(GetLoansV2Endpoint.class);
		callAndStopOnFailure(PrepareUrlForFetchingLoanContractInstallmentsResource.class);
		preCallProtectedResource("GET Loans Contracts/{contractId}/scheduled-instalments");
		eventLog.startBlock("Expect 200 - Validate the GET Loans Contracts/{contractId}/scheduled-instalments response");
		call(validateGetLoansContract());
		eventLog.endBlock();
	}

	protected void validatePortabilitiesEndpoint() {
		callPostResourceEndpointWithoutInteractionId("POST /portabilities", getPayrollEligibilityOASValidator());
		callPostResourceEndpointWithInvalidInteractionId("POST /portabilities", getPayrollEligibilityOASValidator());
		if (enableValidateGrant()) {
			useClientCredentialsAccessToken();
			callPostPortabilitiesEndpointWithInvalidGrant();
			env.mapKey("access_token", "authorization_code_access_token");
		}
		performPortabilityRequestFlow(getPortabilityRequestTitle(), true);
		if (enableValidateGrant()) {
			String title = "Call the POST /portabilities endpoint with same x-idempotency-key but different payload from previous request";
			performPortabilityRequestFlowWithExistingIdempotencyKey(title, true);
			useClientCredentialsAccessToken();
		}

		if (!enableValidateGrant()) {
			createClientCredentialsToken();
		}
		callAndStopOnFailure(getCreditPortabilityEndpointCondition());
		callAndStopOnFailure(SetResourceMethodToGet.class);
		callAndStopOnFailure(setResourceUrlToCreditPortabilityStatus());

		callGetResourceEndpointWithoutInteractionId("Get /portabilities/{portabilityId}", getCreditPortabilityIdentificationOASValidator());
		callGetResourceEndpointWithInvalidInteractionId("Get /portabilities/{portabilityId}", getCreditPortabilityIdentificationOASValidator());

		callPatchResourceEndpointWithoutInteractionId("PATCH /portabilities/{portabilityId}/cancel ", getPatchCreditPortabilityIdentificationOASValidator());
		callPatchResourceEndpointWithInvalidInteractionId("PATCH /portabilities/{portabilityId}/cancel ", getPatchCreditPortabilityIdentificationOASValidator());

	}

	protected void validateGetAccountDataEndpoint() {
		callAndStopOnFailure(getCreditPortabilityEndpointCondition());
		callAndStopOnFailure(SetResourceMethodToGet.class);
		callAndStopOnFailure(setResourceUrlToCreditPortabilityAccountData());
		callGetResourceEndpointWithoutInteractionId("GET portabilities/{portabilityId}/account-data", getGetCreditPortabilityAccountDataOASValidator());
		callGetResourceEndpointWithInvalidInteractionId("GET portabilities/{portabilityId}/account-data", getGetCreditPortabilityAccountDataOASValidator());
	}

	protected void validatePostPaymentEndpoint() {
		runInBlock("Calling POST /portabilities/{portabilityId}/payment endpoint without x-fapi-interaction-id", () -> {
			call(getPostResourceSequence(getPostCreditPortabilityIdentificationPaymentOASValidator())
				.skip(AddFAPIInteractionIdToResourceEndpointRequest.class, "Will not add x-fapi-interaction-id")
				.replace(setProtectedResourceUrlCreditPortabilityPortabilitiesEndpoint(), condition(setResourceUrlToCreditPortabilityPaymentEndpoint()))
				.replace(getPortabilityRequestPreparer(), condition(PreparePortabilityPaymentRequestWithAmountLowerThanCTB.class))
				.skip(CreatePortabilityRequestEntityClaims.class, "Already Done")
			);
		});

		runInBlock("Calling POST /portabilities/{portabilityId}/payment endpoint with an invalid x-fapi-interaction-id", () -> {
			env.putString("fapi_interaction_id", "a-bad-fapi-interaction-id");
			call(getPostResourceSequence(getPostCreditPortabilityIdentificationPaymentOASValidator())
				.skip(CreateRandomFAPIInteractionId.class, "Will add invalid x-fapi-interaction-id")
				.replace(setProtectedResourceUrlCreditPortabilityPortabilitiesEndpoint(), condition(setResourceUrlToCreditPortabilityPaymentEndpoint()))
				.replace(getPortabilityRequestPreparer(), condition(PreparePortabilityPaymentRequestWithAmountLowerThanCTB.class))
				.skip(CreatePortabilityRequestEntityClaims.class, "Already Done")
			);
			ensureFapiErrorCodeWas();
		});
	}

	protected void callGetResourceEndpointWithoutInteractionId(String endpoint, Class<? extends Condition> resourceValidator) {
		runInBlock(String.format("Calling %s endpoint without x-fapi-interaction-id", endpoint), () -> {
			call(getGetResourceSequence(resourceValidator)
				.skip(AddFAPIInteractionIdToResourceEndpointRequest.class, "Will not add x-fapi-interaction-id"));
		});
	}

	protected void callGetResourceEndpointWithInvalidInteractionId(String endpoint, Class<? extends Condition> resourceValidator) {
		runInBlock(String.format("Calling %s endpoint with an invalid x-fapi-interaction-id", endpoint), () -> {
			env.putString("fapi_interaction_id", "a-bad-fapi-interaction-id");
			call(getGetResourceSequence(resourceValidator));
			ensureFapiErrorCodeWas();
		});
	}

	protected void callPostResourceEndpointWithoutInteractionId(String endpoint, Class<? extends Condition> resourceValidator) {
		runInBlock(String.format("Calling %s endpoint without x-fapi-interaction-id", endpoint), () -> {
			call(getPostResourceSequence(resourceValidator)
				.skip(AddFAPIInteractionIdToResourceEndpointRequest.class, "Will not add x-fapi-interaction-id"));
		});
	}

	protected void callPostResourceEndpointWithInvalidInteractionId(String endpoint, Class<? extends Condition> resourceValidator) {
		runInBlock(String.format("Calling %s endpoint with an invalid x-fapi-interaction-id", endpoint), () -> {
			env.putString("fapi_interaction_id", "a-bad-fapi-interaction-id");
			call(getPostResourceSequence(resourceValidator)
				.skip(CreateRandomFAPIInteractionId.class, "Will add invalid x-fapi-interaction-id")
			);
			ensureFapiErrorCodeWas();
		});
	}

	protected void callPatchResourceEndpointWithoutInteractionId(String endpoint, Class<? extends Condition> resourceValidator) {
		runInBlock(String.format("Calling %s endpoint without x-fapi-interaction-id", endpoint), () -> {
			call(getPostResourceSequence(resourceValidator)
				.skip(AddFAPIInteractionIdToResourceEndpointRequest.class, "Will not add x-fapi-interaction-id")
				.replace(SetResourceMethodToPost.class, condition(SetResourceMethodToPatch.class))
				.replace(setProtectedResourceUrlCreditPortabilityPortabilitiesEndpoint(), condition(setProtectedResourceUrlCreditPortabilityCancelEndpoint()))
				.replace(getPortabilityRequestPreparer(), condition(PreparePortabilityCancellationWithReason.class))
			);
		});
	}

	protected void callPatchResourceEndpointWithInvalidInteractionId(String endpoint, Class<? extends Condition> resourceValidator) {
		runInBlock(String.format("Calling %s endpoint with an invalid x-fapi-interaction-id", endpoint), () -> {
			env.putString("fapi_interaction_id", "a-bad-fapi-interaction-id");
			call(getPostResourceSequence(resourceValidator)
				.skip(CreateRandomFAPIInteractionId.class, "Will add invalid x-fapi-interaction-id")
				.replace(SetResourceMethodToPost.class, condition(SetResourceMethodToPatch.class))
				.replace(setProtectedResourceUrlCreditPortabilityPortabilitiesEndpoint(), condition(setProtectedResourceUrlCreditPortabilityCancelEndpoint()))
				.replace(getPortabilityRequestPreparer(), condition(PreparePortabilityCancellationWithReason.class))
			);
			ensureFapiErrorCodeWas();
		});
	}

	protected void ensureFapiErrorCodeWas() {
		// override if needed, use validateErrorResponseCode
	}

	protected ConditionSequence getGetResourceSequence(Class<? extends Condition> resourceValidator) {
		return sequenceOf(
			condition(ClearRequestObjectFromEnvironment.class),
			condition(CreateEmptyResourceEndpointRequestHeaders.class),
			condition(AddFAPIInteractionIdToResourceEndpointRequest.class),
			condition(AddJWTAcceptHeaderRequest.class),
			condition(AddFAPIAuthDateToResourceEndpointRequest.class),
			condition(AddIpV4FapiCustomerIpAddressToResourceEndpointRequest.class),
			condition(CallProtectedResource.class),
			condition(EnsureResourceResponseCodeWas400.class).onFail(Condition.ConditionResult.FAILURE).dontStopOnFailure(),
			condition(CheckForFAPIInteractionIdInResourceResponse.class).onFail(Condition.ConditionResult.FAILURE).dontStopOnFailure(),
			condition(resourceValidator).onFail(Condition.ConditionResult.FAILURE).dontStopOnFailure()
		);
	}

	protected ConditionSequence getPostResourceSequence(Class<? extends Condition> resourceValidator) {
		return sequenceOf(
			callEndpointStepOneSequence(),
			condition(getCreditPortabilityEndpointCondition()),
			condition(SetResourceMethodToPost.class),
			condition(setProtectedResourceUrlCreditPortabilityPortabilitiesEndpoint()),
			condition(getPortabilityRequestPreparer()),
			condition(CreatePortabilityRequestEntityClaims.class),
			callEndpointStepTwoSequence(),
			condition(EnsureResourceResponseCodeWas400.class).onFail(Condition.ConditionResult.FAILURE).dontStopOnFailure(),
			condition(CheckForFAPIInteractionIdInResourceResponse.class).onFail(Condition.ConditionResult.FAILURE).dontStopOnFailure(),
			condition(resourceValidator).onFail(Condition.ConditionResult.FAILURE).dontStopOnFailure()
		);
	}

	protected void validateGrantPortabilityEligibilityEndpoint() {
		runInBlock("Create new x-fapi-interaction-id", () -> {
			callAndStopOnFailure(CreateRandomFAPIInteractionId.class);
			callAndStopOnFailure(AddFAPIInteractionIdToResourceEndpointRequest.class);
		});
		callGetCreditPortabilityEndpoint("Calling GET /credit-operations/{contractId}/portability-eligibility using a token with client_credentials grant",
			SetProtectedResourceUrlToCreditPortabilityEligibility.class,
			EnsureResourceResponseCodeWas401or403.class
		);
	}

	protected void validateGrantPortabilityIdEndpoint() {
		runInBlock("Create new x-fapi-interaction-id", () -> {
			callAndStopOnFailure(CreateRandomFAPIInteractionId.class);
			callAndStopOnFailure(AddFAPIInteractionIdToResourceEndpointRequest.class);
		});
		callGetCreditPortabilityEndpoint("Calling GET /portabilities/{portabilityId} endpoint using a token with authorization_code grant",
			SetProtectedResourceUrlToCreditPortabilityStatus.class,
			EnsureResourceResponseCodeWas401or403.class
		);
	}

	protected void validateGrantPatchPortabilityIdEndpoint() {
		runInBlock("Create new x-fapi-interaction-id", () -> {
			callAndStopOnFailure(CreateRandomFAPIInteractionId.class);
			callAndStopOnFailure(AddFAPIInteractionIdToResourceEndpointRequest.class);
		});
		callPostPatchCreditPortabilityEndpoint("Calling PATCH /portabilities/{portabilityId}/cancel endpoint using a token with authorization_code grant",
			false, SetProtectedResourceUrlToCreditPortabilityCancelEndpoint.class, PreparePortabilityCancellationWithReason.class,
			true, EnsureResourceResponseCodeWas401or403.class
		);
	}

	protected void validateGrantGetAccountDataEndpoint() {
		runInBlock("Create new x-fapi-interaction-id", () -> {
			callAndStopOnFailure(CreateRandomFAPIInteractionId.class);
			callAndStopOnFailure(AddFAPIInteractionIdToResourceEndpointRequest.class);
		});
		callGetCreditPortabilityEndpoint("Calling GET portabilities/{portabilityId}/account-data endpoint using a token with authorization_code grant",
			SetProtectedResourceUrlToCreditPortabilityAccountData.class,
			EnsureResourceResponseCodeWas401or403.class
		);
	}

	protected void callPostPortabilitiesEndpointWithInvalidGrant() {
		eventLog.startBlock("Calling POST /portabilities endpoint using a token with client_credentials grant");
		call(callEndpointStepOneSequence());
		callAndStopOnFailure(getCreditPortabilityEndpointCondition());
		callAndStopOnFailure(SetResourceMethodToPost.class);
		callAndStopOnFailure(setProtectedResourceUrlCreditPortabilityPortabilitiesEndpoint());
		callAndStopOnFailure(getPortabilityRequestPreparer());
		callAndStopOnFailure(CreatePortabilityRequestEntityClaims.class);
		call(callEndpointStepTwoSequence());
		callAndStopOnFailure(EnsureResourceResponseCodeWas401or403.class);
		eventLog.endBlock();
	}

	protected boolean enableValidateGrant() {
		return false;
	}

	protected void stepsBeforeGettingPortabilityEligibility() {
		// to be overridden if needed
	}
}
