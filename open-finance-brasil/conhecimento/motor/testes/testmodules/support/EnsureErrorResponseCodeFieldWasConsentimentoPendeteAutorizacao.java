package net.openid.conformance.openbanking_brasil.testmodules.support.payments.ensureErrorResponse;

import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureErrorResponse.AbstractEnsureErrorResponseCodeFieldWas;
import net.openid.conformance.openbanking_brasil.testmodules.validators.payments.enums.CreatePaymentErrorEnum;

import java.util.List;

public class EnsureErrorResponseCodeFieldWasConsentimentoPendeteAutorizacao extends AbstractEnsureErrorResponseCodeFieldWas {
	@Override
	protected List<String> getExpectedCodes() {
		return List.of(CreatePaymentErrorEnum.CONSENTIMENTO_PENDENTE_AUTORIZACAO.toString());
	}
}
