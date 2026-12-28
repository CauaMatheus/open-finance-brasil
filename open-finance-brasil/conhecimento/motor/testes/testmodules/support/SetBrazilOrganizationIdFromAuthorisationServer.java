package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.common.base.Strings;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.extensions.SpringContext;
import net.openid.conformance.extensions.yacs.ParticipantsService;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.util.Map;

/**
 * Derives the participant's organisation id from the authorisation server id (which the participant provides in the
 * test configuration via the UI) and writes it to {@code resource.brazilOrganizationId}.
 *
 * <p>The alphanumeric-CNPJ tests need the organisation id for two downstream steps that read
 * {@code resource.brazilOrganizationId}: {@link EnsureWellKnownUriIsRegistered} and
 * {@link ReplaceRedirectUriAliasWithOrgIdForAlphanumericCnpj} (which rewrites the alias segment of the redirect_uri
 * with the organisation id). The organisation id is not something the participant can reasonably know, so it must not
 * be a configuration field; instead it is looked up here from the Directory Participants list, where each
 * authorisation server belongs to exactly one organisation. This reuses the same {@link ParticipantsService} already
 * used by {@link GetAuthServerFromAuthorisationServerId}.</p>
 *
 * <p>Pipeline runs use a fixed alias marker and carry their own configuration, so this condition is a no-op there to
 * keep the pipeline behaviour unchanged.</p>
 */
public class SetBrazilOrganizationIdFromAuthorisationServer extends AbstractCondition {

	public static final String ORGANISATION_ID_KEY = "OrganisationId";

	@Override
	@PreEnvironment(required = "config")
	@PostEnvironment(required = "config")
	public Environment evaluate(Environment env) {
		JsonObject config = env.getObject("config");

		if (config.has("alias") && config.get("alias").isJsonPrimitive()) {
			String alias = OIDFJSON.getString(config.get("alias"));
			if (alias.contains(ReplaceRedirectUriAliasWithOrgIdForAlphanumericCnpj.PIPELINE_ALIAS_MARKER)) {
				logSuccess("Alias is a pipeline alphanumeric-CNPJ alias; leaving resource.brazilOrganizationId unchanged",
					args("alias", alias));
				return env;
			}
		}

		String authorisationServerId = getStringFromEnvironment(env, "config", "server.authorisationServerId",
			"Config authorisationServerId Field");

		ParticipantsService participantsService = getParticipantsService();
		Map<String, Object> authServer = participantsService.authorisationServerForId(authorisationServerId)
			.orElseThrow(() -> error("Could not find Authorisation Server with provided Authorisation Server ID in the Directory Participants List",
				args("AuthorisationServerId", authorisationServerId)));

		Object orgIdValue = authServer.get(ORGANISATION_ID_KEY);
		String organisationId = orgIdValue == null ? null : String.valueOf(orgIdValue);
		if (Strings.isNullOrEmpty(organisationId)) {
			throw error("The Authorisation Server entry in the Directory Participants List does not contain an OrganisationId",
				args("AuthorisationServerId", authorisationServerId));
		}

		JsonObject resource = config.getAsJsonObject("resource");
		if (resource == null) {
			resource = new JsonObject();
			config.add("resource", resource);
		}
		resource.addProperty("brazilOrganizationId", organisationId);

		logSuccess("Derived the organisation id from the authorisation server id and set resource.brazilOrganizationId",
			args("AuthorisationServerId", authorisationServerId, "brazilOrganizationId", organisationId));
		return env;
	}

	private ParticipantsService getParticipantsService() {
		return SpringContext.getBean(ParticipantsService.class);
	}
}
