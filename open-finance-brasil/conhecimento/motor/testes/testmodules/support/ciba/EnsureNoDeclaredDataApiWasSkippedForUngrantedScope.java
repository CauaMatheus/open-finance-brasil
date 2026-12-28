package net.openid.conformance.openbanking_brasil.testmodules.support.ciba;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

import java.util.List;

public class EnsureNoDeclaredDataApiWasSkippedForUngrantedScope extends AbstractCondition {

	@Override
	@PreEnvironment(strings = SelectCibaDataApiEndpoint.UNGRANTED_DATA_API_FAMILIES_ENV_KEY)
	public Environment evaluate(Environment env) {
		String skipped = env.getString(SelectCibaDataApiEndpoint.UNGRANTED_DATA_API_FAMILIES_ENV_KEY).trim();

		if (!skipped.isEmpty()) {
			throw error("The Directory declares data APIs for this authorisation server whose scope was not granted at "
					+ "dynamic client registration, so the suite called a lower priority data API instead. A client "
					+ "registered for the CIBA Customer Data journey should be granted the scope of every data API the "
					+ "authorisation server declares.",
				args("skipped_api_families", List.of(skipped.split(" "))));
		}

		logSuccess("Every higher priority data API the Directory declares had its scope granted at dynamic client registration");

		return env;
	}
}
