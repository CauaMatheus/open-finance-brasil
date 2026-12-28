package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensurePaymentListDates;

import java.time.LocalDate;
import java.time.ZoneId;

public class EnsureOnePaymentForBeforeToday extends AbstractEnsurePaymentListDates {

	@Override
	protected int amountOfPaymentsExpected() {
		return 1;
	}

	@Override
	protected boolean validateDate(LocalDate date, LocalDate today) {
		return date.isBefore(today);
	}

	@Override
	protected ZoneId getZoneId() {
		return ZoneId.of("America/Sao_Paulo");
	}
}
