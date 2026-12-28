package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.ensureErrorResponse;

import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.enums.PostCreditPortabilityErrorEnumV1;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureErrorResponse.AbstractEnsureErrorResponseCodeFieldWas;

import java.util.List;

public class EnsureErrorResponseCodeFieldWasSemEvidenciaAssinatura extends AbstractEnsureErrorResponseCodeFieldWas {
	@Override
	protected List<String> getExpectedCodes() {
		return List.of(PostCreditPortabilityErrorEnumV1.SEM_EVIDENCIA_ASSINATURA.toString());
	}
}
