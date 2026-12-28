package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.payroll;

import com.google.gson.JsonObject;
import org.springframework.http.HttpMethod;

public class GetPayrollCreditPortabilityEligibilityOASValidatorV1 extends AbstractPayrollCreditPortabilityOASValidatorV1 {

	@Override
	protected String getEndpointPath() {
		return "/credit-operations/{contractId}/portability-eligibility";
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
		JsonObject portability = data.getAsJsonObject("portability");
		assertField1IsRequiredWhenField2HasValue2(portability,
			"ineligible",
			"isEligible",
			false);

		if(portability.has("ineligible")){
			assertIneligibleConstrains(portability.getAsJsonObject("ineligible"));
		}

		assertField1IsRequiredWhenField2HasValue2(portability,
			"status",
			"isEligible",
			true);

		assertField1IsRequiredWhenField2HasValue2(portability,
			"statusUpdateDateTime",
			"isEligible",
			true);

		if (portability.has("status")){
			assertStatusConstraints(portability);
		}
	}

	protected void assertIneligibleConstrains(JsonObject ineligible) {
		assertField1IsRequiredWhenField2HasValue2(ineligible,
			"reasonTypeAdditionalInfo",
			"reasonType",
			"OUTROS");
	}

	protected void assertStatusConstraints(JsonObject portability) {
		assertField1IsRequiredWhenField2HasValue2(portability,
			"channel",
			"status",
			"EM_ANDAMENTO");

		assertField1IsRequiredWhenField2HasValue2(portability,
			"companyName",
			"status",
			"EM_ANDAMENTO");

		assertField1IsRequiredWhenField2HasValue2(portability,
			"companyCnpj",
			"status",
			"EM_ANDAMENTO");
	}
}
