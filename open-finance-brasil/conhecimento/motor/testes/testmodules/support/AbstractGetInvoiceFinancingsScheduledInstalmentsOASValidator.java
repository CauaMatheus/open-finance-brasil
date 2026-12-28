package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.invoiceFinancings;

import com.google.gson.JsonObject;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;
import org.springframework.http.HttpMethod;

public abstract class AbstractGetInvoiceFinancingsScheduledInstalmentsOASValidator extends OpenApiValidator {


	@Override
	protected abstract String getPathToOpenApiSpec();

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
			"totalNumberOfInstalments",
			"typeContractRemaining",
			"SEM_PRAZO_REMANESCENTE"
		);

	}
}
