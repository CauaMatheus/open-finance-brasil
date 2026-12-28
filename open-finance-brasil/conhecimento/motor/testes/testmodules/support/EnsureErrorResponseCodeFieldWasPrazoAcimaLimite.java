package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.ensureErrorResponse;

import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.enums.PostCreditPortabilityErrorEnumV1;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureErrorResponse.AbstractEnsureErrorResponseCodeFieldWas;

import java.util.List;

public class EnsureErrorResponseCodeFieldWasPrazoAcimaLimite extends AbstractEnsureErrorResponseCodeFieldWas {
	@Override
	protected List<String> getExpectedCodes() {
		return List.of(PostCreditPortabilityErrorEnumV1.PRAZO_ACIMA_LIMITE.toString());
	}
}
