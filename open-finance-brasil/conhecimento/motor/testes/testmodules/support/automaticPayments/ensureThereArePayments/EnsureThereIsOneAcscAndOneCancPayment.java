package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensureThereArePayments;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.enums.RecurringPaymentsStatusEnum;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.util.EnumSet;
import java.util.List;
import java.util.Optional;

public class EnsureThereIsOneAcscAndOneCancPayment extends AbstractEnsureThereArePayments {

	@Override
	protected List<RecurringPaymentsStatusEnum> getExpectedStatuses() {
		return List.of(RecurringPaymentsStatusEnum.ACSC);
	}

	@Override
	@PreEnvironment(required = RESPONSE_ENV_KEY)
	public Environment evaluate(Environment env) {
		JsonObject body = extractBodyFromEnv(env);
		JsonArray data = body.getAsJsonArray("data");

		if (data.size() != 2) {
			throw error("Expected exactly 2 payments", args("actual", data.size()));
		}

		EnumSet<RecurringPaymentsStatusEnum> foundStatuses = EnumSet.noneOf(RecurringPaymentsStatusEnum.class);

		for (JsonElement paymentElement : data) {
			JsonObject payment = paymentElement.getAsJsonObject();
			String status = OIDFJSON.getString(
				Optional.ofNullable(payment.get("status"))
					.orElseThrow(() -> error("Payment does not have status field", args("payment", payment)))
			);

			if (status.equals("CANC")) {
				String cancellationReasonCode = extractCancellationReasonCodeFromPayment(payment);
				if (!cancellationReasonCode.equals("CANCELADO_AGENDAMENTO")) {
					throw error("Cancellation reason code returned in the response does not match the expected cancellation reason code",
						args("cancellation reason code", cancellationReasonCode, "expected cancellation reason code", "CANCELADO_AGENDAMENTO"));
				}
			}

			RecurringPaymentsStatusEnum statusEnum = convertStatusStringToEnum(status);
			foundStatuses.add(statusEnum);
		}

		// Must contain ACSC
		if (!foundStatuses.contains(RecurringPaymentsStatusEnum.ACSC)) {
			throw error("Missing required status: ACSC", args("statusesFound", foundStatuses));
		}

		// Must contain either CANC
		if (!foundStatuses.contains(RecurringPaymentsStatusEnum.CANC)) {
			throw error("Missing required second status: CANC", args("statusesFound", foundStatuses));
		}

		return env;
	}

	protected String extractCancellationReasonCodeFromPayment(JsonObject payment) {
		return Optional.ofNullable(payment.getAsJsonObject("cancellation"))
			.map(cancellationReason -> cancellationReason.get("reason"))
			.map(OIDFJSON::getString)
			.orElseThrow(() -> error("Unable to find cancellation reason code for a payment with \"CANC\" status",
				args("payment", payment)));
	}
}
