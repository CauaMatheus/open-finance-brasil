package net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.creditPortability;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.AddAuthorizationCodeGrantTypeToDynamicRegistrationRequest;
import net.openid.conformance.condition.client.AddClientCredentialsGrantTypeToDynamicRegistrationRequest;
import net.openid.conformance.condition.client.AddClientIdToRequest;
import net.openid.conformance.condition.client.AddImplicitGrantTypeToDynamicRegistrationRequest;
import net.openid.conformance.condition.client.AddJwksUriToDynamicRegistrationRequest;
import net.openid.conformance.condition.client.AddMTLSEndpointAliasesToEnvironment;
import net.openid.conformance.condition.client.AddRedirectUriToDynamicRegistrationRequest;
import net.openid.conformance.condition.client.AddRefreshTokenGrantTypeToDynamicRegistrationRequest;
import net.openid.conformance.condition.client.AddScopeToDynamicRegistrationRequest;
import net.openid.conformance.condition.client.AddSoftwareStatementToDynamicRegistrationRequest;
import net.openid.conformance.condition.client.AddTlsClientAuthSubjectDnToDynamicRegistrationRequest;
import net.openid.conformance.condition.client.AddTokenEndpointAuthMethodToDynamicRegistrationRequestFromEnvironment;
import net.openid.conformance.condition.client.CallTokenEndpointAndReturnFullResponse;
import net.openid.conformance.condition.client.CheckForAccessTokenValue;
import net.openid.conformance.condition.client.CheckIfTokenEndpointResponseError;
import net.openid.conformance.condition.client.CheckScopesFromDynamicRegistrationEndpointContainRequiredScopes;
import net.openid.conformance.condition.client.CheckTokenEndpointHttpStatus200;
import net.openid.conformance.condition.client.ClientManagementEndpointAndAccessTokenRequired;
import net.openid.conformance.condition.client.CopyOrgJwksFromDynamicRegistrationTemplateToClientConfiguration;
import net.openid.conformance.condition.client.CopyScopeFromDynamicRegistrationTemplateToClientConfiguration;
import net.openid.conformance.condition.client.CreateEmptyDynamicRegistrationRequest;
import net.openid.conformance.condition.client.CreateTokenEndpointRequestForClientCredentialsGrant;
import net.openid.conformance.condition.client.ExtractClientNameFromStoredConfig;
import net.openid.conformance.condition.client.ExtractDirectoryConfiguration;
import net.openid.conformance.condition.client.ExtractJWKSDirectFromClientConfiguration;
import net.openid.conformance.condition.client.ExtractMTLSCertificatesFromConfiguration;
import net.openid.conformance.condition.client.ExtractAccessTokenFromTokenResponse;
import net.openid.conformance.condition.client.FAPIBrazilCallDirectorySoftwareStatementEndpointWithBearerToken;
import net.openid.conformance.condition.client.FAPIBrazilCheckDirectoryApiBase;
import net.openid.conformance.condition.client.FAPIBrazilCheckDirectoryDiscoveryUrl;
import net.openid.conformance.condition.client.FAPIBrazilExtractClientMTLSCertificateSubject;
import net.openid.conformance.condition.client.FAPIBrazilExtractJwksUriFromSoftwareStatement;
import net.openid.conformance.condition.client.FapiBrazilVerifyRedirectUriContainedInSoftwareStatement;
import net.openid.conformance.condition.client.GetDynamicServerConfiguration;
import net.openid.conformance.condition.client.SetDirectorySoftwareScopeOnTokenEndpointRequest;
import net.openid.conformance.condition.client.SetResponseTypeCodeIdTokenInDynamicRegistrationRequest;
import net.openid.conformance.condition.client.StoreOriginalClientConfiguration;
import net.openid.conformance.condition.client.UnregisterDynamicallyRegisteredClient;
import net.openid.conformance.condition.client.ValidateMTLSCertificatesHeader;
import net.openid.conformance.condition.common.CheckDistinctKeyIdValueInClientJWKs;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.abstracts.AbstractCreditPortabilityCorePathTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.GetAuthServerFromAuthorisationServerId;
import net.openid.conformance.openbanking_brasil.testmodules.support.ReplaceRedirectUriAliasWithOrgIdForAlphanumericCnpj;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetBrazilOrganizationIdFromAuthorisationServer;
import net.openid.conformance.openbanking_brasil.testmodules.support.clientoverride.OverrideClientWithAlphanumericCnpjClient;
import net.openid.conformance.openbanking_brasil.testmodules.customerAPI.RemoveBrazilCnpjFromResource;
import net.openid.conformance.openbanking_brasil.testmodules.support.EnsureCnpjIsAlphanumeric;
import net.openid.conformance.openbanking_brasil.testmodules.support.clientoverride.OverrideScopeWithCreditPortabilityScopes;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetDirectoryInfo;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas200;
import net.openid.conformance.openbanking_brasil.testmodules.support.phase4.CheckScopeInConfigIsValid;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.OpenApiValidatorSequence;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.ValidateRegisteredEndpoints;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.ValidateWellKnownUriSteps;
import net.openid.conformance.sequence.client.CallDynamicRegistrationEndpointAndVerifySuccessfulResponse;
import net.openid.conformance.variant.ClientAuthType;

