package net.openid.conformance.openbanking_brasil.testmodules;

import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import net.openid.conformance.AbstractFunctionalTestModule;
import net.openid.conformance.extensions.yacs.staterouting.StateRouting;
import net.openid.conformance.openbanking_brasil.specLoader.AbstractBuildRequest;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.AddFAPIInteractionIdToResourceEndpointRequest;
import net.openid.conformance.condition.client.CallTokenEndpointAndReturnFullResponse;
import net.openid.conformance.condition.client.CheckForAccessTokenValue;
import net.openid.conformance.condition.client.CheckForRefreshTokenValue;
import net.openid.conformance.condition.client.CheckIfTokenEndpointResponseError;
import net.openid.conformance.condition.client.CheckTokenEndpointHttpStatus200;
import net.openid.conformance.condition.client.CreateRandomFAPIInteractionId;
import net.openid.conformance.condition.client.EnsureIdTokenContainsKid;
import net.openid.conformance.condition.client.EnsureMinimumAccessTokenEntropy;
import net.openid.conformance.condition.client.EnsureMinimumAccessTokenLength;
import net.openid.conformance.condition.client.EnsureMinimumRefreshTokenEntropy;
import net.openid.conformance.condition.client.EnsureMinimumRefreshTokenLength;
import net.openid.conformance.condition.client.ExtractAccessTokenFromTokenResponse;
import net.openid.conformance.condition.client.ExtractAtHash;
import net.openid.conformance.condition.client.ExtractExpiresInFromTokenEndpointResponse;
import net.openid.conformance.condition.client.ExtractIdTokenFromTokenResponse;
import net.openid.conformance.condition.client.FAPIBrazilValidateExpiresIn;
import net.openid.conformance.condition.client.FAPIBrazilValidateIdTokenSigningAlg;
import net.openid.conformance.condition.client.FAPIValidateIdTokenEncryptionAlg;
import net.openid.conformance.condition.client.FAPIValidateIdTokenSigningAlg;
import net.openid.conformance.condition.client.ValidateAtHash;
import net.openid.conformance.condition.client.ValidateCHash;
import net.openid.conformance.condition.client.ValidateExpiresIn;
import net.openid.conformance.condition.client.ValidateIdTokenEncrypted;
import net.openid.conformance.condition.client.ValidateSHash;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddSandboxDirectoryKeystoreToConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddJWTAcceptHeader;
import net.openid.conformance.openbanking_brasil.testmodules.support.EmptyAuthorizationFragmentError;
import net.openid.conformance.openbanking_brasil.testmodules.support.ExtractAlbAuthenticationAttributes;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddPaymentConsentRequestBodyToConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.ExpectJWTResponse;
import net.openid.conformance.openbanking_brasil.testmodules.support.FAPIBrazilCallPaymentConsentEndpointWithBearerTokenAnyMethod;
import net.openid.conformance.openbanking_brasil.testmodules.support.PaymentConsentIdExtractor;
import net.openid.conformance.openbanking_brasil.testmodules.support.PrepareToFetchConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.RegisterStateForStateRouting;
import net.openid.conformance.openbanking_brasil.testmodules.support.ReplaceRedirectUriWithStateRoutingRedirectUri;
import net.openid.conformance.openbanking_brasil.testmodules.support.UserAgentClassifier;
import net.openid.conformance.openbanking_brasil.testmodules.support.ValidateStateInAuthorizationResponse;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentConsentStatus.EnsurePaymentConsentStatusWasAuthorised;
import net.openid.conformance.sequence.client.PerformStandardIdTokenChecks;
import net.openid.conformance.testmodule.TestFailureException;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantConfigurationFields;
import net.openid.conformance.variant.VariantNotApplicable;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@VariantNotApplicable(parameter = FAPI1FinalOPProfile.class, values = {"openbanking_uk", "plain_fapi", "consumerdataright_au"})
@VariantConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"resource.brazilOrganizationId"
})
public abstract class AbstractOBBrasilFunctionalTestModule extends AbstractFunctionalTestModule {

	protected static final String IMPLICIT_SUBMIT_PATH_PREFIX = "implicit/";

