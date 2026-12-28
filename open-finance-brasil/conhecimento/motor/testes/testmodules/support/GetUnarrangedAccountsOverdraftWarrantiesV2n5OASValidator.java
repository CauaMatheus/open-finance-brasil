package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.unarrangedAccountsOverdraft.v2n5;

import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.unarrangedAccountsOverdraft.AbstractGetUnarrangedAccountsOverdraftWarrantiesOASValidator;


public class GetUnarrangedAccountsOverdraftWarrantiesV2n5OASValidator extends AbstractGetUnarrangedAccountsOverdraftWarrantiesOASValidator {

	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/openBanking/unarrangedAccountsOverdraft/unarranged-accounts-overdraft-v2.5.0.yml";
	}
}
