package net.openid.conformance.openbanking_brasil.testmodules.support.clientoverride;

import net.openid.conformance.openbanking_brasil.testmodules.support.credentials.CredentialRegistry;

public class OverrideClientWithCurrentBrcacClient extends AbstractOverrideClient {

	@Override
	String clientCert() {
		return CredentialRegistry.mtls("brcac-current-mtls").cert();
	}

	@Override
	String clientKey() {
		return CredentialRegistry.mtls("brcac-current-mtls").key();
	}

	@Override
	String role() {
		return "Current BRCAC client";
	}

	@Override
	String directoryClientId() {
		return "QjRzruzFWi_U_tMahlz01";
	}

	@Override
	String clientJwks() {
		return CredentialRegistry.jwks("brcac-signing").toString();
	}

	@Override
	String orgJwks() {
		return clientJwks();
	}
}
