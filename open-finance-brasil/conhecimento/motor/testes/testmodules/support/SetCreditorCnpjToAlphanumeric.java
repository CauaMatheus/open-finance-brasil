package net.openid.conformance.openbanking_brasil.testmodules.support;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.testmodule.Environment;

public class SetCreditorCnpjToAlphanumeric extends AbstractCondition {

	private static final String CNPJ_ALPHANUM = "PR2AD4KP000149";
	private static final String PERSON_TYPE = "PESSOA_JURIDICA";

	@Override
	public Environment evaluate(Environment env) {
		String cpfCnpj = CNPJ_ALPHANUM;
		String personType = PERSON_TYPE;
		env.putString("cpf_cnpj", cpfCnpj);
		env.putString("person_type", personType);

		logSuccess("Updated creditor to include a CNPJ",
			args("cpf_cnpj", cpfCnpj, "person_type", personType));

		return env;
	}

}
