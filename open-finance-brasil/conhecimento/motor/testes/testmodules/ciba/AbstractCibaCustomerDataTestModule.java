package net.openid.conformance.openbanking_brasil.testmodules.ciba;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import net.openid.conformance.ConditionSequenceRepeater;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.as.CheckAuthReqIdInCallback;
import net.openid.conformance.condition.as.CheckNotificationCallbackOnlyAuthReqId;
import net.openid.conformance.condition.as.FAPIEnsureClientJwksContainsAnEncryptionKey;
import net.openid.conformance.condition.client.AddAuthReqIdToTokenEndpointRequest;
import net.openid.conformance.condition.client.AddCIBANotificationEndpointToDynamicRegistrationRequest;
import net.openid.conformance.condition.client.AddCibaGrantTypeToDynamicRegistrationRequest;
import net.openid.conformance.condition.client.AddCibaRequestSigningPS256ToDynamicRegistrationRequest;
import net.openid.conformance.condition.client.AddCibaTokenDeliveryModePingToDynamicRegistrationRequest;
import net.openid.conformance.condition.client.AddCibaUserCodeFalseToDynamicRegistrationRequest;
import net.openid.conformance.condition.client.AddFAPIAuthDateToResourceEndpointRequest;
import net.openid.conformance.condition.client.AddFAPIInteractionIdToResourceEndpointRequest;
import net.openid.conformance.condition.client.AddIpV4FapiCustomerIpAddressToResourceEndpointRequest;
import net.openid.conformance.condition.client.CallProtectedResource;
import net.openid.conformance.condition.client.CallTokenEndpointAndReturnFullResponse;
import net.openid.conformance.condition.client.CheckDiscEndpointBackchannelAuthenticationEndpoint;
import net.openid.conformance.condition.client.CheckForAccessTokenValue;
import net.openid.conformance.condition.client.CheckForFAPIInteractionIdInResourceResponse;
import net.openid.conformance.condition.client.CheckForRefreshTokenValue;
import net.openid.conformance.condition.client.CheckForSubjectInIdToken;
import net.openid.conformance.condition.client.CheckIfTokenEndpointResponseError;
import net.openid.conformance.condition.client.CheckIncomingContentTypeIsApplicationJson;
import net.openid.conformance.condition.client.CheckTokenEndpointHttpStatus200;
import net.openid.conformance.condition.client.CreateEmptyResourceEndpointRequestHeaders;
import net.openid.conformance.condition.client.CreateRandomFAPIInteractionId;
import net.openid.conformance.condition.client.CreateTokenEndpointRequestForCIBAGrant;
import net.openid.conformance.condition.client.CreateTokenEndpointRequestForClientCredentialsGrant;
import net.openid.conformance.condition.client.EnsureHttpStatusCodeIs201;
import net.openid.conformance.condition.client.EnsureIdTokenContainsKid;
import net.openid.conformance.condition.client.EnsureMatchingFAPIInteractionId;
import net.openid.conformance.condition.client.EnsureMinimumAccessTokenEntropy;
import net.openid.conformance.condition.client.EnsureMinimumAccessTokenLength;
import net.openid.conformance.condition.client.EnsureMinimumRefreshTokenEntropy;
import net.openid.conformance.condition.client.EnsureMinimumRefreshTokenLength;
import net.openid.conformance.condition.client.ExtractAccessTokenFromTokenResponse;
import net.openid.conformance.condition.client.ExtractExpiresInFromTokenEndpointResponse;
import net.openid.conformance.condition.client.ExtractIdTokenFromTokenResponse;
import net.openid.conformance.condition.client.FAPIBrazilAddConsentIdToClientScope;
import net.openid.conformance.condition.client.FAPIBrazilAddRequiredIdTokenEncryptionToDynamicRegistrationRequest;
import net.openid.conformance.condition.client.FAPIBrazilCibaCheckTokenDeliveryModesSupportedOnlyPing;
import net.openid.conformance.condition.client.FAPIBrazilCibaCheckUserCodeParameterNotSupported;
import net.openid.conformance.condition.client.FAPIBrazilOpenBankingCreateConsentRequest;
import net.openid.conformance.condition.client.FAPIBrazilValidateExpiresIn;
import net.openid.conformance.condition.client.FAPIBrazilValidateIdTokenEncryptedUsingRSAOAEPA256GCM;
import net.openid.conformance.condition.client.FAPIBrazilValidateIdTokenSigningAlg;
import net.openid.conformance.condition.client.FAPICheckDiscEndpointGrantTypesSupportedContainsCiba;
import net.openid.conformance.condition.client.SetConsentsScopeOnTokenEndpointRequest;
import net.openid.conformance.condition.client.TellUserToDoCIBAAuthentication;
import net.openid.conformance.condition.client.ValidateEncryptedIdTokenHasKid;
import net.openid.conformance.condition.client.ValidateIdToken;
import net.openid.conformance.condition.client.ValidateIdTokenEncrypted;
import net.openid.conformance.condition.client.ValidateIdTokenSignature;
import net.openid.conformance.fapi1advancedfinal.AbstractFAPI1AdvancedFinalBrazilDCR;
import net.openid.conformance.openbanking_brasil.specLoader.consents.BuildPostConsentsRequest;
import net.openid.conformance.openbanking_brasil.specLoader.consents.CopyBuiltRequestBodyToConsentEndpointRequest;
import net.openid.conformance.openbanking_brasil.specLoader.consents.LoadConsentsV3n4SpecInEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.CallConsentEndpointWithBearerTokenAnyHttpMethod;
import net.openid.conformance.openbanking_brasil.testmodules.support.LoadConsentsAccessToken;
import net.openid.conformance.openbanking_brasil.testmodules.support.LoadProtectedResourceAccessToken;
import net.openid.conformance.openbanking_brasil.testmodules.support.PrepareToFetchConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.SaveConsentsAccessToken;
import net.openid.conformance.openbanking_brasil.testmodules.support.SaveProtectedResourceAccessToken;
import net.openid.conformance.openbanking_brasil.testmodules.support.ciba.CallAutomatedCibaApprovalEndpointWithSecret;
import net.openid.conformance.openbanking_brasil.testmodules.support.ciba.CheckSupportedProductTypes;
import net.openid.conformance.openbanking_brasil.testmodules.support.ciba.CibaProductType;
import net.openid.conformance.openbanking_brasil.testmodules.support.ciba.CreateBrazilCibaNotificationEndpointUri;
import net.openid.conformance.openbanking_brasil.testmodules.support.ciba.EnsureCibaDynamicRegistrationResponseMatchesRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.ciba.EnsureCibaIdTokenAcrClaimIsPermitted;
import net.openid.conformance.openbanking_brasil.testmodules.support.ciba.EnsureCibaRequestSigningAlgValuesSupportedContainsPS256;
import net.openid.conformance.openbanking_brasil.testmodules.support.ciba.EnsureClientSigningKeyAlgMatchesCibaRequestSigningAlg;
import net.openid.conformance.openbanking_brasil.testmodules.support.ciba.EnsureLoggedUserNameIsConfiguredForBusiness;
import net.openid.conformance.openbanking_brasil.testmodules.support.ciba.EnsureMtlsEndpointAliasesContainBackchannelAuthenticationEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.ciba.EnsureNoDeclaredDataApiWasSkippedForUngrantedScope;
import net.openid.conformance.openbanking_brasil.testmodules.support.ciba.EnsurePingBearerTokenIsClientNotificationToken;
import net.openid.conformance.openbanking_brasil.testmodules.support.ciba.EnsurePingCertificateCnpjMatchesOrganisationRegistrationNumber;
import net.openid.conformance.openbanking_brasil.testmodules.support.ciba.EnsurePingCertificateIsPublishedInSoftwareStatementTransportJwks;
import net.openid.conformance.openbanking_brasil.testmodules.support.ciba.EnsurePingCertificateIsTrustedByDirectory;
import net.openid.conformance.openbanking_brasil.testmodules.support.ciba.EnsurePingCertificateMatchesAuthorisationServerOrganisation;
import net.openid.conformance.openbanking_brasil.testmodules.support.ciba.EnsurePingNotificationWasAccepted;
import net.openid.conformance.openbanking_brasil.testmodules.support.ciba.EnsurePingNotificationUsedMutualTls;
import net.openid.conformance.openbanking_brasil.testmodules.support.ciba.EnsureSoftwareStatementContainsCibaNotificationEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.ciba.EnsureSupportedProductTypesMatchDirectoryFlags;
import net.openid.conformance.openbanking_brasil.testmodules.support.ciba.ExtractCibaPingCertificateSubject;
import net.openid.conformance.openbanking_brasil.testmodules.support.ciba.FetchDirectoryRootCertificates;
import net.openid.conformance.openbanking_brasil.testmodules.support.ciba.FetchOrganisationRegistrationNumberFromDirectory;
import net.openid.conformance.openbanking_brasil.testmodules.support.ciba.FetchSoftwareStatementTransportJwksFromDirectory;
import net.openid.conformance.openbanking_brasil.testmodules.support.ciba.GetDeclaredProductTypesFromDirectory;
import net.openid.conformance.openbanking_brasil.testmodules.support.ciba.NarrowCibaClientScopeToConsentPermissions;
import net.openid.conformance.openbanking_brasil.testmodules.support.ciba.PrepareCibaConsentPermissions;
import net.openid.conformance.openbanking_brasil.testmodules.support.ciba.SeedSemanticDocumentsFromConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.ciba.SelectCibaDataApiEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.ciba.SetCibaCustomerDataClientScope;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.AddLoggedUserNameToConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.CheckForFAPIInteractionIdInConsentResponseIfStatusWas200;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.EnsureLoggedUserNameLengthIsValid;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.EnsureMatchingFAPIInteractionIdInConsentResponseIfStatusWas200;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.ensureConsentStatusWas.EnsureConsentWasAuthorised;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.ensureConsentStatusWas.EnsureConsentWasAwaitingAuthorisation;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.v3.GetConsentV3Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.v3.GetResourcesV3Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureConsentResponseCodeWas200;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas200;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.ScopesAndPermissionsBuilder;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFCategoryEnum;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.BrazilCibaBackchannelAuthorizationSteps;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.BrazilCibaPrivateKeyJwtClientAuthenticationSteps;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.CibaResourceApiPollingSteps;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.ValidateRegisteredEndpoints;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.sequence.client.AddMTLSClientAuthenticationToBackchannelRequest;
import net.openid.conformance.testmodule.OIDFJSON;
import net.openid.conformance.testmodule.TestFailureException;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantConfigurationFields;
import net.openid.conformance.variant.VariantHidesConfigurationFields;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.Instant;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Supplier;

