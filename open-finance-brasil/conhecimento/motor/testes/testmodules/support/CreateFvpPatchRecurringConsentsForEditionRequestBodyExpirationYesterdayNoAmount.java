package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createPatchConsentEdition.fvp;

import java.time.LocalDate;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;

public class CreateFvpPatchRecurringConsentsForEditionRequestBodyExpirationYesterdayNoAmount extends AbstractCreateFvpRiskSignalsPatchRecurringConsentsForEditionRequestBody {

	@Override
	protected String getExpirationDateTime() {
		LocalDate currentDate = LocalDate.now(ZoneOffset.UTC);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		String yesterdayDate = currentDate.minusDays(1).format(formatter);

		return String.format("%sT23:59:59Z", yesterdayDate);
	}

	@Override
	protected String getMaxVariableAmount() {
		return null;
	}
}
