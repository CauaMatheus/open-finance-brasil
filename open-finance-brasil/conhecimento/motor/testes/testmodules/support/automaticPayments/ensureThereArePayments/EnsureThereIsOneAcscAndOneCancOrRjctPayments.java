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
import java.util.Set;

public class EnsureThereIsOneAcscAndOneCancOrRjctPayments extends AbstractEnsureThereArePayments {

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


		Set<RecurringPaymentsStatusEnum> foundStatuses = EnumSet.noneOf(RecurringPaymentsStatusEnum.class);

		for (JsonElement paymentElement : data) {
			JsonObject payment = paymentElement.getAsJsonObject();
			String status = OIDFJSON.getString(
				Optional.ofNullable(payment.get("status"))
					.orElseThrow(() -> error("Payment does not have status field", args("payment", payment)))
			);

			if (status.equals("RJCT")) {
				String rejectionReasonCode = extractRejectionReasonCodeFromPayment(payment);
				if (!rejectionReasonCode.equals("CONSENTIMENTO_REVOGADO")) {
					throw error("Rejection reason code returned in the response does not match the expected rejection reason code",
						args("rejection reason code", rejectionReasonCode, "expected rejection reason code", "CONSENTIMENTO_REVOGADO"));
				}
			}

			RecurringPaymentsStatusEnum statusEnum = convertStatusStringToEnum(status);
			foundStatuses.add(statusEnum);
		}

		// Must contain ACSC
		if (!foundStatuses.contains(RecurringPaymentsStatusEnum.ACSC)) {
			throw error("Missing required status: ACSC", args("statusesFound", foundStatuses));
		}

		// Must contain either CANC or RJCT
		boolean hasCancelOrReject = foundStatuses.contains(RecurringPaymentsStatusEnum.CANC) ||
			foundStatuses.contains(RecurringPaymentsStatusEnum.RJCT);

		if (!hasCancelOrReject) {
			throw error("Missing required second status (either CANC or RJCT)", args("statusesFound", foundStatuses));
		}


		return env;
	}

	protected String extractRejectionReasonCodeFromPayment(JsonObject payment) {
		return Optional.ofNullable(payment.getAsJsonObject("rejectionReason"))
			.map(rejectionReason -> rejectionReason.get("code"))
			.map(OIDFJSON::getString)
			.orElseThrow(() -> error("Unable to find rejection reason code for a payment with \"RJCT\" status",
				args("payment", payment)));
	}
}
