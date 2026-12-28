package net.openid.conformance.openbanking_brasil.testmodules.support.ciba;

import com.google.common.base.Strings;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.AddLoggedUserNameToConsentRequest;
import net.openid.conformance.testmodule.Environment;

public class EnsureLoggedUserNameIsConfiguredForBusiness extends AbstractCondition {

	public static final String CONFIG_LABEL = "Logged User Name";

	@Override
	@PreEnvironment(required = "config", strings = CibaProductType.ENV_KEY)
	public Environment evaluate(Environment env) {
		CibaProductType productType = CibaProductType.declared(env)
			.orElseThrow(() -> error(CibaProductType.UNDECLARED_ERROR));

		String configured = env.getString("config",
			AddLoggedUserNameToConsentRequest.LOGGED_USER_NAME_CONFIG_PATH);

		if (productType != CibaProductType.BUSINESS) {
			logSuccess("The requester name is only owed for a business consent, so it is not required here "
					+ "and is not sent",
				args(CibaProductType.LOG_KEY, productType.value(),
					"configured_name", Strings.nullToEmpty(configured)));
			return env;
		}

		if (Strings.nullToEmpty(configured).isBlank()) {
			throw error("A business consent created over CIBA must carry the name of the person who requested "
					+ "the sharing, so '" + CONFIG_LABEL + "' must be set in the test configuration. Fill in the "
					+ "name that the institution will present to whoever approves the consent.",
				args(CibaProductType.LOG_KEY, productType.value()));
		}

		logSuccess("The requester name the business consent will carry is set in the test configuration",
			args(CibaProductType.LOG_KEY, productType.value(), "configured_name", configured));

		return env;
	}
}
