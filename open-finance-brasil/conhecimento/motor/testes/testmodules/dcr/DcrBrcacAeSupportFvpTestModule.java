package net.openid.conformance.openbanking_brasil.testmodules.dcr;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "dcr_api_fvp-brcac-ae-support_test-module",
	displayName = "This test will make sure that the tested server accepts both the current BRCAC and the BRCAC issued under the new ICP-Brasil AE profile, both issued for the same Software Statement",
	summary = """
		This test uses two certificates provided in the test configuration, both issued from the same Software Statement, one of the current BRCAC format and one of the ICP-Brasil AE family. Make sure that there isn't already a registered client for that Software Statement before executing the test.

		This test will make sure that the tested server accepts both the current BRCAC and the BRCAC issued under the new ICP-Brasil AE profile, both issued for the same Software Statement

		**Test Behaviour:**

		- Perform a DCR against the target Server using the current BRCAC
		- Expect a success 201 - First client_id (1) created for this set of credentials
		- Request an access token with the first client_id (1) using the client_credentials grant asking for either payments or consents (depending on client configuration) scope - Expect a success
		- Using the AE BRCAC call the GET Registration API for the first client_id (1) - Expect a success and validate the response
		- Using the current BRCAC obtain a new SSA from the participant directory
		- Using the AE BRCAC call the PUT Registration API for the first client_id (1), sending the new SSA - Expect a success
		- Unregister the first client_id (1), leaving the Software Statement with no registered client - Expect a success
		- Perform a DCR against the target Server using the AE BRCAC
		- Expect a success 201 - Second client_id (2) created
		- Request an access token with the second client_id (2) using the AE BRCAC and the client_credentials grant asking for either payments or consents (depending on client configuration) scope - Expect a success
		- Unregister the second client_id (2) - Expect a success
		- If unregistering a client with the AE BRCAC fails, unregister it again using the current BRCAC so that no client is left registered - the AE failure is still reported, and a failed retry is reported as a warning
		""",
	profile = OBBProfile.OBB_PROFILE,
	configurationFields = {
		"server.discoveryUrl",
		"mtls2.cert",
		"mtls2.key",
		"mtls2.ca",
		"mtls3.cert",
		"mtls3.key",
		"mtls3.ca",
		"directory.client_id",
		"directory.discoveryUrl",
		"directory.apibase",
		"directory.keystore",
		"directory2.client_id",
		"resource.brazilOrganizationId"
	}
)
@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"client.org_jwks",
	"resource.brazilPixPayment",
	"resource.brazilCpf",
	"resource.brazilCnpj",
})
public class DcrBrcacAeSupportFvpTestModule extends AbstractDcrFvpBrcacAeSupportTestModule {
}
