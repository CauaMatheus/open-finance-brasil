package net.openid.conformance.openbanking_brasil.testmodules.v3n.v3n3;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n3.GetConsentOASValidatorV3n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n3.PostConsentOASValidatorV3n3;
import net.openid.conformance.openbanking_brasil.testmodules.v3n.AbstractConsentsApiOperationalLimitsTestModule;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "consents_api_operational-limits_test-module_v3-3-1",
	displayName = "Consents Api operational limits test module V3-3",
	summary = """
		This test will make sure that the server will not limit access to Consents API V3-3 regardless of the number of calls done against it.

		- Create a consent using the CPF and CNPJ provided for the Operational Limits tests. Send the permissions for either customer business or customer personal data, based on what has been provided on the test configuration
		- Redirect the user to authorise the Consent with the customer and the created consent scopes- Expect a success on the redirect
		- Call the GET Consents API 600 Times using the Authorized ConsentID
		- Expect every one of the 600 calls to return a 200 - the response body is only validated on the first call
		""",
	profile = OBBProfile.OBB_PROFILE,
	configurationFields = {
		"server.discoveryUrl",
		"client.client_id",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"resource.brazilCpfOperational",
		"resource.brazilCnpjOperationalBusiness"
	}
)
public class ConsentsApiOperationalLimitsTestModuleV3n3 extends AbstractConsentsApiOperationalLimitsTestModule {

	@Override
	protected Class<? extends Condition> setGetConsentValidator() {
		return GetConsentOASValidatorV3n3.class;
	}

	@Override
	protected Class<? extends Condition> setPostConsentValidator() {
		return PostConsentOASValidatorV3n3.class;
	}

}