	protected void runInBlock(String blockText, Runnable actor) {
		eventLog.startBlock(blockText);
		actor.run();
		eventLog.endBlock();
	}

	// Per-call request overrides, consumed and cleared by the next AbstractBuildRequest - see specLoader/README.md
	protected void setRequestOverride(String dotPath, Object value) {
		putRequestOverride(dotPath, value, true);
	}

	protected void setRequestOverrideUnsafe(String dotPath, Object value) {
		putRequestOverride(dotPath, value, false);
	}

	protected JsonObject envRef(String envKey) {
		JsonObject ref = new JsonObject();
		ref.addProperty(AbstractBuildRequest.OVERRIDE_ENV_REF_KEY, envKey);
		return ref;
	}

	protected void removeRequestField(String dotPath) {
		putRequestOverrideAction(dotPath, AbstractBuildRequest.ACTION_REMOVE, true);
	}

	protected void removeRequestFieldUnsafe(String dotPath) {
		putRequestOverrideAction(dotPath, AbstractBuildRequest.ACTION_REMOVE, false);
	}

	protected void clearRequestOverrides() {
		if (env.getObject(AbstractBuildRequest.ENV_REQUEST_OVERRIDES_KEY) != null) {
			env.removeObject(AbstractBuildRequest.ENV_REQUEST_OVERRIDES_KEY);
		}
	}

	private void putRequestOverride(String dotPath, Object value, boolean strict) {
		JsonObject entry = new JsonObject();

		entry.add(AbstractBuildRequest.ENTRY_VALUE_KEY, toJsonOverrideValue(value));
		entry.addProperty(AbstractBuildRequest.ENTRY_STRICT_KEY, strict);
		scheduleRequestOverride(dotPath, entry);
	}

	private void putRequestOverrideAction(String dotPath, String action, boolean strict) {
		JsonObject entry = new JsonObject();
		entry.addProperty(AbstractBuildRequest.ENTRY_ACTION_KEY, action);
		entry.addProperty(AbstractBuildRequest.ENTRY_STRICT_KEY, strict);
		scheduleRequestOverride(dotPath, entry);
	}

	private void scheduleRequestOverride(String dotPath, JsonObject entry) {
		JsonObject overrides = env.getObject(AbstractBuildRequest.ENV_REQUEST_OVERRIDES_KEY);
		if (overrides == null) {
			overrides = new JsonObject();
			env.putObject(AbstractBuildRequest.ENV_REQUEST_OVERRIDES_KEY, overrides);
		}
		overrides.add(dotPath, entry);
	}

	private JsonElement toJsonOverrideValue(Object value) {
		if (value == null) {
			return JsonNull.INSTANCE;
		}
		if (value instanceof JsonElement) {
			return (JsonElement) value;
		}
		if (value instanceof String) {
			return new JsonPrimitive((String) value);
		}
		if (value instanceof Number) {
			return new JsonPrimitive((Number) value);
		}
		if (value instanceof Boolean) {
			return new JsonPrimitive((Boolean) value);
		}
		throw new IllegalArgumentException(
			"Unsupported request override value type: " + value.getClass().getName()
				+ ". Use String, Number, Boolean, JsonElement, or envRef()."
		);
	}

	protected void runIndependentCleanupSteps(Runnable... steps) {
		for (Runnable step : steps) {
			try {
				step.run();
			} catch (TestFailureException e) {
				// The failed condition already logged the error.
				// Continue to the next cleanup step.
			}
		}
	}

	private volatile boolean testFinishedFired = false;

	@Override
	public void fireTestFinished() {
		testFinishedFired = true;
		super.fireTestFinished();
	}

	protected boolean isRedirectSubmissionAfterFinalisation(String path) {
		if (!hasTestFinished()) {
			return false;
		}
		return path.equals(callbackEndpoint) || path.startsWith(IMPLICIT_SUBMIT_PATH_PREFIX);
	}

	protected boolean hasTestFinished() {
		return testFinishedFired || Status.FINISHED.equals(getStatus()) || Status.INTERRUPTED.equals(getStatus());
	}

	protected Object ignoreRedirectSubmissionAfterFinalisation(String path) {
		eventLog.log(getName(), args(
			"msg", "Ignoring a redirect submission received from the browser after the test had already finished - no test steps remain to process it.",
			"http", "redirect-in",
			"path", path,
			"result", Condition.ConditionResult.WARNING));

		return new ResponseEntity<Object>("", HttpStatus.NO_CONTENT);
	}