/**
 * Shared skeleton for the Open Finance Brasil CIBA Customer Data journey: a CIBA enabled client is
 * registered through DCR, a consent is created with a spec built body, the backchannel authorization is
 * requested, and the ping notifications the holder delivers to the mTLS notification endpoint are captured
 * and validated.
 * <p>
 * The redirect flow the FAPI base normally performs is replaced by {@link #start()}; the redirect leg is
 * only reintroduced by the fallback module through {@link #performBeforeBackchannelAuthorization()}, and
 * everything the journey does after the backchannel request lives in
 * {@link #performAfterBackchannelAuthorization()}.
 */
@VariantConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"resource.brazilOrganizationId",
	"consent.loggedUserName"
})
@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"consent.productType"
})
public abstract class AbstractCibaCustomerDataTestModule extends AbstractFAPI1AdvancedFinalBrazilDCR {

	public static final String PING_NOTIFICATIONS_ENV_KEY = "ciba_ping_notifications";
	public static final String NOTIFICATIONS_KEY = "notifications";

	private static final String INCOMING_PING_ENV_KEY = "incoming_ciba_ping";

	private static final long PING_WAIT_TIMEOUT_SECONDS = 600;
	private static final long DEFAULT_BACKCHANNEL_INTERVAL_SECONDS = 5;
	private static final int RESOURCES_POLL_INTERVAL_SECONDS = 30;
	private static final int RESOURCES_POLL_ATTEMPTS = 10;

