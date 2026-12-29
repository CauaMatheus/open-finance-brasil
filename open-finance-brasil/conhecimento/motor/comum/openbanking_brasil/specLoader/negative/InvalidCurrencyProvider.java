package net.openid.conformance.openbanking_brasil.specLoader.negative;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import net.openid.conformance.testmodule.Environment;

// Emits an invalid currency. Without a param: "XXX" (pattern-valid but not an accepted code), mirrors
// SetInvalidPaymentCurrency. With mismatchEnvRef: a valid-format code different from the referenced
// (consent) currency, mirrors SetIncorrectCurrencyPayment (BRL/ZAR).
public class InvalidCurrencyProvider implements NegativeValueProvider {

	private final String mismatchEnvRef;

	public InvalidCurrencyProvider(String mismatchEnvRef) {
		this.mismatchEnvRef = mismatchEnvRef;
	}

	public static InvalidCurrencyProvider from(JsonObject sentinel) {
		return new InvalidCurrencyProvider(NegativeSchemas.string(sentinel, "mismatchEnvRef"));
	}

	@Override
	public String id() {
		return "invalidCurrency";
	}

	@Override
	public NegativeResult produce(JsonObject leafSchema, JsonElement currentValue, Environment env) {
		if (mismatchEnvRef != null) {
			String current = env == null ? null : env.getString(mismatchEnvRef);
			if (current == null) {
				// Fail loud rather than fall through to a valid "BRL" that would silently pass the test.
				throw new NegativeProviderException("invalidCurrency mismatch requires env var '" + mismatchEnvRef + "' to be set");
			}
			String other = "BRL".equalsIgnoreCase(current) ? "ZAR" : "BRL";
			return NegativeResult.set(new JsonPrimitive(other));
		}
		return NegativeResult.set(new JsonPrimitive("XXX"));
	}
}
