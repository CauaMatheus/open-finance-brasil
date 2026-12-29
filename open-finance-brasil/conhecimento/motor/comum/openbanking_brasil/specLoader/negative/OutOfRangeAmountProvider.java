package net.openid.conformance.openbanking_brasil.specLoader.negative;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import net.openid.conformance.testmodule.Environment;

import java.math.BigDecimal;
import java.math.RoundingMode;

// Emits an out-of-range monetary amount. Modes: overMax (17 integer digits, violates the 16-digit
// amount pattern and any maximum), underMin ("0.00"), relative (a referenced/current amount plus a
// delta, mirrors SetIncorrectAmountInPayment consent+100).
public class OutOfRangeAmountProvider implements NegativeValueProvider {

	private static final String OVER_MAX = "99999999999999999.99";

	private final String mode;
	private final String delta;
	private final String envRef;

	public OutOfRangeAmountProvider(String mode, String delta, String envRef) {
		this.mode = mode;
		this.delta = delta;
		this.envRef = envRef;
	}

	public static OutOfRangeAmountProvider from(JsonObject sentinel) {
		return new OutOfRangeAmountProvider(
			NegativeSchemas.string(sentinel, "mode"),
			NegativeSchemas.string(sentinel, "delta"),
			NegativeSchemas.string(sentinel, "envRef")
		);
	}

	@Override
	public String id() {
		return "outOfRangeAmount";
	}

	@Override
	public NegativeResult produce(JsonObject leafSchema, JsonElement currentValue, Environment env) {
		if ("relative".equals(mode)) {
			String base = (envRef != null && env != null) ? env.getString(envRef) : NegativeSchemas.stringValue(currentValue);
			if (base == null) {
				throw new NegativeProviderException("relative amount requires an envRef value or a current value");
			}
			BigDecimal result;
			try {
				result = new BigDecimal(base)
					.add(new BigDecimal(delta == null ? "100" : delta))
					.setScale(2, RoundingMode.HALF_UP);
			} catch (NumberFormatException e) {
				throw new NegativeProviderException("relative amount could not parse base '" + base
					+ "' or delta '" + delta + "'", e);
			}
			return NegativeResult.set(new JsonPrimitive(result.toPlainString()));
		}
		if ("underMin".equals(mode)) {
			return NegativeResult.set(new JsonPrimitive("0.00"));
		}
		return NegativeResult.set(new JsonPrimitive(OVER_MAX));
	}
}
