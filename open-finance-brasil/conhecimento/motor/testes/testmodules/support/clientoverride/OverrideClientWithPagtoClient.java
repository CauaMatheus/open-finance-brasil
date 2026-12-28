package net.openid.conformance.openbanking_brasil.testmodules.support.clientoverride;

import net.openid.conformance.openbanking_brasil.testmodules.support.credentials.CredentialRegistry;

public class OverrideClientWithPagtoClient extends AbstractOverrideClient {
	// software id is 368bceef-6096-4e1a-a702-64c07d12c98a

	@Override
	String clientCert() {
		return CredentialRegistry.mtls("pagto-mtls").cert();
	}

	@Override
	String clientKey() {
		return CredentialRegistry.mtls("pagto-mtls").key();
	}

	@Override
	String clientJwks() {
		// there's no separate key for this client, it uses the org jwks for auth
		return orgJwks();
	}

	@Override
	String role() {
		return "PAGTO";
	}

	@Override
	String directoryClientId() {
		return "019NDXYT8Nn0T0ger0Rey";
	}
}
