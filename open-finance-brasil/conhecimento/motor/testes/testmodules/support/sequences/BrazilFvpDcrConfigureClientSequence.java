package net.openid.conformance.openbanking_brasil.testmodules.support.sequences;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.AddAuthorizationCodeGrantTypeToDynamicRegistrationRequest;
import net.openid.conformance.condition.client.AddClientCredentialsGrantTypeToDynamicRegistrationRequest;
import net.openid.conformance.condition.client.AddClientIdToRequest;
import net.openid.conformance.condition.client.AddImplicitGrantTypeToDynamicRegistrationRequest;
import net.openid.conformance.condition.client.AddJwksUriToDynamicRegistrationRequest;
import net.openid.conformance.condition.client.AddMTLSEndpointAliasesToEnvironment;
import net.openid.conformance.condition.client.AddRedirectUriToDynamicRegistrationRequest;
import net.openid.conformance.condition.client.AddRefreshTokenGrantTypeToDynamicRegistrationRequest;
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
import net.openid.conformance.condition.client.ExtractAccessTokenFromTokenResponse;
import net.openid.conformance.condition.client.ExtractClientNameFromStoredConfig;
import net.openid.conformance.condition.client.ExtractDirectoryConfiguration;
import net.openid.conformance.condition.client.ExtractJWKSDirectFromClientConfiguration;
import net.openid.conformance.condition.client.ExtractMTLSCertificatesFromConfiguration;
import net.openid.conformance.condition.client.FAPIBrazilCallDirectorySoftwareStatementEndpointWithBearerToken;
import net.openid.conformance.condition.client.FAPIBrazilCheckDirectoryApiBase;
import net.openid.conformance.condition.client.FAPIBrazilCheckDirectoryDiscoveryUrl;
import net.openid.conformance.condition.client.FAPIBrazilExtractClientMTLSCertificateSubject;
import net.openid.conformance.condition.client.FAPIBrazilExtractJwksUriFromSoftwareStatement;
import net.openid.conformance.condition.client.FAPIBrazilOpenInsuranceCheckDirectoryApiBase;
import net.openid.conformance.condition.client.FAPIBrazilOpenInsuranceCheckDirectoryDiscoveryUrl;
import net.openid.conformance.condition.client.FapiBrazilVerifyRedirectUriContainedInSoftwareStatement;
import net.openid.conformance.condition.client.GetDynamicServerConfiguration;
import net.openid.conformance.condition.client.SetDirectorySoftwareScopeOnTokenEndpointRequest;
import net.openid.conformance.condition.client.SetResponseTypeCodeIdTokenInDynamicRegistrationRequest;
import net.openid.conformance.condition.client.SetResponseTypeCodeInDynamicRegistrationRequest;
import net.openid.conformance.condition.client.StoreOriginalClientConfiguration;
import net.openid.conformance.condition.client.ValidateMTLSCertificatesHeader;
import net.openid.conformance.condition.common.CheckDistinctKeyIdValueInClientJWKs;
import net.openid.conformance.sequence.AbstractConditionSequence;
import net.openid.conformance.sequence.client.CallDynamicRegistrationEndpointAndVerifySuccessfulResponse;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;

public class BrazilFvpDcrConfigureClientSequence extends AbstractConditionSequence {

	private final ClientAuthType clientAuthType;
	private final boolean jarm;
	private final FAPI1FinalOPProfile profile;

	public BrazilFvpDcrConfigureClientSequence(ClientAuthType clientAuthType,
	                                           boolean jarm,
	                                           FAPI1FinalOPProfile profile) {
		this.clientAuthType = clientAuthType;
		this.jarm = jarm;
		this.profile = profile;
	}

