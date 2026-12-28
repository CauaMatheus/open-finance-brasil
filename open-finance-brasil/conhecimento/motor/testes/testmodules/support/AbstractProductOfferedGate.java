package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

/**
 * Reusable gate for a mandatory, self-declared boolean configuration field
 * ("does the institution offer this product?"). Reads the field named by
 * {@link #getConfigField()}, requires it to be present, tolerates either a JSON
 * boolean or the strings "true"/"false", and stores the normalised value under
 * {@link #IS_PRODUCT_OFFERED_ENV_KEY}. It does NOT skip the module — the consuming module
 * decides the skip polarity and message from the stored value.
 */
public abstract class AbstractProductOfferedGate extends AbstractCondition {

	public static final String IS_PRODUCT_OFFERED_ENV_KEY = "is_product_offered";

	protected abstract String getConfigField();

	protected abstract String getFieldLabel();

	@Override
	@PreEnvironment(required = "config")
	@PostEnvironment(strings = IS_PRODUCT_OFFERED_ENV_KEY)
	public Environment evaluate(Environment env) {
		JsonElement e = env.getElementFromObject("config", getConfigField());
		Boolean value = parseTolerant(e);
		if (value == null) {
			throw error("The '" + getFieldLabel() + "' field is required in the "
				+ "test configuration and must be set to true or false.");
		}
		env.putString(IS_PRODUCT_OFFERED_ENV_KEY, String.valueOf(value));
		logSuccess("'" + getFieldLabel() + "' self-declaration read from configuration",
			args("value", value));
		return env;
	}

	private Boolean parseTolerant(JsonElement e) {
		if (e == null || !e.isJsonPrimitive()) {
			return null;
		}
		JsonPrimitive p = e.getAsJsonPrimitive();
		if (p.isBoolean()) {
			return OIDFJSON.getBoolean(e);
		}
		if (p.isString()) {
			String s = OIDFJSON.getString(e).trim();
			if ("true".equalsIgnoreCase(s)) {
				return Boolean.TRUE;
			}
			if ("false".equalsIgnoreCase(s)) {
				return Boolean.FALSE;
			}
		}
		return null;
	}
}
