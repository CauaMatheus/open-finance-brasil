package net.openid.conformance.openbanking_brasil.testmodules.dcr;

import com.google.common.base.Strings;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.AddScopeToDynamicRegistrationRequest;
import net.openid.conformance.condition.client.AddSoftwareStatementToClientConfigurationRequest;
import net.openid.conformance.condition.client.AddTlsClientAuthSubjectDnToClientConfigurationRequest;
import net.openid.conformance.condition.client.AddTlsClientAuthSubjectDnToDynamicRegistrationRequest;
import net.openid.conformance.condition.client.CallClientConfigurationEndpoint;
import net.openid.conformance.condition.client.CallTokenEndpointAndReturnFullResponse;
import net.openid.conformance.condition.client.CheckClientConfigurationAccessTokenFromClientConfigurationEndpointIsNotRotated;
import net.openid.conformance.condition.client.CheckClientConfigurationUriFromClientConfigurationEndpoint;
import net.openid.conformance.condition.client.CheckClientIdFromClientConfigurationEndpoint;
import net.openid.conformance.condition.client.CheckIfTokenEndpointResponseError;
import net.openid.conformance.condition.client.CheckRedirectUrisFromClientConfigurationEndpoint;
import net.openid.conformance.condition.client.CheckRegistrationClientEndpointContentType;
import net.openid.conformance.condition.client.CheckRegistrationClientEndpointContentTypeHttpStatus200;
import net.openid.conformance.condition.client.CheckTokenEndpointHttpStatus200;
import net.openid.conformance.condition.client.CreateClientConfigurationRequestFromDynamicClientRegistrationResponse;
import net.openid.conformance.condition.client.CreateTokenEndpointRequestForClientCredentialsGrant;
import net.openid.conformance.condition.client.ExtractMTLSCertificates2FromConfiguration;
import net.openid.conformance.condition.client.FAPIBrazilCallDirectorySoftwareStatementEndpointWithBearerToken;
import net.openid.conformance.condition.client.FAPIBrazilExtractClientMTLSCertificateSubject;
import net.openid.conformance.condition.client.SetConsentsScopeOnTokenEndpointRequest;
import net.openid.conformance.condition.client.SetPaymentsScopeOnTokenEndpointRequest;
import net.openid.conformance.fapi1advancedfinal.AbstractFAPI1AdvancedFinalBrazilDCR;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddConsentsOrPaymentsScopeToClientConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddScopeToClientConfigurationFromConsentUrl;
import net.openid.conformance.openbanking_brasil.testmodules.support.ExtractMTLSCertificates3FromConfiguration;
import net.openid.conformance.openbanking_brasil.testmodules.support.InjectBrcacAePair;
import net.openid.conformance.openbanking_brasil.testmodules.support.UnregisterDynamicallyRegisteredClientAndRecordOutcome;
import net.openid.conformance.testmodule.TestFailureException;
import net.openid.conformance.variant.ClientAuthType;

import java.util.Locale;
import java.util.Optional;


public abstract class AbstractDcrFvpBrcacAeSupportTestModule extends AbstractFAPI1AdvancedFinalBrazilDCR {

	private boolean isCurrentBrcacClient = true;
	private boolean aeBrcacInUse = false;
	private ClientAuthType clientAuthType;

	@Override
	protected void configureClient() {
		clientAuthType = getVariant(ClientAuthType.class);
		if (Strings.isNullOrEmpty(env.getString("config", "resource.consentUrl"))) {
			callAndStopOnFailure(AddConsentsOrPaymentsScopeToClientConfig.class);
		} else {
			callAndStopOnFailure(AddScopeToClientConfigurationFromConsentUrl.class);
		}

		String certificationAuthority = certificationAuthority();
		if (certificationAuthority != null) {
			env.putString("brcac_ae_certification_authority", certificationAuthority);
			env.putString("brcac_ae_key", brcacAeKey());
			callAndStopOnFailure(InjectBrcacAePair.class);
		}

		eventLog.startBlock("Switch to second client");
		String directory2ClientId = Optional.ofNullable(env.getString("config", "directory2.client_id"))
			.orElseThrow(() -> new TestFailureException(getId(), "Could not find directory2.client_id"));
		env.putString("config", "directory.client_id", directory2ClientId);

		super.configureClient();
	}

