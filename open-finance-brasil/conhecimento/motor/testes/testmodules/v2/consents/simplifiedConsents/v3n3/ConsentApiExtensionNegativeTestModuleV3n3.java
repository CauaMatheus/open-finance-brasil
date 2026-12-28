package net.openid.conformance.openbanking_brasil.testmodules.v2.consents.simplifiedConsents.v3n3;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.simplifiedConsents.CreateExtensionRequestTimeDayPlus730;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.simplifiedConsents.CreateDefiniteConsentExpiryTime;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.simplifiedConsents.CreateDefiniteConsentExtensionExpiryTime;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.simplifiedConsents.ValidateExtensionExpiryTimeInGetSizeFive;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n3.GetConsentExtensionsOASValidatorV3n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n3.GetConsentOASValidatorV3n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n3.PostConsentExtendsOASValidatorV3n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n3.PostConsentOASValidatorV3n3;
import net.openid.conformance.openbanking_brasil.testmodules.v2.consents.simplifiedConsents.AbstractConsentApiExtensionNegativeTest;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "consents_api_negative-extensions_test-module_v3-3-1",
	displayName = "consents_api_negative-extensions_test-module_v3-3-1",
	summary = """
		Ensure consent creation and extension follow business rules

		- Call the POST Consents Endpoint with expirationDateTime as current time + 5 minutes
		- Expects 201 - Validate Response
		- Redirect the user to authorize the consent
		- Call the POST Token Endpoint Using the Authorization Code Grant
		- Expects 200 - Validate if the refresh token sent back is not JWT
		- Call the GET Consents
		- Expects 200 - Validate Response and check if the status is AUTHORISED
		- Call the GET Extends Endpoint
		- Expects 200 - Validate Response and ensure an empty array is returned
		- Call the POST Extends Endpoint with expirationDateTime as D+180
		- Expects 201 - Validate Response
		- Call the POST Extends Endpoint with expirationDateTime as D+90
		- Expects 422 DATA_EXPIRACAO_INVALIDA - Validate Error Message
		- Call the POST Extends Endpoint with expirationDateTime as D+180
		- Expects 422 DATA_EXPIRACAO_INVALIDA - Validate Error Message
		- Call the POST Extends Endpoint with expirationDateTime as D+365
		- Expects 201 - Validate Response
		- Call the POST Extends Endpoint with expirationDateTime as D+730
		- Expects 201 - Validate Response
		- Call the POST Extends Endpoint with expirationDateTime as 2300-01-01T00:00:00Z
		- Expects 201 - Validate Response
		- Call the POST Extends Endpoint without expirationDateTime
		- Expects 201 - Validate Response
		- Call the GET Extends Endpoint
		- Expects 200 - Validate Response, check if there are five items on the data object and that the expirationDateTime for them are as requested previously at the success responses, and that they are ordered in descending order by the request date (`data[].requestDateTime`). Therefore, the first item on the list will have the same expiration date as the current consent because it was the last renewal made.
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
	"client.org_jwks", "resource.consentUrl","consent.productType"
})
public class ConsentApiExtensionNegativeTestModuleV3n3 extends AbstractConsentApiExtensionNegativeTest {

	@Override
	protected Class<? extends Condition> setGetConsentValidator() {
		return GetConsentOASValidatorV3n3.class;
	}

	@Override
	protected Class<? extends Condition> setConsentCreationValidation() {
		return PostConsentOASValidatorV3n3.class;
	}

	@Override
	protected Class<? extends Condition> setPostConsentExtensionValidator() {
		return PostConsentExtendsOASValidatorV3n3.class;
	}

	@Override
	protected Class<? extends Condition> setGetConsentExtensionValidator() {
		return GetConsentExtensionsOASValidatorV3n3.class;
	}

	@Override
	protected void validateFarFutureConsentCreationReturns422() {
		// V3n3 does not validate 422 for consent creation with a far future expiration
	}

	@Override
	protected void validatePostConsentExtensionEndpoint() {
		runInBlock("Validating post consent extension response - D+730", () -> {
			ConditionSequence sequence = getPostConsentExtensionSequence()
				.replace(CreateDefiniteConsentExpiryTime.class, condition(CreateExtensionRequestTimeDayPlus730.class).onFail(Condition.ConditionResult.FAILURE));
			call(sequence);
			validateVersionHeader();
		});
		runInBlock("Validating post consent extension response - Definite Expiration", () -> {
			ConditionSequence sequence = getPostConsentExtensionSequence()
				.replace(CreateDefiniteConsentExpiryTime.class, condition(CreateDefiniteConsentExtensionExpiryTime.class).onFail(Condition.ConditionResult.FAILURE));
			call(sequence);
			validateVersionHeader();
		});
	}

	@Override
	protected Class<? extends Condition> validateGetConsentExtensionEndpointResponse() {
		return ValidateExtensionExpiryTimeInGetSizeFive.class;
	}
}