	@Override
	protected final void configureClient() {
		beforeClientConfiguration();
		env.putString(CibaProductType.ENV_KEY, declaredProductType().value());

		call(new ValidateRegisteredEndpoints(getConsentAndResourceEndpointSequence()));
		fetchOrganisationRegistrationNumber();

		runInBlock("Verify the product types under test", this::applyProductTypeGate);

		runInBlock("Verify the authorisation server supports CIBA", () -> {
			callAndStopOnFailure(CheckDiscEndpointBackchannelAuthenticationEndpoint.class, "CIBA-4");
			callAndStopOnFailure(FAPIBrazilCibaCheckTokenDeliveryModesSupportedOnlyPing.class, "CIBA-4", "BrazilCIBA-6.2.2");
			callAndStopOnFailure(FAPICheckDiscEndpointGrantTypesSupportedContainsCiba.class, "CIBA-4");
			callAndStopOnFailure(FAPIBrazilCibaCheckUserCodeParameterNotSupported.class, "CIBA-4", "BrazilCIBA-6.2.4");
			callAndStopOnFailure(EnsureCibaRequestSigningAlgValuesSupportedContainsPS256.class, "CIBA-4", "BrazilOB-6.2");
			callAndStopOnFailure(EnsureMtlsEndpointAliasesContainBackchannelAuthenticationEndpoint.class, "BrazilOBDCR-6.1");
		});

		prepareCibaEnvironment();

		super.configureClient();
	}

	protected abstract CibaProductType declaredProductType();

	void fetchOrganisationRegistrationNumber() {
		callAndStopOnFailure(FetchOrganisationRegistrationNumberFromDirectory.class);
	}

	protected ConditionSequence getConsentAndResourceEndpointSequence() {
		return sequenceOf(
			condition(GetConsentV3Endpoint.class),
			condition(GetResourcesV3Endpoint.class));
	}

	void applyProductTypeGate() {
		callAndStopOnFailure(CheckSupportedProductTypes.class);
		callAndStopOnFailure(GetDeclaredProductTypesFromDirectory.class);
		callAndStopOnFailure(EnsureSupportedProductTypesMatchDirectoryFlags.class);

		EnumSet<CibaProductType> supported =
			CibaProductType.parseSet(env.getString(CibaProductType.SUPPORTED_ENV_KEY));

		if (!supported.contains(declaredProductType())) {
			fireTestSkipped("This module exercises the " + declaredProductType().label() + " product type. '"
				+ CibaProductType.CONFIG_LABEL + "' is set to '" + CibaProductType.label(supported)
				+ "' in the test configuration, matching the product types the Directory declares for this "
				+ "authorisation server, so the " + declaredProductType().label().toLowerCase(Locale.ROOT)
				+ " modules are not part of this run and no consent is created here.");
		}
	}

	/** Runs before the client is registered, so a ping cannot arrive before the store exists. */
	private void prepareCibaEnvironment() {
		JsonObject notifications = new JsonObject();
		notifications.add(NOTIFICATIONS_KEY, new JsonArray());
		env.putObject(PING_NOTIFICATIONS_ENV_KEY, notifications);

		callAndStopOnFailure(SeedSemanticDocumentsFromConfig.class);
		call(requesterNameChecks());
		callAndStopOnFailure(LoadConsentsV3n4SpecInEnvironment.class);
		buildConsentPermissions();
		callAndStopOnFailure(PrepareCibaConsentPermissions.class);
	}

	protected void buildConsentPermissions() {
		OPFCategoryEnum phase2Category = declaredProductType() == CibaProductType.BUSINESS
			? OPFCategoryEnum.ALL_BUSINESS_PHASE2
			: OPFCategoryEnum.ALL_PERSONAL_PHASE2;
		new ScopesAndPermissionsBuilder(env, eventLog)
			.addPermissionsBasedOnCategory(phase2Category, OPFCategoryEnum.ALL_PHASE4)
			.build();
	}

	@Override
	protected void getSsa() {
		super.getSsa();
		callAndStopOnFailure(CreateBrazilCibaNotificationEndpointUri.class);
		callAndStopOnFailure(EnsureSoftwareStatementContainsCibaNotificationEndpoint.class);
		exposeEnvString(CreateBrazilCibaNotificationEndpointUri.NOTIFICATION_URI_ENV_KEY);
	}