	@Override
	protected void getSsa() {
		callAndContinueOnFailure(ExtractMTLSCertificates3FromConfiguration.class, Condition.ConditionResult.FAILURE);
		callAndStopOnFailure(ExtractMTLSCertificates2FromConfiguration.class);
		env.removeObject("mutual_tls_authentication");

		useAeBrcac();
		callAndStopOnFailure(FAPIBrazilExtractClientMTLSCertificateSubject.class);

		// the directory mTLS currently requires OCSP, which the AE profile leaves optional
		useCurrentBrcac();
		super.getSsa();
	}

	private void useCurrentBrcac() {
		useMtls("mutual_tls_authentication2", "certificate_subject2");
		aeBrcacInUse = false;
	}

	private void useAeBrcac() {
		useMtls("mutual_tls_authentication3", "certificate_subject3");
		aeBrcacInUse = true;
	}

	private void useMtls(String mtlsKey, String subjectKey) {
		env.unmapKey("mutual_tls_authentication");
		env.unmapKey("certificate_subject");
		env.mapKey("mutual_tls_authentication", mtlsKey);
		env.mapKey("certificate_subject", subjectKey);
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

			useAeBrcac();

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
		callAndContinueOnFailure(UnregisterDynamicallyRegisteredClientAndRecordOutcome.class, Condition.ConditionResult.FAILURE, "BrazilOBDCR-7.1", "RFC7592-2.3");
		retryUnregistrationWithCurrentBrcac();
		JsonObject client = env.getObject("client");
		client.remove("registration_client_uri");
		client.remove("registration_access_token");
		eventLog.endBlock();
	}

	@Override
	public void unregisterClient1() {
		eventLog.startBlock("Unregister dynamically registered client");
		call(condition(UnregisterDynamicallyRegisteredClientAndRecordOutcome.class)
			.skipIfObjectsMissing("client")
			.onSkip(Condition.ConditionResult.INFO)
			.onFail(Condition.ConditionResult.FAILURE)
			.dontStopOnFailure());
		retryUnregistrationWithCurrentBrcac();
		eventLog.endBlock();
	}

	private void retryUnregistrationWithCurrentBrcac() {
		if (!aeBrcacInUse || env.getObject("client") == null
			|| Boolean.TRUE.equals(env.getBoolean(UnregisterDynamicallyRegisteredClientAndRecordOutcome.CLIENT_UNREGISTERED))) {
			return;
		}
		eventLog.log(getName(), "Unregistration with the AE BRCAC failed, retrying with the current BRCAC");
		useCurrentBrcac();
		call(condition(UnregisterDynamicallyRegisteredClientAndRecordOutcome.class)
			.onFail(Condition.ConditionResult.WARNING)
			.dontStopOnFailure());
		useAeBrcac();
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
		useCurrentBrcac();
		try {
			callAndStopOnFailure(FAPIBrazilCallDirectorySoftwareStatementEndpointWithBearerToken.class);
		} finally {
			useAeBrcac();
		}
		callAndStopOnFailure(AddSoftwareStatementToClientConfigurationRequest.class);

		if (clientAuthType == ClientAuthType.MTLS || alwaysSendAeSubjectDnOnPut()) {
			callAndStopOnFailure(AddTlsClientAuthSubjectDnToClientConfigurationRequest.class);
		}
	}

	protected boolean alwaysSendAeSubjectDnOnPut() {
		return false;
	}

	protected String certificationAuthority() {
		return null;
	}

	protected String brcacAeKey() {
		return certificationAuthority().toLowerCase(Locale.ROOT);
	}

	protected void callClientConfigurationEndpoint() {
		callAndStopOnFailure(CallClientConfigurationEndpoint.class);
		callAndContinueOnFailure(CheckRegistrationClientEndpointContentTypeHttpStatus200.class, Condition.ConditionResult.FAILURE, "OIDCD-4.3");
		callAndContinueOnFailure(CheckRegistrationClientEndpointContentType.class, Condition.ConditionResult.FAILURE, "OIDCD-4.3");
		callAndContinueOnFailure(CheckClientIdFromClientConfigurationEndpoint.class, Condition.ConditionResult.FAILURE, "RFC7592-3");
		callAndContinueOnFailure(CheckRedirectUrisFromClientConfigurationEndpoint.class, Condition.ConditionResult.FAILURE, "RFC7592-3");
		callAndContinueOnFailure(CheckClientConfigurationUriFromClientConfigurationEndpoint.class, Condition.ConditionResult.FAILURE, "RFC7592-3");
		callAndContinueOnFailure(CheckClientConfigurationAccessTokenFromClientConfigurationEndpointIsNotRotated.class, Condition.ConditionResult.FAILURE, "RFC7592-3");
	}
	@Override
	protected void logFinalEnv() {
		//Not needed here
	}
}
