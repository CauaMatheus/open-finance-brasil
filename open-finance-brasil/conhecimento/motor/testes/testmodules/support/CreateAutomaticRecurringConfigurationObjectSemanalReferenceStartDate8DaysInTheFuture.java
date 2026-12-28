package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createRecurringConfigurationObject.automatic;

import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.enums.RecurringPaymentsConsentsAutomaticPixIntervalEnum;

import java.time.LocalDate;

public class CreateAutomaticRecurringConfigurationObjectSemanalReferenceStartDate8DaysInTheFuture extends AbstractCreateAutomaticRecurringConfigurationObject {

	@Override
	protected RecurringPaymentsConsentsAutomaticPixIntervalEnum getInterval() {
		return RecurringPaymentsConsentsAutomaticPixIntervalEnum.SEMANAL;
	}

	@Override
	protected String getReferenceStartDate() {
		LocalDate referenceStartDate = LocalDate.now(getZoneOffsetForReferenceDate()).plusDays(8);
		return referenceStartDate.format(DATE_FORMATTER);
	}
}
