package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

/**
 * Asserts that at least one CRI/CRA product was returned and that at least one of them returned an
 * alphanumeric debtorCnpjNumber. The debtorCnpjNumber field only appears on CRI and CRA products, so its
 * alphanumeric coverage can only be exercised when such a product is present.
 * Pair with {@link CountAlphanumericDebtorCnpjForCriCraProducts}.
 */
public class EnsureCriCraDebtorCnpjIsAlphanumeric extends AbstractCondition {

	@Override
	@PreEnvironment(required = "cri_cra_debtor_stats")
	public Environment evaluate(Environment env) {
		JsonObject stats = env.getObject("cri_cra_debtor_stats");
		int seen = OIDFJSON.getInt(stats.get("seen"));
		int alphanumeric = OIDFJSON.getInt(stats.get("alphanumeric"));

		if (seen == 0) {
			throw error("No CRI or CRA product was returned. The debtorCnpjNumber field only appears on CRI and CRA " +
				"products, so the test could not check it for an alphanumeric CNPJ. Make sure the test institution has " +
				"at least one CRI or CRA investment with an alphanumeric CNPJ.");
		}
		if (alphanumeric == 0) {
			throw error("CRI/CRA products were returned, but none of them had an alphanumeric debtorCnpjNumber. Make " +
				"sure at least one CRI or CRA investment returns an alphanumeric CNPJ in debtorCnpjNumber.",
				args("cri_cra_products", seen));
		}

		logSuccess("At least one CRI/CRA product returned an alphanumeric debtorCnpjNumber",
			args("cri_cra_products", seen, "alphanumeric_debtors", alphanumeric));
		return env;
	}
}
