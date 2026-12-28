package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2;

import com.google.gson.JsonObject;
import net.openid.conformance.testmodule.OIDFJSON;
import org.springframework.http.HttpMethod;

public class GetRecurringPaymentPixOASValidatorV2n2 extends AbstractRecurringPaymentPixOASValidatorV2n2 {

	@Override
	protected String getEndpointPath() {
		return "/pix/recurring-payments/{recurringPaymentId}";
	}

	@Override
	protected HttpMethod getEndpointMethod() {
		return HttpMethod.GET;
	}

	@Override
	protected void assertSchemaSuccessfulResponseAdditionalConstraints(JsonObject body) {
		super.assertSchemaSuccessfulResponseAdditionalConstraints(body);
		assertCreditorAccount(body.getAsJsonObject("data"), body.getAsJsonObject("links"));
	}

	protected void assertCreditorAccount(JsonObject data, JsonObject links) {
		String regex = ".*/v2/pix/recurring-payments/.+$";
		String self = OIDFJSON.getString(links.get("self"));
		if (self.matches(regex)) {
			JsonObject creditorAccount = data.getAsJsonObject("creditorAccount");
			if (creditorAccount == null) {
				throw error("creditorAccount is mandatory if the payment was created using version 2.0.0 or higher");
			}
		}
	}
}
