package net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability;

public class PreparePortabilityCancellationWithReasonSaldoDevedor extends AbstractPreparePortabilityCancellationWithReason {

	@Override
	protected String getRejectionType() {
		return "SALDO_DEVEDOR_ATUALIZADO_SUBSTANCIALMENTE_DIVERGENTE";
	}
}
