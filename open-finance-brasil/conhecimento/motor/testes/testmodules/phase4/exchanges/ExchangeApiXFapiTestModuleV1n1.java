package net.openid.conformance.openbanking_brasil.testmodules.phase4.exchanges;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetExchangesV1Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.v3.GetConsentV3Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.exchanges.v1n1.GetExchangesOperationsListV1n1OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFCategoryEnum;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFScopesEnum;
import net.openid.conformance.openbanking_brasil.testmodules.v3.AbstractCustomerDataXFapiTestModuleV3;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;


@PublishTestModule(
	testName = "exchange_api_x-fapi_test-module_v1-1",
	displayName = "exchange_api_x-fapi_test-module_v1-1",
	summary = """
		Test will ensure that the x-fapi-interaction-id is required at the request

		- Call the POST Consents endpoint with the Exchange API Permission Group
		- Expect a 201 - Validate Response and ensure status is AWAITING_AUTHORISATION
		- Redirect the user to authorize the Consent - Expect a successful redirect
		- Call the GET Consents endpoint
		- Expects 200 - Validate response and ensure status is AUTHORISED
		- Call the GET Operations Endpoint without the x-fapi-interaction-id
		- Expects 400 - Validate error message ensure an x-fapi-interaction-id value was sent back
		- Call the GET Operations Endpoint with an invalid x-fapi-interaction-id
		- Expects 400 - Validate error message
		- Call the GET Operations Endpoint with the x-fapi-interaction-id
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
public class ExchangeApiXFapiTestModuleV1n1 extends AbstractCustomerDataXFapiTestModuleV3 {
	@Override
	protected boolean isConsents() {
		return false;
	}

	@Override
	protected Class<? extends Condition> getResourceValidator() {
		return GetExchangesOperationsListV1n1OASValidator.class;
	}
	@Override
	protected OPFCategoryEnum getCategory() {
		return OPFCategoryEnum.EXCHANGES;
	}
	@Override
	protected OPFScopesEnum getScope() {
		return OPFScopesEnum.EXCHANGES;
	}
	@Override
	protected ConditionSequence getConsentAndResourceV2EndpointSequence() {
		return sequenceOf(
			condition(GetConsentV3Endpoint.class),
			condition(GetExchangesV1Endpoint.class)
		);
	}
}
