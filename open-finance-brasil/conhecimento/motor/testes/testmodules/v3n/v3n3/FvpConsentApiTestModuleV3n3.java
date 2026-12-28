package net.openid.conformance.openbanking_brasil.testmodules.v3n.v3n3;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n3.GetConsentOASValidatorV3n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n3.PostConsentOASValidatorV3n3;
import net.openid.conformance.openbanking_brasil.testmodules.v3n.AbstractConsentApiTestModule;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "fvp_consents_api_core_test-module_v3-3-1",
	displayName = "Validate the structure of all consent API resources V3-3-1",
	summary = """
		Validates the structure of all consent API resources V3-3

		- Creates a Consent V3-3-1 with all of the existing permissions.
		- Checks all of the fields sent on the consent API V3-3-1 are specification compliant
		- Redirect the user to authorize the consent - Expect Successful Redirect
		- Call the GET Consents API
		- Expect a 200 - Make sure consent is "AUTHORISED" - Validate all fields of the response and ensure the presence of the x-v header with version 3.3.1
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
	"client.org_jwks", "resource.consentUrl", "consent.productType"
})

public class FvpConsentApiTestModuleV3n3 extends AbstractConsentApiTestModule {

	@Override
	protected Class<? extends Condition> getPostConsentValidator() {
		return PostConsentOASValidatorV3n3.class;
	}

	@Override
	protected Class<? extends Condition> setGetConsentValidator() {
		return GetConsentOASValidatorV3n3.class;
	}

	@Override
	protected boolean isNewerVersion() {
		return true;
	}
}
