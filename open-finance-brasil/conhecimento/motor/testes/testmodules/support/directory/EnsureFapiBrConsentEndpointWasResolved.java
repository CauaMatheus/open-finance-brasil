package net.openid.conformance.openbanking_brasil.testmodules.support.directory;

import com.google.common.base.Strings;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

public class EnsureFapiBrConsentEndpointWasResolved extends AbstractCondition {

	public static final String CONSENT_FAMILY_ENV_KEY = "fapi_br_consent_family";
	public static final String DATA_CONSENTS_FAMILY = "consents";
	public static final String PAYMENT_CONSENTS_FAMILY = "payments-consents";

	private static final String DATA_CONSENTS_ENDPOINT = "^(https:\\/\\/)(.*?)(\\/open-banking\\/consents\\/v\\d+\\/consents)$";
	private static final String PAYMENT_CONSENTS_ENDPOINT = "^(https:\\/\\/)(.*?)(\\/open-banking\\/payments\\/v\\d+\\/consents)$";

	public static final String DATA_CONSENTS_VERSIONS = "3.x.x";
	public static final String PAYMENT_CONSENTS_VERSIONS = "5.x.x";

	private static final String NEITHER_FAMILY_REGISTERED =
		"The authorisation server registered in the Directory has neither the data consents family nor the payment consents family at a version this test can use, so there is no consent endpoint to run the FAPI-BR journey against";

	@Override
	@PreEnvironment(required = "config")
	@PostEnvironment(strings = CONSENT_FAMILY_ENV_KEY)
	public Environment evaluate(Environment env) {

		String consentUrl = env.getString("config", "resource.consentUrl");

		if (Strings.isNullOrEmpty(consentUrl)) {
			throw error(NEITHER_FAMILY_REGISTERED, args(
				"families_tried", DATA_CONSENTS_FAMILY + " " + DATA_CONSENTS_VERSIONS + ", "
					+ PAYMENT_CONSENTS_FAMILY + " " + PAYMENT_CONSENTS_VERSIONS));
		}

		String family;
		if (consentUrl.matches(DATA_CONSENTS_ENDPOINT)) {
			family = DATA_CONSENTS_FAMILY;
		} else if (consentUrl.matches(PAYMENT_CONSENTS_ENDPOINT)) {
			family = PAYMENT_CONSENTS_FAMILY;
		} else {
			throw error("The resolved consent endpoint matches neither the data consents nor the payment consents " +
					"shape, so there is no way to tell which kind of consent to create against it",
				args("consentUrl", consentUrl));
		}
		env.putString(CONSENT_FAMILY_ENV_KEY, family);

		logSuccess("Resolved the consent endpoint from the Directory",
			args("consentUrl", consentUrl, "family", family));

		return env;
	}
}
