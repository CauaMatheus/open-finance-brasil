package net.openid.conformance.openbanking_brasil.testmodules.v3n.v3n3;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n3.GetConsentOASValidatorV3n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n3.PostConsentOASValidatorV3n3;
import net.openid.conformance.openbanking_brasil.testmodules.v2.consents.simplifiedConsents.AbstractConsentsApiRevokedAspspTestModule;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "consents_api_revoked-aspsp_test-module_v3-3-1",
	displayName = "Validate that when a consent is manually revoked the rejected by is 'CUSTOMER_MANUALLY_REVOKED'",
	summary = """
		Makes sure that the user can revoke its created consent inside the ASPSP.

		- For this test, the Tester will have to manually revoke the created consent on the ASPSP platform while the server is set to poll the consent API.
		- Creates a Consent with all of the existing permissions
		- Expects a success - 201
		- Redirect the user to authorize the consent
		- Call the GET Consents API
		- POLL the GET Consents API for 10 minutes, one call every 60 seconds.
		- Continue Polling until the Consent Status reaches status REJECTED. Make sure rejectedBy is set to USER. Make sure Reason is set to "CUSTOMER_MANUALLY_REVOKED"
		""",
	profile = OBBProfile.OBB_PROFILE,
	configurationFields = {
		"server.discoveryUrl",
		"client.client_id",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"directory.discoveryUrl",
		"resource.brazilCpf"
	}
)
@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"client.org_jwks", "resource.consentUrl"
})
public class ConsentsApiRevokedAspspTestModuleV3n3 extends AbstractConsentsApiRevokedAspspTestModule {


	@Override
	protected Class<? extends Condition> setPostConsentValidator() {
		return PostConsentOASValidatorV3n3.class;
	}

	@Override
	protected Class<? extends Condition> getPostConsentValidator() {
		return GetConsentOASValidatorV3n3.class;
	}
}
