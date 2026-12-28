package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.BodyExtractor;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFGroupingEnum;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.PermissionsEnum;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.text.ParseException;
import java.util.Arrays;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

public class EnsureReturnedPermissionsAreCompleteRequestedGroupings extends AbstractCondition {

	@Override
	@PreEnvironment(required = "consent_endpoint_response_full", strings = "consent_permissions")
	public Environment evaluate(Environment env) {
		JsonElement body;
		try {
			body = BodyExtractor.bodyFrom(env, "consent_endpoint_response_full")
				.orElseThrow(() -> error("Could not extract body from response"));
		} catch (ParseException e) {
			throw error("Could not parse body");
		}

		JsonElement data = body.getAsJsonObject().get("data");
		if (data == null || !data.isJsonObject()) {
			throw error("Data element is missing in the body", args("body", body));
		}

		JsonElement returnedElement = ((JsonObject) data).get("permissions");
		if (returnedElement == null || !returnedElement.isJsonArray()) {
			throw error("data.permissions is missing in the consent response or is not an array", args("data", data));
		}

		Set<String> returned = new TreeSet<>();
		returnedElement.getAsJsonArray().forEach(permission -> returned.add(OIDFJSON.getString(permission)));

		Set<String> requested = Arrays.stream(env.getString("consent_permissions").trim().split("\\s+"))
			.filter(permission -> !permission.isEmpty())
			.collect(Collectors.toCollection(TreeSet::new));

		Set<String> completeGroupings = new TreeSet<>();
		Set<String> coveredPermissions = new TreeSet<>();
		for (OPFGroupingEnum grouping : OPFGroupingEnum.values()) {
			Set<String> groupingPermissions = grouping.getPermissions().stream()
				.map(PermissionsEnum::getPermission)
				.collect(Collectors.toSet());
			if (requested.containsAll(groupingPermissions) && returned.containsAll(groupingPermissions)) {
				completeGroupings.add(grouping.name());
				coveredPermissions.addAll(groupingPermissions);
			}
		}

		if (completeGroupings.isEmpty()) {
			throw error("Consent endpoint response does not contain any complete permission grouping from the request. "
					+ "Unsupported products must be removed as a whole grouping, and a 422 is expected when no functional permission remains",
				args("returned", returned, "requested", requested));
		}

		if (!coveredPermissions.equals(returned)) {
			Set<String> outsideCompleteGroupings = new TreeSet<>(returned);
			outsideCompleteGroupings.removeAll(coveredPermissions);
			throw error("Consent endpoint response contains permissions that are not part of a complete requested permission grouping. "
					+ "Each grouping must be either fully returned or fully removed",
				args("returned", returned, "requested", requested,
					"complete_groupings", completeGroupings, "permissions_outside_complete_groupings", outsideCompleteGroupings));
		}

		logSuccess("Consent endpoint response contains only complete requested permission groupings",
			args("returned", returned, "requested", requested, "complete_groupings", completeGroupings));
		return env;
	}
}
