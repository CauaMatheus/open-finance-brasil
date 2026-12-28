package net.openid.conformance.openbanking_brasil.testmodules.customerAPI.testmodule.v2n3;


import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetBusinessIdentificationsV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.v3.GetConsentV3Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.customerRegistrationData.v2.BusinessIdentificationResponseOASValidatorV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFCategoryEnum;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFScopesEnum;
import net.openid.conformance.openbanking_brasil.testmodules.v3.AbstractCustomerDataXFapiTestModuleV3;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "customer-business_api_x-fapi_test-module_v2-3",
	displayName = "customer-business_api_x-fapi_test-module_v2-3",
	summary = """
		Test will ensure that the x-fapi-interaction-id is required at the request

		- Call the POST Consents endpoint with the Customer Business API Permission Group
		- Expect a 201 - Validate Response and ensure status is AWAITING_AUTHORISATION
		- Redirect the user to Authorize the Consent - Expect a successful redirect
		- Call the GET Consents endpoint
		- Expects 200 - Validate response and ensure status is AUTHORISED
		- Call the GET Identifications Endpoint without the x-fapi-interaction-id
		- Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
		- Call the GET Identifications Endpoint with an invalid x-fapi-interaction-id
		- Expects 400 - Validate error message
		- Call the GET Identifications Endpoint with the x-fapi-interaction-id
		- Expects 200 or 202 - Validate response
		- **If 202 is returned:**
		- Start polling up to 5 minutes until 200 status is returned
		- Expects 200 - Validate response
		""",
	profile = OBBProfile.OBB_PROFIlE_PHASE4B,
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
public class CustomerBusinessApiXFapiTestModuleV2n3 extends AbstractCustomerDataXFapiTestModuleV3 {
	@Override
	protected boolean isConsents() {
		return false;
	}

	@Override
	protected Class<? extends Condition> getResourceValidator() {
		return BusinessIdentificationResponseOASValidatorV2n3.class;
	}
	@Override
	protected OPFCategoryEnum getCategory() { return OPFCategoryEnum.BUSINESS_REGISTRATION_DATA; }
	@Override
	protected OPFScopesEnum getScope() {
		return OPFScopesEnum.CUSTOMERS;
	}
	@Override
	protected ConditionSequence getConsentAndResourceV2EndpointSequence() {
		return sequenceOf(
			condition(GetConsentV3Endpoint.class),
			condition(GetBusinessIdentificationsV2Endpoint.class)
		);
	}
}
