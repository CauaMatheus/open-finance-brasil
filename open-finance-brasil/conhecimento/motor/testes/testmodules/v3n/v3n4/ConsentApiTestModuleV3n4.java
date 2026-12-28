package net.openid.conformance.openbanking_brasil.testmodules.v3n.v3n4;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.FAPIBrazilAddExpirationToConsentRequest;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.AddLoggedUserNameToConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.EnsureLoggedUserNameLengthIsValid;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n4.GetConsentOASValidatorV3n4;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n4.PostConsentOASValidatorV3n4;
import net.openid.conformance.openbanking_brasil.testmodules.v3n.AbstractConsentApiTestModule;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "consents_api_core_test-module_v3-4-0",
	displayName = "Validate the structure of all consent API resources",
	summary = """
		Validates the structure of all consent API resources V3

		- Creates a Consent V3 with all of the existing permissions, sending the optional loggedUser.name field with the value provided in the test configuration.
		- Expects a 201 - the consent must be created with the optional field present in the request
		- Checks all of the fields sent on the consent API V3 are specification compliant
		- Redirect the user to authorize the consent - Expect Successful Redirect
		- Call the GET Consents API
		- Expect a 200 - Make sure Consent is “AUTHORISED” - Validate all fields of the response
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
		"consent.loggedUserName"
	}
)
@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"client.org_jwks", "resource.consentUrl", "consent.productType"
})

public class ConsentApiTestModuleV3n4 extends AbstractConsentApiTestModule {

	@Override
	protected Class<? extends Condition> getPostConsentValidator() {
		return PostConsentOASValidatorV3n4.class;
	}

	@Override
	protected Class<? extends Condition> setGetConsentValidator() {
		return GetConsentOASValidatorV3n4.class;
	}

	@Override
	protected String getConsentVersion(){
		return "v3-4";
	}

	@Override
	protected void configureClient() {
		callAndStopOnFailure(EnsureLoggedUserNameLengthIsValid.class);
		super.configureClient();
	}

	@Override
	protected ConditionSequence createOBBPreauthSteps() {
		return super.createOBBPreauthSteps()
			.insertAfter(FAPIBrazilAddExpirationToConsentRequest.class,
				condition(AddLoggedUserNameToConsentRequest.class).onFail(Condition.ConditionResult.FAILURE));
	}
}
