package net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.rejectionReason;

import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv3.ensureConsentsRejection.AbstractEnsureConsentsRejectionReasonCodeWasX;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.enums.PaymentConsentRejectionReasonEnumV5;

import java.util.List;

public class EnsurePaymentConsentRejectionReasonCodeWasAutenticacaoDivergente extends AbstractEnsureConsentsRejectionReasonCodeWasX {

	@Override
	protected List<String> getExpectedRejectionCodes() {
		return List.of(PaymentConsentRejectionReasonEnumV5.AUTENTICACAO_DIVERGENTE.toString());
	}
}
