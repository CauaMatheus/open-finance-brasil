package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.abstracts;

import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.AddClientAssertionToRequest;
import net.openid.conformance.condition.client.AddClientIdToRequest;
import net.openid.conformance.condition.client.AddFAPIAuthDateToResourceEndpointRequest;
import net.openid.conformance.condition.client.AddFAPIInteractionIdToResourceEndpointRequest;
import net.openid.conformance.condition.client.AddIatToRequestObject;
import net.openid.conformance.condition.client.AddIdempotencyKeyHeader;
import net.openid.conformance.condition.client.AddIpV4FapiCustomerIpAddressToResourceEndpointRequest;
import net.openid.conformance.condition.client.AddIssAsCertificateOuToRequestObject;
import net.openid.conformance.condition.client.AddJtiAsUuidToRequestObject;
import net.openid.conformance.condition.client.CallProtectedResource;
import net.openid.conformance.condition.client.CallTokenEndpointAndReturnFullResponse;
import net.openid.conformance.condition.client.CheckForDateHeaderInResourceResponse;
import net.openid.conformance.condition.client.CheckForFAPIInteractionIdInResourceResponse;
import net.openid.conformance.condition.client.CheckIfTokenEndpointResponseError;
import net.openid.conformance.condition.client.CreateClientAuthenticationAssertionClaims;
import net.openid.conformance.condition.client.CreateEmptyResourceEndpointRequestHeaders;
import net.openid.conformance.condition.client.CreateIdempotencyKey;
import net.openid.conformance.condition.client.CreateRandomFAPIInteractionId;
import net.openid.conformance.condition.client.CreateTokenEndpointRequestForClientCredentialsGrant;
import net.openid.conformance.condition.client.ExtractAccessTokenFromTokenResponse;
import net.openid.conformance.condition.client.FAPIBrazilConsentEndpointResponseValidatePermissions;
import net.openid.conformance.condition.client.FAPIBrazilExtractClientMTLSCertificateSubject;
import net.openid.conformance.condition.client.FAPIBrazilSignPaymentInitiationRequest;
import net.openid.conformance.condition.client.SetApplicationJwtAcceptHeaderForResourceEndpointRequest;
import net.openid.conformance.condition.client.SetApplicationJwtContentTypeHeaderForResourceEndpointRequest;
import net.openid.conformance.condition.client.SignClientAuthenticationAssertion;
import net.openid.conformance.openbanking_brasil.testmodules.phase2.AbstractPhase2TestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddAudAsProtectedResourceUrlToRequestObject;
import net.openid.conformance.openbanking_brasil.testmodules.support.GetAuthServerFromParticipantsEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.SaveAccessToken;
import net.openid.conformance.openbanking_brasil.testmodules.support.SaveConsentsAccessToken;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetCreditPortabilityV1Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetLoansV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetPayrollCreditPortabilityV1Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.v3.GetConsentV3Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas200;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.OpenApiValidatorSequence;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n3.PostConsentOASValidatorV3n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.phase4.CheckScopeInConfigIsValid;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.ScopesAndPermissionsBuilder;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFCategoryEnum;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFScopesEnum;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.ValidateRegisteredEndpoints;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.ValidateWellKnownUriSteps;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.OIDFJSON;
import org.springframework.http.HttpMethod;

import java.util.Optional;

/**
 * This class should be used as a base for all Credit Portability test modules. It was divided into tree parts:
 * This one is the base class for all test modules, it contains the common and auxiliary methods.
 * The second one is the base class for all test modules with core functionalities that are common to all test modules.
 * The third one is the base class for all test modules that implements the additional functionalities using toggle methods.
 *
 */

public abstract class AbstractCreditPortabilityFunctionalTestModule extends AbstractPhase2TestModule {

	@Override
	protected Class<? extends Condition> getPostConsentValidator() {
		return PostConsentOASValidatorV3n3.class;
	}

	@Override
	protected void configureClient() {
		callAndStopOnFailure(GetAuthServerFromParticipantsEndpoint.class);
		call(new ValidateWellKnownUriSteps());
		call(new ValidateRegisteredEndpoints(sequenceOf(getConsentAndResourceV2EndpointSequence())));
		callAndStopOnFailure(CheckScopeInConfigIsValid.class);
		configureClientCredentials();
	}

	protected void configureClientCredentials() {
		super.configureClient();
	}

	@Override
	protected ConditionSequence getConsentAndResourceV2EndpointSequence() {
		return sequenceOf(
			condition(GetLoansV2Endpoint.class),
			condition(GetConsentV3Endpoint.class)
		);
	}

