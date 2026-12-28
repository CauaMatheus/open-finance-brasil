package net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentsRejection;

import net.openid.conformance.openbanking_brasil.testmodules.validators.payments.enums.PaymentRejectionReasonEnum;

import java.util.List;

public class EnsurePaymentRejectionReasonCodeWasValorAcimaLimite extends AbstractEnsurePaymentRejectionReasonCodeWasX {

	@Override
	protected List<String> getExpectedRejectionCodes() {
		return List.of(PaymentRejectionReasonEnum.VALOR_ACIMA_LIMITE.toString());
	}
}
