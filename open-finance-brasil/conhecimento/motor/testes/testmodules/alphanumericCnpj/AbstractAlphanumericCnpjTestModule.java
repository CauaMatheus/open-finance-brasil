package net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.AddScopeToDynamicRegistrationRequest;
import net.openid.conformance.condition.client.BuildRequestObjectPostToPAREndpoint;
import net.openid.conformance.condition.client.CallProtectedResource;
import net.openid.conformance.condition.client.CallTokenEndpointAndReturnFullResponse;
import net.openid.conformance.condition.client.CheckIfTokenEndpointResponseError;
import net.openid.conformance.condition.client.CheckTokenEndpointHttpStatus200;
import net.openid.conformance.condition.client.CreateTokenEndpointRequestForClientCredentialsGrant;
import net.openid.conformance.condition.client.ExtractAccessTokenFromTokenResponse;
import net.openid.conformance.condition.client.AddFAPIAuthDateToResourceEndpointRequest;
import net.openid.conformance.condition.client.AddFAPIInteractionIdToResourceEndpointRequest;
import net.openid.conformance.condition.client.AddIpV4FapiCustomerIpAddressToResourceEndpointRequest;
import net.openid.conformance.condition.client.CreateEmptyResourceEndpointRequestHeaders;
import net.openid.conformance.condition.client.CreateRandomFAPIInteractionId;
import net.openid.conformance.condition.client.FAPIBrazilAddConsentIdToClientScope;
import net.openid.conformance.condition.client.FAPIBrazilOpenBankingCreateConsentRequest;
import net.openid.conformance.condition.client.GetResourceEndpointConfiguration;
import net.openid.conformance.condition.client.SetConsentsScopeOnTokenEndpointRequest;
import net.openid.conformance.condition.client.SetPaymentsScopeOnTokenEndpointRequest;
import net.openid.conformance.openbanking_brasil.testmodules.AbstractApiDcrTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.CallConsentEndpointWithBearerTokenAnyHttpMethod;
import net.openid.conformance.openbanking_brasil.testmodules.support.CountAlphanumericCnpjsAtPath;
import net.openid.conformance.openbanking_brasil.testmodules.support.EnsureAtLeastOneAlphanumericCnpjFound;
import net.openid.conformance.openbanking_brasil.testmodules.support.EnsureCnpjIsAlphanumeric;
import net.openid.conformance.openbanking_brasil.testmodules.support.ExtractConsentIdFromResourceEndpointResponseFull;
import net.openid.conformance.openbanking_brasil.testmodules.support.GetAuthServerFromAuthorisationServerId;
import net.openid.conformance.openbanking_brasil.testmodules.support.clientoverride.OverrideClientWithAlphanumericCnpjClient;
import net.openid.conformance.openbanking_brasil.testmodules.support.PrepareToPostConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.ReplaceRedirectUriAliasWithOrgIdForAlphanumericCnpj;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetBrazilOrganizationIdFromAuthorisationServer;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetDirectoryInfo;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureConsentResponseCodeWas201;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas200;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantConfigurationFields;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

import java.util.List;

@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"directory.keystore",
	"consent.productType",
	// brazilOrganizationId is derived from the authorisation server id (SetBrazilOrganizationIdFromAuthorisationServer),
	// so it must not be a field the participant is asked to fill in.
	"resource.brazilOrganizationId"
})
@VariantConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"server.authorisationServerId",
	"resource.brazilCpf",
	"resource.brazilCnpj",
	"resource.consentUrl"
})
public abstract class AbstractAlphanumericCnpjTestModule extends AbstractApiDcrTestModule {

	@Override
	protected void configureClient() {
		callAndStopOnFailure(OverrideClientWithAlphanumericCnpjClient.class);
		JsonObject client = (JsonObject) env.getElementFromObject("config", "client");
		client.addProperty("scope", getModuleScope());
		callAndStopOnFailure(SetDirectoryInfo.class);
		callAndStopOnFailure(SetBrazilOrganizationIdFromAuthorisationServer.class);
		callAndStopOnFailure(ReplaceRedirectUriAliasWithOrgIdForAlphanumericCnpj.class);
		super.configureClient();
	}

	protected abstract String getModuleScope();

	@Override
	protected void setupResourceEndpoint() {
		callAndStopOnFailure(GetResourceEndpointConfiguration.class);
	}

	@Override
	protected void performAuthorizationFlow() {
		performClientCredentialsGrant();
		requestProtectedResource();
		deleteClient();
		fireTestFinished();
	}

