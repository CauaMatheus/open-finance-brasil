package net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.rejectionReason;

import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv3.ensureConsentsRejection.AbstractEnsureConsentsRejectionReasonCodeWasX;
import net.openid.conformance.openbanking_brasil.testmodules.validators.payments.v3.enums.PaymentConsentRejectionReasonEnumV3;

import java.util.List;

public class EnsureConsentsRejectionReasonCodeWasValorAcimaLimite extends AbstractEnsureConsentsRejectionReasonCodeWasX {

	@Override
	protected List<String> getExpectedRejectionCodes() {
		return List.of(PaymentConsentRejectionReasonEnumV3.VALOR_ACIMA_LIMITE.toString());
	}
}