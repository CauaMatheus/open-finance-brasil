package net.openid.conformance.openbanking_brasil.testmodules.phase3;


import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.AddFAPIAuthDateToResourceEndpointRequest;
import net.openid.conformance.condition.client.AddFAPIInteractionIdToResourceEndpointRequest;
import net.openid.conformance.condition.client.CreateEmptyResourceEndpointRequestHeaders;
import net.openid.conformance.condition.client.CreateRandomFAPIInteractionId;
import net.openid.conformance.condition.client.EnsureContentTypeApplicationJwt;
import net.openid.conformance.condition.client.EnsureMatchingFAPIInteractionId;
import net.openid.conformance.condition.client.ExtractSignedJwtFromResourceResponse;
import net.openid.conformance.condition.client.FAPIBrazilValidateResourceResponseSigningAlg;
import net.openid.conformance.condition.client.FAPIBrazilValidateResourceResponseTyp;
import net.openid.conformance.openbanking_brasil.condition.CachedFetchServerKeys;
import net.openid.conformance.condition.client.ValidateResourceResponseJwtClaims;
import net.openid.conformance.condition.client.ValidateResourceResponseSignature;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddJWTAcceptHeader;
import net.openid.conformance.openbanking_brasil.testmodules.support.ExpectJWTResponse;
import net.openid.conformance.openbanking_brasil.testmodules.support.FAPIBrazilCallPaymentConsentEndpointWithBearerTokenAnyMethod;
import net.openid.conformance.openbanking_brasil.testmodules.support.FAPIBrazilCallPaymentConsentEndpointWithBearerTokenAnyMethodAllowEmptyResponse;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.CallPatchAutomaticPaymentsConsentsEndpointSequence;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.CreatePatchRecurringPaymentsConsentsForRejectionRequestBody;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.checkCurrentTime.CheckCurrentTimeAfter10PM;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureConsentResponseCodeWas200;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureConsentResponseCodeWas202;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.AddMapFromPaymentIdToEndToEndId;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.CreatePatchConsentsRequestPayload;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.ExtractPaymentIdFromLastPayment;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.PrepareToPatchConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.AbstractSchedulePayment;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.daily.Schedule5DailyPaymentsStarting1DayInTheFuture;
import net.openid.conformance.openbanking_brasil.testmodules.support.ChuckWarning;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.AddAdditionalInformationToSchedule;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.AddStartAndEndDateQueryParams;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.CheckConsentsPaymentsPollMoreThanOneSchd;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.EnsureAllPaymentsAreScheduled;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.EnsureFirstPaymentScheduledAndRestCancelled;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.PrepareToFetchConsentsPixPayments;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.PrepareToPatchConsentPaymentsRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.RemoveIbgeTownCodeFromPaymentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.AddRecurrentScheduledPurposeToConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.warningMessages.TestTimedOut;
import net.openid.conformance.sequence.ConditionSequence;

public abstract class AbstractPaymentsApiConsentBulkCancelNegativeTimezoneTestModule extends AbstractPaymentApiSchedulingTestModule {

	@Override
	protected AbstractSchedulePayment schedulingCondition() {
		return new Schedule5DailyPaymentsStarting1DayInTheFuture();
	}

	@Override
	protected void configureDictInfo() {
		callAndStopOnFailure(AddAdditionalInformationToSchedule.class);
		callAndStopOnFailure(AddRecurrentScheduledPurposeToConsentRequest.class);
		callAndStopOnFailure(RemoveIbgeTownCodeFromPaymentRequest.class);
	}

	@Override
	protected void validateResponse() {
		callAndStopOnFailure(ExtractPaymentIdFromLastPayment.class);
		extractNPaymentIds();
		callAndStopOnFailure(AddMapFromPaymentIdToEndToEndId.class);
		call(postPaymentValidationSequence());
		runRepeatSequence();
		validateFinalState();
		runInBlock("Validate that all payments are SCHD", this::validateAllPayments);

		runInBlock("Call PATCH consents endpoint", () -> {
			call(getCreateConsentsPatchRequestSequence());
			call(getCallPatchConsentsConditionSequence());
		});

		runInBlock("Poll GET /consents/{consentId}/pix/payments while more than one payment is SCHD (up to 5 minutes)",
			this::pollConsentsPaymentsUntilOneSchd);

		runInBlock("Validate that D+1 payment is still SCHD and the others are CANC", () -> {
			validateAllPayments(false);
		});

		runInBlock("Checking timezone scenario: current time is after 22:00 (UTC-3)", () -> {
			callAndStopOnFailure(CheckCurrentTimeAfter10PM.class);
		});
	}

