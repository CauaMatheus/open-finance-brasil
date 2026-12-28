package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.common.base.Strings;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.extensions.SpringContext;
import net.openid.conformance.runner.TestRunnerSupport;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

/**
 * For manual alphanumeric-CNPJ runs, the shared software statement's only registered redirect_uri is built from the
 * participant's organisation id ({@code .../test/a/<orgId>/callback}). This rewrites the alias segment of the
 * redirect_uri with the organisation id and registers that organisation id as a routing alias for the running test,
 * so the authorization callback is routed back even though the test was created under the participant's own alias.
 * Pipeline runs use a fixed pre-registered alias and are left untouched.
 */
public class ReplaceRedirectUriAliasWithOrgIdForAlphanumericCnpj extends AbstractCondition {

	public static final String PIPELINE_ALIAS_MARKER = "cnpj_alphanumeric";

	@Override
	@PreEnvironment(strings = "redirect_uri", required = "config")
	@PostEnvironment(strings = "redirect_uri")
	public Environment evaluate(Environment env) {
		String redirectUri = env.getString("redirect_uri");
		JsonObject config = env.getObject("config");

		if (config.get("alias") == null || !config.get("alias").isJsonPrimitive()) {
			throw error("'Alias' is missing from the test configuration; it is required to build the redirect_uri.");
		}
		String alias = OIDFJSON.getString(config.get("alias"));

		if (alias.contains(PIPELINE_ALIAS_MARKER)) {
			logSuccess("Alias is a pipeline alphanumeric-CNPJ alias; keeping the redirect_uri unchanged",
				args("alias", alias, "redirect_uri", redirectUri));
			return env;
		}

		String orgId = env.getString("config", "resource.brazilOrganizationId");
		if (Strings.isNullOrEmpty(orgId)) {
			throw error("'Resource server organization id' field is missing from the 'Resource' section in the "
				+ "test configuration; it is required to build the redirect_uri for alphanumeric-CNPJ tests.");
		}

		String aliasSegment = "/a/" + alias;
		if (!redirectUri.contains(aliasSegment)) {
			throw error("Could not find the alias segment in the redirect_uri, so the organisation id could not be applied",
				args("alias", alias, "alias_segment", aliasSegment, "redirect_uri", redirectUri));
		}

		String updatedRedirectUri = redirectUri.replace(aliasSegment, "/a/" + orgId);
		env.putString("redirect_uri", updatedRedirectUri);

		SpringContext.getBean(TestRunnerSupport.class).addAlias(orgId, getTestId());

		logSuccess("Replaced the alias in the redirect_uri with the organisation id and registered it as a routing alias",
			args("alias", alias, "organisation_id", orgId, "redirect_uri", updatedRedirectUri));
		return env;
	}
}
