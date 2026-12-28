package net.openid.conformance.openbanking_brasil.testmodules.support.enrollments;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.openid.conformance.openbanking_brasil.testmodules.v2.payments.webhook.AbstractValidateWebhooksReceived;
import net.openid.conformance.testmodule.OIDFJSON;

public abstract class AbstractValidateEnrollmentEventTypeWebhooks extends AbstractValidateWebhooksReceived {

	@Override
	protected int expectedWebhooksReceivedAmount() {
		return 1;
	}

	@Override
	protected String webhookType() {
		return "enrollment";
	}

	@Override
	protected void validateWebhookEventType(JsonObject webhook) {
		validateWebhookPresent(webhook);

		String webhookBody = OIDFJSON.getString(webhook.get("body"));
		JsonObject webhookBodyJson = JsonParser.parseString(webhookBody).getAsJsonObject();
		findKeyOrError(webhookBodyJson, "data");
		JsonObject dataObject = webhookBodyJson.getAsJsonObject("data");
		findKeyOrError(dataObject, "eventType");

		String eventType = OIDFJSON.getString(dataObject.get("eventType"));
		String expectedEventType = getExpectedEventType();
		if (!expectedEventType.equals(eventType)) {
			throw error("Webhook eventType is not " + expectedEventType,
				args("expected_eventType", expectedEventType, "actual_eventType", eventType));
		}

		logSuccess("Webhook eventType is " + expectedEventType, args("eventType", eventType));
	}

	protected abstract String getExpectedEventType();
}

