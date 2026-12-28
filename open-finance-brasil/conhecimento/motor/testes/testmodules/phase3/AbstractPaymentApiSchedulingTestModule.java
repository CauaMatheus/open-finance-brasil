package net.openid.conformance.openbanking_brasil.testmodules.phase3;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.AddClientAssertionToRequest;
import net.openid.conformance.condition.client.AddClientIdToRequest;
import net.openid.conformance.condition.client.AddFAPIInteractionIdToResourceEndpointRequest;
import net.openid.conformance.condition.client.CallProtectedResource;
import net.openid.conformance.condition.client.CallTokenEndpointAndReturnFullResponse;
import net.openid.conformance.condition.client.CheckIfTokenEndpointResponseError;
import net.openid.conformance.condition.client.CheckTokenEndpointHttpStatus200;
import net.openid.conformance.condition.client.CreateClientAuthenticationAssertionClaims;
import net.openid.conformance.condition.client.CreateRandomFAPIInteractionId;
import net.openid.conformance.condition.client.CreateTokenEndpointRequestForClientCredentialsGrant;
import net.openid.conformance.condition.client.EnsureMatchingFAPIInteractionId;
import net.openid.conformance.condition.client.ExtractAccessTokenFromTokenResponse;
import net.openid.conformance.condition.client.SetPaymentsScopeOnTokenEndpointRequest;
import net.openid.conformance.condition.client.SignClientAuthenticationAssertion;
import net.openid.conformance.openbanking_brasil.testmodules.support.ChuckWarning;
import net.openid.conformance.openbanking_brasil.testmodules.support.ClearContentTypeHeaderForResourceEndpointRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.ClearRequestObjectFromEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.SaveAccessToken;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetResourceMethodToGet;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas200;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.AddJWTAcceptHeaderRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.RemovePaymentConsentDate;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentConsentStatus.EnsurePaymentConsentStatusWasConsumed;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentStatus.EnsurePaymentStatusWasSchd;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.paymentCheckPollStatus.CheckPaymentPollStatusRcvdOrAccpOrPdngV2;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.AddMapFromPaymentIdToEndToEndId;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.ExtractFiveLastPaymentIds;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.ExtractPaymentIdFromLastPayment;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.PrepareToFetchNextPayment;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.PrepareToFetchPayment;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.SetPaymentsDataToBeJsonArray;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.AbstractSchedulePayment;
import net.openid.conformance.openbanking_brasil.testmodules.support.warningMessages.TestTimedOut;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.OIDFJSON;

public abstract class AbstractPaymentApiSchedulingTestModule extends AbstractOBBrasilPaymentFunctionalTestModule {

