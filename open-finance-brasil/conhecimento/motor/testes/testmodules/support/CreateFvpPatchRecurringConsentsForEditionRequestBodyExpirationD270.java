package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createPatchConsentEdition.fvp;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;

public class CreateFvpPatchRecurringConsentsForEditionRequestBodyExpirationD270 extends AbstractCreateFvpRiskSignalsPatchRecurringConsentsForEditionRequestBody {

	@Override
	protected String getExpirationDateTime() {
		LocalDateTime currentDateTime = ZonedDateTime.now(ZoneOffset.UTC).toLocalDateTime();
		LocalDateTime dateTime = currentDateTime.plusDays(270);
		return dateTime.format(DATE_TIME_FORMATTER);
	}

	@Override
	protected String getMaxVariableAmount() {
		return null;
	}
}
