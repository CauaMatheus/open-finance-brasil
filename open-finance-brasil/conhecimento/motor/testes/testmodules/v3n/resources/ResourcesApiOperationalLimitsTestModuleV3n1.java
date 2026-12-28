package net.openid.conformance.openbanking_brasil.testmodules.v3n.resources;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.AddFAPIAuthDateToResourceEndpointRequest;
import net.openid.conformance.condition.client.AddFAPIInteractionIdToResourceEndpointRequest;
import net.openid.conformance.condition.client.AddIpV4FapiCustomerIpAddressToResourceEndpointRequest;
import net.openid.conformance.condition.client.CallProtectedResource;
import net.openid.conformance.condition.client.CheckForDateHeaderInResourceResponse;
import net.openid.conformance.condition.client.CheckForFAPIInteractionIdInResourceResponse;
import net.openid.conformance.condition.client.CreateEmptyResourceEndpointRequestHeaders;
import net.openid.conformance.condition.client.CreateRandomFAPIInteractionId;
import net.openid.conformance.condition.client.EnsureMatchingFAPIInteractionId;
import net.openid.conformance.condition.client.EnsureResourceResponseReturnedJsonContentType;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.OperationalLimitsToConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.RemoveConsentIdFromClientScopes;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.v3.GetConsentV3Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.v3.GetResourcesV3Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas200;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.resources.v3n1.GetResourcesOASValidatorV3n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.ScopesAndPermissionsBuilder;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFCategoryEnum;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFScopesEnum;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.ResourceApiV2PollingSteps;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.ValidateRegisteredEndpoints;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.ValidateWellKnownUriSteps;
import net.openid.conformance.openbanking_brasil.testmodules.v2.operationalLimits.AbstractOperationalLimitsTestModule;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.testmodule.TestFailureException;
import org.springframework.http.HttpStatus;

import java.util.Optional;

