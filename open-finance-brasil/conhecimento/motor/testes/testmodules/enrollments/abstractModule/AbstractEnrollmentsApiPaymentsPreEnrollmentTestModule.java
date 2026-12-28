package net.openid.conformance.openbanking_brasil.testmodules.enrollments.abstractModule;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.AddFAPIInteractionIdToResourceEndpointRequest;
import net.openid.conformance.condition.client.CreateRandomFAPIInteractionId;
import net.openid.conformance.condition.client.FAPIBrazilAddConsentIdToClientScope;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddJWTAcceptHeader;
import net.openid.conformance.openbanking_brasil.testmodules.support.ExpectJWTResponse;
import net.openid.conformance.openbanking_brasil.testmodules.support.FAPIBrazilCallPaymentConsentEndpointWithBearerTokenAnyMethod;
import net.openid.conformance.openbanking_brasil.testmodules.support.PrepareToFetchConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.PrepareToPostConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.SaveAccessToken;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.createRequestBody.CreateEnrollmentsFidoRegistrationOptionsRequestBody;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.createRequestBody.CreateEnrollmentsFidoSignOptionsRequestBodyToRequestEntityClaims;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.errorResponseCodeFieldWas.EnsureErrorResponseCodeFieldWasStatusVinculoInvalido;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.prepareTo.PrepareToPostFidoSignOptions;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureConsentResponseCodeWas200;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas422;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv3.WaitFor5Minutes;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv3.ensureConsentsRejection.EnsureConsentsRejectionReasonCodeWasTempoExpiradoAutorizacaoV3;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.PostEnrollmentsResourceSteps;
import net.openid.conformance.openbanking_brasil.testmodules.v2.payments.webhook.EnsureConsentStatusWasRejected;

public abstract class AbstractEnrollmentsApiPaymentsPreEnrollmentTestModule extends AbstractEnrollmentsApiTestModule {

	@Override
	protected void executeTestSteps() {
		runInBlock("Call POST consents - Expects 201", this::postAndValidateConsent);

		postAndValidateSignOptions();

		waitForConsentExpiry();

		createNewClientCredentialsToken();

		runInBlock("Call GET consents - Expects 200 with REJECTED status and rejectionReason TEMPO_EXPIRADO_AUTORIZACAO", this::getAndValidateConsent);
	}

	protected void postAndValidateSignOptions() {
		runInBlock("Call POST sign-options endpoint with the consentID created - Expects 422 STATUS_VINCULO_INVALIDO", () -> {
			callAndContinueOnFailure(CreateEnrollmentsFidoRegistrationOptionsRequestBody.class, Condition.ConditionResult.FAILURE);

			call(new PostEnrollmentsResourceSteps(
				new PrepareToPostFidoSignOptions(),
				CreateEnrollmentsFidoSignOptionsRequestBodyToRequestEntityClaims.class,
				true
			));
			callAndContinueOnFailure(EnsureResourceResponseCodeWas422.class, Condition.ConditionResult.FAILURE);
			env.mapKey(EnsureErrorResponseCodeFieldWasStatusVinculoInvalido.RESPONSE_ENV_KEY, "resource_endpoint_response_full");
			callAndContinueOnFailure(EnsureErrorResponseCodeFieldWasStatusVinculoInvalido.class, Condition.ConditionResult.FAILURE);
			env.unmapKey(EnsureErrorResponseCodeFieldWasStatusVinculoInvalido.RESPONSE_ENV_KEY);
			callAndContinueOnFailure(postFidoSignOptionsValidator(), Condition.ConditionResult.FAILURE);
		});
	}

	protected void waitForConsentExpiry() {
		runInBlock("Wait 5 minutes for the consent authorisation time to expire", () ->
			callAndStopOnFailure(WaitFor5Minutes.class));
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

	protected void getAndValidateConsent() {
		callAndStopOnFailure(AddJWTAcceptHeader.class);
		callAndStopOnFailure(ExpectJWTResponse.class);
		callAndStopOnFailure(PrepareToFetchConsentRequest.class);
		callAndStopOnFailure(CreateRandomFAPIInteractionId.class);
		callAndStopOnFailure(AddFAPIInteractionIdToResourceEndpointRequest.class, "FAPI1-BASE-6.2.2-5");
		callAndContinueOnFailure(FAPIBrazilCallPaymentConsentEndpointWithBearerTokenAnyMethod.class, Condition.ConditionResult.FAILURE);
		callAndContinueOnFailure(EnsureConsentResponseCodeWas200.class, Condition.ConditionResult.FAILURE);
		callAndContinueOnFailure(getConsentsValidator(), Condition.ConditionResult.FAILURE);
		callAndContinueOnFailure(EnsureConsentStatusWasRejected.class, Condition.ConditionResult.FAILURE);
		callAndContinueOnFailure(EnsureConsentsRejectionReasonCodeWasTempoExpiradoAutorizacaoV3.class, Condition.ConditionResult.FAILURE);
	}

	protected abstract Class<? extends Condition> postPaymentConsentValidator();

	protected abstract Class<? extends Condition> getConsentsValidator();

	protected abstract Class<? extends Condition> postFidoSignOptionsValidator();

}
