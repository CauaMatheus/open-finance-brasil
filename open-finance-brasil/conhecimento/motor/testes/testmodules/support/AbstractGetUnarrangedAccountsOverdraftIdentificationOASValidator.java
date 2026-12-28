package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.unarrangedAccountsOverdraft;

import com.google.gson.JsonObject;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;
import org.springframework.http.HttpMethod;


public abstract class AbstractGetUnarrangedAccountsOverdraftIdentificationOASValidator extends OpenApiValidator {

	@Override
	protected String getEndpointPath() {
		return "/contracts/{contractId}";
	}

	@Override
	protected HttpMethod getEndpointMethod() {
		return HttpMethod.GET;
	}

	@Override
	protected void assertSchemaSuccessfulResponseAdditionalConstraints(JsonObject body) {
		JsonObject data = body.getAsJsonObject("data");
		assertData(data);
		assertInterestRates(data);
		assertFinanceCharges(data);
		assertContractedFees(data);
	}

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

	private void assertFinanceCharges(JsonObject data) {
		data.getAsJsonArray("contractedFinanceCharges").forEach(el ->
			assertField1IsRequiredWhenField2HasValue2(
				el.getAsJsonObject(),
				"chargeAdditionalInfo",
				"chargeType",
				"OUTROS"
			));


	}

	private void assertContractedFees(JsonObject data) {
		data.getAsJsonArray("contractedFees").forEach(el -> {
			assertField1IsRequiredWhenField2HasValue2(
				el.getAsJsonObject(),
				"feeRate",
				"feeCharge",
				"PERCENTUAL"
			);

			assertField1IsRequiredWhenField2HasNotValue2(
				el.getAsJsonObject(),
				"feeAmount",
				"feeCharge",
				"PERCENTUAL"
			);
		});
	}

	protected void assertData(JsonObject data) {}
}
