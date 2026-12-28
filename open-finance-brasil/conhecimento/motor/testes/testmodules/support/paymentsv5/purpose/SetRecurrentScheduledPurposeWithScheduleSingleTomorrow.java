package net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.enums.ConsentPaymentPurposeEnum;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.util.JsonObjectBuilder;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

public class SetRecurrentScheduledPurposeWithScheduleSingleTomorrow extends AbstractCondition {

	@Override
	@PreEnvironment(required = "resource")
	public Environment evaluate(Environment env) {
		JsonObject payment = Optional.ofNullable(env.getElementFromObject("resource", "brazilPaymentConsent.data.payment"))
			.orElseThrow(() -> error("Could not extract brazilPaymentConsent.data.payment from resource")).getAsJsonObject();

		payment.addProperty("purpose", ConsentPaymentPurposeEnum.RECURRENT_SCHEDULED.toString());
		payment.remove("date");
		String date = LocalDate.now(ZoneId.of("America/Sao_Paulo")).plusDays(1).format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
		JsonObject schedule = new JsonObjectBuilder()
			.addField("additionalInformation", "single")
			.addField("single.date", date)
			.build();
		payment.add("schedule", schedule);

		logSuccess("Set purpose to RECURRENT_SCHEDULED with schedule/single as tomorrow", args("payment", payment));

		return env;
	}
}
