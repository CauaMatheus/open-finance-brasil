package net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability;

public class PreparePortabilityCancellationWithReason extends AbstractPreparePortabilityCancellationWithReason {

	@Override
	protected String getRejectionType() {
		return "CANCELADO_PELO_CLIENTE";
	}
}
