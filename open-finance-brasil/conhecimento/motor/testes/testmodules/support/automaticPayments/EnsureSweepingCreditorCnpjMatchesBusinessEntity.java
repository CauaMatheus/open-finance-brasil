package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

/**
 * Business rule for sweeping (Pix Automático - Transferências Inteligentes): the recipient must be of the same
 * ownership as the payer. Therefore the sweeping creditor's CNPJ must equal the payer's business entity CNPJ.
 *
 * <p>This is validated from the business rule (OFB spec), not from how the Mock Bank validates internally.</p>
 */
public class EnsureSweepingCreditorCnpjMatchesBusinessEntity extends AbstractCondition {

	@Override
	@PreEnvironment(required = "config")
	public Environment evaluate(Environment env) {
		String creditorCnpj = getStringFromEnvironment(env, "config", "resource.creditorSweepingCpfCnpj",
			"Creditor CNPJ - Sweeping");
		String businessEntityCnpj = getStringFromEnvironment(env, "config", "resource.businessEntityIdentification",
			"Business Entity CNPJ");

		if (!creditorCnpj.equals(businessEntityCnpj)) {
			throw error("For a sweeping (same-ownership) recurring payment, the sweeping creditor CNPJ must be the "
					+ "same as the payer's business entity CNPJ.",
				args("creditorSweepingCpfCnpj", creditorCnpj, "businessEntityIdentification", businessEntityCnpj));
		}

		logSuccess("The sweeping creditor CNPJ matches the payer's business entity CNPJ (same ownership).",
			args("cnpj", creditorCnpj));
		return env;
	}
}
