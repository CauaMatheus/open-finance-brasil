package net.openid.conformance.openbanking_brasil.specLoader.semantic;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

// cpfCnpj: CPF or numeric CNPJ. Configured value wins, else a valid CPF (BrazilianDocumentGenerator
// also exposes cnpj() for the juridical variant).
public class CpfCnpjValueProvider extends AbstractSemanticValueProvider {

	@Override
	public SemanticType type() {
		return SemanticType.CPF_CNPJ;
	}

	@Override
	protected JsonElement synthesize(JsonObject leafSchema) {
		return new JsonPrimitive(BrazilianDocumentGenerator.cpf());
	}
}
