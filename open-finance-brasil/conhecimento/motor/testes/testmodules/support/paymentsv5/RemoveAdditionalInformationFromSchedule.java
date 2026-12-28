package net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.util.JsonObjectBuilder;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

public class RemoveAdditionalInformationFromSchedule extends AbstractCondition {

	@Override
	@PreEnvironment(required = "resource")
	public Environment evaluate(Environment env) {
		JsonObject payment = Optional.ofNullable(env.getElementFromObject("resource", "brazilPaymentConsent.data.payment"))
			.orElseThrow(() -> error("Could not extract brazilPaymentConsent.data.payment from resource")).getAsJsonObject();
		JsonObject schedule = payment.getAsJsonObject("schedule");

		if (schedule == null) {
			log("Consent request body does not contain schedule object");
			payment.remove("date");
			LocalDate date = LocalDate.now(ZoneId.of("UTC-3")).plusDays(2);
			schedule = new JsonObjectBuilder()
				.addField("single.date", date.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")))
				.build();
			payment.add("schedule", schedule);
			logSuccess("Replaced date field by schedule object missing additionalInformation", args("payment", payment));
		} else {
			log("Consent request body contains schedule object");
			schedule.remove("additionalInformation");
			logSuccess("Removed additionalInformation field from the payment", args("payment", payment));
		}

		return env;
	}
}
