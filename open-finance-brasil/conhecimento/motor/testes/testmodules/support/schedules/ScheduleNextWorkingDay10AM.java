package net.openid.conformance.openbanking_brasil.testmodules.support.schedules;

import com.google.gson.JsonObject;
import net.openid.conformance.testmodule.Environment;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Arrays;
import java.util.Optional;

public class ScheduleNextWorkingDay10AM extends AbstractScheduleConfiguration {

	@Override
	public void modifyConfiguration(JsonObject parentConfig, Environment env) {
		parentConfig.addProperty("consent_id", Optional.ofNullable(env.getString("consent_id")).orElseThrow(() -> error("consent_id is null")));
		parentConfig.addProperty("portability_id", Optional.ofNullable(env.getString("portability_id")).orElseThrow(() -> error("portability_id is null")));
		parentConfig.addProperty("client_id", Optional.ofNullable(env.getString("client_id")).orElseThrow(() -> error("client_id is null")));
		parentConfig.addProperty("refresh_token", Optional.ofNullable(env.getString("refresh_token")).orElseThrow(() -> error("refresh_token is null")));
		parentConfig.addProperty("count_iteration", Optional.ofNullable(env.getString("count_iteration")).orElseThrow(() -> error("count_iteration is null")));
		parentConfig.addProperty("contractId", Optional.ofNullable(env.getString("contractId")).orElseThrow(() -> error("contractId is null")));
		log("set schedule configuration", args("parentConfig", parentConfig));
	}

	@Override
	public ZonedDateTime getExecutionDate() {
		ZonedDateTime date = ZonedDateTime.now(ZoneId.of("America/Sao_Paulo")).plusDays(1);
		date = ensureWorkingDay(date);

		return date.withHour(10).withMinute(10).withSecond(0).withNano(0);
	}

	protected ZonedDateTime ensureWorkingDay(ZonedDateTime date) {
		while (isWeekend(date) || isHoliday(date)) {
			date = date.plusDays(1);
		}
		return date;
	}

	protected boolean isWeekend(ZonedDateTime date) {
		DayOfWeek dayOfWeek = date.getDayOfWeek();
		return dayOfWeek == DayOfWeek.SATURDAY || dayOfWeek == DayOfWeek.SUNDAY;
	}

	protected boolean isHoliday(ZonedDateTime date) {
		LocalDate localDate = date.toLocalDate();
		Optional<BrazilianHolidays> holiday = Arrays.stream(BrazilianHolidays.values())
			.filter(h -> h.getDate().equals(localDate))
			.findFirst();
		if (holiday.isPresent()) {
			log("Skipping holiday", args("holiday", holiday.get().getName(), "date", localDate));
			return true;
		}
		return false;
	}
}
