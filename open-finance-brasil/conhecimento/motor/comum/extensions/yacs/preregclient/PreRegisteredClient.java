package net.openid.conformance.extensions.yacs.preregclient;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document(collection = PreRegisteredClientService.COLLECTION)
public class PreRegisteredClient {

	@Id
	private String _id;

	private String clientId;
	private String authorisationServerId;
	private String registrationAccessToken;
	private String registrationClientUri;
	private String credentialProfile;
	private List<String> redirectUris;

	public PreRegisteredClient() {}

	public PreRegisteredClient(String clientId, String authorisationServerId, String registrationAccessToken, String registrationClientUri, String credentialProfile) {
		this.clientId = clientId;
		this.authorisationServerId = authorisationServerId;
		this.registrationAccessToken = registrationAccessToken;
		this.registrationClientUri = registrationClientUri;
		this.credentialProfile = credentialProfile;
	}

	public String getId() {
		return _id;
	}

	public String getClientId() {
		return clientId;
	}

	public void setClientId(String clientId) {
		this.clientId = clientId;
	}

	public String getAuthorisationServerId() {
		return authorisationServerId;
	}

	public void setAuthorisationServerId(String authorisationServerId) {
		this.authorisationServerId = authorisationServerId;
	}

	public String getRegistrationAccessToken() {
		return registrationAccessToken;
	}

	public void setRegistrationAccessToken(String registrationAccessToken) {
		this.registrationAccessToken = registrationAccessToken;
	}

	public String getRegistrationClientUri() {
		return registrationClientUri;
	}

	public void setRegistrationClientUri(String registrationClientUri) {
		this.registrationClientUri = registrationClientUri;
	}

	public String getCredentialProfile() {
		return credentialProfile;
	}

	public void setCredentialProfile(String credentialProfile) {
		this.credentialProfile = credentialProfile;
	}

	public List<String> getRedirectUris() {
		return redirectUris;
	}

	public void setRedirectUris(List<String> redirectUris) {
		this.redirectUris = redirectUris;
	}
}
