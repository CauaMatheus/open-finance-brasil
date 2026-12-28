package net.openid.conformance.openbanking_brasil.testmodules.v3n.v3n3;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n3.GetConsentOASValidatorV3n3;
import net.openid.conformance.openbanking_brasil.testmodules.v2.consents.simplifiedConsents.AbstractConsentsApiCrossClientTestModule;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "consents_api_client-limits_test-module_v3-3-1",
	displayName = "Validate that clients cannot obtain one another's consents",
	summary = """
		Validates that clients cannot obtain one another's consents

		- Creates a Consent V3-3 with all of the existing permissions
		- Calls the GET Consents V3-3 with the Consent ID that has been created
		- Checks all of the fields sent on the consent API V3-3 are specification compliant
		- Calls the Token endpoint using the 2nd client provided on the configuration file
		- Calls the GET Consents V3-3 with the first Consent ID created
		- Expects the test to return a 403 - Forbidden
		- Calls the DELETE Consents V3-3 with the first Consent ID created, using the 2nd client
		- Expects the test to return a 403 - Forbidden
		- Calls the DELETE Consents V3-3 with the first Consent ID created, using the 1st client
		- Expects success on the Delete 20x
		- Calls the GET Consents V3-3 with the 1st Consent ID created
		- Confirms that the Consent has been sent to a Rejected state
		""",
	profile = OBBProfile.OBB_PROFILE,
	configurationFields = {
		"server.discoveryUrl",
		"client.client_id",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"client2.client_id",
		"client2.jwks",
		"mtls2.key",
		"mtls2.cert",
		"mtls2.ca",
		"directory.discoveryUrl",
		"resource.brazilCpf"
	}
)
@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"client.org_jwks", "resource.consentUrl"
})
public class ConsentsApiCrossClientTestModuleV3n3 extends AbstractConsentsApiCrossClientTestModule {

	@Override
	protected Class<? extends Condition> getPostConsentValidator() {
		return GetConsentOASValidatorV3n3.class;
	}

	@Override
	protected String getConsentVersion(){
		return "v3-3";
	}
}
