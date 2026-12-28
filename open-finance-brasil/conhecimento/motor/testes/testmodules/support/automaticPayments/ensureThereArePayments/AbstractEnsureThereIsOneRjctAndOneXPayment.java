package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensureThereArePayments;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.enums.RecurringPaymentsStatusEnum;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.util.Optional;

public abstract class AbstractEnsureThereIsOneRjctAndOneXPayment extends AbstractEnsureThereArePayments {

	protected abstract boolean isXStatus(RecurringPaymentsStatusEnum status);
	protected String getXStatusText() {
		return "cannot have SCHD status";
	}
	@Override
	@PreEnvironment(required = RESPONSE_ENV_KEY)
	public Environment evaluate(Environment env) {
		JsonObject body = extractBodyFromEnv(env);
		JsonArray data = body.getAsJsonArray("data");

		if (data.size() != 2) {
			throw error("Expected exactly 2 payments", args("amount of payments", data.size(), "expected amount", 2));
		}

		String originalPaymentId = null;
		String newPaymentOriginalId = null;
		boolean originalPaymentFound = false;
		boolean newPaymentFound = false;

		for (JsonElement paymentElement : data) {
			JsonObject payment = paymentElement.getAsJsonObject();
			String status = OIDFJSON.getString(
				Optional.ofNullable(payment.get("status"))
					.orElseThrow(() -> error("Payment does not have status field", args("payment", payment)))
			);

			RecurringPaymentsStatusEnum statusEnum = convertStatusStringToEnum(status);

			if (payment.has("originalRecurringPaymentId") && !payment.get("originalRecurringPaymentId").isJsonNull()) {
				if (newPaymentFound) {
					throw error("Found multiple payments with originalRecurringPaymentId", args("payment", payment));
				}
				newPaymentFound = true;

				if (!isXStatus(statusEnum)) {
					throw error("Payment with originalRecurringPaymentId " + getXStatusText(),
						args("payment", payment, "status", statusEnum));
				}

				newPaymentOriginalId = OIDFJSON.getString(payment.get("originalRecurringPaymentId"));
			} else {
				if (originalPaymentFound) {
					throw error("Found multiple payments without originalRecurringPaymentId", args("payment", payment));
				}
				originalPaymentFound = true;

				if (statusEnum != RecurringPaymentsStatusEnum.RJCT) {
					throw error("Payment without originalRecurringPaymentId must have RJCT status",
						args("payment", payment, "status", statusEnum, "expected", "RJCT"));
				}

				originalPaymentId = OIDFJSON.getString(
					Optional.ofNullable(payment.get("recurringPaymentId"))
						.orElseThrow(() -> error("Original payment does not have recurringPaymentId field", args("payment", payment)))
				);
			}
		}

		if (!originalPaymentFound || !newPaymentFound) {
			throw error("Did not find one original RJCT payment and one new payment with originalRecurringPaymentId",
				args("originalPaymentFound", originalPaymentFound, "newPaymentFound", newPaymentFound));
		}

		if (!newPaymentOriginalId.equals(originalPaymentId)) {
			throw error("New payment originalRecurringPaymentId does not match original payment recurringPaymentId",
				args("originalRecurringPaymentId", newPaymentOriginalId, "expected", originalPaymentId));
		}

		return env;
	}

	@Override
	protected java.util.List<RecurringPaymentsStatusEnum> getExpectedStatuses() {
		// This method is not used in the overridden evaluate method
		return java.util.List.of();
	}
}

