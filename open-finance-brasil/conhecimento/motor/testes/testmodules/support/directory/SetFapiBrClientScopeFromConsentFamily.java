package net.openid.conformance.openbanking_brasil.testmodules.support.directory;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFScopesEnum;
import net.openid.conformance.testmodule.Environment;

public class SetFapiBrClientScopeFromConsentFamily extends AbstractCondition {

	@Override
	@PreEnvironment(required = "config", strings = EnsureFapiBrConsentEndpointWasResolved.CONSENT_FAMILY_ENV_KEY)
	@PostEnvironment(required = "config")
	public Environment evaluate(Environment env) {

		String family = env.getString(EnsureFapiBrConsentEndpointWasResolved.CONSENT_FAMILY_ENV_KEY);

		String scope = EnsureFapiBrConsentEndpointWasResolved.PAYMENT_CONSENTS_FAMILY.equals(family)
			? OPFScopesEnum.OPEN_ID.getScope() + " " + OPFScopesEnum.PAYMENTS.getScope()
			: OPFScopesEnum.OPEN_ID.getScope() + " " + OPFScopesEnum.CONSENTS.getScope();

		env.putString("config", "client.scope", scope);

		logSuccess("Set the client scope to match the consent family resolved from the Directory",
			args("family", family, "scope", scope));

		return env;
	}
}