	@Override
	protected void requestProtectedResource() {
		callAndStopOnFailure(CreateEmptyResourceEndpointRequestHeaders.class);
		callAndStopOnFailure(AddFAPIAuthDateToResourceEndpointRequest.class);
		callAndStopOnFailure(AddIpV4FapiCustomerIpAddressToResourceEndpointRequest.class);
		callAndStopOnFailure(CreateRandomFAPIInteractionId.class);
		callAndStopOnFailure(AddFAPIInteractionIdToResourceEndpointRequest.class);
		runTests();
	}

	protected abstract void runTests();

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
		eventLog.startBlock("Calling Token Endpoint with client_credentials grant type");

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
		callAndStopOnFailure(ExtractAccessTokenFromTokenResponse.class);
		eventLog.endBlock();
	}

	protected void runInBlock(String blockText, Runnable actor) {
		eventLog.startBlock(blockText);
		actor.run();
		eventLog.endBlock();
	}

	protected void performConsentCreationAndRedirect(String blockLabel, Runnable consentBodySetup) {
		performClientCredentialsGrant();
		runInBlock(blockLabel, () -> {
			consentBodySetup.run();
			callAndStopOnFailure(FAPIBrazilOpenBankingCreateConsentRequest.class);
			callAndStopOnFailure(PrepareToPostConsentRequest.class);
			callAndStopOnFailure(CreateEmptyResourceEndpointRequestHeaders.class);
			callAndStopOnFailure(AddFAPIAuthDateToResourceEndpointRequest.class);
			callAndStopOnFailure(CreateRandomFAPIInteractionId.class);
			callAndStopOnFailure(AddFAPIInteractionIdToResourceEndpointRequest.class);
			callAndContinueOnFailure(CallConsentEndpointWithBearerTokenAnyHttpMethod.class, Condition.ConditionResult.FAILURE);
			callAndContinueOnFailure(EnsureConsentResponseCodeWas201.class, Condition.ConditionResult.FAILURE);
			env.putObject("resource_endpoint_response_full", env.getObject("consent_endpoint_response_full"));
			callAndContinueOnFailure(ExtractConsentIdFromResourceEndpointResponseFull.class, Condition.ConditionResult.FAILURE);
			callAndStopOnFailure(FAPIBrazilAddConsentIdToClientScope.class);
		});
		performRedirectToAuthorize();
	}

	protected void performRedirectToAuthorize() {
		eventLog.startBlock(currentClientString() + "Make request to authorization endpoint");
		createAuthorizationRequest();
		createAuthorizationRequestObject();
		if (isPar.isTrue()) {
			callAndStopOnFailure(BuildRequestObjectPostToPAREndpoint.class);
			addClientAuthenticationToPAREndpointRequest();
			performParAuthorizationRequestFlow();
		} else {
			buildRedirect();
			performRedirect();
		}
	}

	protected void resolveResourceUrlFromRegisteredEndpoint(Class<? extends Condition> endpointCondition) {
		callAndStopOnFailure(GetAuthServerFromAuthorisationServerId.class);
		callAndStopOnFailure(endpointCondition);
	}

	protected void callResourceEndpointAndValidateCnpj(
		Class<? extends Condition> urlPrep,
		Class<? extends Condition> responseValidator,
		List<String> cnpjPaths
	) {
		callResourceEndpointAndValidateCnpj(urlPrep, responseValidator, cnpjPaths, List.of());
	}

	protected void callResourceEndpointAndValidateCnpj(
		Class<? extends Condition> urlPrep,
		Class<? extends Condition> responseValidator,
		List<String> cnpjPaths,
		List<String> atLeastOneCnpjPaths
	) {
		callAndStopOnFailure(urlPrep);
		callAndStopOnFailure(CallProtectedResource.class);
		callAndContinueOnFailure(EnsureResourceResponseCodeWas200.class, Condition.ConditionResult.FAILURE);
		callAndContinueOnFailure(responseValidator, Condition.ConditionResult.FAILURE);
		for (String path : cnpjPaths) {
			env.putString("cnpj_path", path);
			callAndContinueOnFailure(EnsureCnpjIsAlphanumeric.class, Condition.ConditionResult.FAILURE);
		}
		for (String path : atLeastOneCnpjPaths) {
			env.putString("cnpj_path", path);
			callAndStopOnFailure(CountAlphanumericCnpjsAtPath.class);
		}
	}

	protected void ensureAtLeastOneAlphanumericCnpjFound(String cnpjPath) {
		env.putString("cnpj_path", cnpjPath);
		callAndContinueOnFailure(EnsureAtLeastOneAlphanumericCnpjFound.class, Condition.ConditionResult.FAILURE);
	}
}
