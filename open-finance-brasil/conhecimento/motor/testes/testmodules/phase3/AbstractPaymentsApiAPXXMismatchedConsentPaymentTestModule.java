package net.openid.conformance.openbanking_brasil.testmodules.phase3;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.FAPIBrazilSignPaymentInitiationRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas201;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas201Or422;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureErrorResponse.EnsureErrorResponseCodeFieldWasPagamentoDivergenteConsentimento;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentStatus.EnsurePaymentStatusWasRjct;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv3.ensurePaymentsRejection.EnsurePaymentRejectionReasonCodeWasPagamentoDivergenteConsentimento;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.editRequestBody.EditPaymentsRequestBodyToReplaceLocalInstrumentForNonNfcVersion;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.TestFailureException;
import org.springframework.http.HttpStatus;

import java.util.Optional;

public abstract class AbstractPaymentsApiAPXXMismatchedConsentPaymentTestModule extends AbstractPaymentsApiAPXXTestModule {

	@Override
	protected ConditionSequence getPixPaymentSequence() {
		return super.getPixPaymentSequence()
			.insertBefore(FAPIBrazilSignPaymentInitiationRequest.class, condition(EditPaymentsRequestBodyToReplaceLocalInstrumentForNonNfcVersion.class))
			.replace(EnsureResourceResponseCodeWas201.class, condition(EnsureResourceResponseCodeWas201Or422.class));
	}

	@Override
	protected void validatePaymentsResponse() {
		int status = Optional.ofNullable(env.getInteger("resource_endpoint_response_full", "status"))
			.orElseThrow(() -> new TestFailureException(getId(), "Could not find resource_endpoint_response_full"));
		if (status == HttpStatus.CREATED.value()) {
			super.validatePaymentsResponse();
		} else if (status == HttpStatus.UNPROCESSABLE_ENTITY.value()) {
			env.mapKey(EnsureErrorResponseCodeFieldWasPagamentoDivergenteConsentimento.RESPONSE_ENV_KEY, "resource_endpoint_response_full");
			callAndStopOnFailure(EnsureErrorResponseCodeFieldWasPagamentoDivergenteConsentimento.class);
			env.unmapKey(EnsureErrorResponseCodeFieldWasPagamentoDivergenteConsentimento.RESPONSE_ENV_KEY);
		}
	}

	@Override
	protected void validateFinalState() {
		callAndContinueOnFailure(EnsurePaymentStatusWasRjct.class, Condition.ConditionResult.FAILURE);
		callAndContinueOnFailure(EnsurePaymentRejectionReasonCodeWasPagamentoDivergenteConsentimento.class, Condition.ConditionResult.FAILURE);
	}
}
