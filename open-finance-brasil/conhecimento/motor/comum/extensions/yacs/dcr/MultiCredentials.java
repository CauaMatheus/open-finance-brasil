package net.openid.conformance.extensions.yacs.dcr;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MultiCredentials {

	private static final String KEY_NAME = "name";
	private static final String KEY_SSID = "software-statement-id";
	private static final String KEY_PRE_REG = "is-pre-reg";
	private static final String DEFAULT_NAME = "default";

	private List<Map<String, String>> rawCredentialSets = new ArrayList<>();

	public void setRawCredentialSetsArray(List<Map<String, String>> rawSets) {
		this.rawCredentialSets = rawSets;
	}

	public void setRawCredentialSetsSingleObject(Map<String, String> rawSet) {
		rawSet.put(KEY_NAME, DEFAULT_NAME);
		this.rawCredentialSets = List.of(rawSet);
	}

	public DirectoryCredentials getCredentialsByName(String name, boolean useKms) {
		return getCredentialsBy(KEY_NAME, name, useKms);
	}

	public DirectoryCredentials getCredentialsBySoftwareStatementId(String softwareStatementId, boolean useKms) {
		return getCredentialsBy(KEY_SSID, softwareStatementId, useKms);
	}

	public boolean isPreRegisteredClient(String name) {
		Map<String, String> set = findCredentialsBy(KEY_NAME, name);
		return Boolean.parseBoolean(set.get(KEY_PRE_REG));
	}

	private DirectoryCredentials getCredentialsBy(String key, String value, boolean useKms) {
		Map<String, String> set = findCredentialsBy(key, value);
		Map<String, Object> flattened = toCredentialPropertyMap(set);
		return useKms
			? new KmsDirectoryCredentials(flattened)
			: new KeyMaterialBearingDirectoryCredentials(flattened);
	}

	private Map<String, String> findCredentialsBy(String key, String value) {
		return rawCredentialSets.stream()
			.filter(item -> value.equals(item.get(key)))
			.findFirst()
			.orElseThrow(() -> new RuntimeException(errNotFound(key, value)));
	}

	private String errNotFound(String key, String value) {
		return String.format("No credential set found for %s=%s", key, value);
	}

	private Map<String, Object> toCredentialPropertyMap(Map<String, String> rawSet) {
		Map<String, Object> flattened = new HashMap<>();
		rawSet.forEach((key, value) -> flattened.put("credentials." + key, value));
		return flattened;
	}
}
