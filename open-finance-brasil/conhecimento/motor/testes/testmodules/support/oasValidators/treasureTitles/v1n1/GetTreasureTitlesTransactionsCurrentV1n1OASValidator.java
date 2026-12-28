package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.treasureTitles.v1n1;

import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.treasureTitles.AbstractTreasureTitlesTransactionsOASValidatorV1;

public class GetTreasureTitlesTransactionsCurrentV1n1OASValidator extends AbstractTreasureTitlesTransactionsOASValidatorV1 {

	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/openBanking/treasureTitles/treasure-titles-v1.1.0.yml";
	}

	@Override
	protected String getEndpointPath() {
		return "/investments/{investmentId}/transactions-current";
	}


}
