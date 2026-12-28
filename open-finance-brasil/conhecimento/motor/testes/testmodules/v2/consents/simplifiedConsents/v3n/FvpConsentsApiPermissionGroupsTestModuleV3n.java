package net.openid.conformance.openbanking_brasil.testmodules.v2.consents.simplifiedConsents.v3n;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.AbstractGetXFromAuthServer;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.v3.GetConsentV3Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n3.PostConsentOASValidatorV3n3;
import net.openid.conformance.openbanking_brasil.testmodules.v2.consents.simplifiedConsents.AbstractFvpConsentsApiPermissionGroupsTestModule;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "fvp-consents_api_permission-groups_test-module_v3-3-1",
	displayName = "Validate that consent API V3-3-1 accepts the consent groups",
	summary = """
		Validates that consent API V3-3-1 accepts all the consent groups. The test module will create a series of consent requests with a valid permissions group and expect for each of them a 201 to be returned by the server with only complete permission groupings from the request or, instead, a 422 SEM_PERMISSOES_FUNCIONAIS_RESTANTES error response because the server does not support the sent group. For Credit Operation, Investments and Exchange, a 201 response is always expected.

		- Validates consent API V3-3-1 request for 'Personal Registration Data' permission group(s)
		- Validates consent API V3-3-1 request for 'Personal Additional Information' permission group(s)
		- Validates consent API V3-3-1 request for 'Business Registration Data' permission group(s)
		- Validates consent API V3-3-1 request for 'Business Additional Information' permission group(s)
		- Validates consent API V3-3-1 request for 'Accounts Balances' permission group(s)
		- Validates consent API V3-3-1 request for 'Accounts Limits' permission group(s)
		- Validates consent API V3-3-1 request for 'Credit Card Invoices' permission group(s)
		- Validates consent API V3-3-1 request for 'Credit Operations' permission group(s)
		- Validates consent API V3-3-1 request for 'Balances & Credit Card Limits' permission group(s)
		- Validates consent API V3-3-1 request for 'Accounts Transactions' permission group(s)
		- Validates consent API V3-3-1 request for 'Credit Card Limits' permission group(s)
		- Validates consent API V3-3-1 request for 'Credit Card Transactions' permission group(s)
		- Validates consent API V3-3-1 request for 'Investments' permission group(s)
		- Validates consent API V3-3-1 request for 'Exchanges' permission group(s)
		""",
	profile = OBBProfile.OBB_PROFILE,
	configurationFields = {
		"server.authorisationServerId",
		"client.client_id",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"directory.discoveryUrl",
		"resource.brazilCpf"
	}
)
public class FvpConsentsApiPermissionGroupsTestModuleV3n extends AbstractFvpConsentsApiPermissionGroupsTestModule {

	@Override
	protected Class<? extends Condition> postConsentValidator() {
		return PostConsentOASValidatorV3n3.class;
	}

	@Override
	protected Class<? extends AbstractGetXFromAuthServer> getConsentEndpoint() {
		return GetConsentV3Endpoint.class;
	}
}
