package net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability;

import net.openid.conformance.testmodule.Environment;

public class PreparePortabilityRequestWithDiffCompanyCnpjV1n1 extends AbstractPreparePortabilityRequest {

	@Override
	protected String getCompanyCnpj(Environment env) {
		return "12345678901234";
	}
}
