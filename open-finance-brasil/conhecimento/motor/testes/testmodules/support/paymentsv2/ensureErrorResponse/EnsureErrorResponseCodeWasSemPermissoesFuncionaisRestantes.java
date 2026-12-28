package net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureErrorResponse;

import net.openid.conformance.openbanking_brasil.testmodules.support.enums.consentsV3.CreateConsent422ErrorEnumV3;

import java.util.List;

public class EnsureErrorResponseCodeWasSemPermissoesFuncionaisRestantes extends AbstractEnsureErrorResponseCodeFieldWas {

	@Override
	protected List<String> getExpectedCodes() {
		return List.of(CreateConsent422ErrorEnumV3.SEM_PERMISSOES_FUNCIONAIS_RESTANTES.toString());
	}
}
