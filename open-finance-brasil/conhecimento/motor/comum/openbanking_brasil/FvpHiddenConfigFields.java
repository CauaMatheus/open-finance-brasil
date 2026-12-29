package net.openid.conformance.openbanking_brasil;

import java.util.List;
import java.util.Set;

/** Schedule-page fields the production FVP profiles never ask for. Served with the plan so the page and the PII census agree. */
public final class FvpHiddenConfigFields {

	public static final Set<String> PROFILES = Set.of(OBBProfile.OBB_PROFILE_PROD_FVP, OBBProfile.OBB_PROFILE_PROD_RESTRICTED_FVP);

	public static final List<String> FIELDS = List.of(
		"resource.loggedUserIdentification",
		"resource.businessEntityIdentification",
		"server.discoveryUrl",
		"directory.discoveryUrl",
		"directory.apibase",
		"directory.participants",
		"directory.keystore",
		"directory.directoryRootsUri",
		"publish",
		"alias");

	private FvpHiddenConfigFields() {
	}

	public static List<String> forProfile(String profile) {
		return profile != null && PROFILES.contains(profile) ? FIELDS : List.of();
	}
}
