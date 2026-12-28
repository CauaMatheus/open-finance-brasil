package net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public abstract class AbstractPreparePortabilityPaymentRequest extends AbstractCondition {

	@Override
	@PreEnvironment(required = "resource")
	@PostEnvironment(required = "resource_request_entity_claims")
	public Environment evaluate(Environment env) {

		String portabilityId = env.getString("portability_id");
		String contractOutstandingBalance = env.getString("contract_outstanding_balance");

		String finalAmount = calculatePaymentAmount(contractOutstandingBalance);

		JsonObject amountObj = new JsonObject();
		amountObj.addProperty("amount", finalAmount);
		amountObj.addProperty("currency", "BRL");

		JsonObject data = new JsonObject();
		data.addProperty("portabilityId", portabilityId);
		data.add("paymentAmount", amountObj);

		Instant baseDateRough = Instant.now();
		Instant baseDate = baseDateRough.minusNanos(baseDateRough.getNano());
		String paymentDateTime = DateTimeFormatter.ISO_OFFSET_DATE_TIME.withZone(ZoneId.of("UTC")).format(baseDate);

		data.addProperty("paymentDateTime", paymentDateTime);
		data.addProperty("transactionId", getTransactionId());

		JsonObject request = new JsonObject();
		request.add("data", data);

		env.putObject("resource_request_entity_claims", request);
		logSuccess("Prepared portability payment request", request);

		return env;
	}

	protected String getTransactionId() {
		return "STR" + System.currentTimeMillis();
	}

	protected abstract String calculatePaymentAmount(String contractOutstandingBalance);

}
