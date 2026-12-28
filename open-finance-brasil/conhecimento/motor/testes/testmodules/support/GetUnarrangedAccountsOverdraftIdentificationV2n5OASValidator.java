package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.unarrangedAccountsOverdraft.v2n5;

import com.google.gson.JsonObject;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.unarrangedAccountsOverdraft.AbstractGetUnarrangedAccountsOverdraftIdentificationOASValidator;


public class GetUnarrangedAccountsOverdraftIdentificationV2n5OASValidator extends AbstractGetUnarrangedAccountsOverdraftIdentificationOASValidator {

	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/openBanking/unarrangedAccountsOverdraft/unarranged-accounts-overdraft-v2.5.0.yml";
	}

	@Override
	protected void assertData(JsonObject data) {
		assertField1IsRequiredWhenField2HasValue2(
			data,
			"instalmentPeriodicityAdditionalInfo",
			"instalmentPeriodicity",
			"OUTROS"
		);

		assertField1IsRequiredWhenField2HasValue2(
			data,
			"amortizationScheduledAdditionalInfo",
			"amortizationScheduled",
			"OUTROS"
		);
	}

	@Override
	protected void assertInterestRates(JsonObject data) {
		data.getAsJsonArray("interestRates").forEach(el -> {
			assertField1IsRequiredWhenField2HasValue2(
				el.getAsJsonObject(),
				"referentialRateIndexerAdditionalInfo",
				"referentialRateIndexerType",
				"OUTROS_INDEXADORES"
			);
			assertField1IsRequiredWhenField2HasValue2(
				el.getAsJsonObject(),
				"referentialRateIndexerAdditionalInfo",
				"referentialRateIndexerSubType",
				"OUTROS_INDEXADORES"
			);
			assertField1isRequiredWhenField2IsNotPresent(
				el.getAsJsonObject(),
				"preFixedRate",
				"postFixedRate"
			);
			assertField1isRequiredWhenField2IsNotPresent(
				el.getAsJsonObject(),
				"postFixedRate",
				"preFixedRate"
			);
		});
	}
}
