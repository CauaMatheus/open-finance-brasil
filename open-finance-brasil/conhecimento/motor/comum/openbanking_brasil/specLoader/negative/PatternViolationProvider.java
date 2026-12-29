package net.openid.conformance.openbanking_brasil.specLoader.negative;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import net.openid.conformance.testmodule.Environment;

import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

// Emits a string that violates the leaf's pattern, derived from the leaf itself (works at any
// pattern-constrained field). Replaces SetCreditorCnpjToAlphanumeric et al.
public class PatternViolationProvider implements NegativeValueProvider {

	private static final char[] INJECTS = {'#', ' ', 'A', '!', 'Z', '.', '-', '\u4E2D'};

	@Override
	public String id() {
		return "patternViolation";
	}

	@Override
	public NegativeResult produce(JsonObject leafSchema, JsonElement currentValue, Environment env) {
		String pattern = NegativeSchemas.string(leafSchema, "pattern");
		if (pattern == null) {
			throw new NegativeProviderException("patternViolation requires a leaf with a pattern");
		}
		Pattern compiled;
		try {
			compiled = Pattern.compile(pattern);
		} catch (PatternSyntaxException e) {
			throw new NegativeProviderException("patternViolation could not compile the leaf pattern '" + pattern + "'", e);
		}
		String seed = NegativeSchemas.stringValue(currentValue);
		if (seed == null) {
			String example = NegativeSchemas.string(leafSchema, "example");
			seed = example != null ? example : "0";
		}
		for (char c : INJECTS) {
			String prefixed = c + seed;
			if (!compiled.matcher(prefixed).matches()) {
				return NegativeResult.set(new JsonPrimitive(prefixed));
			}
			String suffixed = seed + c;
			if (!compiled.matcher(suffixed).matches()) {
				return NegativeResult.set(new JsonPrimitive(suffixed));
			}
		}
		String fallback = "###" + seed + "###";
		if (compiled.matcher(fallback).matches()) {
			throw new NegativeProviderException("patternViolation could not synthesise a value violating '" + pattern
				+ "'; the pattern is too permissive - use tooLong, wrongType or missingRequired on this leaf");
		}
		return NegativeResult.set(new JsonPrimitive(fallback));
	}
}
