package net.openid.conformance.openbanking_brasil.testmodules.support.directory;

import net.openid.conformance.testmodule.Environment;

public class GetInvestmentsBankFixedIncomesEndpoint extends AbstractGetXFromAuthServer {

	@Override
	protected String getEndpointRegex() {
		return "^(https:\\/\\/)(.*?)(\\/open-banking\\/opendata-investments\\/v\\d+\\/bank-fixed-incomes)$";
	}

	@Override
	protected String getApiFamilyType() {
		return "opendata-investments_bank-fixed-incomes";
	}

	@Override
	protected String getApiVersionRegex() {
		return  "^(1.[0-9].[0-9])$";
	}

	@Override
	protected boolean isResource() {
		return true;
	}

	@Override
	protected void performUrlNotFoundAction(Environment env) {
		env.putBoolean(ENDPOINT_NOT_REGISTERED_ENV_KEY, true);
	}
}

