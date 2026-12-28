package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.payroll;

import com.google.gson.JsonObject;
import org.springframework.http.HttpMethod;

public class GetPayrollCreditPortabilityAccountDataOASValidatorV1 extends AbstractPayrollCreditPortabilityOASValidatorV1 {

	@Override
	protected String getEndpointPath() {
		return "/portabilities/{portabilityId}/account-data";
	}

	@Override
	protected HttpMethod getEndpointMethod() {
		return HttpMethod.GET;
	}

	@Override
	protected void assertSchemaSuccessfulResponseAdditionalConstraints(JsonObject body) {
		assertData(body.getAsJsonObject("data"));
	}

	protected void assertData(JsonObject data){

		JsonObject strCode = data.getAsJsonObject("strCode");

		assertField1IsRequiredWhenField2HasValue2(strCode,
			"name",
			"hasFinancialAgent",
			true);

		assertField1IsRequiredWhenField2HasValue2(strCode,
			"companyCnpj",
			"hasFinancialAgent",
			true);

		assertField1IsRequiredWhenField2HasValue2(strCode,
			"accountNumber",
			"hasFinancialAgent",
			true);
	}
}
