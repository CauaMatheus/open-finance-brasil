package net.openid.conformance.openbanking_brasil.testmodules.support;

public class AddReservedBalancesFalseUserToConfig extends AbstractAddVariantUserToConfig {
	@Override
	protected String getVariantUserKey() {
		return "brazilCpfReservedBalancesFalse";
	}

	// No CNPJ counterpart is exposed in the config form, as the reserved balances modules are personal-only.
	@Override
	protected String getVariantBusinessKey() {
		return "brazilCnpjReservedBalancesFalse";
	}
}
