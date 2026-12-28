package net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj;

import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFCategoryEnum;

public abstract class AbstractCreditOperationsAlphanumericCnpjTestModule extends AbstractGroupedProductAlphanumericCnpjTestModule {

	@Override
	protected OPFCategoryEnum getProductCategory() {
		return OPFCategoryEnum.CREDIT_OPERATIONS;
	}

	@Override
	protected String getConsentCreationLabel() {
		return "Create consent with all credit operations permissions";
	}
}