	@Override
	protected void callRegistrationEndpoint() {
		call(cibaRegistrationRequestSteps());
		env.mapKey("client", "dynamic_registration_request");
		callAndStopOnFailure(FAPIEnsureClientJwksContainsAnEncryptionKey.class, "BrazilOB-5.2.2.2-1");
		env.unmapKey("client");
		super.callRegistrationEndpoint();
	}

	protected ConditionSequence cibaRegistrationRequestSteps() {
		return sequenceOf(
			condition(AddCibaGrantTypeToDynamicRegistrationRequest.class).requirements("CIBA-4"),
			condition(AddCibaTokenDeliveryModePingToDynamicRegistrationRequest.class).requirements("CIBA-4"),
			condition(AddCIBANotificationEndpointToDynamicRegistrationRequest.class).requirements("CIBA-4"),
			condition(EnsureClientSigningKeyAlgMatchesCibaRequestSigningAlg.class).requirements("BrazilOB-6.2"),
			condition(AddCibaRequestSigningPS256ToDynamicRegistrationRequest.class)
				.requirements("CIBA-4", "FAPI-CIBA-5.2.3.1", "FAPI-CIBA-7.10", "BrazilOB-6.2"),
			condition(AddCibaUserCodeFalseToDynamicRegistrationRequest.class).requirements("CIBA-4"),
			condition(FAPIBrazilAddRequiredIdTokenEncryptionToDynamicRegistrationRequest.class)
				.requirements("BrazilOB-5.2.2.2-1", "BrazilOB-6.3"));
	}

	@Override
	protected void validateDcrResponseScope() {
		callAndStopOnFailure(EnsureCibaDynamicRegistrationResponseMatchesRequest.class, "CIBA-4", "RFC7591-3.2.1");
		callAndStopOnFailure(SetCibaCustomerDataClientScope.class, "BrazilOBDCR-7.1.1");
	}

	protected ConditionSequence requesterNameChecks() {
		if (declaredProductType() == CibaProductType.BUSINESS) {
			return sequenceOf(
				condition(EnsureLoggedUserNameIsConfiguredForBusiness.class),
				condition(EnsureLoggedUserNameLengthIsValid.class));
		}
		return sequenceOf(condition(EnsureLoggedUserNameIsConfiguredForBusiness.class));
	}

	protected ConditionSequence consentRequestSequence() {
		if (declaredProductType() == CibaProductType.BUSINESS) {
			return sequenceOf(
				condition(BuildPostConsentsRequest.class),
				condition(CopyBuiltRequestBodyToConsentEndpointRequest.class),
				condition(AddLoggedUserNameToConsentRequest.class));
		}
		return sequenceOf(
			condition(BuildPostConsentsRequest.class),
			condition(CopyBuiltRequestBodyToConsentEndpointRequest.class));
	}

	@Override
	protected ConditionSequence createOBBPreauthSteps() {
		return super.createOBBPreauthSteps()
			.replace(FAPIBrazilOpenBankingCreateConsentRequest.class, consentRequestSequence())
			.insertAfter(ExtractAccessTokenFromTokenResponse.class, condition(SaveConsentsAccessToken.class))
			.insertAfter(EnsureHttpStatusCodeIs201.class,
				condition(EnsureConsentWasAwaitingAuthorisation.class)
					.onFail(Condition.ConditionResult.FAILURE)
					.dontStopOnFailure())
			.replace(FAPIBrazilAddConsentIdToClientScope.class, sequenceOf(
				condition(NarrowCibaClientScopeToConsentPermissions.class),
				condition(FAPIBrazilAddConsentIdToClientScope.class)));
	}

	@Override
	public void start() {
		setStatus(Status.RUNNING);

		performPreAuthorizationSteps();

		performBeforeBackchannelAuthorization();

		runInBlock("Call the backchannel authentication endpoint", () ->
			call(new BrazilCibaBackchannelAuthorizationSteps(this::createBackchannelClientAuthenticationSteps)));

		performAfterBackchannelAuthorization();

		fireTestFinished();
	}

	/** The redirect fallback module opens with a FAPI hybrid authorization here. */
	protected void performBeforeBackchannelAuthorization() {
	}

	/** Holds the rest of the journey: overriding this replaces the approval, the pings and the tokens. */
	protected void performAfterBackchannelAuthorization() {
		runInBlock("Verify the consent is still awaiting authorisation", this::checkConsentIsAwaitingAuthorisation);

		callAutomatedApprovalEndpoint();

		waitForPingNotifications();
		validatePingNotifications();

		performAfterPingNotifications();
	}

	/** The ping scenarios close by proving the CIBA issued token against a protected endpoint. */
	protected void performAfterPingNotifications() {
		runInBlock("Exchange the auth_req_id for tokens", this::callTokenEndpointForCibaGrant);
		runInBlock("Verify the consent is authorised", this::checkConsentIsAuthorised);
		pollResourcesWhileStatusIs202();
		callDeclaredDataApi();
	}

	protected ConditionSequence createBackchannelClientAuthenticationSteps() {
		if (getVariant(ClientAuthType.class) == ClientAuthType.MTLS) {
			return new AddMTLSClientAuthenticationToBackchannelRequest();
		}
		return new BrazilCibaPrivateKeyJwtClientAuthenticationSteps();
	}

	protected void callAutomatedApprovalEndpoint() {
		env.putString("request_action", "allow");
		callAndStopOnFailure(CallAutomatedCibaApprovalEndpointWithSecret.class);
	}

	// ---- ping notifications ----

