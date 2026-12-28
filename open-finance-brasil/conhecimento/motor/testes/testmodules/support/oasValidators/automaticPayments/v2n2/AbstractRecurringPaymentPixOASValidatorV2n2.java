package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2;

import com.google.gson.JsonObject;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2.AbstractRecurringPaymentPixOASValidatorV2;

import java.util.List;

public abstract class AbstractRecurringPaymentPixOASValidatorV2n2 extends AbstractRecurringPaymentPixOASValidatorV2 {

	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/openBanking/automatic-payments/swagger-automatic-payments-2.2.1.yml";
	}

	@Override
	protected void assertData(JsonObject data) {
		super.assertData(data);

		if (data.has("debtorAccount")) {
			JsonObject debtorAccount = data.getAsJsonObject("debtorAccount");
			assertField1IsRequiredWhenField2HasValue2(debtorAccount, "issuer", "accountType", List.of("CACC", "SVGS"));
		}
	}
}
