package net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

public class AddStartAndEndDateQueryParams extends AbstractCondition {

	@Override
	@PreEnvironment(strings = {"consent_url"})
	public Environment evaluate(Environment env) {
		String baseUrl = env.getString("consent_url");
		int startDateDays = Optional.ofNullable(env.getInteger("start_date_days")).orElse(0);
		int endDateDays = Optional.ofNullable(env.getInteger("end_date_days")).orElse(0);
		String startDate = getDateString(startDateDays);
		String endDate = getDateString(endDateDays);

		StringBuilder newUrl = new StringBuilder(baseUrl);
		if (baseUrl.contains("?")) {
			if (!baseUrl.endsWith("?") && !baseUrl.endsWith("&")) {
				newUrl.append("&");
			}
		} else {
			newUrl.append("?");
		}

		newUrl.append("startDate=").append(startDate).append("&endDate=").append(endDate);
		env.putString("consent_url", newUrl.toString());
		logSuccess("Request URL updated with query parameters", args("url", newUrl.toString(), "startDate", startDate, "endDate", endDate));

		return env;
	}

	private String getDateString(int daysInFuture) {
		LocalDate date = LocalDate.now(ZoneId.of("UTC-3")).plusDays(daysInFuture);
		return date.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
	}
}
