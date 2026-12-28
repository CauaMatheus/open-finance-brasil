package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.treasureTitles.v1n02;

import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.treasureTitles.AbstractTreasureTitlesTransactionsOASValidatorV1;

public class GetTreasureTitlesTransactionsCurrentV1n02OASValidator extends AbstractTreasureTitlesTransactionsOASValidatorV1 {

	@Override
	protected String getEndpointPath() {
		return "/investments/{investmentId}/transactions-current";
	}


}
