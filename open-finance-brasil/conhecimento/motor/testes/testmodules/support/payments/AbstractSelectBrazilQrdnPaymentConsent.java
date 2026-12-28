package net.openid.conformance.openbanking_brasil.testmodules.support.payments;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

public abstract class AbstractSelectBrazilQrdnPaymentConsent extends AbstractCondition {

	protected abstract String getSourceKey();

	@Override
	@PreEnvironment(required = "config")
	public Environment evaluate(Environment env) {
		String sourceKey = getSourceKey();
		JsonElement source = env.getElementFromObject("config", "resource." + sourceKey);
		if (source == null || !source.isJsonObject()) {
			throw error("Could not find resource." + sourceKey + " in the configuration");
		}

		JsonObject selected = source.getAsJsonObject().deepCopy();

		env.getObject("config").getAsJsonObject("resource").add("brazilQrdnPaymentConsent", selected);
		JsonObject resource = env.getObject("resource");
		if (resource != null) {
			resource.add("brazilQrdnPaymentConsent", selected);
		}

		logSuccess("Selected " + sourceKey + " as the active brazilQrdnPaymentConsent", args(sourceKey, selected));
		return env;
	}
}
