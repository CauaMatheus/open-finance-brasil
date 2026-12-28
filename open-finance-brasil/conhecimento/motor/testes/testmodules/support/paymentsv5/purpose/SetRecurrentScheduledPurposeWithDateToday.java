package net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.enums.ConsentPaymentPurposeEnum;
import net.openid.conformance.testmodule.Environment;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Optional;

public class SetRecurrentScheduledPurposeWithDateToday extends AbstractCondition {

	@Override
	@PreEnvironment(required = "resource")
	public Environment evaluate(Environment env) {
		JsonObject payment = Optional.ofNullable(env.getElementFromObject("resource", "brazilPaymentConsent.data.payment"))
			.orElseThrow(() -> error("Could not extract brazilPaymentConsent.data.payment from resource")).getAsJsonObject();

		payment.addProperty("purpose", ConsentPaymentPurposeEnum.RECURRENT_SCHEDULED.toString());
		payment.remove("schedule");
		payment.addProperty("date", LocalDate.now(ZoneId.of("America/Sao_Paulo")).toString());

		logSuccess("Set purpose to RECURRENT_SCHEDULED with date as today", args("payment", payment));

		return env;
	}
}