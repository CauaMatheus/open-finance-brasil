package net.openid.conformance.openbanking_brasil.specLoader.negative;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import net.openid.conformance.testmodule.Environment;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

// Emits a date/date-time outside the accepted window (relative to now). Reads the leaf format to
// choose date vs date-time. Replaces SetConsentDateInPast and the To*DaysAgo families.
public class DateOutOfWindowProvider implements NegativeValueProvider {

	private final boolean future;
	private final int days;

	public DateOutOfWindowProvider(boolean future, int days) {
		this.future = future;
		this.days = days;
	}

	public static DateOutOfWindowProvider from(JsonObject sentinel) {
		boolean future = "future".equalsIgnoreCase(NegativeSchemas.string(sentinel, "direction"));
		Integer d = NegativeSchemas.intVal(sentinel, "days");
		return new DateOutOfWindowProvider(future, d == null ? 400 : d);
	}

	@Override
	public String id() {
		return "dateOutOfWindow";
	}

	@Override
	public NegativeResult produce(JsonObject leafSchema, JsonElement currentValue, Environment env) {
		int signedDays = future ? days : -days;
		String format = NegativeSchemas.string(leafSchema, "format");
		if ("date-time".equals(format)) {
			// Truncate to seconds: OBB date-time leaves are maxLength 20 with a no-fractional-seconds
			// pattern, so ISO_INSTANT's sub-second digits would violate format instead of the date window.
			Instant t = Instant.now().plus(Duration.ofDays(signedDays)).truncatedTo(ChronoUnit.SECONDS);
			return NegativeResult.set(new JsonPrimitive(DateTimeFormatter.ISO_INSTANT.format(t)));
		}
		LocalDate d = LocalDate.now(ZoneOffset.UTC).plusDays(signedDays);
		return NegativeResult.set(new JsonPrimitive(d.format(DateTimeFormatter.ISO_LOCAL_DATE)));
	}
}
