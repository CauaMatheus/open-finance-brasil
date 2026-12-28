package net.openid.conformance.openbanking_brasil.testmodules.v3n.v3n3;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n3.GetConsentOASValidatorV3n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n3.PostConsentOASValidatorV3n3;
import net.openid.conformance.openbanking_brasil.testmodules.v3n.AbstractConsentsApiDeleteTestModule;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "consents_api_delete_test-module_v3-3-1",
	displayName = "Makes sure that after consent has been deleted no more tokens can be issued with the related refresh token ",
	summary = """
		Make sure that after consent has been deleted, no more tokens can be used or issued using a refresh token

		- Creates a Consent with all of the existing permissions not sending the expirationDateTime Field
		- Redirects the user
		- Calls the Token endpoint using the authorization code flow
		- Makes sure a valid access token has been created
		- Calls the Protected Resource endpoint to make sure a valid access token has been created
		- Calls the DELETE Consents API. Calls the Consents API with the initially authorized Consent - Expects a 204
		- Calls the Consents API - Make sure Status is set to REJECTED. Make sure rejectedBy is set to USER. Make sure Reason is set to "CUSTOMER_MANUALLY_REVOKED"
		- Call the protected resource with the access token previously issued - expects a 401
		- Call the token endpoint to issue a new access token using the refresh token - expects a 400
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
public class ConsentsApiDeleteTestModuleV3n3 extends AbstractConsentsApiDeleteTestModule {

	@Override
	protected Class<? extends Condition> getPostConsentValidator() {
		return GetConsentOASValidatorV3n3.class;
	}

	@Override
	protected Class<? extends Condition> setPostConsentValidator() {
		return PostConsentOASValidatorV3n3.class;
	}
}
