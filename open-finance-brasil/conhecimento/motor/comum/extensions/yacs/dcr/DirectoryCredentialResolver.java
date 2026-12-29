package net.openid.conformance.extensions.yacs.dcr;

import net.openid.conformance.extensions.yacs.credmanager.CredentialProfileManager;

public class DirectoryCredentialResolver {

	private final MultiCredentials multiCredentials;
	private final CredentialProfileManager credentialProfileManager;
	private final boolean useKms;

	public DirectoryCredentialResolver(
		MultiCredentials multiCredentials,
		CredentialProfileManager credentialProfileManager,
		boolean useKms
	) {
		this.multiCredentials = multiCredentials;
		this.credentialProfileManager = credentialProfileManager;
		this.useKms = useKms;
	}

	private DirectoryCredentials byProfileName(String profileName) {
		return multiCredentials.getCredentialsByName(profileName, useKms);
	}

	public DirectoryCredentials brcacAeCredentials(String key, boolean ae) {
		return byProfileName(brcacAeProfileName(key, ae));
	}

	public static String brcacAeProfileName(String key, boolean ae) {
		return "brcac-ae-" + key + (ae ? "-ae" : "-current");
	}

	public DirectoryCredentials byTestName(String testName) {
		String profileName = credentialProfileManager.resolveCredentials(testName);
		return byProfileName(profileName);
	}

	public DirectoryCredentials bySoftwareStatementId(String softwareStatementId) {
		return multiCredentials.getCredentialsBySoftwareStatementId(softwareStatementId, useKms);
	}

	public DirectoryCredentials defaultCredentials() {
		String profileName = credentialProfileManager.getDefaultCredentialProfile();
		return byProfileName(profileName);
	}

	public String profileName(String testName) {
		return credentialProfileManager.resolveCredentials(testName);
	}

	public boolean isPreRegisteredClient(String testName) {
		String profileName = credentialProfileManager.resolveCredentials(testName);
		return multiCredentials.isPreRegisteredClient(profileName);
	}
}
