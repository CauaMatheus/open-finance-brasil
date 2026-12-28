package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;
import net.openid.conformance.testmodule.OIDFJSON;

import java.util.List;

public abstract class AbstractPaymentsPixOASValidatorV5 extends OpenApiValidator {

	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/openBanking/payments/payments-5.0.0.yml";
	}

	@Override
	protected void assertSchemaSuccessfulResponseAdditionalConstraints(JsonObject body) {
		assertData(body.getAsJsonObject("data"));
	}

	protected void assertData(JsonObject data) {
		assertField1IsRequiredWhenField2HasValue2(
			data,
			"proxy",
			"localInstrument",
			List.of("INIC","DICT","QRDN","QRES","APDN","APES")
		);
		assertField2IsNotPresentWhenField1HasValue1(
			data,
			"localInstrument",
			"MANU",
			"proxy"
		);
		assertField1IsRequiredWhenField2HasValue2(
			data,
			"creditorAccount.issuer",
			"creditorAccount.accountType",
			List.of("CACC","SVGS")
		);
		assertField1IsRequiredWhenField2HasValue2(
			data,
			"debtorAccount.issuer",
			"debtorAccount.accountType",
			List.of("CACC","SVGS")
		);
		assertField1IsRequiredWhenField2HasValue2(
			data,
			"rejectionReason",
			"status",
			"RJCT"
		);
		assertTransactionIdentificationRestrictions(data);
	}

	private void assertTransactionIdentificationRestrictions(JsonObject data) {
		assertField2IsNotPresentWhenField1HasValue1(
			data,
			"localInstrument",
			List.of("MANU","DICT"),
			"transactionIdentification"
		);
		assertField1IsRequiredWhenField2HasValue2(
			data,
			"transactionIdentification",
			"localInstrument",
			List.of("INIC","QRDN","APDN")
		);

		JsonElement trIdEl = data.get("transactionIdentification");
		String localInstrument = OIDFJSON.getString(data.get("localInstrument"));
		if (trIdEl != null)  {
			int nCharacters = OIDFJSON.getString(trIdEl).length();
			assertTransactionIdentificationSize(localInstrument, List.of("INIC","QRES","APES"), nCharacters, 1, 25);
			assertTransactionIdentificationSize(localInstrument, List.of("QRDN","APDN"), nCharacters, 26, 35);
		}
	}

	private void assertTransactionIdentificationSize(String localInstrument, List<String> localInstruments, int nCharacters, int floor, int roof) {
		if (localInstruments.contains(localInstrument) && (nCharacters < floor || nCharacters > roof)) {
			throw error(String.format("transactionIdentification should have between %d and %d characters when localInstrument is %s", floor, roof, localInstruments),
				args("localInstrument", localInstrument, "characters", nCharacters));
		}
	}
}
