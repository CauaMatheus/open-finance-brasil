package net.openid.conformance.openbanking_brasil.testmodules.support.enrollments;

import com.google.gson.JsonElement;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.util.Arrays;
import java.util.List;

public abstract class AbstractEnsureTokenEndpointResponseContainsScope extends AbstractCondition {

	@Override
	@PreEnvironment(required = "token_endpoint_response")
	public Environment evaluate(Environment env) {
		JsonElement scopeElement = env.getElementFromObject("token_endpoint_response", "scope");
		if (scopeElement == null) {
			logSuccess("The token endpoint response omits the optional 'scope' field, which is conformant per "
				+ "RFC 6749 §5.1: the granted scope is unchanged, so the originally-granted scopes are retained.");
			return env;
		}

		String scopeString = OIDFJSON.getString(scopeElement);
		List<String> scopes = Arrays.asList(scopeString.split(" "));

		String expectedScope = getExpectedScope();

		if (scopes.contains(expectedScope)) {
			logSuccess(String.format("The scope field from token endpoint response contains '%s', as expected.", expectedScope),
				args("scope", scopeString, "expected_scope", expectedScope));
		} else {
			throw error(String.format("The scope field from token endpoint response does not contain '%s'.", expectedScope),
				args("scope", scopeString, "expected_scope", expectedScope));
		}

		return env;
	}

	protected abstract String getExpectedScope();
}
