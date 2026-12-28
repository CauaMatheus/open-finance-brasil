package net.openid.conformance.openbanking_brasil.testmodules.enrollments.abstractModule;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.CompareIdTokenClaims;
import net.openid.conformance.condition.client.EnsureAccessTokenValuesAreDifferent;
import net.openid.conformance.condition.client.ExtractRefreshTokenFromTokenResponse;
import net.openid.conformance.condition.client.FAPIBrazilAddConsentIdToClientScope;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddBrazilPixPaymentToTheResource;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddResourceUrlToConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.EnsureResponseDoesNotHaveLinks;
import net.openid.conformance.openbanking_brasil.testmodules.support.PrepareToPostConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.SaveAccessToken;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.EnsureTokenEndpointResponseContainsNrpConsentsScope;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.ExtractFidoRegistrationOptionsChallenge;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.GenerateFidoClientData;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.createRequestBody.CreateEnrollmentsFidoSignOptionsRequestBodyToRequestEntityClaims;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.createRequestBody.CreateFidoAuthorizeRequestBodyToRequestEntityClaims;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.prepareTo.PrepareToPostConsentsAuthorize;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.prepareTo.PrepareToPostFidoSignOptions;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas204;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv3.SetPaymentAuthorisationFlowToFidoFlow;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.SetPaymentsDataToBeJsonArray;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.RemoveIbgeTownCodeFromPaymentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.PostEnrollmentsResourceSteps;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.sequence.client.RefreshTokenRequestSteps;

/**
 * Shared slice reused by every no-redirect enrollments module that goes on to drive a payments
 * consent through FIDO sign-options to a consent-authorise attempt, once the enrollment itself
 * is AUTHORISED:
 * - Extract the refresh_token from the enrollment's authorization, and ensure it carries the
 * nrp-consents scope
 * - Call the POST consent endpoint with a valid payload
 * - Expect a 201 response - Validate the response
 * - Call the POST sign-options endpoint with the created consentId
 * - Expect a 201 response - Validate the response and extract the challenge
 * - Call the POST Token endpoint with the refresh_token grant, ensuring a token with the
 * nrp-consents scope was issued
 * - Call the POST consent authorise endpoint with a valid payload, signing the challenge with
 * the compliant private key
 * - Expect a 204 response (the default outcome here - subclasses may override
 * {@link #postAndValidateConsentAuthorise()} for a different expected outcome, e.g. a rejection)
 * <p>
 * What happens next (GET consent, payment execution, polling, ...) is left entirely to
 * subclasses via {@code executeTestSteps()} (still abstract further up the hierarchy).
 * Subclasses that need to run something between the two phases, or at the very end of the test,
 * should override {@link #afterEnrollmentPhaseComplete()} / {@link #onSecondPhaseComplete()}
 * rather than the whole {@link #onPostAuthorizationFlowComplete()} state machine.
 */
public abstract class AbstractEnrollmentsApiConsentAuthoriseTestModule extends AbstractCompleteEnrollmentsApiEnrollmentTestModule {

