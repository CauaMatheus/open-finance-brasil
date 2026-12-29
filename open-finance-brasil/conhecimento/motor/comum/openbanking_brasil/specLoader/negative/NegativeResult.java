package net.openid.conformance.openbanking_brasil.specLoader.negative;

import com.google.gson.JsonElement;

// Outcome of a NegativeValueProvider: either SET a value at the bound path, or OMIT (remove) a field.
// Remove is not expressible as a value, hence the union.
public final class NegativeResult {

	public enum Kind { SET, OMIT }

	private final Kind kind;
	private final JsonElement value;       // SET only
	private final String omitChildKey;     // OMIT: the child key to remove under the target path

	private NegativeResult(Kind kind, JsonElement value, String omitChildKey) {
		this.kind = kind;
		this.value = value;
		this.omitChildKey = omitChildKey;
	}

	public static NegativeResult set(JsonElement value) {
		return new NegativeResult(Kind.SET, value, null);
	}

	public static NegativeResult omitChild(String childKey) {
		return new NegativeResult(Kind.OMIT, null, childKey);
	}

	public boolean isOmit() {
		return kind == Kind.OMIT;
	}

	public JsonElement value() {
		return value;
	}

	// The dot-path to remove for an OMIT result, given the sentinel's target path.
	public String effectiveDotPath(String targetDotPath) {
		return targetDotPath + "." + omitChildKey;
	}
}
