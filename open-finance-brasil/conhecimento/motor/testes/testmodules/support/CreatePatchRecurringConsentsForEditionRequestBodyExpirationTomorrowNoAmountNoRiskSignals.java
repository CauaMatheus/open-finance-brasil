package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createPatchConsentEdition;

import com.google.gson.JsonObject;

import java.time.LocalDate;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;

public class CreatePatchRecurringConsentsForEditionRequestBodyExpirationTomorrowNoAmountNoRiskSignals extends AbstractCreatePatchRecurringConsentsForEditionRequestBody {

	@Override
	protected String getExpirationDateTime() {
		LocalDate currentDate = LocalDate.now(ZoneOffset.UTC);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		String tomorrowDate = currentDate.plusDays(1).format(formatter);

		return String.format("%sT23:59:59Z", tomorrowDate);
	}

	@Override
	protected String getMaxVariableAmount() {
		return null;
	}

	@Override
	protected JsonObject getRiskSignals() {
		return null;
	}
}
