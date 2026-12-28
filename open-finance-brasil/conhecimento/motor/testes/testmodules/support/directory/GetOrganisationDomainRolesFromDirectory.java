package net.openid.conformance.openbanking_brasil.testmodules.support.directory;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.extensions.SpringContext;
import net.openid.conformance.extensions.yacs.ParticipantsService;
import net.openid.conformance.testmodule.Environment;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class GetOrganisationDomainRolesFromDirectory extends AbstractCondition {

	public static final String ORGANISATION_ROLES = "organisation_roles";

	@Override
	@PreEnvironment(required = "config")
	@PostEnvironment(required = ORGANISATION_ROLES)
	public Environment evaluate(Environment env) {
		String organisationId = getStringFromEnvironment(env, "config", "resource.brazilOrganizationId", "Config brazilOrganizationId Field");
		organisationId = organisationId.replaceAll("-", "_");

		ParticipantsService participantsService = getParticipantsService();
		Set<Map> orgs = participantsService.orgsFor(Set.of(organisationId));
		if (orgs.isEmpty()) {
			throw error("Could not find the organisation in the Directory Participants List",
				args("OrganisationID", organisationId));
		}

		JsonArray roles = new JsonArray();
		for (Map org : orgs) {
			List<Map> orgDomainRoleClaims = (List<Map>) org.get("OrgDomainRoleClaims");
			if (orgDomainRoleClaims == null) {
				continue;
			}
			for (Map claim : orgDomainRoleClaims) {
				String role = (String) claim.get("Role");
				String status = (String) claim.get("Status");
				if (role != null && "Active".equals(status)) {
					roles.add(role);
				}
			}
		}

		JsonObject organisationRoles = new JsonObject();
		organisationRoles.add("Roles", roles);
		env.putObject(ORGANISATION_ROLES, organisationRoles);

		logSuccess("All the organisation ROLEs have been extracted from the directory",
			args("roles", roles, "OrganisationID", organisationId));

		return env;
	}

	private ParticipantsService getParticipantsService() {
		return SpringContext.getBean(ParticipantsService.class);
	}
}
