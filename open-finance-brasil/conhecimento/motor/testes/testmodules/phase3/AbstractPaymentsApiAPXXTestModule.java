package net.openid.conformance.openbanking_brasil.testmodules.phase3;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.AddIdempotencyKeyHeader;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.abstractModule.AbstractEnrollmentsApiPaymentsCoreTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.AbstractPaymentLocalInstrumentCondtion;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddPaymentConsentRequestBodyToConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.AbstractPixLocalInstrumentCondition;
import net.openid.conformance.openbanking_brasil.testmodules.support.SaveAccessToken;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.ExtractFidoRegistrationOptionsChallenge;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.ExtractUserIdFromFidoRegistrationOptionsResponse;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.addNfcHeader.AddNfcHeaderAsTrue;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.ensureEnrollmentStatusWas.AbstractEnsureEnrollmentStatusWas;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.ensureEnrollmentStatusWas.EnsureEnrollmentStatusWasAwaitingRiskSignals;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas200;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.RemoveIbgeTownCodeFromPaymentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.AddImmediatePurposeToConsentRequest;
import net.openid.conformance.sequence.ConditionSequence;

public abstract class AbstractPaymentsApiAPXXTestModule extends AbstractEnrollmentsApiPaymentsCoreTestModule {

	// These modules ask the participant for resource.paymentAmount, so keep the configured value instead of the
	// enrollments default of 1 BRL.
	@Override
	protected Class<? extends Condition> addPaymentConsentRequestBodyToConfig() {
		return AddPaymentConsentRequestBodyToConfig.class;
	}

	@Override
	protected void postAndValidateEnrollments() {
		createPostEnrollments();
		callAndStopOnFailure(SaveAccessToken.class);
		runInBlock("Validate enrollments response", () -> {
			callAndContinueOnFailure(EnsureEnrollmentStatusWasAwaitingRiskSignals.class, Condition.ConditionResult.FAILURE);
		});
	}

	@Override
	protected void getAndValidateEnrollmentsStatus(AbstractEnsureEnrollmentStatusWas ensureEnrollmentStatusWas, String statusName) {
		runInBlock("Get enrollment - Expects 200 " + statusName, () -> {
			fetchEnrollmentToCheckStatus(ensureEnrollmentStatusWas);
			callAndContinueOnFailure(EnsureResourceResponseCodeWas200.class, Condition.ConditionResult.FAILURE);
		});
	}

	@Override
	protected void postAndValidateFidoRegistrationOptions() {
		userAuthorisationCodeAccessToken();
		runInBlock("Post fido-registration-options - Expects 201", () -> {
			call(createPostFidoRegistrationOptionsSteps());
		});
		runInBlock("Extract fido-registration-options response", () -> {
			callAndStopOnFailure(ExtractFidoRegistrationOptionsChallenge.class);
			callAndStopOnFailure(ExtractUserIdFromFidoRegistrationOptionsResponse.class);
		});
	}

	@Override
	protected void postAndValidateSignOptions() {
		runInBlock("Post fido-sign-options - Expects 201", () -> {
			call(createPostSignOptionsSteps());
		});
		runInBlock("Extract fido-sign-options response", () -> {
			callAndStopOnFailure(ExtractFidoRegistrationOptionsChallenge.class);
		});
	}

	@Override
	protected Class<? extends Condition> postFidoRegistrationOptionsValidator() {
		return null;
	}

	@Override
	protected Class<? extends Condition> postFidoSignOptionsValidator() {
		return null;
	}

	@Override
	protected Class<? extends Condition> postEnrollmentsValidator() {
		return null;
	}

	@Override
	protected Class<? extends Condition> getEnrollmentsValidator() {
		return null;
	}

	@Override
	protected void executeFurtherSteps() {
	}

	@Override
	protected void configureDictInfo() {
		callAndStopOnFailure(RemoveIbgeTownCodeFromPaymentRequest.class);
		callAndStopOnFailure(AddImmediatePurposeToConsentRequest.class);
		callAndStopOnFailure(consentLocalInstrumentCondition().getClass());
		callAndStopOnFailure(paymentLocalInstrumentCondition().getClass());
		configureQrCodeSpecificFields();
	}

	@Override
	protected ConditionSequence createConsentsAuthoriseSteps() {
		return super.createConsentsAuthoriseSteps()
			.insertAfter(AddIdempotencyKeyHeader.class, condition(AddNfcHeaderAsTrue.class));
	}

	protected abstract AbstractPaymentLocalInstrumentCondtion consentLocalInstrumentCondition();

	protected abstract AbstractPixLocalInstrumentCondition paymentLocalInstrumentCondition();

	protected abstract void configureQrCodeSpecificFields();
}
