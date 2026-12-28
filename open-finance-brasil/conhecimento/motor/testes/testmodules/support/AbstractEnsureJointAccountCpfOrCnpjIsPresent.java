package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;
import net.openid.conformance.util.JsonObjectBuilder;

import java.util.Optional;

public abstract class AbstractEnsureJointAccountCpfOrCnpjIsPresent extends AbstractCondition {

	@Override
	@PreEnvironment(required = "config")
	public Environment evaluate(Environment env) {
		JsonElement cpf = env.getElementFromObject("config", "conditionalResources.brazilCpfJointAccount");
		JsonElement cnpj = env.getElementFromObject("config", "conditionalResources.brazilCnpjJointAccount");

		if (cpf == null && cnpj == null) {
			env.putBoolean("continue_test", false);
			throw error("Brazil CPF and CNPJ for Joint Account field is empty. Institution is assumed to not have this functionality");
		}

		JsonObject brazilPaymentConsent = requireConsentData(env, "resource.brazilPaymentConsent.data");
		JsonObject brazilQrdnPaymentConsent = shouldWriteToBrazilQrdnPaymentConsent()
			? requireConsentData(env, "resource.brazilQrdnPaymentConsent.data")
			: null;
		JsonObject resource = shouldUpdateResourceIdentifications()
			? env.getElementFromObject("config", "resource").getAsJsonObject()
			: null;

		if (cpf != null) {
			String cpfValue = OIDFJSON.getString(cpf);
			JsonObject loggedUser = new JsonObjectBuilder()
				.addField("document.identification", cpfValue)
				.addField("document.rel", "CPF")
				.build();

			brazilPaymentConsent.add("loggedUser", loggedUser);
			if (brazilQrdnPaymentConsent != null) {
				brazilQrdnPaymentConsent.add("loggedUser", loggedUser);
			}
			if (resource != null) {
				resource.addProperty("loggedUserIdentification", cpfValue);
			}
			logSuccess("Brazil CPF for Joint Account field is present and added", args("loggedUser", loggedUser));
		}

		if (cnpj != null) {
			String cnpjValue = OIDFJSON.getString(cnpj);
			JsonObject businessEntity = new JsonObjectBuilder()
				.addField("document.identification", cnpjValue)
				.addField("document.rel", "CNPJ")
				.build();

			brazilPaymentConsent.add("businessEntity", businessEntity);
			if (brazilQrdnPaymentConsent != null) {
				brazilQrdnPaymentConsent.add("businessEntity", businessEntity);
			}
			if (resource != null) {
				resource.addProperty("businessEntityIdentification", cnpjValue);
			}
			logSuccess("Brazil CNPJ for Joint Account field is present and added", args("businessEntity", businessEntity));
		}

		return env;
	}

	protected boolean shouldWriteToBrazilQrdnPaymentConsent() {
		return false;
	}

	protected boolean shouldUpdateResourceIdentifications() {
		return false;
	}

	private JsonObject requireConsentData(Environment env, String path) {
		return Optional.ofNullable(env.getElementFromObject("config", path))
			.orElseThrow(() -> error("Could not find " + path))
			.getAsJsonObject();
	}
}
