package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5;

import com.google.gson.JsonObject;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;

import java.util.List;

public abstract class AbstractPaymentsConsentsOASValidatorV5 extends OpenApiValidator {

	@Override
	protected PayloadEnvKey getPayloadEnvKey() {
		return PayloadEnvKey.FULL_CONSENT_RESPONSE_ENV_KEY;
	}

	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/openBanking/payments/payments-5.0.0.yml";
	}

	@Override
	protected void assertSchemaSuccessfulResponseAdditionalConstraints(JsonObject body) {
		assertData(body.getAsJsonObject("data"));
	}

	protected void assertData(JsonObject data) {
		assertField1IsMutuallyExclusiveWithField2(
			data,
			"payment.date",
			"payment.schedule"
		);
		assertField1IsRequiredWhenField2HasValue2(
			data,
			"payment.details.creditorAccount.issuer",
			"payment.details.creditorAccount.accountType",
			List.of("CACC","SVGS")
		);
		assertField1IsRequiredWhenField2HasValue2(
			data,
			"debtorAccount",
			"status",
			List.of("AUTHORISED", "CONSUMED")
		);
		assertField1IsRequiredWhenField2HasValue2(
			data,
			"debtorAccount.issuer",
			"debtorAccount.accountType",
			List.of("CACC","SVGS")
		);
		assertLocalInstrumentRestrictions(data);
		assertPurposeRestrictions(data);
	}

	private void assertLocalInstrumentRestrictions(JsonObject data) {
		assertField1IsRequiredWhenField2HasValue2(
			data,
			"payment.details.proxy",
			"payment.details.localInstrument",
			List.of("INIC","DICT","QRDN","QRES","APDN","APES")
		);
		assertField2IsNotPresentWhenField1HasValue1(
			data,
			"payment.details.localInstrument",
			"MANU",
			"payment.details.proxy"
		);
		assertField1IsRequiredWhenField2HasValue2(
			data,
			"payment.details.payloadJWS",
			"payment.details.localInstrument",
			List.of("APDN","QRDN")
		);
		assertField1IsRequiredWhenField2HasValue2(
			data,
			"payment.details.qrCode",
			"payment.details.localInstrument",
			List.of("QRDN","APDN","QRES","APES")
		);
		if (data.getAsJsonObject("payment").has("schedule")) {
			assertField1HasValue1WhenField2IsPresent(
				data,
				"payment.details.localInstrument",
				List.of("MANU","DICT","QRES"),
				"payment.schedule.single"
			);
		}
	}

	private void assertPurposeRestrictions(JsonObject data) {
		assertField1IsRequiredWhenField2HasValue2(
			data,
			"payment.purpose",
			"payment.type",
			"PIX"
		);
		assertField1HasValue1WhenField2IsPresent(
			data,
			"payment.purpose",
			"SINGLE_SCHEDULED",
			"payment.schedule.single"
		);
		if (data.getAsJsonObject("payment").has("schedule")) {
			assertField1HasValue1WhenField2IsNotPresent(
				data,
				"payment.purpose",
				"RECURRENT_SCHEDULED",
				"payment.schedule.single"
			);
		}
	}
}