/**
 * Alphanumeric CNPJ variant of the credit portability "portability creation by the proposing institution" flow.
 *
 * It reuses the full portability-creation flow from {@link AbstractCreditPortabilityCorePathTestModule}
 * (consent with Credit Operations permissions, loans contract retrieval filtered by productSubType
 * CREDITO_PESSOAL_SEM_CONSIGNACAO, portability-eligibility loop, instalment/outstanding-balance extraction,
 * POST /portabilities and GET /portabilities/{portabilityId}) and grafts the alphanumeric CNPJ embedded
 * client + Dynamic Client Registration (mirroring the alphanumeric payments modules), so the proposing
 * institution's companyCnpj is the alphanumeric CNPJ provided by the participant in the test configuration.
 */
public abstract class AbstractCreditPortabilityApiPortabilityPaymentCoreAlphanumericCnpjTestModule extends AbstractCreditPortabilityCorePathTestModule {

	@Override
	protected void configureClient() {
		callAndStopOnFailure(RemoveBrazilCnpjFromResource.class);

		// Use the embedded alphanumeric CNPJ Test client instead of a participant-supplied client.
		callAndStopOnFailure(OverrideClientWithAlphanumericCnpjClient.class);
		callAndStopOnFailure(OverrideScopeWithCreditPortabilityScopes.class);
		callAndStopOnFailure(SetDirectoryInfo.class);

		// Discover the authorisation server and validate the required endpoints, using the
		// authorisationServerId (works locally and in the hosted environment).
		callAndStopOnFailure(GetAuthServerFromAuthorisationServerId.class);
		callAndStopOnFailure(SetBrazilOrganizationIdFromAuthorisationServer.class);
		call(new ValidateWellKnownUriSteps());
		call(new ValidateRegisteredEndpoints(
			sequenceOf(getConsentAndResourceV2EndpointSequence())));
		// ValidateRegisteredEndpoints re-resolves the authorisation server by discoveryUrl, which can pick a
		// different authorisation server of the same organisation (one that does not publish every API).
		// Re-assert the authorisation server by authorisationServerId so the on-demand endpoint lookups later
		// in the flow (e.g. credit-portability) read the correct ApiResources.
		callAndStopOnFailure(GetAuthServerFromAuthorisationServerId.class);
		callAndStopOnFailure(CheckScopeInConfigIsValid.class);

		// Perform Dynamic Client Registration with the embedded alphanumeric client.
		ClientAuthType clientAuthType = getVariant(ClientAuthType.class);
		String clientAuth = clientAuthType.toString();
		if (clientAuthType == ClientAuthType.MTLS) {
			clientAuth = "tls_client_auth";
		}
		env.putString("client_auth_type", clientAuth);

		callAndContinueOnFailure(ValidateMTLSCertificatesHeader.class, Condition.ConditionResult.WARNING);
		callAndContinueOnFailure(ExtractMTLSCertificatesFromConfiguration.class, Condition.ConditionResult.FAILURE);
		callAndStopOnFailure(ExtractJWKSDirectFromClientConfiguration.class);
		callAndContinueOnFailure(CheckDistinctKeyIdValueInClientJWKs.class, Condition.ConditionResult.FAILURE, "RFC7517-4.5");

		getSsa();

		eventLog.startBlock("Perform Dynamic Client Registration");
		callAndStopOnFailure(StoreOriginalClientConfiguration.class);
		callAndStopOnFailure(ExtractClientNameFromStoredConfig.class);
		callAndStopOnFailure(FAPIBrazilExtractJwksUriFromSoftwareStatement.class, "BrazilOBDCR-7.1-5");
		callAndStopOnFailure(CreateEmptyDynamicRegistrationRequest.class);
		callAndStopOnFailure(AddAuthorizationCodeGrantTypeToDynamicRegistrationRequest.class);
		callAndStopOnFailure(AddImplicitGrantTypeToDynamicRegistrationRequest.class);
		callAndStopOnFailure(AddRefreshTokenGrantTypeToDynamicRegistrationRequest.class);
		callAndStopOnFailure(AddClientCredentialsGrantTypeToDynamicRegistrationRequest.class);
		if (clientAuthType == ClientAuthType.MTLS) {
			callAndStopOnFailure(AddTlsClientAuthSubjectDnToDynamicRegistrationRequest.class);
		}
		callAndStopOnFailure(AddScopeToDynamicRegistrationRequest.class);
		callAndStopOnFailure(AddJwksUriToDynamicRegistrationRequest.class, "RFC7591-2", "BrazilOBDCR-7.1-5");
		callAndStopOnFailure(AddTokenEndpointAuthMethodToDynamicRegistrationRequestFromEnvironment.class);
		callAndStopOnFailure(SetResponseTypeCodeIdTokenInDynamicRegistrationRequest.class);
		callAndStopOnFailure(ReplaceRedirectUriAliasWithOrgIdForAlphanumericCnpj.class);
		callAndContinueOnFailure(FapiBrazilVerifyRedirectUriContainedInSoftwareStatement.class, Condition.ConditionResult.FAILURE, "BrazilOBDCR-7.1-6");
		callAndStopOnFailure(AddRedirectUriToDynamicRegistrationRequest.class);
		callAndStopOnFailure(AddSoftwareStatementToDynamicRegistrationRequest.class);
		call(sequence(CallDynamicRegistrationEndpointAndVerifySuccessfulResponse.class));
		callAndContinueOnFailure(ClientManagementEndpointAndAccessTokenRequired.class, Condition.ConditionResult.FAILURE, "BrazilOBDCR-7.1", "RFC7592-2");
		callAndContinueOnFailure(CheckScopesFromDynamicRegistrationEndpointContainRequiredScopes.class, Condition.ConditionResult.FAILURE, "BrazilOBDCR-7.1.1", "RFC7591-2", "RFC7591-3.2.1");
		callAndStopOnFailure(CopyScopeFromDynamicRegistrationTemplateToClientConfiguration.class);
		callAndStopOnFailure(CopyOrgJwksFromDynamicRegistrationTemplateToClientConfiguration.class);
		eventLog.endBlock();
	}