	protected ConditionSequence getPaymentsValidationSequence() {
		return sequenceOf(
			condition(PrepareToFetchConsentsPixPayments.class),
			exec().putInteger("start_date_days", 1),
			exec().putInteger("end_date_days", 5),
			condition(AddStartAndEndDateQueryParams.class),
			condition(CreateEmptyResourceEndpointRequestHeaders.class),
			condition(CreateRandomFAPIInteractionId.class),
			condition(AddFAPIInteractionIdToResourceEndpointRequest.class),
			condition(AddFAPIAuthDateToResourceEndpointRequest.class),
			condition(AddJWTAcceptHeader.class),
			condition(ExpectJWTResponse.class),
			condition(FAPIBrazilCallPaymentConsentEndpointWithBearerTokenAnyMethod.class),
			condition(EnsureConsentResponseCodeWas200.class).onFail(Condition.ConditionResult.FAILURE).dontStopOnFailure(),
			condition(getConsentsPaymentsValidator()).onFail(Condition.ConditionResult.FAILURE).dontStopOnFailure(),
			condition(EnsureAllPaymentsAreScheduled.class).onFail(Condition.ConditionResult.FAILURE).dontStopOnFailure(),
			condition(EnsureMatchingFAPIInteractionId.class).onFail(Condition.ConditionResult.FAILURE).dontStopOnFailure()
		);
	}

	@Override
	protected void validateAllPayments() {
		validateAllPayments(true);
	}

	protected void validateAllPayments(Boolean areAllSchd) {
		if(areAllSchd){
			pollRemainingPayments();
			call(getPaymentsValidationSequence());
		}else{
			call(getPaymentsValidationSequence().replace(EnsureAllPaymentsAreScheduled.class, condition(EnsureFirstPaymentScheduledAndRestCancelled.class)));
		}
	}

	protected ConditionSequence getCallPatchConsentsConditionSequence() {
		String skipMessage = "No need to check";
		return new CallPatchAutomaticPaymentsConsentsEndpointSequence()
			.skip(CreatePatchRecurringPaymentsConsentsForRejectionRequestBody.class, "The patch payload was already created")
			.replace(PrepareToPatchConsentRequest.class, condition(PrepareToPatchConsentPaymentsRequest.class))
			.replace(FAPIBrazilCallPaymentConsentEndpointWithBearerTokenAnyMethod.class,
				condition(FAPIBrazilCallPaymentConsentEndpointWithBearerTokenAnyMethodAllowEmptyResponse.class))
			.replace(EnsureConsentResponseCodeWas200.class, condition(EnsureConsentResponseCodeWas202.class))
			.skip(EnsureContentTypeApplicationJwt.class, skipMessage)
			.skip(ExtractSignedJwtFromResourceResponse.class, skipMessage)
			.skip(FAPIBrazilValidateResourceResponseSigningAlg.class, skipMessage)
			.skip(FAPIBrazilValidateResourceResponseTyp.class, skipMessage)
			.skip(CachedFetchServerKeys.class, skipMessage)
			.skip(ValidateResourceResponseSignature.class, skipMessage)
			.skip(ValidateResourceResponseJwtClaims.class, skipMessage);
	}

	protected ConditionSequence getCreateConsentsPatchRequestSequence() {
		return sequenceOf(
			condition(CreatePatchConsentsRequestPayload.class)
		);
	}

	protected void pollConsentsPaymentsUntilOneSchd() {
		repeatSequence(this::getConsentsPaymentsPollSequence)
			.untilTrue("payment_proxy_check_for_reject")
			.trailingPause(15)
			.times(20)
			.onTimeout(sequenceOf(
				condition(TestTimedOut.class),
				condition(ChuckWarning.class)))
			.run();
	}

	protected ConditionSequence getConsentsPaymentsPollSequence() {
		return sequenceOf(
			condition(PrepareToFetchConsentsPixPayments.class),
			exec().putInteger("start_date_days", 1),
			exec().putInteger("end_date_days", 5),
			condition(AddStartAndEndDateQueryParams.class),
			condition(CreateEmptyResourceEndpointRequestHeaders.class),
			condition(CreateRandomFAPIInteractionId.class),
			condition(AddFAPIInteractionIdToResourceEndpointRequest.class),
			condition(AddFAPIAuthDateToResourceEndpointRequest.class),
			condition(AddJWTAcceptHeader.class),
			condition(ExpectJWTResponse.class),
			condition(FAPIBrazilCallPaymentConsentEndpointWithBearerTokenAnyMethod.class),
			condition(CheckConsentsPaymentsPollMoreThanOneSchd.class)
		);
	}


	protected abstract Class<? extends Condition> getConsentsPaymentsValidator();
}
