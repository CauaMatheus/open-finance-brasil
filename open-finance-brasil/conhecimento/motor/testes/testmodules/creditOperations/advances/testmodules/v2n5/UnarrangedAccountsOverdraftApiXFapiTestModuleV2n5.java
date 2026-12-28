package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.advances.testmodules.v2n5;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.advances.testmodules.AbstractUnarrangedAccountsOverdraftApiXFapiTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n3.GetConsentOASValidatorV3n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n3.PostConsentOASValidatorV3n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.unarrangedAccountsOverdraft.v2n5.GetUnarrangedAccountsOverdraftIdentificationV2n5OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.unarrangedAccountsOverdraft.v2n5.GetUnarrangedAccountsOverdraftListV2n5OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.unarrangedAccountsOverdraft.v2n5.GetUnarrangedAccountsOverdraftPaymentsV2n5OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.unarrangedAccountsOverdraft.v2n5.GetUnarrangedAccountsOverdraftScheduledInstalmentsV2n5OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.unarrangedAccountsOverdraft.v2n5.GetUnarrangedAccountsOverdraftWarrantiesV2n5OASValidator;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "unarranged-accounts-overdraft_api_x-fapi_test-module_v2-5",
	displayName = "Ensure that the x-fapi-interaction-id is required at the request for all endpoints",
	summary = """
		Ensure that the x-fapi-interaction-id is required at the request for all endpoints

		- Call the POST Consents endpoint with the Credit Operations Permission Group
		- Expect a 201 - Validate Response and ensure status is AWAITING_AUTHORISATION
		- Redirect the user to Authorize the Consent - Expect a successful redirect
		- Call the GET Consents endpoint
		- Expects 200 - Validate response and ensure status is AUTHORISED
		- Call the GET Contracts Endpoint without the x-fapi-interaction-id
		- Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
		- Call the GET Contracts Endpoint with an invalid x-fapi-interaction-id
		- Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
		- Call the GET Contracts Endpoint with the x-fapi-interaction-id
		- Expects 200 - Validate response and extract contractId
		- Call the GET contracts/{contractId} Endpoint without the x-fapi-interaction-id
		- Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
		- Call the GET contracts/{contractId} Endpoint with an invalid x-fapi-interaction-id
		- Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
		- Call the GET Warranties Endpoint without the x-fapi-interaction-id
		- Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
		- Call the GET Warranties Endpoint with invalid x-fapi-interaction-id
		- Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
		- Call the GET Scheduled Instalments Endpoint without the x-fapi-interaction-id
		- Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
		- Call the GET Scheduled Instalments Endpoint with an invalid x-fapi-interaction-id
		- Expects 400 - Validate error message ensure a valid x-fapi-interaction-id value was sent back
		- Call the GET Payments Endpoint without the x-fapi-interaction-id
		- Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
		- Call the GET Payments Endpoint with an invalid the x-fapi-interaction-id
		- Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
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
public class UnarrangedAccountsOverdraftApiXFapiTestModuleV2n5 extends AbstractUnarrangedAccountsOverdraftApiXFapiTestModule {

	@Override
	protected Class<? extends Condition> getContractsListValidator() {
		return GetUnarrangedAccountsOverdraftListV2n5OASValidator.class;
	}

	@Override
	protected Class<? extends Condition> getContractIdentificationValidator() {
		return GetUnarrangedAccountsOverdraftIdentificationV2n5OASValidator.class;
	}

	@Override
	protected Class<? extends Condition> getContractWarrantiesValidator() {
		return GetUnarrangedAccountsOverdraftWarrantiesV2n5OASValidator.class;
	}

	@Override
	protected Class<? extends Condition> getContractScheduledInstalmentsValidator() {
		return GetUnarrangedAccountsOverdraftScheduledInstalmentsV2n5OASValidator.class;
	}

	@Override
	protected Class<? extends Condition> getContractPaymentsValidator() {
		return GetUnarrangedAccountsOverdraftPaymentsV2n5OASValidator.class;
	}

	@Override
	protected Class<? extends Condition> getGetConsentValidator() {
		return GetConsentOASValidatorV3n3.class;
	}

	@Override
	protected Class<? extends Condition> getPostConsentValidator() {
		return PostConsentOASValidatorV3n3.class;
	}
}