	@Override
	public void evaluate() {
		call(exec().putString("client_auth_type",
			clientAuthType == ClientAuthType.MTLS ? "tls_client_auth" : clientAuthType.toString()));

		callAndContinueOnFailure(ValidateMTLSCertificatesHeader.class, Condition.ConditionResult.WARNING);
		callAndContinueOnFailure(ExtractMTLSCertificatesFromConfiguration.class, Condition.ConditionResult.FAILURE);
		callAndStopOnFailure(ExtractJWKSDirectFromClientConfiguration.class);
		callAndContinueOnFailure(CheckDistinctKeyIdValueInClientJWKs.class,
			Condition.ConditionResult.FAILURE, "RFC7517-4.5");

		call(exec().startBlock("Obtain access token for directory and retrieve a software statement"));
		callAndStopOnFailure(ExtractDirectoryConfiguration.class);
		if (profile == FAPI1FinalOPProfile.OPENINSURANCE_BRAZIL) {
			callAndContinueOnFailure(FAPIBrazilOpenInsuranceCheckDirectoryDiscoveryUrl.class, "BrazilOBDCR-7.1-1");
			callAndContinueOnFailure(FAPIBrazilOpenInsuranceCheckDirectoryApiBase.class, "BrazilOBDCR-7.1-1");
		} else {
			callAndContinueOnFailure(FAPIBrazilCheckDirectoryDiscoveryUrl.class, "BrazilOBDCR-7.1-1");
			callAndContinueOnFailure(FAPIBrazilCheckDirectoryApiBase.class, "BrazilOBDCR-7.1-1");
		}
		call(exec().mapKey("config",  "directory_config"));
		call(exec().mapKey("server",  "directory_server"));
		call(exec().mapKey("client",  "directory_client"));
		call(exec().mapKey("access_token", "directory_access_token"));
		call(exec().mapKey("discovery_endpoint_response", "directory_discovery_endpoint_response"));
		callAndStopOnFailure(GetDynamicServerConfiguration.class);
		callAndContinueOnFailure(AddMTLSEndpointAliasesToEnvironment.class,
			Condition.ConditionResult.FAILURE, "RFC8705-5");
		callAndStopOnFailure(CreateTokenEndpointRequestForClientCredentialsGrant.class);
		callAndStopOnFailure(SetDirectorySoftwareScopeOnTokenEndpointRequest.class);
		call(exec().mapKey("request_form_parameters", "token_endpoint_request_form_parameters"));
		call(exec().mapKey("request_headers",          "token_endpoint_request_headers"));
		callAndStopOnFailure(AddClientIdToRequest.class);
		call(exec().unmapKey("request_form_parameters"));
		call(exec().unmapKey("request_headers"));
		callAndStopOnFailure(CallTokenEndpointAndReturnFullResponse.class);
		callAndStopOnFailure(CheckTokenEndpointHttpStatus200.class);
		callAndStopOnFailure(CheckIfTokenEndpointResponseError.class);
		callAndStopOnFailure(CheckForAccessTokenValue.class);
		callAndStopOnFailure(ExtractAccessTokenFromTokenResponse.class);
		call(exec().unmapKey("server"));
		call(exec().unmapKey("client"));
		call(exec().unmapKey("discovery_endpoint_response"));
		call(exec().unmapKey("config"));
		call(exec().unmapKey("access_token"));
		callAndContinueOnFailure(AddMTLSEndpointAliasesToEnvironment.class, "RFC8705-5");
		callAndStopOnFailure(FAPIBrazilExtractClientMTLSCertificateSubject.class);
		callAndStopOnFailure(FAPIBrazilCallDirectorySoftwareStatementEndpointWithBearerToken.class);
		call(exec().endBlock());

		// DCR request building
		call(exec().startBlock("Perform Dynamic Client Registration"));
		callAndStopOnFailure(StoreOriginalClientConfiguration.class);
		callAndStopOnFailure(ExtractClientNameFromStoredConfig.class);
		callAndStopOnFailure(FAPIBrazilExtractJwksUriFromSoftwareStatement.class, "BrazilOBDCR-7.1-5");
		callAndStopOnFailure(CreateEmptyDynamicRegistrationRequest.class);
		callAndStopOnFailure(AddAuthorizationCodeGrantTypeToDynamicRegistrationRequest.class);
		if (!jarm) {
			callAndStopOnFailure(AddImplicitGrantTypeToDynamicRegistrationRequest.class);
		}
		callAndStopOnFailure(AddRefreshTokenGrantTypeToDynamicRegistrationRequest.class);
		callAndStopOnFailure(AddClientCredentialsGrantTypeToDynamicRegistrationRequest.class);
		if (clientAuthType == ClientAuthType.MTLS) {
			callAndStopOnFailure(AddTlsClientAuthSubjectDnToDynamicRegistrationRequest.class);
		}
		callAndStopOnFailure(AddJwksUriToDynamicRegistrationRequest.class,
			"RFC7591-2", "BrazilOBDCR-7.1-5");
		callAndStopOnFailure(AddTokenEndpointAuthMethodToDynamicRegistrationRequestFromEnvironment.class);
		if (jarm) {
			callAndStopOnFailure(SetResponseTypeCodeInDynamicRegistrationRequest.class);
		} else {
			callAndStopOnFailure(SetResponseTypeCodeIdTokenInDynamicRegistrationRequest.class);
		}
		callAndContinueOnFailure(FapiBrazilVerifyRedirectUriContainedInSoftwareStatement.class,
			Condition.ConditionResult.FAILURE, "BrazilOBDCR-7.1-6");
		callAndStopOnFailure(AddRedirectUriToDynamicRegistrationRequest.class);
		callAndStopOnFailure(AddSoftwareStatementToDynamicRegistrationRequest.class);
		call(sequence(CallDynamicRegistrationEndpointAndVerifySuccessfulResponse.class));
		callAndContinueOnFailure(ClientManagementEndpointAndAccessTokenRequired.class,
			Condition.ConditionResult.FAILURE, "BrazilOBDCR-7.1", "RFC7592-2");
		callAndContinueOnFailure(CheckScopesFromDynamicRegistrationEndpointContainRequiredScopes.class,
			Condition.ConditionResult.FAILURE, "BrazilOBDCR-7.1.1", "RFC7591-2", "RFC7591-3.2.1");
		callAndStopOnFailure(CopyScopeFromDynamicRegistrationTemplateToClientConfiguration.class);
		callAndStopOnFailure(CopyOrgJwksFromDynamicRegistrationTemplateToClientConfiguration.class);
		call(exec().endBlock());
	}
}
