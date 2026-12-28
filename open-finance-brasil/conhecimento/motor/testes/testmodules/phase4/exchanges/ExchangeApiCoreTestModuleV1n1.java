package net.openid.conformance.openbanking_brasil.testmodules.phase4.exchanges;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.AddFAPIInteractionIdToResourceEndpointRequest;
import net.openid.conformance.condition.client.CallProtectedResource;
import net.openid.conformance.condition.client.CreateRandomFAPIInteractionId;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.validateVersionHeader.ValidateVersionHeader1d1d0;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas200;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.exchanges.v1n1.GetExchangesEventsV1n1OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.exchanges.v1n1.GetExchangesOperationIdentificationV1n1OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.phase4.PrepareUrlForFetchingOperation;
import net.openid.conformance.openbanking_brasil.testmodules.support.phase4.PrepareUrlForFetchingOperationEvents;
import net.openid.conformance.testmodule.PublishTestModule;


@PublishTestModule(
	testName = "exchange_api_core_test-module_v1-1",
	displayName = "exchange_api_core_test-module_v1-1",
	summary = """
		Test will call all of the endpoints of the Exchange API, confirming that they return the expected response_body, as defined on the swagger. This test will:

		- Call the POST Consents endpoint with the Exchange API Permission Group
		- Expect a 201 - Validate Response and ensure status is AWAITING_AUTHORISATION
		- Redirect the user to authorize the Consent - Expect a successful redirect
		- Call the GET Consents endpoint
		- Expects 200 - Validate response and ensure status is AUTHORISED
		- Call the GET Operations Endpoint
		- Expects 200  - Validate response - Extract one of the exchange operations and validate the presence of the x-v header with version 1.1.0
		- Call the GET operations/{operationId} endpoint with the extracted operationId
		- Expects 200  - Validate response and validate the presence of the x-v header with version 1.1.0
		- Call the GET operations/{operationId}/events endpoint with the extracted operationId
		- Expects 200  - Validate response and validate the presence of the x-v header with version 1.1.0
		- Call the DELETE Consents endpoint
		- Expect a 204 without a body
		""",
	profile = OBBProfile.OBB_PROFIlE_PHASE4B,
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
public class ExchangeApiCoreTestModuleV1n1 extends AbstractExchangesApiTestModuleV1n1 {

	@Override
	protected void executeParticularTestSteps() {
		getAndValidateApi("Details", () -> callAndStopOnFailure(PrepareUrlForFetchingOperation.class), GetExchangesOperationIdentificationV1n1OASValidator.class);
		getAndValidateApi("Events", () -> callAndStopOnFailure(PrepareUrlForFetchingOperationEvents.class), GetExchangesEventsV1n1OASValidator.class);
	}

	protected void getAndValidateApi(String apiName, Runnable prepareUrl, Class<? extends Condition> validator) {
		runInBlock(String.format("GET Operations %s endpoint with extracted operationId", apiName), () -> {
			prepareUrl.run();
			callAndStopOnFailure(CreateRandomFAPIInteractionId.class);
			callAndStopOnFailure(AddFAPIInteractionIdToResourceEndpointRequest.class, "FAPI1-BASE-6.2.2-5");
			callAndStopOnFailure(CallProtectedResource.class);
		});
		runInBlock(String.format("Validating GET Operations %s response", apiName), () -> {
			callAndContinueOnFailure(EnsureResourceResponseCodeWas200.class, Condition.ConditionResult.FAILURE);
			callAndContinueOnFailure(validator,Condition.ConditionResult.FAILURE);
			callAndContinueOnFailure(ValidateVersionHeader1d1d0.class, Condition.ConditionResult.FAILURE);
		});
	}

	@Override
	protected void requestProtectedResource() {
		preCallProtectedResource("GET Operations List to extract an operation ID");
		eventLog.startBlock("Validating GET Operations List response");
		call(validateGetOperationsResponse());
		callAndContinueOnFailure(ValidateVersionHeader1d1d0.class, Condition.ConditionResult.FAILURE);
		eventLog.endBlock();
		executeParticularTestSteps();
	}
}