	@Override
	public Object handleHttp(String path, HttpServletRequest req, HttpServletResponse res, HttpSession session, JsonObject requestParts) {
		if (isRedirectSubmissionAfterFinalisation(path)) {
			return ignoreRedirectSubmissionAfterFinalisation(path);
		}
		if (path.equals("callback") && env.containsObject("implicit_submit")) {
			eventLog.log(getName(), args(
				"msg", "Duplicate callback received while implicit_submit URL is still active - this may indicate the authorization server redirected the browser twice",
				"existing_implicit_submit", env.getObject("implicit_submit")
			));
		}
		String implicitSubmitPath = env.containsObject("implicit_submit") ? env.getString("implicit_submit", "path") : null;
		if (path.startsWith(IMPLICIT_SUBMIT_PATH_PREFIX) && !path.equals(implicitSubmitPath)) {
			throw new TestFailureException(getId(), EmptyAuthorizationFragmentError.message());
		}
		Object result = super.handleHttp(path, req, res, session, requestParts);
		if (path.equals(implicitSubmitPath)) {
			env.removeObject("implicit_submit");
		}
		return result;
	}

	@Override
	protected void onAuthorizationCallbackResponse() {
		callAndStopOnFailure(ValidateStateInAuthorizationResponse.class, Condition.ConditionResult.FAILURE, "OIDCC-3.2.2.5", "JARM-4.4-2");
		super.onAuthorizationCallbackResponse();
	}

	@Override
	protected void processCallback() {
		logUserReturnedFromAuthorizationEndpoint();
		callAndContinueOnFailure(ExtractAlbAuthenticationAttributes.class, Condition.ConditionResult.INFO);
		super.processCallback();
	}

	private void logUserReturnedFromAuthorizationEndpoint() {
		String userAgent = env.getString("callback_headers", "user-agent");
		UserAgentClassifier.DeviceType device = UserAgentClassifier.classify(userAgent);

		eventLog.log(getName(), args(
			"msg", "User returned from the authorization endpoint",
			"returning_device", device.getLabel(),
			"user_agent", userAgent,
			"http", "redirect-in"));

		String redirectUrl = env.getString("redirect_to_authorization_endpoint");
		boolean proceededViaButton = browser != null && redirectUrl != null
			&& browser.getVisited().contains(redirectUrl);
		if (proceededViaButton) {
			eventLog.log(getName(), args(
				"msg", "User proceeded using the on-screen button",
				"http", "redirect-in"));
		} else {
			eventLog.log(getName(), args(
				"msg", "User proceeded using the QR code or copied the link provided by the FVP",
				"http", "redirect-in"));
		}
	}

	private boolean sandboxDirectoryKeystoreAdded = false;

	protected void addSandboxDirectoryKeystore() {
		if(sandboxDirectoryKeystoreAdded){
			return;
		}
		sandboxDirectoryKeystoreAdded = true;
		if(getVariant(FAPI1FinalOPProfile.class) == FAPI1FinalOPProfile.OPENBANKING_BRAZIL){
			callAndStopOnFailure(AddSandboxDirectoryKeystoreToConfig.class);
		}
	}

	@Override
	protected void configureClient() {
		if (isStateRouted()) {
			callAndStopOnFailure(ReplaceRedirectUriWithStateRoutingRedirectUri.class);
			exposeEnvString("redirect_uri");
		}
		addSandboxDirectoryKeystore();
		super.configureClient();
	}

	@Override
	protected void performRedirect(String method) {
		if (isStateRouted()) {
			callAndStopOnFailure(RegisterStateForStateRouting.class);
		}
		super.performRedirect(method);
	}

	private boolean isStateRouted() {
		return env.getString("config", StateRouting.CONFIG_KEY) != null;
	}

	@Override
	protected void setupResourceEndpoint() {
		addSandboxDirectoryKeystore();
		if(isBrazil.isTrue() && scopeContains("payments")){
			callAndStopOnFailure(addPaymentConsentRequestBodyToConfig());
		}
		super.setupResourceEndpoint();
	}

