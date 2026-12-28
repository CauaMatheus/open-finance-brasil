package net.openid.conformance.openbanking_brasil.testmodules.support;

public class CheckOffersOptimisedJourney extends AbstractProductOfferedGate {

	public static final String CONFIG_FIELD = "resource.offersOptimisedJourney";
	public static final String FIELD_LABEL = "Consents - Offers Optimised Journey";

	@Override
	protected String getConfigField() {
		return CONFIG_FIELD;
	}

	@Override
	protected String getFieldLabel() {
		return FIELD_LABEL;
	}
}