	@Override
	public Object handleHttpMtls(String path, HttpServletRequest req, HttpServletResponse res, HttpSession session, JsonObject requestParts) {
		if (!CreateBrazilCibaNotificationEndpointUri.NOTIFICATION_PATH.equals(path)) {
			return super.handleHttpMtls(path, req, res, session, requestParts);
		}

		setStatus(Status.RUNNING);

		PingRejection rejection = judgePing(requestParts);
		int status = rejection == null ? notificationResponseStatus() : rejection.status().value();
		requestParts.addProperty(EnsurePingNotificationWasAccepted.ACCEPTED_KEY, rejection == null);
		if (rejection != null) {
			requestParts.addProperty(EnsurePingNotificationWasAccepted.REJECTION_STATUS_KEY, status);
			requestParts.addProperty(EnsurePingNotificationWasAccepted.REJECTION_REASON_KEY, rejection.description());
		}

		int received = recordPingNotification(requestParts);
		eventLog.log(getName(), args("msg", rejection == null
				? "Received a CIBA ping notification"
				: "Rejected a CIBA ping notification: " + rejection.description(),
			"count", received, "responded", status));

		setStatus(Status.WAITING);

		return rejection == null ? ResponseEntity.status(status).build() : rejection.toResponse();
	}

	/** Why a ping was refused, and how the holder is told. */
	private record PingRejection(HttpStatus status, String error, String description) {

		static PingRejection certificate(String description) {
			return new PingRejection(HttpStatus.FORBIDDEN, "access_denied", description);
		}

		static PingRejection token(String description) {
			return new PingRejection(HttpStatus.UNAUTHORIZED, "invalid_token", description);
		}

		static PingRejection unavailable(String description) {
			return new PingRejection(HttpStatus.SERVICE_UNAVAILABLE, "temporarily_unavailable", description);
		}

		ResponseEntity<Object> toResponse() {
			ResponseEntity.BodyBuilder response = ResponseEntity.status(status);
			if (status == HttpStatus.UNAUTHORIZED) {
				response.header(HttpHeaders.WWW_AUTHENTICATE, "Bearer error=\"" + error + "\"");
			}
			return response.body(Map.of("error", error, "error_description", description));
		}
	}

	/**
	 * Judges the ping while it is still open, so the verdict can decide the response: the client certificate
	 * first, as it authenticates the connection, then the bearer token. When the Directory roots or the Directory
	 * keystore cannot be read the certificate cannot be judged at all, and the holder is told the fault is ours. Each check only runs when the one
	 * before it passed, as each consumes the previous one's output.
	 *
	 * @return why the ping was rejected, or null when it was accepted
	 */
	private PingRejection judgePing(JsonObject requestParts) {
		env.removeNativeValue(EnsurePingNotificationUsedMutualTls.CERTIFICATE_ENV_KEY);
		env.removeObject(FetchDirectoryRootCertificates.ROOTS_ENV_KEY);
		env.removeNativeValue(EnsurePingCertificateIsTrustedByDirectory.TRUST_ANCHOR_ENV_KEY);
		env.removeObject(ExtractCibaPingCertificateSubject.SUBJECT_ENV_KEY);
		env.removeNativeValue(EnsurePingCertificateMatchesAuthorisationServerOrganisation.MATCHED_ORGANISATION_ENV_KEY);
		env.removeObject(FetchSoftwareStatementTransportJwksFromDirectory.TRANSPORT_JWKS_ENV_KEY);
		env.removeNativeValue(FetchSoftwareStatementTransportJwksFromDirectory.UNKNOWN_SOFTWARE_STATEMENT_ENV_KEY);
		env.removeNativeValue(EnsurePingCertificateIsPublishedInSoftwareStatementTransportJwks.PUBLISHED_CERTIFICATE_ENV_KEY);
		env.removeNativeValue(EnsurePingCertificateCnpjMatchesOrganisationRegistrationNumber.MATCHED_CNPJ_ENV_KEY);
		env.removeNativeValue(EnsurePingBearerTokenIsClientNotificationToken.VERIFIED_ENV_KEY);
		env.putObject(INCOMING_PING_ENV_KEY, requestParts);

		env.runWithMapKey("client_request", INCOMING_PING_ENV_KEY, () ->
			callAndContinueOnFailure(EnsurePingNotificationUsedMutualTls.class, Condition.ConditionResult.FAILURE, "BrazilOB-6.1-3"));
		if (env.getString(EnsurePingNotificationUsedMutualTls.CERTIFICATE_ENV_KEY) == null) {
			return PingRejection.certificate("No client certificate was presented with the ping notification.");
		}

		callAndContinueOnFailure(FetchDirectoryRootCertificates.class, Condition.ConditionResult.FAILURE);
		if (env.getObject(FetchDirectoryRootCertificates.ROOTS_ENV_KEY) == null) {
			return PingRejection.unavailable("The certificate roots published by the Directory could not be obtained, so the client certificate could not be validated. This is a fault on the Conformance Suite's side.");
		}

		callAndContinueOnFailure(EnsurePingCertificateIsTrustedByDirectory.class, Condition.ConditionResult.FAILURE, "BrazilOB-6.1-3");
		if (env.getString(EnsurePingCertificateIsTrustedByDirectory.TRUST_ANCHOR_ENV_KEY) == null) {
			return PingRejection.certificate("The client certificate is not currently valid or does not chain to a root published by the Directory.");
		}

		callAndContinueOnFailure(ExtractCibaPingCertificateSubject.class, Condition.ConditionResult.FAILURE, "BrazilOB-6.1-3");
		if (env.getObject(ExtractCibaPingCertificateSubject.SUBJECT_ENV_KEY) == null) {
			return PingRejection.certificate("The subject of the client certificate does not follow the Open Finance Brasil certificate profile.");
		}

		callAndContinueOnFailure(EnsurePingCertificateMatchesAuthorisationServerOrganisation.class, Condition.ConditionResult.FAILURE, "BrazilOB-6.1-3");
		if (env.getString(EnsurePingCertificateMatchesAuthorisationServerOrganisation.MATCHED_ORGANISATION_ENV_KEY) == null) {
			return PingRejection.certificate("The client certificate belongs to a different organisation than the authorisation server under test.");
		}

		callAndContinueOnFailure(transportJwksFetch(), Condition.ConditionResult.FAILURE);
		if (env.getObject(FetchSoftwareStatementTransportJwksFromDirectory.TRANSPORT_JWKS_ENV_KEY) == null) {
			if (env.getString(FetchSoftwareStatementTransportJwksFromDirectory.UNKNOWN_SOFTWARE_STATEMENT_ENV_KEY) != null) {
				return PingRejection.certificate("The UID of the client certificate is not a software statement of the organisation of the authorisation server under test.");
			}
			return PingRejection.unavailable("The keystore published by the Directory could not be read, so the client certificate could not be validated. This is a fault on the Conformance Suite's side.");
		}

		callAndContinueOnFailure(EnsurePingCertificateIsPublishedInSoftwareStatementTransportJwks.class, Condition.ConditionResult.FAILURE, "BrazilOB-6.1-3");
		if (env.getString(EnsurePingCertificateIsPublishedInSoftwareStatementTransportJwks.PUBLISHED_CERTIFICATE_ENV_KEY) == null) {
			return PingRejection.certificate("The client certificate is not published in the transport keys of its software statement in the Directory.");
		}

		callAndContinueOnFailure(EnsurePingCertificateCnpjMatchesOrganisationRegistrationNumber.class, Condition.ConditionResult.FAILURE, "BrazilOB-6.1-3");
		if (env.getString(EnsurePingCertificateCnpjMatchesOrganisationRegistrationNumber.MATCHED_CNPJ_ENV_KEY) == null) {
			return PingRejection.certificate("The CNPJ in the client certificate does not match the registration number the Directory records for the organisation of the authorisation server under test.");
		}

		env.runWithMapKey("notification_callback", INCOMING_PING_ENV_KEY, () ->
			callAndContinueOnFailure(EnsurePingBearerTokenIsClientNotificationToken.class, Condition.ConditionResult.FAILURE, "CIBA-10.2"));
		if (env.getString(EnsurePingBearerTokenIsClientNotificationToken.VERIFIED_ENV_KEY) == null) {
			return PingRejection.token("The Authorization header does not carry the client_notification_token as a bearer token.");
		}

		return null;
	}

