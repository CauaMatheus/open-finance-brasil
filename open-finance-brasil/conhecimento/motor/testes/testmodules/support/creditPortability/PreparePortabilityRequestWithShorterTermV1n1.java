package net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability;

public class PreparePortabilityRequestWithShorterTermV1n1 extends AbstractPreparePortabilityRequest {

	@Override
	protected Integer setProposedTotalNumberOfInstalments(Integer originalValue) {
		return originalValue - 1;
	}
}