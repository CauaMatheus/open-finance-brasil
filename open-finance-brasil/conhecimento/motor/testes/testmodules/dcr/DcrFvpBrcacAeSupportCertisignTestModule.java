package net.openid.conformance.openbanking_brasil.testmodules.dcr;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "dcr_api_fvp-brcac-ae-support-certisign_test-module",
	displayName = "This test will make sure that the tested server accepts both the current BRCAC and the BRCAC issued under the ICP-Brasil AE profile, both issued for the same Software Statement (Certisign)",
	summary = """
		This test will make sure that the tested server accepts both the current BRCAC and the BRCAC issued under the ICP-Brasil AE profile, both issued for the same Software Statement

		This test uses two certificates provided in the test configuration and issued for the same Software Statement, one of the current BRCAC format and one issued under the ICP-Brasil AE profile by Certisign

		**Test Behaviour:**

		- Perform a DCR against the target Server using the current BRCAC - Expect a success 201, first client_id (1) created
		- Request an access token with the first client_id (1) using the current BRCAC and the client_credentials grant asking for either payments or consents (depending on client configuration) scope - Expect a success
		- Using the AE BRCAC call the GET Registration API for the first client_id (1) - Expect a success and validate the response
		- Using the current BRCAC obtain a new SSA from the participant directory
		- Using the AE BRCAC call the PUT Registration API for the first client_id (1), sending the new SSA and the tls_client_auth_subject_dn of the AE certificate - Expect a success
		- Using the AE BRCAC unregister the first client_id (1), leaving the Software Statement with no registered client - Expect a success
		- Perform a DCR against the target Server using the AE BRCAC - Expect a success 201, second client_id (2) created
		- Request an access token with the second client_id (2) using the AE BRCAC and the client_credentials grant asking for either payments or consents (depending on client configuration) scope - Expect a success
		- Using the AE BRCAC unregister the second client_id (2) - Expect a success
		- If unregistering a client with the AE BRCAC fails, unregister it again using the current BRCAC so that no client is left registered - the AE failure is still reported, and a failed retry is reported as a warning
		""",
	profile = OBBProfile.OBB_PROFILE,
	configurationFields = {
		"server.discoveryUrl",
		"directory.client_id",
		"directory.discoveryUrl",
		"directory.apibase",
		"directory.keystore",
		"resource.brazilOrganizationId"
	}
)
public class DcrFvpBrcacAeSupportCertisignTestModule extends AbstractDcrFvpBrcacAeSupportTestModule {

	@Override
	protected boolean alwaysSendAeSubjectDnOnPut() {
		return true;
	}

	@Override
	protected String certificationAuthority() {
		return "Certisign";
	}
}
