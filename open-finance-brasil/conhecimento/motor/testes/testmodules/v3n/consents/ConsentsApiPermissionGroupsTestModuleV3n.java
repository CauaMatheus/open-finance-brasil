package net.openid.conformance.openbanking_brasil.testmodules.v3n.consents;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n2.PostConsentOASValidatorV3n2;
import net.openid.conformance.openbanking_brasil.testmodules.v3n.AbstractConsentsApiPermissionGroupsTestModule;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "consents_api_permission-groups_test-module_v3-2",
	displayName = "Validate that consent API V3-2 accepts the consent groups",
	summary = """
		Validates that consent API V3-2 accepts all the consent groups. The test module will creates a series of consent requests with valid permissions group and expect for each of them a 201 to be returned by the server with only complete permission groupings from the request or, instead, a 422 SEM_PERMISSOES_FUNCIONAIS_RESTANTES error response because server does not support the sent group. For Credit Operation, Investments and Exchange, a 201 response is always expected.

		- Validates consent API V3-2 request for 'Personal Registration Data' permission group(s)
		- Validates consent API V3-2 request for 'Personal Additional Information' permission group(s)
		- Validates consent API V3-2 request for 'Business Registration Data' permission group(s)
		- Validates consent API V3-2 request for 'Business Additional Information' permission group(s)
		- Validates consent API V3-2 request for 'Accounts Balances' permission group(s)
		- Validates consent API V3-2 request for 'Accounts Limits' permission group(s)
		- Validates consent API V3-2 request for 'Credit Card Invoices' permission group(s)
		- Validates consent API V3-2 request for 'Credit Operations' permission group(s)
		- Validates consent API V3-2 request for 'Balances & Credit Card Limits' permission group(s)
		- Validates consent API V3-2 request for 'Accounts Transactions' permission group(s)
		- Validates consent API V3-2 request for 'Credit Card Limits' permission group(s)
		- Validates consent API V3-2 request for 'Credit Card Transactions' permission group(s)
		- Validates consent API V3-2 request for 'Investments' permission group(s)
		- Validates consent API V3-2 request for 'Exchanges' permission group(s)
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
public class ConsentsApiPermissionGroupsTestModuleV3n extends AbstractConsentsApiPermissionGroupsTestModule {

	@Override
	protected Class<? extends Condition> getPostConsentValidator() {
		return PostConsentOASValidatorV3n2.class;
	}
}