	protected void beforeClientConfiguration() {
	}

	protected FetchSoftwareStatementTransportJwksFromDirectory transportJwksFetch() {
		return new FetchSoftwareStatementTransportJwksFromDirectory();
	}

	private synchronized int recordPingNotification(JsonObject requestParts) {
		JsonArray notifications = receivedNotifications();
		requestParts.addProperty("time_received", Instant.now().toString());
		notifications.add(requestParts);
		return notifications.size();
	}

	private synchronized int receivedNotificationCount() {
		return receivedNotifications().size();
	}

	private synchronized boolean rejectedNotificationReceived() {
		for (JsonElement notification : receivedNotifications()) {
			if (!OIDFJSON.getBoolean(notification.getAsJsonObject().get(EnsurePingNotificationWasAccepted.ACCEPTED_KEY))) {
				return true;
			}
		}
		return false;
	}

	private JsonArray receivedNotifications() {
		return env.getObject(PING_NOTIFICATIONS_ENV_KEY).getAsJsonArray(NOTIFICATIONS_KEY);
	}

	private synchronized List<JsonObject> snapshotReceivedNotifications() {
		JsonArray notifications = receivedNotifications();
		List<JsonObject> snapshot = new ArrayList<>(notifications.size());
		for (JsonElement notification : notifications) {
			snapshot.add(notification.getAsJsonObject());
		}
		return snapshot;
	}

	/** How many ping notifications the module waits for before continuing. */
	protected int expectedNotificationCount() {
		return 1;
	}

	/** The HTTP status returned to the holder for every ping notification. */
	protected int notificationResponseStatus() {
		return 204;
	}

	/** The interval the holder asked for, defaulting to 5 seconds when it did not send one. */
	private long backchannelInterval() {
		Integer interval = env.getInteger("backchannel_authentication_endpoint_response", "interval");
		return interval == null || interval < DEFAULT_BACKCHANNEL_INTERVAL_SECONDS
			? DEFAULT_BACKCHANNEL_INTERVAL_SECONDS
			: interval;
	}

	protected void waitForPingNotifications() {
		int expected = expectedNotificationCount();

		runInBlock("Wait for the ping notification" + (expected == 1 ? "" : "s"), () -> {
			callAndStopOnFailure(TellUserToDoCIBAAuthentication.class);

			long intervalSeconds = backchannelInterval();
			long deadline = System.currentTimeMillis() + PING_WAIT_TIMEOUT_SECONDS * 1000;
			setStatus(Status.WAITING);
			while (receivedNotificationCount() < expected && !rejectedNotificationReceived()
				&& System.currentTimeMillis() < deadline) {
				try {
					Thread.sleep(intervalSeconds * 1000);
				} catch (InterruptedException e) {
					throw new TestFailureException(getId(), "Thread.sleep threw exception: " + e.getMessage());
				}
			}
			setStatus(Status.RUNNING);

			int received = receivedNotificationCount();
			if (received < expected && !rejectedNotificationReceived()) {
				throw new TestFailureException(getId(), String.format(
					"Expected %d ping notification(s) at the client notification endpoint within %d minutes, received %d.",
					expected, PING_WAIT_TIMEOUT_SECONDS / 60, received));
			}
		});
	}

