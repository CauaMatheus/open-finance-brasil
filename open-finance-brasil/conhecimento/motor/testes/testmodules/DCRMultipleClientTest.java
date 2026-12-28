package net.openid.conformance.openbanking_brasil.testmodules;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.CallDynamicRegistrationEndpoint;
import net.openid.conformance.condition.client.ClientManagementEndpointAndAccessTokenRequired;
import net.openid.conformance.condition.client.EnsureContentTypeJson;
import net.openid.conformance.condition.client.EnsureHttpStatusCodeIs400;
import net.openid.conformance.condition.client.ExtractDynamicRegistrationResponse;
import net.openid.conformance.condition.client.UnregisterDynamicallyRegisteredClient;
import net.openid.conformance.fapi1advancedfinal.AbstractFAPI1AdvancedFinalBrazilDCR;
import net.openid.conformance.openbanking_brasil.testmodules.support.ChuckWarning;
import net.openid.conformance.openbanking_brasil.testmodules.support.CopyClient;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.sequence.client.CallDynamicRegistrationEndpointAndVerifySuccessfulResponse;
import net.openid.conformance.testmodule.PublishTestModule;
import org.springframework.http.HttpStatus;

@PublishTestModule(
	testName = "dcr_api_fvp-multiple-clients_test-module",
	displayName = "DCR test: Ensure server does not allow multiple clients with the same credentials",
	summary = """
		This test will make sure that the server does not allow multiple clients to be created with the same set of credentials

		**Test Behaviour:**

		- Perform a DCR against the target Server
		- Expect a success 201 - First client_id created for this set of credentials
		- Perform a second DCR against the target Server
		- Expect a failure 400 - The second client_id should not be created for this DCR
		- Unregister all clients → This step should be done if one or both clients have been created
		""",
	profile = "FAPI1-Advanced-Final",
	configurationFields = {
		"server.authorisationServerId",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"directory.discoveryUrl",
		"directory.client_id",
		"directory.apibase"
	}
)

public class DCRMultipleClientTest extends AbstractFAPI1AdvancedFinalBrazilDCR {
	@Override
	protected void setupResourceEndpoint() {
		// Not needed for this test.
	}

	@Override
	protected boolean scopeContains(String requiredScope) {
		return false;
	}

	@Override
	protected void callRegistrationEndpoint() {
		eventLog.startBlock("Create First Client - Expect 200");
		call(sequence(CallDynamicRegistrationEndpointAndVerifySuccessfulResponse.class));
		callAndContinueOnFailure(ClientManagementEndpointAndAccessTokenRequired.class, Condition.ConditionResult.FAILURE, "BrazilOBDCR-7.1", "RFC7592-2");
		eventLog.endBlock();

		eventLog.startBlock("Create Second Client - Expect 400");
		callAndStopOnFailure(CallDynamicRegistrationEndpoint.class, "RFC7591-3.1", "OIDCR-3.2");
		call(exec().mapKey("endpoint_response", "dynamic_registration_endpoint_response"));

		call(validationSequence());

		call(condition(CopyClient.class)
			.skipIfElementMissing("dynamic_registration_endpoint_response", "body_json.client_id"));
		call(condition(ExtractDynamicRegistrationResponse.class)
			.skipIfElementMissing("dynamic_registration_endpoint_response", "body_json.client_id"));
		eventLog.endBlock();
	}

	@Override
	public void cleanup() {
		unregisterClient1();
		unregisterClient2();
	}

	ConditionSequence validationSequence() {
		ConditionSequence validationSteps = sequenceOf(
			condition(EnsureContentTypeJson.class),
			condition(EnsureHttpStatusCodeIs400.class).dontStopOnFailure()
		);
		int statusCode = env.getInteger("endpoint_response", "status");
		if (statusCode != HttpStatus.BAD_REQUEST.value()) {
			env.putString(
				"warning_message",
				"As defined on the Security Specification for Brazil DCR - Client registration - POST /register, claim 5 - “Multiple DCR registrations for the same Software Statement should not be allowed, in a way that in case of a new registration attempt for an already registered Software Statement the server should respond with a 400, as defined on item 3.2.2 of the RFC7591"
			);
			validationSteps.insertAfter(EnsureHttpStatusCodeIs400.class,
				condition(ChuckWarning.class)
			);
		}
		return validationSteps;
	}
	@Override
	public void start() {
		setStatus(Status.RUNNING);
		fireTestFinished();
	}

	public void unregisterClient2() {
		eventLog.startBlock("Unregister second dynamically registered client");
		env.mapKey("client", "client_copy");
		call(condition(UnregisterDynamicallyRegisteredClient.class)
			.skipIfObjectsMissing("client_copy")
			.onSkip(Condition.ConditionResult.INFO)
			.onFail(Condition.ConditionResult.WARNING)
			.dontStopOnFailure());
		eventLog.endBlock();
	}

	@Override
	protected void logFinalEnv() {
		//Not needed here
	}
}
