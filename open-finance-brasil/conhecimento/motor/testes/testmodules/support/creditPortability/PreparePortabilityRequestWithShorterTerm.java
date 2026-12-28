package net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability;

public class PreparePortabilityRequestWithShorterTerm extends AbstractPreparePortabilityRequestV1 {

	@Override
	protected Integer setProposedTotalNumberOfInstalments(Integer originalValue) {
		return originalValue - 1;
	}
}
