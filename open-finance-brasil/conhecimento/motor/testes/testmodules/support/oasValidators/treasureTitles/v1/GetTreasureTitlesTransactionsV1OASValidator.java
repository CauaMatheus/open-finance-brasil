package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.treasureTitles.v1;

import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.treasureTitles.AbstractTreasureTitlesTransactionsOASValidatorV1;

public class GetTreasureTitlesTransactionsV1OASValidator extends AbstractTreasureTitlesTransactionsOASValidatorV1 {

	@Override
	protected String getEndpointPath() {
		return "/investments/{investmentId}/transactions";
	}

	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/openBanking/treasureTitles/treasure-titles-v1.0.0.yml";
	}

}