	protected Class<? extends Condition> getCreditPortabilityEndpointCondition() {
		return isPayrollCreditPortability()
			? GetPayrollCreditPortabilityV1Endpoint.class
			: GetCreditPortabilityV1Endpoint.class;
	}

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		new ScopesAndPermissionsBuilder(env, eventLog)
			.addPermissionsBasedOnCategory(OPFCategoryEnum.CREDIT_OPERATIONS)
			.addScopesBasedOnCategory(OPFCategoryEnum.CREDIT_OPERATIONS)
			.addScopes(getScope(), OPFScopesEnum.OPEN_ID)
			.build();
	}

	protected OPFScopesEnum getScope() {
		return isPayrollCreditPortability()
			? OPFScopesEnum.PAYROLL_CREDIT_PORTABILITY
			: OPFScopesEnum.CREDIT_PORTABILITY;
	}

	protected boolean isPayrollCreditPortability() {
		return false;
	}

	// used to iterate over warranties in response for 1.1
	protected boolean requiresWarrantyCheck() {
		return false;
	}

	@Override
	protected ConditionSequence createOBBPreauthSteps() {
		return super.createOBBPreauthSteps()
			.insertAfter(FAPIBrazilConsentEndpointResponseValidatePermissions.class,
				condition(SaveConsentsAccessToken.class));
	}

	// auxiliary methods
	protected ConditionSequence callEndpointStepOneSequence() {
		return sequenceOf(
			condition(CreateEmptyResourceEndpointRequestHeaders.class),
			condition(AddFAPIAuthDateToResourceEndpointRequest.class).requirements("FAPI1-BASE-6.2.2-3"),
			condition(AddIpV4FapiCustomerIpAddressToResourceEndpointRequest.class).requirements("FAPI1-BASE-6.2.2-4"),
			condition(CreateRandomFAPIInteractionId.class),
			condition(AddFAPIInteractionIdToResourceEndpointRequest.class).requirements("FAPI1-BASE-6.2.2-5"),
			condition(CreateIdempotencyKey.class),
			condition(AddIdempotencyKeyHeader.class),
			condition(SetApplicationJwtContentTypeHeaderForResourceEndpointRequest.class),
			condition(SetApplicationJwtAcceptHeaderForResourceEndpointRequest.class)
		);
	}

	protected ConditionSequence callEndpointStepTwoSequence() {
		return sequenceOf(
			exec().mapKey("request_object_claims", "resource_request_entity_claims"),
			condition(AddAudAsProtectedResourceUrlToRequestObject.class).requirements("BrazilOB-6.1"),
			condition(FAPIBrazilExtractClientMTLSCertificateSubject.class),
			condition(AddIssAsCertificateOuToRequestObject.class).requirements("BrazilOB-6.1"),
			condition(AddJtiAsUuidToRequestObject.class).requirements("BrazilOB-6.1"),
			condition(AddIatToRequestObject.class).requirements("BrazilOB-6.1"),
			condition(FAPIBrazilSignPaymentInitiationRequest.class),
			condition(CallProtectedResource.class).requirements("FAPI1-BASE-6.2.1-1", "FAPI1-BASE-6.2.1-3")
		);
	}

	protected void validateStep(Class<? extends Condition> ensureStatusClass, Class<? extends OpenApiValidator> validatorClass) {
		call(new OpenApiValidatorSequence(ensureStatusClass, validatorClass));
	}

	protected ConditionSequence callTokenEndpointShortVersion() {
		return sequenceOf(
			condition(CreateTokenEndpointRequestForClientCredentialsGrant.class),
			exec().mapKey("request_form_parameters", "token_endpoint_request_form_parameters"),
			condition(AddClientIdToRequest.class),
			condition(CreateClientAuthenticationAssertionClaims.class).dontStopOnFailure(),
			condition(SignClientAuthenticationAssertion.class).dontStopOnFailure(),
			condition(AddClientAssertionToRequest.class).dontStopOnFailure(),
			exec().unmapKey("request_form_parameters"),
			condition(CallTokenEndpointAndReturnFullResponse.class),
			condition(CheckIfTokenEndpointResponseError.class),
			condition(ExtractAccessTokenFromTokenResponse.class),
			condition(SaveAccessToken.class)
		);
	}

	@Override
	protected void preCallProtectedResource() {
		callAndStopOnFailure(CreateEmptyResourceEndpointRequestHeaders.class);
		callAndStopOnFailure(AddFAPIAuthDateToResourceEndpointRequest.class, "FAPI1-BASE-6.2.2-3");
		callAndStopOnFailure(AddIpV4FapiCustomerIpAddressToResourceEndpointRequest.class, "FAPI1-BASE-6.2.2-4");
		callAndStopOnFailure(CreateRandomFAPIInteractionId.class);
		callAndStopOnFailure(AddFAPIInteractionIdToResourceEndpointRequest.class, "FAPI1-BASE-6.2.2-5");
		callAndStopOnFailure(CallProtectedResource.class, "FAPI1-BASE-6.2.1-1", "FAPI1-BASE-6.2.1-3");
		callAndStopOnFailure(EnsureResourceResponseCodeWas200.class);

		callAndContinueOnFailure(CheckForDateHeaderInResourceResponse.class, Condition.ConditionResult.FAILURE, "FAPI1-BASE-6.2.1-11");
		callAndContinueOnFailure(CheckForFAPIInteractionIdInResourceResponse.class, Condition.ConditionResult.FAILURE, "FAPI1-BASE-6.2.1-11");
	}

	@Override
	protected boolean shouldValidateLinks(String responseFull) {
		String resourceMethod = OIDFJSON.getString(Optional.ofNullable(
			env.getElementFromObject("resource", "resourceMethod")).orElse(new JsonPrimitive("")));
		if (resourceMethod != null) {
			if (resourceMethod.equals(HttpMethod.PATCH.name()) && responseFull.contains("resource")) {
				eventLog.log("Validate Consent Self link", "Validate self link skipped for meta returned in the response");
				return false;
			}
		}
		return true;
	}

	protected void saveAuthorizationCode() {
		env.mapKey("old_access_token", "authorization_code_access_token");
		callAndStopOnFailure(SaveAccessToken.class);
		eventLog.log("Saved the authorization_code access token", env.getObject("authorization_code_access_token"));
		env.unmapKey("old_access_token");
	}

	@Override
	protected void validateResponse() {
		// use it to additional test steps
	}

	protected void useClientCredentialsAccessToken(){
		env.mapKey("access_token", "old_access_token");
	}
	protected void userAuthorisationCodeAccessToken(){ env.unmapKey("access_token"); }

}
