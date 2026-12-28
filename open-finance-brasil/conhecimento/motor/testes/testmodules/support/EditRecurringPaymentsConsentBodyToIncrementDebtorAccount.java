package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editConsentBody;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.math.BigInteger;
import java.util.Optional;

public class EditRecurringPaymentsConsentBodyToIncrementDebtorAccount extends AbstractCondition {

	@Override
	@PreEnvironment(required = "config")
	public Environment evaluate(Environment env) {
		JsonObject data = Optional.ofNullable(env.getElementFromObject("config", "resource.brazilPaymentConsent"))
			.map(consentElement -> consentElement.getAsJsonObject().getAsJsonObject("data"))
			.orElseThrow(() -> error("Unable to find data field in consents payload"));

		JsonObject debtorAccount = data.getAsJsonObject("debtorAccount");

		BigInteger number = new BigInteger(OIDFJSON.getString(debtorAccount.get("number")));
		number = number.add(BigInteger.ONE);
		debtorAccount.addProperty("number", number.toString());

		data.add("debtorAccount", debtorAccount);
		logSuccess("The debtorAccount.number field has been Incremented",
			args("data", data));

		return env;
	}
}