	protected void validatePingNotifications() {
		runInBlock("Validate the ping notification" + (expectedNotificationCount() == 1 ? "" : "s"), () -> {
			for (JsonObject notification : snapshotReceivedNotifications()) {
				env.putObject("notification_callback", notification);

				callAndStopOnFailure(EnsurePingNotificationWasAccepted.class, "BrazilOB-6.1-3", "CIBA-10.2");

				env.mapKey("client_request", "notification_callback");
				callAndStopOnFailure(CheckIncomingContentTypeIsApplicationJson.class, "CIBA-10.2");
				env.unmapKey("client_request");

				callAndStopOnFailure(CheckAuthReqIdInCallback.class, "CIBA-10.2");
				callAndStopOnFailure(CheckNotificationCallbackOnlyAuthReqId.class, "CIBA-10.2");
			}
		});
	}

	// ---- token and consent ----

	protected void callTokenEndpointForCibaGrant() {
		callAndStopOnFailure(CreateTokenEndpointRequestForCIBAGrant.class, "CIBA-10.1");
		callAndStopOnFailure(AddAuthReqIdToTokenEndpointRequest.class, "CIBA-10.1");
		addClientAuthenticationToTokenEndpointRequest();
		callAndStopOnFailure(CallTokenEndpointAndReturnFullResponse.class);
		callAndStopOnFailure(CheckTokenEndpointHttpStatus200.class);
		callAndStopOnFailure(CheckIfTokenEndpointResponseError.class);
		callAndStopOnFailure(CheckForAccessTokenValue.class);
		callAndStopOnFailure(ExtractAccessTokenFromTokenResponse.class);
		callAndStopOnFailure(SaveProtectedResourceAccessToken.class);

		callAndContinueOnFailure(EnsureMinimumAccessTokenLength.class, Condition.ConditionResult.FAILURE, "FAPI1-BASE-5.2.2-16");
		callAndContinueOnFailure(EnsureMinimumAccessTokenEntropy.class, Condition.ConditionResult.FAILURE, "FAPI1-BASE-5.2.2-16");
		env.removeObject("expires_in");
		callAndContinueOnFailure(ExtractExpiresInFromTokenEndpointResponse.class, Condition.ConditionResult.INFO, "RFC6749-5.1");
		skipIfMissing(new String[]{"expires_in"}, null, Condition.ConditionResult.INFO,
			FAPIBrazilValidateExpiresIn.class, Condition.ConditionResult.FAILURE, "BrazilOB-5.2.2-13");

		callAndContinueOnFailure(CheckForRefreshTokenValue.class, Condition.ConditionResult.FAILURE);
		skipIfElementMissing("token_endpoint_response", "refresh_token", Condition.ConditionResult.INFO,
			EnsureMinimumRefreshTokenLength.class, Condition.ConditionResult.FAILURE, "RFC6749-10.10");
		skipIfElementMissing("token_endpoint_response", "refresh_token", Condition.ConditionResult.INFO,
			EnsureMinimumRefreshTokenEntropy.class, Condition.ConditionResult.FAILURE, "RFC6749-10.10");

		validateCibaIdToken();
	}

	/** Explicit list instead of PerformStandardIdTokenChecks: CIBA has no nonce and the CS requests no acr. */
	protected void validateCibaIdToken() {
		callAndStopOnFailure(ExtractIdTokenFromTokenResponse.class, "CIBA-10.1.1", "OIDCC-3.1.3.3");

		callAndContinueOnFailure(ValidateIdTokenEncrypted.class, Condition.ConditionResult.FAILURE, "BrazilOB-5.2.2.2-1");
		skipIfElementMissing("id_token", "jwe_header", Condition.ConditionResult.INFO,
			FAPIBrazilValidateIdTokenEncryptedUsingRSAOAEPA256GCM.class, Condition.ConditionResult.FAILURE, "BrazilOB-6.3");
		skipIfElementMissing("id_token", "jwe_header", Condition.ConditionResult.INFO,
			ValidateEncryptedIdTokenHasKid.class, Condition.ConditionResult.FAILURE, "BrazilOB-5.2.2.2-1");

		callAndContinueOnFailure(ValidateIdTokenSignature.class, Condition.ConditionResult.FAILURE, "OIDCC-3.1.3.7");
		callAndContinueOnFailure(FAPIBrazilValidateIdTokenSigningAlg.class, Condition.ConditionResult.FAILURE, "BrazilOB-6.2");
		callAndContinueOnFailure(EnsureIdTokenContainsKid.class, Condition.ConditionResult.FAILURE, "OIDCC-10.1");

		callAndContinueOnFailure(ValidateIdToken.class, Condition.ConditionResult.FAILURE, "OIDCC-3.1.3.7");
		callAndContinueOnFailure(CheckForSubjectInIdToken.class, Condition.ConditionResult.FAILURE, "OIDCC-2");

		callAndContinueOnFailure(EnsureCibaIdTokenAcrClaimIsPermitted.class, Condition.ConditionResult.FAILURE, "BrazilOB-5.2.2-13");
	}