@PublishTestModule(
	testName = "resources_api_operational-limits_test-module_v3-1",
	displayName = "Test will make sure that the server has not implemented any type of operational limits for the Resources API.",
	summary = """
		This test will generate two different consent requests and call the resources API 450 times for each created consent

		- Make sure that the fields “Client_id for Operational Limits Test” (client_id for OL) and at least the CPF for Operational Limits (CPF for OL) test has been provided
		- Using the client_id for OL and the CPF/CNPJ for OL create a Consent Request sending either business or customer permissions, depending on what has been provided on the test plan configuration - Expect Server to return a 201 - Save ConsentID (1)
		- Return a Success if Consent Response is a 201 containing all permissions required on the scope of the test. Return a Warning and end the test if the consent request returns either a 422 or a 201 without Permission for this specific test.
		- With the authorized consent id (1), call the GET Resources once - Expect a 200 or 202. If the response was 202, the resource will polled again (maximum 4 times) after 30 second pause until receiving 200
		- With the authorized consent id (1), call the GET Resources API 449 Times - Expect a 200 on all requests
		- Using the client_id for OL and the CPF/CNPJ for OL create a Consent Request sending either business or customer permissions, depending on what has been provided on the test plan configuration - Expect Server to return a 201 - Save ConsentID (2)
		- Redirect User to authorize the Created Consent - Expect a successful authorization
		- With the authorized consent id (2), call the GET Resources once - Expect a 200 or 202. If the response was 202, the resource will polled again (maximum 4 times) after 30 second pause until receiving 200
		- With the authorized consent id (2), call the GET Resources API 449 Times - Expect a 200 on all requests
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
		"resource.brazilCpfOperational",
		"resource.brazilCnpjOperationalBusiness"
	}
)
public class ResourcesApiOperationalLimitsTestModuleV3n1 extends AbstractOperationalLimitsTestModule {

	private int currentBatch = 1;
	private static final int NUMBER_OF_EXECUTIONS = 450;

	@Override
	protected void configureClient() {
		call(new ValidateWellKnownUriSteps());
		call(new ValidateRegisteredEndpoints(
			sequenceOf(
				condition(GetConsentV3Endpoint.class),
				condition(GetResourcesV3Endpoint.class)
			)
			)
		);
		super.configureClient();
	}

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		super.onConfigure(config, baseUrl);
		ScopesAndPermissionsBuilder scopesAndPermissionsBuilder = new ScopesAndPermissionsBuilder(env,eventLog);
		String productType = env.getString("config", "consent.productType");
		if (productType.equals("business")) {
			scopesAndPermissionsBuilder.addPermissionsBasedOnCategory(OPFCategoryEnum.ALL_BUSINESS_PHASE2).addScopes(OPFScopesEnum.RESOURCES, OPFScopesEnum.OPEN_ID).build();
		} else {
			scopesAndPermissionsBuilder.addPermissionsBasedOnCategory(OPFCategoryEnum.ALL_PERSONAL_PHASE2).addScopes(OPFScopesEnum.RESOURCES, OPFScopesEnum.OPEN_ID).build();
		}
		callAndContinueOnFailure(OperationalLimitsToConsentRequest.class, Condition.ConditionResult.FAILURE);
	}

	@Override
	protected void requestProtectedResource() {
		eventLog.startBlock(currentClientString() + "Resource server endpoint tests");
		callAndStopOnFailure(CreateEmptyResourceEndpointRequestHeaders.class);
		callAndStopOnFailure(AddFAPIAuthDateToResourceEndpointRequest.class);
		callAndStopOnFailure(AddIpV4FapiCustomerIpAddressToResourceEndpointRequest.class);
		callAndStopOnFailure(CreateRandomFAPIInteractionId.class);
		callAndStopOnFailure(AddFAPIInteractionIdToResourceEndpointRequest.class);
		callAndStopOnFailure(CallProtectedResource.class, "FAPI1-BASE-6.2.1-1", "FAPI1-BASE-6.2.1-3");
		call(exec().mapKey("endpoint_response", "resource_endpoint_response_full"));
		callAndStopOnFailure(CheckForDateHeaderInResourceResponse.class);
		callAndStopOnFailure(CheckForFAPIInteractionIdInResourceResponse.class);
		callAndStopOnFailure(EnsureMatchingFAPIInteractionId.class);
		callAndStopOnFailure(EnsureResourceResponseReturnedJsonContentType.class);
		eventLog.endBlock();

		for (int i = 0; i < NUMBER_OF_EXECUTIONS; i++) {
			String message = String.format("[%d] Calling Resources Endpoint with consent_id_%d", i + 1, currentBatch);

			if (i == 0) {
				int status = Optional.ofNullable(env.getInteger("resource_endpoint_response_full", "status"))
					.orElseThrow(() -> new TestFailureException(getId(), "Could not find resource_endpoint_response_full"));
				if (status == HttpStatus.OK.value()) {
					validateResponse();
				} else if (status == HttpStatus.ACCEPTED.value()) {
					ResourceApiV2PollingSteps pollingSteps = new ResourceApiV2PollingSteps(this::repeatSequence, 30, 4, true);
					runInBlock("Polling Resources API for 5 minutes", () -> call(pollingSteps));
					validateResponse();
				}
			} else {
				preCallProtectedResource(message);
			}
		}
	}


	@Override
	protected void onPostAuthorizationFlowComplete() {
		expose("consent_id_" + currentBatch, env.getString("consent_id"));
		enableLogging();
		if (currentBatch == 2) {
			fireTestFinished();
		} else {

			callAndContinueOnFailure(RemoveConsentIdFromClientScopes.class, Condition.ConditionResult.FAILURE);
			performAuthorizationFlow();
			currentBatch++;
		}

	}

	@Override
	protected void validateResponse() {
		runInLoggingBlock(() -> {
			callAndContinueOnFailure(EnsureResourceResponseCodeWas200.class, Condition.ConditionResult.FAILURE);
			callAndContinueOnFailure(GetResourcesOASValidatorV3n1.class, Condition.ConditionResult.FAILURE);
		});
	}

}
