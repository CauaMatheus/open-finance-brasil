package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.financings.v2n4;

import com.google.gson.JsonObject;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;
import org.springframework.http.HttpMethod;


public class GetFinancingsScheduledInstalmentsV2n4OASValidator extends OpenApiValidator {


	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/openBanking/financings/financings-v2.4.0.yml";
	}

	@Override
	protected String getEndpointPath() {
		return "/contracts/{contractId}/scheduled-instalments";
	}

	@Override
	protected HttpMethod getEndpointMethod() {
		return HttpMethod.GET;
	}


	@Override
	protected void assertSchemaSuccessfulResponseAdditionalConstraints(JsonObject body) {
		assertData(body.getAsJsonObject("data"));
	}

	private void assertData(JsonObject data) {
		assertField1IsRequiredWhenField2HasNotValue2(
			data,
			"totalNumberOfInstalments",
			"typeNumberOfInstalments",
			"SEM_PRAZO_TOTAL"
		);
		assertField1IsRequiredWhenField2HasNotValue2(
			data,
			"contractRemainingNumber",
			"typeContractRemaining",
			"SEM_PRAZO_REMANESCENTE"
		);
	}
}