	protected void pollResourcesWhileStatusIs202() {
		runInBlock("Poll the Resources API while it answers 202", () -> {
			callAndStopOnFailure(LoadProtectedResourceAccessToken.class);
			call(new CibaResourceApiPollingSteps(this::repeatSequence,
				RESOURCES_POLL_INTERVAL_SECONDS, RESOURCES_POLL_ATTEMPTS, true));
			callAndStopOnFailure(EnsureResourceResponseCodeWas200.class);
		});
	}

	protected void callDeclaredDataApi() {
		runInBlock("Call a data API the authorisation server declares in the Directory", () -> {
			callAndStopOnFailure(SelectCibaDataApiEndpoint.class);
			callAndContinueOnFailure(EnsureNoDeclaredDataApiWasSkippedForUngrantedScope.class, Condition.ConditionResult.WARNING);
			callAndStopOnFailure(CreateEmptyResourceEndpointRequestHeaders.class);
			callAndStopOnFailure(AddFAPIAuthDateToResourceEndpointRequest.class);
			callAndStopOnFailure(AddIpV4FapiCustomerIpAddressToResourceEndpointRequest.class);
			callAndStopOnFailure(CreateRandomFAPIInteractionId.class);
			callAndStopOnFailure(AddFAPIInteractionIdToResourceEndpointRequest.class, "FAPI1-BASE-6.2.2-5");
			callAndStopOnFailure(CallProtectedResource.class);
			checkFapiInteractionIdEchoIfStatusWas200("resource_endpoint_response_full");
			callAndContinueOnFailure(EnsureResourceResponseCodeWas200.class, Condition.ConditionResult.FAILURE);
		});
	}

	protected ConditionSequenceRepeater repeatSequence(Supplier<ConditionSequence> conditionSequenceSupplier) {
		return new ConditionSequenceRepeater(env, getId(), conditionSequenceSupplier, repeaterExecutionContext());
	}

	protected ConditionSequenceRepeater.ExecutionContext repeaterExecutionContext() {
		return new ConditionSequenceRepeater.ExecutionContext() {
			@Override
			public void call(ConditionSequence sequence) {
				AbstractCibaCustomerDataTestModule.this.call(sequence);
			}

			@Override
			public void callAndStopOnFailure(Class<? extends Condition> conditionClass) {
				AbstractCibaCustomerDataTestModule.this.callAndStopOnFailure(conditionClass);
			}

			@Override
			public void startBlock(String name) {
				eventLog.startBlock(name);
			}
		};
	}

	protected void checkConsentIsAwaitingAuthorisation() {
		fetchConsent();
		callAndContinueOnFailure(EnsureConsentWasAwaitingAuthorisation.class, Condition.ConditionResult.FAILURE);
	}

	protected void refreshConsentsAccessToken() {
		callAndStopOnFailure(CreateTokenEndpointRequestForClientCredentialsGrant.class);
		callAndStopOnFailure(SetConsentsScopeOnTokenEndpointRequest.class);
		addClientAuthenticationToTokenEndpointRequest();
		callAndStopOnFailure(CallTokenEndpointAndReturnFullResponse.class);
		callAndStopOnFailure(CheckTokenEndpointHttpStatus200.class);
		callAndStopOnFailure(CheckIfTokenEndpointResponseError.class);
		callAndStopOnFailure(CheckForAccessTokenValue.class);
		callAndStopOnFailure(ExtractAccessTokenFromTokenResponse.class);
		callAndStopOnFailure(SaveConsentsAccessToken.class);
	}

	protected void checkConsentIsAuthorised() {
		refreshConsentsAccessToken();
		fetchConsent();
		callAndContinueOnFailure(EnsureConsentWasAuthorised.class, Condition.ConditionResult.FAILURE);
	}

	protected void fetchConsent() {
		callAndStopOnFailure(LoadConsentsAccessToken.class);
		callAndStopOnFailure(PrepareToFetchConsentRequest.class);
		callAndStopOnFailure(CreateRandomFAPIInteractionId.class);
		callAndStopOnFailure(AddFAPIInteractionIdToResourceEndpointRequest.class, "FAPI1-BASE-6.2.2-5");
		callAndStopOnFailure(CallConsentEndpointWithBearerTokenAnyHttpMethod.class);
		callAndContinueOnFailure(CheckForFAPIInteractionIdInConsentResponseIfStatusWas200.class, Condition.ConditionResult.FAILURE, "FAPI-R-6.2.1-11", "FAPI1-BASE-6.2.1-11");
		callAndContinueOnFailure(EnsureMatchingFAPIInteractionIdInConsentResponseIfStatusWas200.class, Condition.ConditionResult.FAILURE, "FAPI1-BASE-6.2.1-11");
		callAndContinueOnFailure(EnsureConsentResponseCodeWas200.class, Condition.ConditionResult.FAILURE);
	}

	protected void checkFapiInteractionIdEchoIfStatusWas200(String responseFullKey) {
		if (!Integer.valueOf(HttpStatus.OK.value()).equals(env.getInteger(responseFullKey, "status"))) {
			return;
		}
		callAndContinueOnFailure(CheckForFAPIInteractionIdInResourceResponse.class, Condition.ConditionResult.FAILURE, "FAPI-R-6.2.1-11", "FAPI1-BASE-6.2.1-11");
		callAndContinueOnFailure(EnsureMatchingFAPIInteractionId.class, Condition.ConditionResult.FAILURE, "FAPI1-BASE-6.2.1-11");
	}

	protected void runInBlock(String blockText, Runnable actor) {
		eventLog.startBlock(blockText);
		actor.run();
		eventLog.endBlock();
	}
}
