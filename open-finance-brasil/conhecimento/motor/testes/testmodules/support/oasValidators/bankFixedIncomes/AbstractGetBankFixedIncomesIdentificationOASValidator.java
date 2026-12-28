package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.bankFixedIncomes;

import com.google.gson.JsonObject;
import com.jayway.jsonpath.JsonPath;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;
import net.openid.conformance.testmodule.Environment;
import org.springframework.http.HttpMethod;

public abstract class AbstractGetBankFixedIncomesIdentificationOASValidator extends OpenApiValidator {


	@Override
	protected String getEndpointPath() {
		return "/investments/{investmentId}";
	}

	@Override
	protected HttpMethod getEndpointMethod() {
		return HttpMethod.GET;
	}


	@Override
	protected void assertSchemaSuccessfulResponseAdditionalConstraints(Environment env, JsonObject body) {
		JsonObject data = body.getAsJsonObject("data");
		assertRenumeration(env, data);
	}

	private void assertRenumeration(Environment env, JsonObject data) {
		JsonObject remuneration = JsonPath.read(data, "$.remuneration");
		saveProductType(env, remuneration);
		assertField1IsRequiredWhenField2HasValue2(
			remuneration,
			"preFixedRate",
			"indexer",
			"PRE_FIXADO"
		);

		assertField1IsRequiredWhenField2HasNotValue2(
			remuneration,
			"postFixedIndexerPercentage",
			"indexer",
			"PRE_FIXADO"
		);

		assertField1IsRequiredWhenField2HasValue2(
			remuneration,
			"indexerAdditionalInfo",
			"indexer",
			"OUTROS"
		);

	}

	private void saveProductType(Environment env, JsonObject remuneration) {
		boolean hasPreFixedRate = remuneration.has("preFixedRate");
		boolean hasPostFixedIndexerPercentage = remuneration.has("postFixedIndexerPercentage");

		if (hasPreFixedRate && hasPostFixedIndexerPercentage) {
			env.putString("bank_fixed_incomes_product_type", "HIBRIDO");
		} else if (hasPostFixedIndexerPercentage) {
			env.putString("bank_fixed_incomes_product_type", "POS_FIXADO");
		} else if (hasPreFixedRate) {
			env.putString("bank_fixed_incomes_product_type", "PRE_FIXADO");
		}
	}
}
