package net.openid.conformance.openbanking_brasil.testmodules.phase3.v5;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.FAPIBrazilCreatePaymentConsentRequest;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.AbstractPaymentsApiPixSchedulingDatesUnhappyTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.EnsurePixScheduleDateIsInPast;
import net.openid.conformance.openbanking_brasil.testmodules.support.EnsurePixScheduleDateIsTooFarInFuture;
import net.openid.conformance.openbanking_brasil.testmodules.support.PrepareToPostConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.EnsurePaymentDateIsTomorrow;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.EnsureScheduledPaymentDateIsToday;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.EnsureScheduledPaymentDateIsTomorrow;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.RemovePaymentDateFromConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureErrorResponse.EnsureErrorResponseCodeFieldWasDataPagamentoInvalida;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureErrorResponse.EnsureErrorResponseCodeFieldWasParametroNaoInformado;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.AddAdditionalInformationToSchedule;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.AddImmediatePurposeToConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.AddSingleScheduledPurposeToConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.PaymentConsentErrorTestingSequence;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "payments_api_pixscheduling-dates-unhappy_test-module_v5",
	displayName = "5 Negative Test Scenarios that change the payment date and schedule.single.date fields and expect errors on the POST Consents request",
	summary = """
		5 Negative Test Scenarios that change the payment date and schedule.single.date fields and expect errors on the POST Consents request

		- Attempts to create a payment consent scheduled with the date element present together with schedule.single.date, and expects a 422 response with the error DATA_PAGAMENTO_INVALIDA
		- Create consent with request payload with both the date and the schedule.single.date fields
		- Call the POST Consents endpoints
		- Expects 422 with error DATA_PAGAMENTO_INVALIDA - Validate Error response
		- Attempts to create a payment consent scheduled for today, and expects a 422 response with the error DATA_PAGAMENTO_INVALIDA
		- Create consent with request payload set with schedule.single.date field defined as today
		- Call the POST Consents endpoints
		- Expects 422 with error DATA_PAGAMENTO_INVALIDA - Validate Error response
		- Attempts to create a payment consent scheduled for a day in the past, with a payment date of yesterday, and expects a 422 response with the error DATA_PAGAMENTO_INVALIDA
		- Create consent with request payload set with schedule.single.date field defined as yesterday D-1
		- Call the POST Consents endpoints
		- Expects 422 with error DATA_PAGAMENTO_INVALIDA - Validate Error response
		- Attempts to create a payment consent scheduled for a day too far in the future, with a payment date of today + 740 days, and expects a 422 response with the error DATA_PAGAMENTO_INVALIDA
		- Create consent with request payload set with schedule.single.date field defined as today D+740
		- Call the POST Consents endpoints
		- Expects 422 with error DATA_PAGAMENTO_INVALIDA - Validate Error response
		- Attempts to create a payment consent wihtout the date or date scheduled fields, both which are optional, expecting error PARAMETRO_NAO_INFORMADO
		- Create consent with request payload set without the date field provided
		- Call the POST Consents endpoints
		- Expects 422 with error PARAMETRO_NAO_INFORMADO - Validate Error response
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
public class PaymentsApiPixSchedulingDatesUnhappyTestModuleV5 extends AbstractPaymentsApiPixSchedulingDatesUnhappyTestModule {

	@Override
	protected Class<? extends Condition> paymentConsentErrorValidator() {
		return PostPaymentsConsentOASValidatorV5.class;
	}

	@Override
	protected void runTests() {
		// Test 1: Both date AND schedule.single.date - needs SINGLE_SCHEDULED purpose and additionalInformation
		runInBlock("[1] Create consent with request payload with both the date and the schedule.single.date fields", () -> {
			saveBrazilPaymentConsent();
			ConditionSequence consentCreationSeq = consentCreationConditionSequence();
			consentCreationSeq.insertAfter(FAPIBrazilCreatePaymentConsentRequest.class,
				sequenceOf(
					condition(EnsurePaymentDateIsTomorrow.class),
					condition(EnsureScheduledPaymentDateIsTomorrow.class),
					condition(AddAdditionalInformationToSchedule.class),
					condition(AddSingleScheduledPurposeToConsentRequest.class)));

			call(consentCreationSeq);
			validateResponse(EnsureErrorResponseCodeFieldWasDataPagamentoInvalida.class);
		});

		// Test 2: schedule.single.date = today - needs SINGLE_SCHEDULED purpose and additionalInformation
		runInBlock("[2] Create consent with request payload set with schedule.single.date field defined as today", () -> {
			restoreBrazilPaymentConsent();
			ConditionSequence consentCreationSeq = consentCreationConditionSequence();
			consentCreationSeq.insertAfter(FAPIBrazilCreatePaymentConsentRequest.class,
				sequenceOf(
					condition(EnsureScheduledPaymentDateIsToday.class),
					condition(AddAdditionalInformationToSchedule.class),
					condition(AddSingleScheduledPurposeToConsentRequest.class),
					condition(RemovePaymentDateFromConsentRequest.class)));

			call(consentCreationSeq);
			validateResponse(EnsureErrorResponseCodeFieldWasDataPagamentoInvalida.class);
		});

		// Test 3: schedule.single.date = yesterday - needs SINGLE_SCHEDULED purpose and additionalInformation
		runInBlock("[3] Create consent with request payload set with schedule.single.date field defined as yesterday D-1", () -> {
			restoreBrazilPaymentConsent();
			ConditionSequence consentCreationSeq = consentCreationConditionSequence();
			consentCreationSeq.insertAfter(FAPIBrazilCreatePaymentConsentRequest.class,
				sequenceOf(
					condition(EnsurePixScheduleDateIsInPast.class),
					condition(AddAdditionalInformationToSchedule.class),
					condition(AddSingleScheduledPurposeToConsentRequest.class),
					condition(RemovePaymentDateFromConsentRequest.class)));

			call(consentCreationSeq);
			validateResponse(EnsureErrorResponseCodeFieldWasDataPagamentoInvalida.class);
		});

		// Test 4: schedule.single.date = D+740 - needs SINGLE_SCHEDULED purpose and additionalInformation
		runInBlock("[4] Create consent with request payload set with schedule.single.date field defined as yesterday D+740", () -> {
			restoreBrazilPaymentConsent();
			ConditionSequence consentCreationSeq = consentCreationConditionSequence();
			consentCreationSeq.insertAfter(FAPIBrazilCreatePaymentConsentRequest.class,
				sequenceOf(
					condition(EnsurePixScheduleDateIsTooFarInFuture.class),
					condition(AddAdditionalInformationToSchedule.class),
					condition(AddSingleScheduledPurposeToConsentRequest.class),
					condition(RemovePaymentDateFromConsentRequest.class)));

			call(consentCreationSeq);
			validateResponse(EnsureErrorResponseCodeFieldWasDataPagamentoInvalida.class);
		});

		// Test 5: No date or schedule - needs IMMEDIATE purpose
		runInBlock("[5] Create consent with request payload set without the date field provided", () -> {
			restoreBrazilPaymentConsent();
			ConditionSequence consentCreationSeq = consentCreationConditionSequence();
			consentCreationSeq.insertAfter(FAPIBrazilCreatePaymentConsentRequest.class,
				sequenceOf(
					condition(AddImmediatePurposeToConsentRequest.class),
					condition(RemovePaymentDateFromConsentRequest.class)));

			call(consentCreationSeq);
			validateResponse(EnsureErrorResponseCodeFieldWasParametroNaoInformado.class);
		});
	}

	private ConditionSequence consentCreationConditionSequence() {
		return sequenceOf(
			condition(PrepareToPostConsentRequest.class),
			condition(FAPIBrazilCreatePaymentConsentRequest.class),
			sequence(PaymentConsentErrorTestingSequence.class)
		);
	}

	private void validateResponse(Class<? extends Condition> ensureErrorResponse) {
		callAndContinueOnFailure(ensureErrorResponse, Condition.ConditionResult.FAILURE);
		callAndContinueOnFailure(paymentConsentErrorValidator(), Condition.ConditionResult.FAILURE);
	}
}
