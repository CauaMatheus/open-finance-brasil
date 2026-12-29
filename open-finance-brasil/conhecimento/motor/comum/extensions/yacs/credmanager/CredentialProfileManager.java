package net.openid.conformance.extensions.yacs.credmanager;

public interface CredentialProfileManager {
	String resolveCredentials(String testName);
	String getDefaultCredentialProfile();
}
