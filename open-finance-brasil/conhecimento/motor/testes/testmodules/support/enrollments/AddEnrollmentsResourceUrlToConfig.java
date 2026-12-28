package net.openid.conformance.openbanking_brasil.testmodules.support.enrollments;

import com.google.gson.JsonElement;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;
import org.apache.commons.lang3.StringUtils;

import java.util.Map;

/**
 * The base FAPI resource setup extracts the mTLS test values from resource.resourceUrl. The enrollments flow only
 * configures resource.enrollmentsUrl, so we derive resourceUrl from it (the enrollments endpoint host is the
 * resource being protected). In the hosted (YACS) environment ConfigFilter fills this in; locally it must be set.
 */
public class AddEnrollmentsResourceUrlToConfig extends AbstractCondition {
	@Override
	@PreEnvironment(required = "config")
	public Environment evaluate(Environment env) {
		String configuredResourceUrl = env.getString("config", "resource.resourceUrl");
		if (StringUtils.isNotBlank(configuredResourceUrl)) {
			logSuccess("resourceUrl is already present in the configuration and was left unchanged",
				Map.of("resourceUrl", configuredResourceUrl));
			return env;
		}

		JsonElement enrollmentsUrlElement = env.getElementFromObject("config", "resource.enrollmentsUrl");
		if (enrollmentsUrlElement == null) {
			throw error("'Enrollments Endpoint' field is missing from the 'Resource' section in the test configuration");
		}
		String enrollmentsUrl = OIDFJSON.getString(enrollmentsUrlElement);
		env.putString("config", "resource.resourceUrl", enrollmentsUrl);
		logSuccess("resourceUrl was derived from enrollmentsUrl and added to the config", Map.of("resourceUrl", enrollmentsUrl));
		return env;
	}
}
