package net.openid.conformance.openbanking_brasil.testmodules.dcr;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.AddScopeToDynamicRegistrationRequest;
import net.openid.conformance.condition.client.AddSoftwareStatementToClientConfigurationRequest;
import net.openid.conformance.condition.client.AddTlsClientAuthSubjectDnToClientConfigurationRequest;
import net.openid.conformance.condition.client.AddTlsClientAuthSubjectDnToDynamicRegistrationRequest;
import net.openid.conformance.condition.client.CallClientConfigurationEndpoint;
import net.openid.conformance.condition.client.CallTokenEndpointAndReturnFullResponse;
import net.openid.conformance.condition.client.CheckClientConfigurationAccessTokenFromClientConfigurationEndpoint;
import net.openid.conformance.condition.client.CheckClientConfigurationUriFromClientConfigurationEndpoint;
import net.openid.conformance.condition.client.CheckClientIdFromClientConfigurationEndpoint;
import net.openid.conformance.condition.client.CheckIfTokenEndpointResponseError;
import net.openid.conformance.condition.client.CheckRedirectUrisFromClientConfigurationEndpoint;
import net.openid.conformance.condition.client.CheckRegistrationClientEndpointContentType;
import net.openid.conformance.condition.client.CheckRegistrationClientEndpointContentTypeHttpStatus200;
import net.openid.conformance.condition.client.CheckTokenEndpointHttpStatus200;
import net.openid.conformance.condition.client.CreateClientConfigurationRequestFromDynamicClientRegistrationResponse;
import net.openid.conformance.condition.client.CreateTokenEndpointRequestForClientCredentialsGrant;
import net.openid.conformance.condition.client.ExtractMTLSCertificatesFromConfiguration;
import net.openid.conformance.condition.client.FAPIBrazilCallDirectorySoftwareStatementEndpointWithBearerToken;
import net.openid.conformance.condition.client.FAPIBrazilExtractClientMTLSCertificateSubject;
import net.openid.conformance.condition.client.SetConsentsScopeOnTokenEndpointRequest;
import net.openid.conformance.condition.client.SetPaymentsScopeOnTokenEndpointRequest;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.AbstractApiDcrTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.EnsureClientScopeContainsConsentsOrPayments;
import net.openid.conformance.openbanking_brasil.testmodules.support.clientoverride.OverrideClientWithAeBrcacClient;
import net.openid.conformance.openbanking_brasil.testmodules.support.clientoverride.OverrideClientWithCurrentBrcacClient;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetDirectoryInfo;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;


@PublishTestModule(
	testName = "dcr_api_brcac-ae-support_test-module",
	displayName = "This test will make sure that the tested server accepts both the current BRCAC and the BRCAC issued under the new ICP-Brasil AE profile, both issued for the same Software Statement",
	summary = """
		This test uses two hardcoded certificates issued from the Software Statement with ID 10120340-3318-4baf-99e2-0b56729c4ab2, one of the current BRCAC format and one of the ICP-Brasil AE family. As this Software is used on other tests, make sure that there isn't already a registered client for this software before executing the test.

		This test will make sure that the tested server accepts both the current BRCAC and the BRCAC issued under the new ICP-Brasil AE profile, both issued for the same Software Statement

		**Test Behaviour:**

		- Perform a DCR against the target Server using the current BRCAC
		- Expect a success 201 - First client_id (1) created for this set of credentials
		- Request an access token with the first client_id (1) using the client_credentials grant asking for either payments or consents (depending on client configuration) scope - Expect a success
		- Using the AE BRCAC call the GET Registration API for the first client_id (1) - Expect a success and validate the response
		- Using the AE BRCAC obtain a new SSA from the participant directory
		- Using the AE BRCAC call the PUT Registration API for the first client_id (1), sending the new SSA - Expect a success
		- Unregister the first client_id (1), leaving the Software Statement with no registered client - Expect a success
		- Perform a DCR against the target Server using the AE BRCAC
		- Expect a success 201 - Second client_id (2) created
		- Request an access token with the second client_id (2) using the AE BRCAC and the client_credentials grant asking for either payments or consents (depending on client configuration) scope - Expect a success
		- Unregister the second client_id (2) - Expect a success
		""",
	profile = OBBProfile.OBB_PROFILE,
	configurationFields = {
		"server.discoveryUrl",
		"client.scope",
		"resource.brazilOrganizationId"
	}
)
@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"client.org_jwks",
	"resource.brazilPixPayment",
	"resource.brazilCpf",
	"resource.brazilCnpj",
	"directory.client_id"
})
public class DcrBrcacAeSupportTestModule extends AbstractApiDcrTestModule {

	private boolean isCurrentBrcacClient = true;
	private ClientAuthType clientAuthType;

