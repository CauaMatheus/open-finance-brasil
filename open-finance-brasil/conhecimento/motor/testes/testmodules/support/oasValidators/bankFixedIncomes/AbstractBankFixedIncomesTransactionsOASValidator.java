package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.bankFixedIncomes;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;
import net.openid.conformance.testmodule.Environment;
import org.springframework.http.HttpMethod;

public abstract class AbstractBankFixedIncomesTransactionsOASValidator extends OpenApiValidator {

	@Override
	protected HttpMethod getEndpointMethod() {
		return HttpMethod.GET;
	}

	@Override
	protected void assertSchemaSuccessfulResponseAdditionalConstraints(Environment env, JsonObject body) {
		String productType = env.getString("bank_fixed_incomes_product_type");
		JsonArray data = body.getAsJsonArray("data");
		data.forEach(el -> assertData(el.getAsJsonObject(), productType));
	}

	private void assertData(JsonObject data, String productType) {
		assertField1IsRequiredWhenField2HasValue2(
			data,
			"transactionTypeAdditionalInfo",
			"transactionType",
			"OUTROS"
		);

		assertField1IsRequiredWhenField2HasValue2(
			data,
			"incomeTax",
			"type",
			"SAIDA"
		);

		assertField1IsRequiredWhenField2HasValue2(
			data,
			"financialTransactionTax",
			"type",
			"SAIDA"
		);

		assertRemunerationTransactionRate(data, productType);
		assertIndexerPercentage(data, productType);
	}

	private void assertRemunerationTransactionRate(JsonObject data, String productType) {
		if ("POS_FIXADO".equals(productType)) {
			return;
		}
		assertField1IsRequiredWhenField2HasValue2(
			data,
			"remunerationTransactionRate",
			"type",
			"ENTRADA"
		);
	}

	private void assertIndexerPercentage(JsonObject data, String productType) {
		if ("PRE_FIXADO".equals(productType)) {
			return;
		}
		assertField1IsRequiredWhenField2HasValue2(
			data,
			"indexerPercentage",
			"type",
			"ENTRADA"
		);
	}
}
