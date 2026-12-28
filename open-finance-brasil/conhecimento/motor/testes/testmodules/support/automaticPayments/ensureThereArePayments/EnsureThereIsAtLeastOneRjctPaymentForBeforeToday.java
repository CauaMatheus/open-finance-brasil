package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensureThereArePayments;

import com.google.gson.JsonObject;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.enums.RecurringPaymentsStatusEnum;
import net.openid.conformance.testmodule.OIDFJSON;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.util.Optional;

public class EnsureThereIsAtLeastOneRjctPaymentForBeforeToday extends AbstractEnsureThereArePayments {

	@Override
	protected List<RecurringPaymentsStatusEnum> getExpectedStatuses() {
		return List.of(RecurringPaymentsStatusEnum.RJCT);
	}

	@Override
	protected boolean extraCondition(JsonObject payment) {
		String date = Optional.ofNullable(payment.get("date"))
			.map(OIDFJSON::getString)
			.orElseThrow(() -> error("Unable to find date field in payments payload", args("data", payment)));
		LocalDate today = LocalDate.now(ZoneId.of("America/Sao_Paulo"));
		return LocalDate.parse(date).isBefore(today);
	}

	@Override
	protected boolean isExactAmount() {
		return false;
	}
}