	@Override
	protected void configureClient() {
		clientAuthType = getVariant(ClientAuthType.class);
		callAndStopOnFailure(OverrideClientWithCurrentBrcacClient.class);
		callAndStopOnFailure(SetDirectoryInfo.class);
		callAndStopOnFailure(EnsureClientScopeContainsConsentsOrPayments.class);
		super.configureClient();
	}

	@Override
	protected void setupResourceEndpoint() {
		// Protected resource is not used in this test
	}

	@Override
	protected void performAuthorizationFlow() {

		performClientCredentialsGrant();

		if (isCurrentBrcacClient) {
			isCurrentBrcacClient = false;
			eventLog.startBlock("Retrieve client configuration using AE BRCAC");

			callAndStopOnFailure(OverrideClientWithAeBrcacClient.class);
			callAndStopOnFailure(ExtractMTLSCertificatesFromConfiguration.class);

			callClientConfigurationEndpoint();
			eventLog.endBlock();
			eventLog.startBlock("Make PUT request to the client configuration using AE BRCAC");

			createClientConfigurationRequest();

			callClientConfigurationEndpoint();
			eventLog.endBlock();

			deleteClient();

			eventLog.startBlock("Perform Dynamic Client Registration");

			if (clientAuthType == ClientAuthType.MTLS) {
				callAndStopOnFailure(AddTlsClientAuthSubjectDnToDynamicRegistrationRequest.class);
			}
			addSoftwareStatementToRegistrationRequest();
			callRegistrationEndpoint();
			eventLog.endBlock();
			performAuthorizationFlow();
		} else {
			deleteClient();
			fireTestFinished();
		}
	}

	@Override
	protected void addJwksToRequest() {
		callAndStopOnFailure(AddScopeToDynamicRegistrationRequest.class);
		super.addJwksToRequest();
	}

	@Override
	protected void deleteClient() {
		eventLog.startBlock("Unregister dynamically registered client");
		super.deleteClient();
		eventLog.endBlock();
	}

	protected void performClientCredentialsGrant() {
		eventLog.startBlock("Calling Token Endpoint with client_credentials grant using " +
			(isCurrentBrcacClient ? "current BRCAC" : "AE BRCAC"));

		callAndStopOnFailure(CreateTokenEndpointRequestForClientCredentialsGrant.class);

		if (brazilPayments.isTrue()) {
			callAndStopOnFailure(SetPaymentsScopeOnTokenEndpointRequest.class);
		} else {
			callAndStopOnFailure(SetConsentsScopeOnTokenEndpointRequest.class);
			}

			mapClientAuthKeys("token_endpoint_request_form_parameters", "token_endpoint_request_headers");
			call(sequence(addTokenEndpointClientAuthentication));
			unmapClientAuthKeys();
			callAndStopOnFailure(CallTokenEndpointAndReturnFullResponse.class);
		callAndContinueOnFailure(CheckTokenEndpointHttpStatus200.class, Condition.ConditionResult.FAILURE);
		callAndStopOnFailure(CheckIfTokenEndpointResponseError.class);
		eventLog.endBlock();
	}

	protected void createClientConfigurationRequest() {
		callAndStopOnFailure(CreateClientConfigurationRequestFromDynamicClientRegistrationResponse.class);
		// get a new SSA (technically there should be one in the DCR response, but they may be single use?)
		callAndStopOnFailure(FAPIBrazilCallDirectorySoftwareStatementEndpointWithBearerToken.class);
		callAndStopOnFailure(AddSoftwareStatementToClientConfigurationRequest.class);

		if (clientAuthType == ClientAuthType.MTLS) {
			callAndStopOnFailure(FAPIBrazilExtractClientMTLSCertificateSubject.class);
			callAndStopOnFailure(AddTlsClientAuthSubjectDnToClientConfigurationRequest.class);
		}
	}

	protected void callClientConfigurationEndpoint() {
		callAndStopOnFailure(CallClientConfigurationEndpoint.class);
		callAndContinueOnFailure(CheckRegistrationClientEndpointContentTypeHttpStatus200.class, Condition.ConditionResult.FAILURE, "OIDCD-4.3");
		callAndContinueOnFailure(CheckRegistrationClientEndpointContentType.class, Condition.ConditionResult.FAILURE, "OIDCD-4.3");
		callAndContinueOnFailure(CheckClientIdFromClientConfigurationEndpoint.class, Condition.ConditionResult.FAILURE, "RFC7592-3");
		callAndContinueOnFailure(CheckRedirectUrisFromClientConfigurationEndpoint.class, Condition.ConditionResult.FAILURE, "RFC7592-3");
		callAndContinueOnFailure(CheckClientConfigurationUriFromClientConfigurationEndpoint.class, Condition.ConditionResult.FAILURE, "RFC7592-3");
		callAndContinueOnFailure(CheckClientConfigurationAccessTokenFromClientConfigurationEndpoint.class, Condition.ConditionResult.FAILURE, "RFC7592-3");
	}

}
