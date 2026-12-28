package net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability;

import net.openid.conformance.testmodule.Environment;

public class PrepareAlphanumericCnpjPortabilityRequest extends PreparePortabilityRequestV1n1 {

	private static final String PROPOSING_COMPANY_CNPJ_ALPHANUMERIC = "MNHWSA6K000160";

	@Override
	protected String getProposingCompanyCnpj(Environment env) {
		return PROPOSING_COMPANY_CNPJ_ALPHANUMERIC;
	}
}