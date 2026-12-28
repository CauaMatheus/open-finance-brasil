package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.loans.v2n7;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.loans.AbstractGetLoansIdentificationOASValidator;

import java.util.Map;

public class GetLoansIdentificationV2n7OASValidator extends AbstractGetLoansIdentificationOASValidator {

	private static final String PRODUCT_SUB_TYPE = "productSubType";
	private static final String CREDITO_PESSOAL_SEM_CONSIGNACAO = "CREDITO_PESSOAL_SEM_CONSIGNACAO";

	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/openBanking/loans/loans-v2.7.0.yml";
	}

	@Override
	protected void assertSchemaSuccessfulResponseAdditionalConstraints(JsonObject body) {
		super.assertSchemaSuccessfulResponseAdditionalConstraints(body);
		JsonObject data = body.getAsJsonObject("data");
		assertData(data);
		assertInterestRates(data);
	}

	private void assertData(JsonObject data){
		assertField1IsRequiredWhenField2HasValue2(
			data,
			"nextInstalmentAmount",
			PRODUCT_SUB_TYPE,
			CREDITO_PESSOAL_SEM_CONSIGNACAO
		);
		assertField1IsRequiredWhenField2HasValue2(
			data,
			"hasInsuranceContracted",
			PRODUCT_SUB_TYPE,
			CREDITO_PESSOAL_SEM_CONSIGNACAO
		);
	}

	private void assertInterestRates(JsonObject data){
		JsonArray interestRates = data.getAsJsonArray("interestRates");

		interestRates.forEach(interestRate -> assertField1isRequiredWhenField2IsNotPresent(
			interestRate.getAsJsonObject(),
			"postFixedRate",
			"preFixedRate"
		));

		interestRates.forEach(interestRate -> assertField1isRequiredWhenField2IsNotPresent(
			interestRate.getAsJsonObject(),
			"preFixedRate",
			"postFixedRate"
		));

		interestRates.forEach(interestRate -> assertField1isRequiredWhenField2IsPresent(
			interestRate.getAsJsonObject(),
			"referentialRateIndexerSubType",
			"postFixedRate"
		));

		assertArrayOfObjectsHasFieldsWithValuesWhenFieldEquals(
			data,
			"interestRates",
			Map.of("taxType", "NOMINAL", "taxPeriodicity", "AA"),
			PRODUCT_SUB_TYPE,
			CREDITO_PESSOAL_SEM_CONSIGNACAO
		);
		assertArrayOfObjectsHasFieldsWithValuesWhenFieldEquals(
			data,
			"interestRates",
			Map.of("taxType", "EFETIVA", "taxPeriodicity", "AA"),
			PRODUCT_SUB_TYPE,
			CREDITO_PESSOAL_SEM_CONSIGNACAO
		);
	}
}
