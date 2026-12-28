package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.payroll.v1.ensureErrorResponse;

import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.payroll.enums.PostPayrollCreditPortabilityErrorEnumV1;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureErrorResponse.AbstractEnsureErrorResponseCodeFieldWas;

import java.util.List;

public class EnsureErrorResponseCodeFieldWasValorDivergente extends AbstractEnsureErrorResponseCodeFieldWas {
	@Override
	protected List<String> getExpectedCodes() {
		return List.of(PostPayrollCreditPortabilityErrorEnumV1.VALOR_DIVERGENTE.toString());
	}
}
