package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.paymentReference.v2n2;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class SetPaymentReferenceForSemanalSecondPaymentV2n2 extends SetPaymentReferenceForSemanalPaymentV2n2 {

	@Override
	protected String manipulateDate(String dateStr) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

		LocalDate date = LocalDate.parse(dateStr, formatter).plusDays(7);
		return date.format(formatter);
	}
}
