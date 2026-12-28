package net.openid.conformance.openbanking_brasil.testmodules.support.clientoverride;

import net.openid.conformance.openbanking_brasil.testmodules.support.credentials.CredentialRegistry;

public class OverrideClientWithDadosClient extends AbstractOverrideClient {

	@Override
	String clientCert() {
		return CredentialRegistry.mtls("dados-mtls").cert();
	}

	@Override
	String clientKey() {
		return CredentialRegistry.mtls("dados-mtls").key();
	}

	@Override
	String clientJwks() {
		// there's no separate key for this client, it uses the org jwks for auth
		return orgJwks();
	}

	@Override
	String role() {
		return "DADOS";
	}

	@Override
	String directoryClientId() {
		return "rK3VIPBPDKToTv-jR1tvz";
	}
}
