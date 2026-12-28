package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.unarrangedAccountsOverdraft;

import com.google.gson.JsonObject;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;
import org.springframework.http.HttpMethod;


public abstract class AbstractGetUnarrangedAccountsOverdraftScheduledInstalmentsOASValidator extends OpenApiValidator {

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
