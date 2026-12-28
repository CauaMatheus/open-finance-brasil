package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createRecurringConfigurationObject.automatic;

import com.google.gson.JsonObject;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.enums.RecurringPaymentsConsentsAutomaticPixIntervalEnum;
import net.openid.conformance.testmodule.Environment;

public class CreateAutomaticRecurringConfigurationObjectSemanalWithEnrollmentTransactionLimitAmount extends AbstractCreateAutomaticRecurringConfigurationObject {

	double transactionLimit;

	@Override
	protected JsonObject buildRecurringConfiguration(Environment env) {
		transactionLimit = Double.parseDouble(env.getString("transaction_limit"));
		return super.buildRecurringConfiguration(env);
	}

	@Override
	protected String getFirstPaymentAmount() {
		return String.format("%.2f", transactionLimit);
	}

	@Override
	protected String getFixedAmount() {
		return String.format("%.2f", transactionLimit + 1);
	}

	@Override
	protected RecurringPaymentsConsentsAutomaticPixIntervalEnum getInterval() {
		return RecurringPaymentsConsentsAutomaticPixIntervalEnum.SEMANAL;
	}
}
