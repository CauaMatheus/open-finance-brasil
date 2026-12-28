package net.openid.conformance.openbanking_brasil.testmodules.v3n.v3n3;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n3.PostConsentOASValidatorV3n3;
import net.openid.conformance.openbanking_brasil.testmodules.v3n.AbstractConsentsApiConsentExpiredTestModule;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "consents_api_expired-consent_test-module_v3-3-1",
	displayName = "Validate that consents can expire",
	summary = """
		Consent will be created with a 3-minute expiry. The user will be sent to the authorization endpoint before the consent has expired. Conformance Suite will call the Consents API after the consent has expired to make sure the consent is marked as CONSENT_MAX_DATE_REACHED.

		- Creates a Consent with all of the existing permissions and set expiration to be of 3 minutes
		- Checks all of the fields sent on the consent API are specification compliant
		- Expects a valid consent creation 201
		- Redirect the User - He should accept the Consent
		- Conformance Suite will be set to sleep for 3 minutes
		- Call the Consents API for the authorized ConsentID
		- Expect a success 200 - Make sure Status is set to REJECTED. Make sure rejectedBy is set to ASPSP. Make sure Reason is set to "CONSENT_MAX_DATE_REACHED"
		- Calls the DELETE Consents Endpoints
		- Expects 422 CONSENTIMENTO_EM_STATUS_REJEITADO - Validate Error Message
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
		"resource.brazilCpf",
	}
)
@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"client.org_jwks", "resource.consentUrl"
})
public class ConsentsApiConsentExpiredTestModuleV3n3 extends AbstractConsentsApiConsentExpiredTestModule {

	@Override
	protected Class<? extends Condition> getPostConsentValidator() {
		return PostConsentOASValidatorV3n3.class;
	}


	@Override
	protected String getConsentVersion(){
		return "v3-3";
	}
}
