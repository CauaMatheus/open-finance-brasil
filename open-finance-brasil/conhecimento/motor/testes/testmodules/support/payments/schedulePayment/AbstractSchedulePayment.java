package net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.Optional;

public abstract class AbstractSchedulePayment extends AbstractCondition {

	public static final int SCHEDULING_LIMIT_MARGIN_DAYS = 3;

	private LocalDate referenceDate;

	@Override
	@PreEnvironment(required = "resource")
	public Environment evaluate(Environment env) {
		JsonObject consentRequestPayment = Optional.ofNullable(env.getElementFromObject("resource", "brazilPaymentConsent"))
			.flatMap(consent -> Optional.ofNullable(consent.getAsJsonObject()))
			.flatMap(consent -> Optional.ofNullable(consent.getAsJsonObject("data")))
			.flatMap(data -> Optional.ofNullable(data.getAsJsonObject("payment")))
			.orElseThrow(() -> error("Could not find brazilPaymentConsent.data.payment in the resource"));

		JsonObject schedule = createScheduleObject();

		consentRequestPayment.add("schedule", schedule);
		logSuccess("Added schedule object to the consent request payment", args("consentRequestPayment", consentRequestPayment));

		return env;
	}

	protected abstract JsonObject createScheduleObject();

	protected LocalDate getReferenceDate() {
		if (referenceDate == null) {
			referenceDate = LocalDate.now(ZoneId.of("America/Sao_Paulo"));
		}
		return referenceDate;
	}

	protected LocalDate getSchedulingLimitDate() {
		return getReferenceDate().plusYears(2);
	}

	protected LocalDate getSchedulingLimitDatePlusMargin() {
		return getSchedulingLimitDate().plusDays(SCHEDULING_LIMIT_MARGIN_DAYS);
	}

	protected int daysFromReferenceDate(LocalDate date) {
		return (int) ChronoUnit.DAYS.between(getReferenceDate(), date);
	}
}
