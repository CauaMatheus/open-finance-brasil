package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2;

import com.google.gson.JsonObject;
import org.springframework.http.HttpMethod;

public class PatchRecurringConsentOASValidatorV2n2 extends AbstractRecurringConsentOASValidatorV2n2 {

	@Override
	protected String getEndpointPath() {
		return "/recurring-consents/{recurringConsentId}";
	}

	@Override
	protected HttpMethod getEndpointMethod() {
		return HttpMethod.PATCH;
	}

	@Override
	protected void assertIbgeTownCodeConstraints(JsonObject data, JsonObject debtorAccount) {}
}
