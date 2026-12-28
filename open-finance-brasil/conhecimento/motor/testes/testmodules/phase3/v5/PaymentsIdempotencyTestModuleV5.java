package net.openid.conformance.openbanking_brasil.testmodules.phase3.v5;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.CreateIdempotencyKey;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.AbstractPaymentsIdempotencyTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.ChuckWarning;
import net.openid.conformance.openbanking_brasil.testmodules.support.LoadSelfLinkUri;
import net.openid.conformance.openbanking_brasil.testmodules.support.SaveSelfLinkUri;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetProtectedResourceUrlToSelfEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas200;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas422;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.GetPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.GetPaymentsPixOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PatchPaymentsPixOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsPixOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.CreatePatchPaymentsRequestFromConsentRequestV2;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.RemovePaymentConsentDate;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureErrorResponse.EnsureErrorResponseCodeFieldWasErroIdempotencia;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentStatus.EnsurePaymentStatusWasCanc;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureScheduledPaymentDateIs.EnsureScheduledDateIsTomorrow;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.validators.PaymentInitiationPixPaymentsValidatorV2;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.SetPaymentsDataToBeJsonArray;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.AddAdditionalInformationToSchedule;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.EditPatchPaymentsRequestToSetDifferentCpf;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.RemoveIbgeTownCodeFromPaymentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.paymentCheckPollStatus.CheckPaymentPollStatusPdngOrSchdV2;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.AddSingleScheduledPurposeToConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.CallGetPaymentEndpointSequence;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.CallPatchPixPaymentsEndpointSequenceV2;
import net.openid.conformance.openbanking_brasil.testmodules.support.warningMessages.TestTimedOut;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "payments_api_idempotency_test-module_v5",
	displayName = "Payments API test module for re-using idempotency keys",
	summary = """
		Ensure Error when payment request is sent with reused invalid iss and idempotency key

		- Calls POST Consents Endpoint
		- Expects 201 - Validate Response
		- Redirects the user to authorize the created consent
		- Call GET Consent, with the same idempotency id used at POST Consent
		- Expects 200 - Validate if status is "AUTHORISED"
		- Call the POST Payments with an invalid iss
		- Expect 403 - Validate Error Message
		- Calls the POST Payments, with the same idempotency key used at POST Consent
		- Expects 201 - Validate Response
		- Call the POST Payments with the same idempotency key but a different payload
		- Expect 422 ERRO_IDEMPOTENCIA - Validate Error Message
		- Call the POST Payments, with the same payload as the previous request but a different idempotency id
		- Expects 422 - CONSENTIMENTO_INVALIDO
		- Poll the GET /pix/payments/{paymentId} while the status is RCVD or ACPD
		- Expects 200 - Validate the response and check if the status is SCHD or PDNG
		- Call PATCH with x-idempotency-key
		- Expects 200 - Validate payment status is "CANC"
		- Call PATCH again with the same x-idempotency-key but a different payload
		- Expects 422 ERRO_IDEMPOTENCIA
		- Call PATCH with x-idempotency-key and the same valid payload after CANC
		- Expects 200 - Validate payment status remains "CANC"
		""",
	profile = OBBProfile.OBB_PROFILE,
	configurationFields = {
		"server.discoveryUrl",
		"client.client_id",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"resource.consentUrl"
	}
)
public class PaymentsIdempotencyTestModuleV5 extends AbstractPaymentsIdempotencyTestModule {

	@Override
	protected void setScheduledPaymentDateTime() {
		runInBlock("Set scheduled.single.date as D+1", () -> {
			callAndStopOnFailure(EnsureScheduledDateIsTomorrow.class);
			callAndStopOnFailure(AddAdditionalInformationToSchedule.class);
			callAndStopOnFailure(AddSingleScheduledPurposeToConsentRequest.class);
			callAndStopOnFailure(RemovePaymentConsentDate.class);
		});
	}

	@Override
	protected void updatePaymentConsent() {}

	@Override
	protected void requestProtectedResource() {
		super.requestProtectedResource();

		runInBlock("Polling GET payment until status is in a cancellable state (PDNG or SCHD)", this::pollUntilPdngOrSchd);
		runInBlock("Making correct PATCH request", this::callPatch);
		runInBlock("Making PATCH request with same idempotency key but different payload", this::callPatchChangedPayload);
		runInBlock("Making correct PATCH request again", this::callPatchAgain);
	}

