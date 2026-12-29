package net.openid.conformance.openbanking_brasil.specLoader.semantic;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.util.Locale;
import java.util.Set;

// Classifies a request-body leaf so the semantic-default registry can auto-fill common OBB values.
// Keyed by field name + parent scope + a structural guard rather than a regex, because the specs carry
// no semantic x-* extensions. IBAN is absent: it occurs in no OBB write-path spec.
public enum SemanticType {

	CPF(Set.of("identification"), "document", 11),
	CNPJ(Set.of("identification"), "document", 14),
	CPF_CNPJ(Set.of("cpfCnpj"), null, 14),
	ISPB(Set.of("ispb"), null, 8),
	IBGE_TOWN_CODE(Set.of("ibgeTownCode"), null, 7),
	CURRENCY(Set.of("currency"), null, 3),
	AMOUNT(Set.of("amount"), null, 19);

	private final Set<String> fieldNames;
	private final String requiredParent;   // null => match under any parent
	private final int expectedMaxLength;   // stable structural guard

	SemanticType(Set<String> fieldNames, String requiredParent, int expectedMaxLength) {
		this.fieldNames = fieldNames;
		this.requiredParent = requiredParent;
		this.expectedMaxLength = expectedMaxLength;
	}

	// Conventional env var a run can set to supply this value, e.g. CPF -> "semantic_cpf".
	public String envKey() {
		return "semantic_" + name().toLowerCase(Locale.ROOT);
	}

	// Blank counts as unset so it falls through to synthesis, keeping the provider and the leaf
	// validator agreed on "configured" (configured only warns on drift; synthesised throws).
	public String configuredValue(Environment env) {
		if (env == null) {
			return null;
		}
		String value = env.getString(envKey());
		return (value == null || value.isEmpty()) ? null : value;
	}

	// Field name + parent property + structural guard, or null if not a recognised semantic leaf.
	public static SemanticType classify(String fieldName, String parentField, JsonObject leaf) {
		if (fieldName == null || leaf == null) {
			return null;
		}
		for (SemanticType t : values()) {
			if (!t.fieldNames.contains(fieldName)) {
				continue;
			}
			if (t.requiredParent != null && !t.requiredParent.equals(parentField)) {
				continue;
			}
			if (t.confirms(leaf)) {
				return t;
			}
		}
		return null;
	}

	// Fails closed (unclassified) when maxLength is absent or differs, so a stray same-named field
	// in a future spec gets no value rather than a wrong one.
	private boolean confirms(JsonObject leaf) {
		JsonElement type = leaf.get("type");
		if (type == null || !type.isJsonPrimitive() || !type.getAsJsonPrimitive().isString()
			|| !"string".equals(OIDFJSON.getString(type))) {
			return false;
		}
		JsonElement max = leaf.get("maxLength");
		return max != null && max.isJsonPrimitive() && max.getAsJsonPrimitive().isNumber()
			&& OIDFJSON.getInt(max) == expectedMaxLength;
	}
}
