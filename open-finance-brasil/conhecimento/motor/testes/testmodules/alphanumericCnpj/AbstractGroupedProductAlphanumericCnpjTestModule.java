package net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj;

import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFCategoryEnum;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFScopesEnum;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.PermissionsEnum;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.ScopesEnum;

import java.util.stream.Collectors;

public abstract class AbstractGroupedProductAlphanumericCnpjTestModule extends AbstractAlphanumericCnpjTestModule {

	protected abstract OPFCategoryEnum getProductCategory();

	protected abstract String getConsentCreationLabel();

	@Override
	protected String getModuleScope() {
		String groupingScopes = getProductCategory().getScopes().stream()
			.map(ScopesEnum::getScope)
			.sorted()
			.collect(Collectors.joining(" "));
		return OPFScopesEnum.OPEN_ID.getScope() + " " + OPFScopesEnum.CONSENTS.getScope() + " " + groupingScopes;
	}

	@Override
	protected void performAuthorizationFlow() {
		performConsentCreationAndRedirect(getConsentCreationLabel(), () ->
			env.putString("consent_permissions", getProductCategory().getPermissions().stream()
				.map(PermissionsEnum::getPermission)
				.sorted()
				.collect(Collectors.joining(" ")))
		);
	}
}
