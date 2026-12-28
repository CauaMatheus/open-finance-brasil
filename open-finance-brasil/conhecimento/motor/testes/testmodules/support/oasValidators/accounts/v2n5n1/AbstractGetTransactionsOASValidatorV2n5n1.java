package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.accounts.v2n5n1;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;
import net.openid.conformance.testmodule.OIDFJSON;
import net.openid.conformance.util.field.ExtraField;
import org.springframework.http.HttpMethod;

import java.util.List;

public abstract class AbstractGetTransactionsOASValidatorV2n5n1 extends OpenApiValidator {

	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/openBanking/accounts/swagger-accounts-2.5.1.yml";
	}

	@Override
	protected HttpMethod getEndpointMethod() {
		return HttpMethod.GET;
	}
	private final List<String> debitTypes = List.of("TED", "PIX", "TRANSFERENCIA_MESMA_INSTITUICAO", "BOLETO", "CONVENIO_ARRECADACAO");
	private final List<String> creditTypes = List.of("TED", "PIX", "TRANSFERENCIA_MESMA_INSTITUICAO", "FOLHA_PAGAMENTO");

	@Override
	protected void assertSchemaSuccessfulResponseAdditionalConstraints(JsonObject body) {
		for(JsonElement dataElement : body.getAsJsonArray("data")) {
			JsonObject data = dataElement.getAsJsonObject();
			this.assertTypeAndPartieCnpjCpfConstraint(data);
			this.assertTransactionIdPlaceholderConstraint(data);
			assertField1IsRequiredWhenField2HasValue2(
				data,
				"typeAdditionalInfo",
				"type",
				"OUTROS"
			);
		}
	}

	protected void assertTypeAndPartieCnpjCpfConstraint(JsonObject data) {
		String type = OIDFJSON.getString(data.get("type"));
		String creditDebitType = OIDFJSON.getString(data.get("creditDebitType"));
		boolean mandatory = debitTypes.contains(type) && "DEBITO".equals(creditDebitType) ||
			creditTypes.contains(type) && "CREDITO".equals(creditDebitType);
		if (mandatory && data.get("partieCnpjCpf") == null) {
			throw error(String.format("data.partieCnpjCpf is required when data.type is %s and data.creditDebitType is %s", type, creditDebitType));
		}
		var transaction = OIDFJSON.toObject(data.get("transactionAmount"));
		if (type.equals("DEPOSITO") && Double.parseDouble(OIDFJSON.getString(transaction.get("amount"))) > 2000.00 && data.get("partieCnpjCpf") == null) {
			throw error("data.partieCnpjCpf is mandatory when data.type is DEPOSITO and the transaction amount exceeds R$2,000");
		}
		assertField1isRequiredWhenField2IsPresent(data, "codeISPB", "partieCnpjCpf");
	}

	protected void assertTransactionIdPlaceholderConstraint(JsonObject data) {
		if (data.get("transactionId") == null) {
			return;
		}
		if ("0000000000".equals(OIDFJSON.getString(data.get("transactionId")))
				&& "TRANSACAO_EFETIVADA".equals(OIDFJSON.getString(data.get("completedAuthorisedPaymentType")))) {
			throw error("data.transactionId placeholder '0000000000' must not be used when completedAuthorisedPaymentType is TRANSACAO_EFETIVADA");
		}
	}

	@Override
	protected ExtraField getExtraField() {
		return new ExtraField.Builder()
			.setPattern("^([A-Z]{4})(-)(.*)$")
			.build();
	}
}