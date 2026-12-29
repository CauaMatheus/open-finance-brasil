package net.openid.conformance.openbanking_brasil.specLoader.negative;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import net.openid.conformance.testmodule.Environment;

// Emits a string that violates the leaf's maxLength (tooLong) or minLength (tooShort), using a fill
// character consistent with the leaf's pattern so only length is violated. Covers the length /
// page-size negative bucket.
public class LengthViolationProvider implements NegativeValueProvider {

	private final boolean tooLong;

	public LengthViolationProvider(boolean tooLong) {
		this.tooLong = tooLong;
	}

	public static LengthViolationProvider from(JsonObject sentinel) {
		return new LengthViolationProvider(!"tooShort".equalsIgnoreCase(NegativeSchemas.string(sentinel, "mode")));
	}

	@Override
	public String id() {
		return "lengthViolation";
	}

	@Override
	public NegativeResult produce(JsonObject leafSchema, JsonElement currentValue, Environment env) {
		Integer max = NegativeSchemas.intVal(leafSchema, "maxLength");
		Integer min = NegativeSchemas.intVal(leafSchema, "minLength");
		// Prefer a character from the current (valid) value so a variable-length pattern's charset stays
		// satisfied and only the length is violated; fall back to the pattern-based digit/alpha heuristic.
		String base = NegativeSchemas.stringValue(currentValue);
		char fill = (base != null && !base.isEmpty()) ? base.charAt(0) : (digitPattern(leafSchema) ? '1' : 'a');
		if (tooLong) {
			if (max == null) {
				throw new NegativeProviderException("lengthViolation(tooLong) requires a leaf maxLength");
			}
			return NegativeResult.set(new JsonPrimitive(String.valueOf(fill).repeat(max + 1)));
		}
		if (min == null || min <= 0) {
			throw new NegativeProviderException("lengthViolation(tooShort) requires a leaf minLength > 0");
		}
		return NegativeResult.set(new JsonPrimitive(String.valueOf(fill).repeat(min - 1)));
	}

	private boolean digitPattern(JsonObject leafSchema) {
		String pattern = NegativeSchemas.string(leafSchema, "pattern");
		return pattern != null && (pattern.contains("\\d") || pattern.contains("[0-9]"));
	}
}
