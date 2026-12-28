package net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj;

import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFCategoryEnum;

public abstract class AbstractInvestmentsAlphanumericCnpjTestModule extends AbstractGroupedProductAlphanumericCnpjTestModule {

	@Override
	protected OPFCategoryEnum getProductCategory() {
		return OPFCategoryEnum.INVESTMENTS;
	}

	@Override
	protected String getConsentCreationLabel() {
		return "Create consent with all investment permissions";
	}
}