	protected Class<? extends Condition> addPaymentConsentRequestBodyToConfig() {
		return AddPaymentConsentRequestBodyToConfig.class;
	}

	@Override
	protected void performPostAuthorizationFlow() {
		if (brazilPayments.isTrue()) {
			fetchConsentToCheckAuthorisedStatus();
			validateGetConsentResponse();
		}
		super.performPostAuthorizationFlow();
	}

	protected void fetchConsentToCheckAuthorisedStatus() {
		eventLog.startBlock("Checking the created consent - Expecting AUTHORISED status");
		callAndStopOnFailure(PaymentConsentIdExtractor.class);
		callAndStopOnFailure(AddJWTAcceptHeader.class);
		callAndStopOnFailure(ExpectJWTResponse.class);
		callAndStopOnFailure(PrepareToFetchConsentRequest.class);
		callAndStopOnFailure(CreateRandomFAPIInteractionId.class);
		callAndStopOnFailure(AddFAPIInteractionIdToResourceEndpointRequest.class, "FAPI1-BASE-6.2.2-5");
		callAndContinueOnFailure(FAPIBrazilCallPaymentConsentEndpointWithBearerTokenAnyMethod.class, Condition.ConditionResult.FAILURE);
		callAndContinueOnFailure(EnsurePaymentConsentStatusWasAuthorised.class, Condition.ConditionResult.WARNING);
		eventLog.endBlock();
	}

	protected void validateGetConsentResponse() {
		// No Validation
	}