	protected abstract AbstractSchedulePayment schedulingCondition();

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		callAndStopOnFailure(SetPaymentsDataToBeJsonArray.class);
		callAndStopOnFailure(RemovePaymentConsentDate.class);
		callAndStopOnFailure(schedulingCondition().getClass());
		super.onConfigure(config, baseUrl);
	}

	@Override
	protected Class<? extends Condition> getPaymentPollStatusCondition() {
		return CheckPaymentPollStatusRcvdOrAccpOrPdngV2.class;
	}

	@Override
	protected void validateFinalState() {
		callAndContinueOnFailure(EnsurePaymentStatusWasSchd.class, Condition.ConditionResult.FAILURE);
	}

	@Override
	protected void validateResponse() {
		callAndStopOnFailure(ExtractPaymentIdFromLastPayment.class);
		extractNPaymentIds();
		callAndStopOnFailure(AddMapFromPaymentIdToEndToEndId.class);
		super.validateResponse();
		runInBlock("Validate that all the remaining payments are SCHD", this::validateAllPayments);
		fetchConsentToCheckStatus("CONSUMED", new EnsurePaymentConsentStatusWasConsumed());
	}

	@Override
	protected ConditionSequence getRepeatSequence() {
		return sequenceOf(
			condition(ClearRequestObjectFromEnvironment.class),
			condition(PrepareToFetchPayment.class),
			condition(SetResourceMethodToGet.class),
			condition(ClearContentTypeHeaderForResourceEndpointRequest.class),
			condition(CreateRandomFAPIInteractionId.class),
			condition(AddFAPIInteractionIdToResourceEndpointRequest.class),
			condition(AddJWTAcceptHeaderRequest.class),
			condition(CallProtectedResource.class),
			condition(EnsureResourceResponseCodeWas200.class),
			condition(EnsureMatchingFAPIInteractionId.class),
			condition(getPaymentPollStatusCondition())
		);
	}

	protected ConditionSequence getPaymentsValidationRepeatSequence() {
		return sequenceOf(
			condition(ClearRequestObjectFromEnvironment.class),
			condition(PrepareToFetchNextPayment.class),
			condition(SetResourceMethodToGet.class),
			condition(ClearContentTypeHeaderForResourceEndpointRequest.class),
			condition(CreateRandomFAPIInteractionId.class),
			condition(AddFAPIInteractionIdToResourceEndpointRequest.class),
			condition(AddJWTAcceptHeaderRequest.class),
			condition(CallProtectedResource.class),
			condition(EnsureResourceResponseCodeWas200.class),
			condition(EnsureMatchingFAPIInteractionId.class),
			condition(EnsurePaymentStatusWasSchd.class),
			condition(getPaymentValidator())
		);
	}

	protected void validateAllPayments() {
		pollRemainingPayments();
		repeatSequence(this::getPaymentsValidationRepeatSequence)
			.untilTrue("no_more_payments")
			.trailingPause(5)
			.times(50)
			.onTimeout(sequenceOf(
				condition(TestTimedOut.class),
				condition(ChuckWarning.class)))
			.run();
	}

	protected void pollRemainingPayments() {
		String lastPaymentId = env.getString("payment_id");
		for (JsonElement element : env.getObject("payment_ids").getAsJsonArray("paymentIds")) {
			String paymentId = OIDFJSON.getString(element);
			if (!paymentId.equals(lastPaymentId)) {
				runInBlock(String.format("Poll the GET Payments endpoint for payment %s", paymentId), () -> {
					env.putString("payment_id", paymentId);
					runRepeatSequence();
				});
			}
		}
		env.putString("payment_id", lastPaymentId);
	}

	@Override
	protected void runRepeatSequence() {
		repeatSequence(this::getRepeatSequence)
			.untilTrue("payment_proxy_check_for_reject")
			.trailingPause(30)
			.times(20)
			.validationSequence(this::getPaymentValidationSequence)
			.onTimeout(sequenceOf(
				condition(TestTimedOut.class),
				condition(ChuckWarning.class)))
			.run();
	}

	@Override
	protected void updatePaymentConsent() {}

	protected void extractNPaymentIds() {
		callAndStopOnFailure(ExtractFiveLastPaymentIds.class);
	}

	protected ConditionSequence callTokenEndpointShortVersion() {
		return sequenceOf(
			condition(CreateTokenEndpointRequestForClientCredentialsGrant.class),
			condition(SetPaymentsScopeOnTokenEndpointRequest.class),
			exec().mapKey("request_form_parameters", "token_endpoint_request_form_parameters"),
			condition(AddClientIdToRequest.class),
			condition(CreateClientAuthenticationAssertionClaims.class).dontStopOnFailure(),
			condition(SignClientAuthenticationAssertion.class).dontStopOnFailure(),
			condition(AddClientAssertionToRequest.class).dontStopOnFailure(),
			exec().unmapKey("request_form_parameters"),
			condition(CallTokenEndpointAndReturnFullResponse.class),
			condition(CheckTokenEndpointHttpStatus200.class),
			condition(CheckIfTokenEndpointResponseError.class),
			condition(ExtractAccessTokenFromTokenResponse.class),
			condition(SaveAccessToken.class)
		);
	}
}
