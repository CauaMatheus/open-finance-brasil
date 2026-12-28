package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.paymentReference.v2n2;

import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.enums.RecurringPaymentsConsentsAutomaticPixIntervalEnum;
import net.openid.conformance.testmodule.Environment;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;

public class SetPaymentReferenceAccordingToUserDefinedIntervalSecondPaymentV2n2 extends AbstractSetPaymentReferenceV2n2 {

	private String interval;

	@Override
	public Environment evaluate(Environment env) {
		interval = env.getString("resource", "interval");
		return super.evaluate(env);
	}

	@Override
	protected String getPaymentReference(String referenceStartDate) {
		DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		LocalDate date = LocalDate.parse(referenceStartDate,format);

		try {
			RecurringPaymentsConsentsAutomaticPixIntervalEnum intervalEnum = RecurringPaymentsConsentsAutomaticPixIntervalEnum.valueOf(interval);
			String intervalString = switch (intervalEnum) {
				case SEMANAL -> "P1W";
				case MENSAL -> "P1M";
				case TRIMESTRAL -> "P3M";
				case SEMESTRAL -> "P6M";
				case ANUAL -> "P1Y";
			};
			Period period = Period.parse(intervalString);
			LocalDate newDate = date.plus(period);
			String updatedReferenceStartDate = newDate.format(format);
			return  "R/" + updatedReferenceStartDate + "/" + intervalString;
		} catch (IllegalArgumentException e) {
			throw error("The value defined for resource.interval is not valid", args("interval", interval));
		}
	}
}
