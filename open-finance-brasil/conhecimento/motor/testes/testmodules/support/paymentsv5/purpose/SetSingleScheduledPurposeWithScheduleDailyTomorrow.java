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
import java.util.Map;
import java.util.Optional;

public class SetSingleScheduledPurposeWithScheduleDailyTomorrow extends AbstractCondition {

	@Override
	@PreEnvironment(required = "resource")
	public Environment evaluate(Environment env) {
		JsonObject payment = Optional.ofNullable(env.getElementFromObject("resource", "brazilPaymentConsent.data.payment"))
			.orElseThrow(() -> error("Could not extract brazilPaymentConsent.data.payment from resource")).getAsJsonObject();

		payment.addProperty("purpose", ConsentPaymentPurposeEnum.SINGLE_SCHEDULED.toString());
		payment.remove("date");
		String startDate = LocalDate.now(ZoneId.of("America/Sao_Paulo")).plusDays(1).format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
		JsonObject schedule = new JsonObjectBuilder()
			.addField("additionalInformation", "daily")
			.addFields("daily", Map.of("startDate", startDate, "quantity", 2))
			.build();
		payment.add("schedule", schedule);

		logSuccess("Set purpose to SINGLE_SCHEDULED with schedule/daily starting tomorrow", args("payment", payment));

		return env;
	}
}
