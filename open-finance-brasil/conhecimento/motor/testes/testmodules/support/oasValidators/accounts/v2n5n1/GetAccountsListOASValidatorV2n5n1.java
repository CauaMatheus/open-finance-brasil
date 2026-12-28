package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.accounts.v2n5n1;

import com.google.gson.JsonObject;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;
import net.openid.conformance.util.field.ExtraField;
import org.springframework.http.HttpMethod;

public class GetAccountsListOASValidatorV2n5n1 extends OpenApiValidator {

	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/openBanking/accounts/swagger-accounts-2.5.1.yml";
	}

	@Override
	protected String getEndpointPath() {
		return "/accounts";
	}

	@Override
	protected HttpMethod getEndpointMethod() {
		return HttpMethod.GET;
	}

	@Override
	protected ExtraField getExtraField() {
		return new ExtraField.Builder()
			.setPattern("^([A-Z]{4})(-)(.*)$")
			.build();
	}

	@Override
	protected void assertSchemaSuccessfulResponseAdditionalConstraints(JsonObject body) {
		body.getAsJsonArray("data").forEach(el -> assertData(el.getAsJsonObject()));
	}

	private void assertData(JsonObject data) {
		assertField1IsRequiredWhenField2HasNotValue2(
			data,
			"branchCode",
			"type",
			"CONTA_PAGAMENTO_PRE_PAGA"
		);
		assertField1IsRequiredWhenField2HasNotValue2(
			data,
			"checkDigit",
			"type",
			"CONTA_PAGAMENTO_PRE_PAGA"
		);
	}
}