	protected boolean isEnrollmentsFlowComplete = false;

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		callAndStopOnFailure(SetPaymentsDataToBeJsonArray.class);
		super.onConfigure(config, baseUrl);
	}

	@Override
	protected void performPreAuthorizationSteps() {
		if (isEnrollmentsFlowComplete) {
			postAndValidateConsent();
			postAndValidateSignOptions();
		} else {
			super.performPreAuthorizationSteps();
		}
	}

	@Override
	protected void onPostAuthorizationFlowComplete() {
		if (!isEnrollmentsFlowComplete) {
			isEnrollmentsFlowComplete = true;
			afterEnrollmentPhaseComplete();
			configPaymentsFlow();
			performPreAuthorizationSteps();
			makeRefreshTokenCall();
			executeTestSteps();
			onPostAuthorizationFlowComplete();
		} else {
			onSecondPhaseComplete();
		}
	}

	/**
	 * Called once, right after the enrollment itself reaches AUTHORISED and before the payments
	 * consent phase starts. No-op by default.
	 */
	protected void afterEnrollmentPhaseComplete() {
	}

	protected void onSecondPhaseComplete() {
		fireTestFinished();
	}

	@Override
	protected void requestAuthorizationCode() {
		super.requestAuthorizationCode();
		callAndStopOnFailure(ExtractRefreshTokenFromTokenResponse.class);
		if (shouldValidateNrpConsentsScope()) {
			callAndContinueOnFailure(EnsureTokenEndpointResponseContainsNrpConsentsScope.class, Condition.ConditionResult.FAILURE);
		}
	}

	protected void makeRefreshTokenCall() {
		userAuthorisationCodeAccessToken();
		call(new RefreshTokenRequestSteps(false, addTokenEndpointClientAuthentication)
			.skip(EnsureAccessTokenValuesAreDifferent.class, "Will not compare tokens")
			.skip(CompareIdTokenClaims.class, "Will not compare tokens"));
		if (shouldValidateNrpConsentsScope()) {
			callAndContinueOnFailure(EnsureTokenEndpointResponseContainsNrpConsentsScope.class, Condition.ConditionResult.FAILURE);
		}
	}

	protected void configPaymentsFlow() {
		callAndStopOnFailure(AddResourceUrlToConfig.class);
		callAndStopOnFailure(AddBrazilPixPaymentToTheResource.class);
		callAndStopOnFailure(SetPaymentAuthorisationFlowToFidoFlow.class);
		callAndStopOnFailure(PrepareToPostConsentRequest.class);
		if (isPaymentsApiV5()) {
			callAndStopOnFailure(RemoveIbgeTownCodeFromPaymentRequest.class);
		}
		configureDictInfo();
	}

	protected void postAndValidateConsent() {
		userAuthorisationCodeAccessToken();
		callAndStopOnFailure(PrepareToPostConsentRequest.class);
		call(createOBBPreauthSteps()
			.skip(FAPIBrazilAddConsentIdToClientScope.class, "Consent id is not added to the scope in non-redirect tests"));
		userAuthorisationCodeAccessToken();
		callAndStopOnFailure(SaveAccessToken.class);
		runInBlock(currentClientString() + "Validate consents response", this::validatePostConsentResponse);
	}

	protected void validatePostConsentResponse() {
		callAndContinueOnFailure(postPaymentConsentValidator(), Condition.ConditionResult.FAILURE);
	}

	protected void postAndValidateSignOptions() {
		runInBlock("Post fido-sign-options - Expects 201", () -> {
			call(createPostSignOptionsSteps());
		});
		runInBlock("Validate fido-sign-options response", () -> {
			validateResourceResponse(postFidoSignOptionsValidator());
			callAndContinueOnFailure(EnsureResponseDoesNotHaveLinks.class, Condition.ConditionResult.FAILURE);
			callAndStopOnFailure(ExtractFidoRegistrationOptionsChallenge.class);
		});
	}

	protected PostEnrollmentsResourceSteps createPostSignOptionsSteps() {
		return new PostEnrollmentsResourceSteps(
			new PrepareToPostFidoSignOptions(),
			CreateEnrollmentsFidoSignOptionsRequestBodyToRequestEntityClaims.class
		);
	}

	protected void postAndValidateConsentAuthorise() {
		runInBlock("Post consents authorise - Expects 204", () -> {
			env.putBoolean("is_client_data_registration", false);
			callAndStopOnFailure(GenerateFidoClientData.class);
			call(createConsentsAuthoriseSteps());
			callAndContinueOnFailure(EnsureResourceResponseCodeWas204.class, Condition.ConditionResult.FAILURE);
		});
	}

	protected ConditionSequence createConsentsAuthoriseSteps() {
		return new PostEnrollmentsResourceSteps(
			new PrepareToPostConsentsAuthorize(),
			CreateFidoAuthorizeRequestBodyToRequestEntityClaims.class,
			true
		);
	}

	protected abstract void configureDictInfo();

	protected abstract Class<? extends Condition> postPaymentConsentValidator();

	protected abstract Class<? extends Condition> postFidoSignOptionsValidator();
}
