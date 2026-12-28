package net.openid.conformance.openbanking_brasil.testmodules.support.clientoverride;

import net.openid.conformance.openbanking_brasil.testmodules.support.credentials.CredentialRegistry;

public class OverrideClientWithAlphanumericCnpjClient extends AbstractOverrideClient {

	@Override
	String clientCert() {
		return CredentialRegistry.mtls("alphanumeric-cnpj-mtls").cert();
	}

	@Override
	String clientKey() {
		return CredentialRegistry.mtls("alphanumeric-cnpj-mtls").key();
	}

	@Override
	String clientJwks() {
		return CredentialRegistry.jwks("alphanumeric-cnpj-jwks").toString();
	}

	@Override
	String orgJwks() {
		return clientJwks();
	}

	@Override
	String role() {
		return "DADOS";
	}

	@Override
	String directoryClientId() {
		return "2284833f-8656-4e1e-939e-618501728026";
	}
}