	private void pollUntilPdngOrSchd() {
		useClientCredentialsAccessToken();
		callAndStopOnFailure(LoadSelfLinkUri.class);
		repeatSequence(this::getPollPaymentSequence)
			.untilFalse("payment_proxy_check_for_reject")
			.trailingPause(5)
			.times(20)
			.onTimeout(sequenceOf(
				condition(TestTimedOut.class),
				condition(ChuckWarning.class)))
			.run();
	}

	private ConditionSequence getPollPaymentSequence() {
		return new CallGetPaymentEndpointSequence()
			.skip(SetProtectedResourceUrlToSelfEndpoint.class, "Resource URL has already been set")
			.replace(PaymentInitiationPixPaymentsValidatorV2.class, condition(getPaymentValidator()))
			.insertAfter(EnsureResourceResponseCodeWas200.class, condition(CheckPaymentPollStatusPdngOrSchdV2.class));
	}

	private void callPatch() {
		useClientCredentialsAccessToken();
		callAndStopOnFailure(LoadSelfLinkUri.class);
		callAndStopOnFailure(CreatePatchPaymentsRequestFromConsentRequestV2.class);
		call(getPatchPaymentsSequence());
		callAndContinueOnFailure(patchPaymentValidator(), Condition.ConditionResult.FAILURE);
		callAndContinueOnFailure(EnsurePaymentStatusWasCanc.class, Condition.ConditionResult.FAILURE);
	}

	private void callPatchChangedPayload() {
		useClientCredentialsAccessToken();
		callAndStopOnFailure(EditPatchPaymentsRequestToSetDifferentCpf.class);
		call(getPatchPaymentsSequence()
			.replace(EnsureResourceResponseCodeWas200.class, condition(EnsureResourceResponseCodeWas422.class))
			.skip(CreateIdempotencyKey.class, "The same idempotency key will be reused"));
		callAndContinueOnFailure(patchPaymentValidator(), Condition.ConditionResult.FAILURE);
		env.mapKey(EnsureErrorResponseCodeFieldWasErroIdempotencia.RESPONSE_ENV_KEY, "resource_endpoint_response_full");
		callAndContinueOnFailure(EnsureErrorResponseCodeFieldWasErroIdempotencia.class, Condition.ConditionResult.FAILURE);
		env.unmapKey(EnsureErrorResponseCodeFieldWasErroIdempotencia.RESPONSE_ENV_KEY);
	}

	private void callPatchAgain() {
		useClientCredentialsAccessToken();
		callAndStopOnFailure(CreatePatchPaymentsRequestFromConsentRequestV2.class);
		call(getPatchPaymentsSequence()
			.skip(CreateIdempotencyKey.class, "The same idempotency key will be reused"));
		callAndContinueOnFailure(patchPaymentValidator(), Condition.ConditionResult.FAILURE);
		callAndContinueOnFailure(EnsurePaymentStatusWasCanc.class, Condition.ConditionResult.FAILURE);
	}

	private ConditionSequence getPatchPaymentsSequence() {
		return new CallPatchPixPaymentsEndpointSequenceV2()
			.skip(SetProtectedResourceUrlToSelfEndpoint.class, "Resource URL has already been set");
	}

	@Override
	public void callPix() {
		super.callPix();
		callAndStopOnFailure(SaveSelfLinkUri.class);
	}

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		callAndStopOnFailure(SetPaymentsDataToBeJsonArray.class);
		super.onConfigure(config, baseUrl);
		callAndStopOnFailure(RemoveIbgeTownCodeFromPaymentRequest.class);
	}

	@Override
	protected Class<? extends Condition> paymentInitiationErrorValidator() {
		return PostPaymentsPixOASValidatorV5.class;
	}

	@Override
	protected Class<? extends Condition> postPaymentConsentValidator() {
		return PostPaymentsConsentOASValidatorV5.class;
	}

	@Override
	protected Class<? extends Condition> postPaymentValidator() {
		return PostPaymentsPixOASValidatorV5.class;
	}

	@Override
	protected Class<? extends Condition> getPaymentConsentValidator() {
		return GetPaymentsConsentOASValidatorV5.class;
	}

	@Override
	protected Class<? extends Condition> getPaymentValidator() {
		return GetPaymentsPixOASValidatorV5.class;
	}

	protected Class<? extends Condition> patchPaymentValidator() {
		return PatchPaymentsPixOASValidatorV5.class;
	}
}
