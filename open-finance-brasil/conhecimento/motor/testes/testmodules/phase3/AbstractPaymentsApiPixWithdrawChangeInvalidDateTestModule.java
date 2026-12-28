package net.openid.conformance.openbanking_brasil.testmodules.phase3;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.FAPIBrazilCreatePaymentConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.AbstractClientCredentialsGrantFunctionalTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddPaymentConsentRequestBodyToConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.ObtainPaymentsAccessTokenWithClientCredentials;
import net.openid.conformance.openbanking_brasil.testmodules.support.PrepareToPostConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.EnsurePaymentDateIsTomorrow;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.InjectQresPaymentConsentIntoConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.ValidateQresConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureErrorResponse.EnsureErrorResponseCodeFieldWasDataPagamentoInvalida;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.AddWithdrawPurposeToConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.PaymentConsentErrorTestingSequence;
import net.openid.conformance.sequence.ConditionSequence;

public abstract class AbstractPaymentsApiPixWithdrawChangeInvalidDateTestModule extends AbstractClientCredentialsGrantFunctionalTestModule {

	protected abstract Class<? extends Condition> paymentConsentErrorValidator();

	@Override
	protected void preConfigure(JsonObject config, String baseUrl, String externalUrlOverride) {
		callAndStopOnFailure(AddPaymentConsentRequestBodyToConfig.class);
	}

	@Override
	protected void postConfigure(JsonObject config, String baseUrl, String externalUrlOverride) {
		callAndStopOnFailure(ValidateQresConfig.class);
		callAndStopOnFailure(InjectQresPaymentConsentIntoConfig.class);
	}

	@Override
	protected ConditionSequence createGetAccessTokenWithClientCredentialsSequence(Class<? extends ConditionSequence> clientAuthSequence) {
		return new ObtainPaymentsAccessTokenWithClientCredentials(clientAuthSequence);
	}

	@Override
	protected void runTests() {
		runInBlock("Create consent for withdraw with date D+1", () -> {
			ConditionSequence consentCreationSeq = sequenceOf(
				condition(PrepareToPostConsentRequest.class),
				condition(FAPIBrazilCreatePaymentConsentRequest.class),
				sequence(PaymentConsentErrorTestingSequence.class)
			);

			consentCreationSeq.insertAfter(FAPIBrazilCreatePaymentConsentRequest.class,
				sequenceOf(
					condition(EnsurePaymentDateIsTomorrow.class),
					condition(AddWithdrawPurposeToConsentRequest.class)));

			call(consentCreationSeq);

			callAndContinueOnFailure(EnsureErrorResponseCodeFieldWasDataPagamentoInvalida.class, Condition.ConditionResult.FAILURE);
			callAndContinueOnFailure(paymentConsentErrorValidator(), Condition.ConditionResult.FAILURE);
		});
	}
}
