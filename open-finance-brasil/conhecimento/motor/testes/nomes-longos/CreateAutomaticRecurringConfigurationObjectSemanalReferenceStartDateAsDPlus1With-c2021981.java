package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createRecurringConfigurationObject.automatic;

import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.enums.RecurringPaymentsConsentsAutomaticPixIntervalEnum;

import java.time.LocalDate;

public class CreateAutomaticRecurringConfigurationObjectSemanalReferenceStartDateAsDPlus1WithoutFirstPaymentWithRetry extends AbstractCreateAutomaticRecurringConfigurationObject {

	@Override
	protected RecurringPaymentsConsentsAutomaticPixIntervalEnum getInterval() {
		return RecurringPaymentsConsentsAutomaticPixIntervalEnum.SEMANAL;
	}

	@Override
	protected String getFixedAmount() {
		return null;
	}

	@Override
	protected boolean hasFirstPayment() {
		return false;
	}

	@Override
	protected boolean isRetryAccepted() {
		return true;
	}

	@Override
	protected String getReferenceStartDate() {
		LocalDate today = LocalDate.now(getZoneOffsetForReferenceDate()).plusDays(1);
		return today.format(DATE_FORMATTER);
	}
}
