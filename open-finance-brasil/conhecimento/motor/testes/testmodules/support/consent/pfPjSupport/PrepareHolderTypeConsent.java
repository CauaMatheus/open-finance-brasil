package net.openid.conformance.openbanking_brasil.testmodules.support.consent.pfPjSupport;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.openbanking_brasil.specLoader.consentsv3n3.BuildPostConsentsV3n3Request;
import net.openid.conformance.openbanking_brasil.specLoader.semantic.SemanticType;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.DictHomologKeys;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFPermissionsEnum;
import net.openid.conformance.testmodule.Environment;

public class PrepareHolderTypeConsent extends AbstractCondition {

	@Override
	@PostEnvironment(strings = {BuildPostConsentsV3n3Request.CONSENT_PERMISSIONS_ENV_KEY, "semantic_cpf"})
	public Environment evaluate(Environment env) {
		ConsentHolderType holderType = ConsentHolderType.declared(env)
			.orElseThrow(() -> error(ConsentHolderType.UNDECLARED_ERROR));
		String permissions = String.join(" ",
			holderType.identificationPermission(), OPFPermissionsEnum.RESOURCES_READ.getPermission());

		env.putString(BuildPostConsentsV3n3Request.CONSENT_PERMISSIONS_ENV_KEY, permissions);
		env.putString(SemanticType.CPF.envKey(), DictHomologKeys.PROXY_PRODUCTION_CPF);

		boolean business = holderType == ConsentHolderType.BUSINESS;
		if (business) {
			env.putString(SemanticType.CNPJ.envKey(), DictHomologKeys.PROXY_CNPJ_INITIATOR);
		} else {
			env.removeNativeValue(SemanticType.CNPJ.envKey());
		}

		logSuccess(String.format("Prepared the %s holder consent", holderType.label()),
			args("permissions", permissions, "businessEntity_sent", business));

		return env;
	}
}