	protected void getSsa() {
		eventLog.startBlock("Obtain access token for directory and retrieve a software statement");
		callAndStopOnFailure(ExtractDirectoryConfiguration.class);
		callAndContinueOnFailure(FAPIBrazilCheckDirectoryDiscoveryUrl.class, Condition.ConditionResult.FAILURE, "BrazilOBDCR-7.1-1");
		callAndContinueOnFailure(FAPIBrazilCheckDirectoryApiBase.class, Condition.ConditionResult.FAILURE, "BrazilOBDCR-7.1-1");
		env.mapKey("config", "directory_config");
		env.mapKey("server", "directory_server");
		env.mapKey("client", "directory_client");
		env.mapKey("access_token", "directory_access_token");
		env.mapKey("discovery_endpoint_response", "directory_discovery_endpoint_response");
		callAndStopOnFailure(GetDynamicServerConfiguration.class);
		callAndContinueOnFailure(AddMTLSEndpointAliasesToEnvironment.class, Condition.ConditionResult.FAILURE, "RFC8705-5");
		callAndStopOnFailure(CreateTokenEndpointRequestForClientCredentialsGrant.class);
		callAndStopOnFailure(SetDirectorySoftwareScopeOnTokenEndpointRequest.class);
		mapClientAuthKeys("token_endpoint_request_form_parameters", "token_endpoint_request_headers");
		callAndStopOnFailure(AddClientIdToRequest.class);
		unmapClientAuthKeys();
		callAndStopOnFailure(CallTokenEndpointAndReturnFullResponse.class);
		callAndStopOnFailure(CheckTokenEndpointHttpStatus200.class);
		callAndStopOnFailure(CheckIfTokenEndpointResponseError.class);
		callAndStopOnFailure(CheckForAccessTokenValue.class);
		callAndStopOnFailure(ExtractAccessTokenFromTokenResponse.class);
		env.unmapKey("server");
		env.unmapKey("client");
		env.unmapKey("discovery_endpoint_response");
		env.unmapKey("config");
		env.unmapKey("access_token");
		callAndContinueOnFailure(AddMTLSEndpointAliasesToEnvironment.class, Condition.ConditionResult.FAILURE, "RFC8705-5");
		callAndStopOnFailure(FAPIBrazilExtractClientMTLSCertificateSubject.class);
		callAndStopOnFailure(FAPIBrazilCallDirectorySoftwareStatementEndpointWithBearerToken.class);
		eventLog.endBlock();
	}

	@Override
	protected boolean enablePaymentFlowAndExtractContractOutstandingBalance() {
		return true;
	}

	@Override
	protected boolean enableFvpCompanyDataInPortabilityRequest() {
		return true;
	}

	@Override
	protected boolean shouldExtractPortabilityId() {
		return true;
	}

	@Override
	protected boolean enableCreateClientCredentialsToken() {
		return true;
	}

	@Override
	protected void validateResponse() {
		runInBlock("Call the GET /portabilities/{portabilityId} endpoint", () -> {
			performGetPortabilityId();
			call(new OpenApiValidatorSequence(EnsureResourceResponseCodeWas200.class, getCreditPortabilityIdentificationOASValidator()));
			callAndContinueOnFailure(validateCnpjAtPath("$.data.institution.proposing.companyCnpj"), Condition.ConditionResult.FAILURE);
		});
	}

	@Override
	public void cleanup() {
		try {
			super.cleanup();
		} finally {
			eventLog.startBlock("Unregister dynamically registered client");
			call(condition(UnregisterDynamicallyRegisteredClient.class)
				.skipIfObjectsMissing("client")
				.onSkip(Condition.ConditionResult.INFO)
				.onFail(Condition.ConditionResult.FAILURE)
				.dontStopOnFailure());
			eventLog.endBlock();
		}
	}

	protected Class<? extends Condition> validateCnpjAtPath(String cnpjPath) {
		env.putString("cnpj_path", cnpjPath);
		return EnsureCnpjIsAlphanumeric.class;
	}
}