package net.openid.conformance.openbanking_brasil.testmodules.account.testmodule.v2n5n1;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.account.testmodule.abstractmodule.AbstractAccountsApiReadPermissionsAreRestricted;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.accounts.v2n5n1.GetAccountTransactionsOASValidatorV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.accounts.v2n5n1.GetAccountsBalancesOASValidatorV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.accounts.v2n5n1.GetAccountsIdentificationOASValidatorV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.accounts.v2n5n1.GetAccountsLimitsOASValidatorV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.accounts.v2n5n1.GetAccountsListOASValidatorV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n3.PostConsentOASValidatorV3n3;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "accounts_api_permissions-restriction_test-module_v2-5-1",
	displayName = "Ensures permissions allow you to call only the correct resources V2-5-1",
	summary = """
		Ensures permissions allow you to call only the correct resources - When completed, please upload a screenshot of the permissions being requested by the bank

		- Creates a Consent with the incomplete set of the accounts permission group ("ACCOUNTS_READ", "ACCOUNTS_TRANSACTIONS_READ", "RESOURCES_READ")
		- Expects a success 201 - Expects a success on Redirect as well
		- Calls GET Accounts API V2-5-1
		- Expects a 200 response
		- Calls GET Accounts API V2-5-1 specifying an account ID
		- Expects a 200 response
		- Calls GET Accounts Transactions API V2-5-1 specifying an account ID
		- Expects a 200 response
		- Calls GET Accounts Balances API V2-5-1 specifying an account ID
		- Expects a 403 response
		- Calls GET Accounts Limits API V2-5-1 specifying an account ID
		- Expects a 403 response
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
public class AccountsApiReadPermissionsAreRestrictedV2n5n1 extends AbstractAccountsApiReadPermissionsAreRestricted {

	@Override
	protected Class<? extends OpenApiValidator> getAccountListValidator() {
		return GetAccountsListOASValidatorV2n5n1.class;
	}

	@Override
	protected Class<? extends OpenApiValidator> getAccountBalancesValidator() {
		return GetAccountsBalancesOASValidatorV2n5n1.class;
	}

	@Override
	protected Class<? extends OpenApiValidator> getAccountTransactionsValidator() {
		return GetAccountTransactionsOASValidatorV2n5n1.class;
	}

	@Override
	protected Class<? extends OpenApiValidator> getAccountIdentificationValidator() {
		return GetAccountsIdentificationOASValidatorV2n5n1.class;
	}

	@Override
	protected Class<? extends OpenApiValidator> getAccountLimitsValidator() {
		return GetAccountsLimitsOASValidatorV2n5n1.class;
	}

	@Override
	protected Class<? extends Condition> getPostConsentValidator() {
		return PostConsentOASValidatorV3n3.class;
	}
}
