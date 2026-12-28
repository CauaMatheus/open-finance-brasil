package net.openid.conformance.openbanking_brasil.testmodules.phase3;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.FAPIBrazilSignPaymentInitiationRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas201;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas201Or422;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsNrj.SetConsentIdInPaymentsRequestBody;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureErrorResponse.EnsureErrorResponseCodeFieldWasDetalhePagamentoInvalido;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentStatus.EnsurePaymentStatusWasRjct;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentsRejection.EnsurePaymentRejectionReasonCodeWasDetalhePagamentoInvalido;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.editRequestBody.EditPaymentsRequestBodyToRemoveProxy;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.editRequestBody.EditPaymentsRequestBodyToRemoveQrCode;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.editRequestBody.EditPaymentsRequestBodyToSetInvalidTxIdLength;
import net.openid.conformance.testmodule.TestFailureException;
import org.springframework.http.HttpStatus;

import java.util.Optional;

public abstract class AbstractPaymentsApiAPXXUnhappyPathTestModule extends AbstractPaymentsApiAPXXTestModule {

	@Override
	protected void postAndValidatePayment() {
		executeTestStep("missing qrCode", EditPaymentsRequestBodyToRemoveQrCode.class);
		executeTestStep("missing proxy", EditPaymentsRequestBodyToRemoveProxy.class);
		executeTestStep("with invalid TxId length", EditPaymentsRequestBodyToSetInvalidTxIdLength.class);
	}

	protected void executeTestStep(String headerText, Class<? extends Condition> editPaymentRequestCondition) {
		userAuthorisationCodeAccessToken();
		runInBlock(currentClientString() + String.format("Call pix/payments endpoint %s", headerText), () -> {
			callAndStopOnFailure(SetConsentIdInPaymentsRequestBody.class);
			call(getPixPaymentSequence()
				.insertBefore(FAPIBrazilSignPaymentInitiationRequest.class, condition(editPaymentRequestCondition))
				.replace(EnsureResourceResponseCodeWas201.class, condition(EnsureResourceResponseCodeWas201Or422.class)));
		});
		runInBlock(currentClientString() + "Validate response", this::validatePaymentsResponse);
	}

	@Override
	protected void validatePaymentsResponse() {
		int status = Optional.ofNullable(env.getInteger("resource_endpoint_response_full", "status"))
			.orElseThrow(() -> new TestFailureException(getId(), "Could not find resource_endpoint_response_full"));
		if (status == HttpStatus.CREATED.value()) {
			super.validatePaymentsResponse();
		} else if (status == HttpStatus.UNPROCESSABLE_ENTITY.value()) {
			env.mapKey(EnsureErrorResponseCodeFieldWasDetalhePagamentoInvalido.RESPONSE_ENV_KEY, "resource_endpoint_response_full");
			callAndStopOnFailure(EnsureErrorResponseCodeFieldWasDetalhePagamentoInvalido.class);
			env.unmapKey(EnsureErrorResponseCodeFieldWasDetalhePagamentoInvalido.RESPONSE_ENV_KEY);
		}
	}

	@Override
	protected void validateFinalState() {
		callAndContinueOnFailure(EnsurePaymentStatusWasRjct.class, Condition.ConditionResult.FAILURE);
		callAndContinueOnFailure(EnsurePaymentRejectionReasonCodeWasDetalhePagamentoInvalido.class, Condition.ConditionResult.FAILURE);
	}
}
