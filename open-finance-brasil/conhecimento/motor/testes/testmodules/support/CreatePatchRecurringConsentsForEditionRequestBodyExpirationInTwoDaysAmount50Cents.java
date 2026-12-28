package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createPatchConsentEdition;

import java.time.LocalDate;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;

public class CreatePatchRecurringConsentsForEditionRequestBodyExpirationInTwoDaysAmount50Cents extends AbstractCreatePatchRecurringConsentsForEditionRequestBody {

	@Override
	protected String getExpirationDateTime() {
		LocalDate currentDate = LocalDate.now(ZoneOffset.UTC);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		String tomorrowDate = currentDate.plusDays(2).format(formatter);

		return String.format("%sT23:59:59Z", tomorrowDate);
	}

	@Override
	protected String getMaxVariableAmount() {
		return "0.50";
	}
}
