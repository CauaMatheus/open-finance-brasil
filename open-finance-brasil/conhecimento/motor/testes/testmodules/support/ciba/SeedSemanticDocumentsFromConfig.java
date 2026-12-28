package net.openid.conformance.openbanking_brasil.testmodules.support.ciba;

import com.google.common.base.Strings;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.specLoader.semantic.SemanticType;
import net.openid.conformance.testmodule.Environment;

/**
 * Seeds the semantic-default environment keys from the run configuration, so a spec-built body carries
 * the tester's documents instead of synthesised ones. Without this the builder invents a valid CPF and
 * the consent is created for a citizen who does not exist at the institution, which only surfaces
 * minutes later as a ping that never arrives.
 * <p>
 * The CNPJ is withheld on a personal run even when one is configured: it is the only thing that makes
 * {@code BuildPostConsentsRequest} emit {@code businessEntity}, and a consent carrying
 * {@code businessEntity} alongside any {@code CUSTOMERS_PERSONAL_} permission is rejected with
 * {@code PERMISSOES_PJ_INCORRETAS}.
 */
public class SeedSemanticDocumentsFromConfig extends AbstractCondition {

	@Override
	@PreEnvironment(required = "config", strings = CibaProductType.ENV_KEY)
	public Environment evaluate(Environment env) {
		CibaProductType productType = CibaProductType.declared(env)
			.orElseThrow(() -> error(CibaProductType.UNDECLARED_ERROR));
		boolean business = productType == CibaProductType.BUSINESS;
		String cpf = env.getString("config", "resource.brazilCpf");
		String cnpj = env.getString("config", "resource.brazilCnpj");

		if (Strings.isNullOrEmpty(cpf)) {
			throw error("Every consent carries a loggedUser document, so resource.brazilCpf must be set in the "
				+ "test configuration. Fill in the CPF of a customer that can authorise the consent at the "
				+ "institution.", args(CibaProductType.LOG_KEY, productType.value()));
		}

		if (business && Strings.isNullOrEmpty(cnpj)) {
			throw error("A business run creates the consent for a businessEntity, so resource.brazilCnpj must be "
				+ "set in the test configuration alongside resource.brazilCpf. Fill in the CNPJ, or run the "
				+ "plan with '" + CibaProductType.CONFIG_LABEL + "' set to "
				+ CibaProductType.PERSONAL.label() + ".",
				args(CibaProductType.LOG_KEY, productType.value()));
		}

		env.putString(SemanticType.CPF.envKey(), cpf);
		if (business) {
			env.putString(SemanticType.CNPJ.envKey(), cnpj);
		}

		logSuccess("Seeded the semantic document defaults from the configuration",
			args(CibaProductType.LOG_KEY, productType.value(),
				SemanticType.CPF.envKey(), cpf,
				"configuredCnpj", cnpj));

		return env;
	}
}
