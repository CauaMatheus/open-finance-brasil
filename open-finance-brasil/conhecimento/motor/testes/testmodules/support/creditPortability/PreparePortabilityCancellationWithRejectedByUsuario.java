package net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability;

public class PreparePortabilityCancellationWithRejectedByUsuario extends AbstractPreparePortabilityCancellationWithReason {

	@Override
	protected String getRejectedBy() {
		return "USUARIO";
	}
}