	@Override
	protected void requestAuthorizationCode(){

			JsonObject AccessTokenRequest = env.getObject("token_endpoint_request_form_parameters");
			String grantType = AccessTokenRequest.get("grant_type").toString();

			callAndStopOnFailure(CallTokenEndpointAndReturnFullResponse.class);
			callAndStopOnFailure(CheckTokenEndpointHttpStatus200.class);

			eventLog.startBlock(currentClientString() + "Verify token endpoint response");

			callAndStopOnFailure(CheckIfTokenEndpointResponseError.class);

			callAndStopOnFailure(CheckForAccessTokenValue.class, "FAPI1-BASE-5.2.2-14");

			callAndStopOnFailure(ExtractAccessTokenFromTokenResponse.class);

			callAndContinueOnFailure(ExtractExpiresInFromTokenEndpointResponse.class, Condition.ConditionResult.FAILURE, "RFC6749-5.1");
			skipIfMissing(new String[] { "expires_in" }, null, Condition.ConditionResult.INFO,
				ValidateExpiresIn.class, Condition.ConditionResult.FAILURE, "RFC6749-5.1");
			if (getVariant(FAPI1FinalOPProfile.class) == FAPI1FinalOPProfile.OPENBANKING_BRAZIL) {
				skipIfMissing(new String[] { "expires_in" }, null, Condition.ConditionResult.INFO,
					FAPIBrazilValidateExpiresIn.class, Condition.ConditionResult.FAILURE, "BrazilOB-5.2.2-13");
			}
			// scope is not *required* to be returned as the request was passed in signed request object - FAPI-R-5.2.2-15
			// https://gitlab.com/openid/conformance-suite/issues/617

			callAndContinueOnFailure(CheckForRefreshTokenValue.class, Condition.ConditionResult.FAILURE);

			skipIfElementMissing("token_endpoint_response", "refresh_token", Condition.ConditionResult.INFO,
				EnsureMinimumRefreshTokenLength.class, Condition.ConditionResult.FAILURE, "RFC6749-10.10");

			skipIfElementMissing("token_endpoint_response", "refresh_token", Condition.ConditionResult.INFO,
				EnsureMinimumRefreshTokenEntropy.class, Condition.ConditionResult.FAILURE, "RFC6749-10.10");

			callAndContinueOnFailure(EnsureMinimumAccessTokenLength.class, Condition.ConditionResult.FAILURE, "FAPI1-BASE-5.2.2-16");

			callAndContinueOnFailure(EnsureMinimumAccessTokenEntropy.class, Condition.ConditionResult.FAILURE, "FAPI1-BASE-5.2.2-16");

			// Upon a successful validation of refresh token, it's response body might not contain an id_token.\
			if(grantType.equals("\"refresh_token\"")){
				JsonElement id_token = env.getElementFromObject("token_endpoint_response", "id_token");
				if(id_token != null && id_token.isJsonPrimitive()){
					callAndStopOnFailure(ExtractIdTokenFromTokenResponse.class, "FAPI1-BASE-5.2.2.1-6", "OIDCC-3.3.2.5");
					call(new PerformStandardIdTokenChecks());

					callAndContinueOnFailure(EnsureIdTokenContainsKid.class, Condition.ConditionResult.FAILURE, "OIDCC-10.1");

					performProfileIdTokenValidation();

					if (getVariant(FAPI1FinalOPProfile.class) == FAPI1FinalOPProfile.OPENBANKING_BRAZIL) {
						callAndContinueOnFailure(FAPIBrazilValidateIdTokenSigningAlg.class, Condition.ConditionResult.FAILURE, "BrazilOB-6.1-1");
					} else {
						callAndContinueOnFailure(FAPIValidateIdTokenSigningAlg.class, Condition.ConditionResult.FAILURE, "FAPI1-ADV-8.6");
					}
				}
			}else{
				callAndStopOnFailure(ExtractIdTokenFromTokenResponse.class, "FAPI1-BASE-5.2.2.1-6", "OIDCC-3.3.2.5");
				call(new PerformStandardIdTokenChecks());

				callAndContinueOnFailure(EnsureIdTokenContainsKid.class, Condition.ConditionResult.FAILURE, "OIDCC-10.1");

				performProfileIdTokenValidation();

				if (getVariant(FAPI1FinalOPProfile.class) == FAPI1FinalOPProfile.OPENBANKING_BRAZIL) {
					callAndContinueOnFailure(FAPIBrazilValidateIdTokenSigningAlg.class, Condition.ConditionResult.FAILURE, "BrazilOB-6.1-1");
				} else {
					callAndContinueOnFailure(FAPIValidateIdTokenSigningAlg.class, Condition.ConditionResult.FAILURE, "FAPI1-ADV-8.6");
				}
			}

			skipIfElementMissing("id_token", "jwe_header", Condition.ConditionResult.INFO,
				FAPIValidateIdTokenEncryptionAlg.class, Condition.ConditionResult.FAILURE,"FAPI1-ADV-8.6.1-1");
			if (getVariant(FAPI1FinalOPProfile.class) == FAPI1FinalOPProfile.CONSUMERDATARIGHT_AU) {
				callAndContinueOnFailure(ValidateIdTokenEncrypted.class, Condition.ConditionResult.FAILURE, "CDR-tokens");
			}

			performTokenEndpointIdTokenExtraction();
			callAndContinueOnFailure(ExtractAtHash.class, Condition.ConditionResult.INFO, "OIDCC-3.3.2.11");

			/* these all use 'INFO' if the field isn't present - whether the hash is a may/should/shall is
			 * determined by the Extract*Hash condition
			 */
			skipIfMissing(new String[]{"c_hash"}, null, Condition.ConditionResult.INFO,
				ValidateCHash.class, Condition.ConditionResult.FAILURE, "OIDCC-3.3.2.11");
			skipIfMissing(new String[]{"s_hash"}, null, Condition.ConditionResult.INFO,
				ValidateSHash.class, Condition.ConditionResult.FAILURE, "FAPI1-ADV-5.2.2.1-5");
			skipIfMissing(new String[]{"at_hash"}, null, Condition.ConditionResult.INFO,
				ValidateAtHash.class, Condition.ConditionResult.FAILURE, "OIDCC-3.3.2.11");

			if (!jarm.isTrue()) {
				eventLog.startBlock(currentClientString() + "Verify at_hash in the authorization endpoint id_token");

				env.mapKey("id_token", "authorization_endpoint_id_token");

				callAndContinueOnFailure(ExtractAtHash.class, Condition.ConditionResult.INFO, "OIDCC-3.3.2.11");

				skipIfMissing(new String[]{"at_hash"}, null, Condition.ConditionResult.INFO,
					ValidateAtHash.class, Condition.ConditionResult.FAILURE, "OIDCC-3.3.2.11");

				env.unmapKey("id_token");

				eventLog.endBlock();
			}
		}

	}


