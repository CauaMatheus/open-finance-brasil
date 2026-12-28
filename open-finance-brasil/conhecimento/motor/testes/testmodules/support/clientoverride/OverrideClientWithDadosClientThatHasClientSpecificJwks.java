package net.openid.conformance.openbanking_brasil.testmodules.support.clientoverride;

import net.openid.conformance.openbanking_brasil.testmodules.support.credentials.CredentialRegistry;

public class OverrideClientWithDadosClientThatHasClientSpecificJwks extends AbstractOverrideClient {
	// "OrganisationId":"39f08c6a-579e-4cbb-9f83-49708902d908",
	// "SoftwareStatementId":"d59833a8-0471-42e2-b286-19d87ea8cd0e",

	@Override
	String clientCert() {
		return CredentialRegistry.mtls("dados-alt-org-mtls").cert();
	}

	@Override
	String clientKey() {
		return CredentialRegistry.mtls("dados-alt-org-mtls").key();
	}

	@Override
	String orgJwks() {
		return CredentialRegistry.jwks("dados-alt-org-jwks").toString();
	}

	@Override
	String clientJwks() {
		return CredentialRegistry.jwks("dados-alt-org-client-jwks").toString();
	}

	@Override
	String role() {
		return "DADOS (different organization)";
	}

	@Override
	String directoryClientId() {
		return "H9OSA4g2hFEm0IXqstRjs";
	}
}
