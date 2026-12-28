package net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability;

import net.openid.conformance.testmodule.Environment;

public class PreparePortabilityRequestWithDiffCompanyCnpj extends AbstractPreparePortabilityRequestV1 {

	@Override
	protected String getCompanyCnpj(Environment env) {
		return "12345678901234";
	}
}
