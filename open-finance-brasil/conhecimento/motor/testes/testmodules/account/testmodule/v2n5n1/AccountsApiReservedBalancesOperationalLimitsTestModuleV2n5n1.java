package net.openid.conformance.openbanking_brasil.testmodules.account.testmodule.v2n5n1;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.account.testmodule.abstractmodule.AbstractAccountsApiReservedBalancesOperationalLimitsTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.AbstractProductOfferedGate;
import net.openid.conformance.openbanking_brasil.testmodules.support.CheckOffersReservedBalances;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.validateVersionHeader.ValidateVersionHeader2d5d1;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.EnsureReservedBalancesEndpointIsRegistered;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetAccountsReservedBalancesEndpointV25n;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.accounts.v2n5n1.GetAccountsBalancesOASValidatorV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.accounts.v2n5n1.GetAccountsListOASValidatorV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.accounts.v2n5n1.GetAccountsReservedBalancesOASValidatorV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n3.PostConsentOASValidatorV3n3;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.testmodule.TestFailureException;

@PublishTestModule(
	testName = "accounts_api_reserved_balances_operations_limits_v2-5-1",
	displayName = "Accounts API reserved balances operational limits test module V2-5-1",
	summary = """
		Validates operational limits for reserved balances

		This module runs only when 'Accounts - Offers Reserved Balances' is set to True in the test configuration; when set to False it is skipped.

		This test requires the user to have at least one Account with hasReservedBalance. If the field is set to True but no such account is found, the test fails.

		- Validates that the Authorisation Server exposes a reserved-balances endpoint - if it does not, the test fails (the field contradicts the registration)
		- Call the POST Consents endpoint with the account permission group ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ")
		- Expect a 201 - Validate Response and ensure status is AWAITING_AUTHORISATION
		- Redirect the user to Authorize the Consent - Expect a successful redirect
		- Calls the GET /accounts endpoint
		- Expect 200 - Validate the response and retrieve all accountIds
		- Calls the GET /accounts/{accountId}/balances endpoint for each accountId until one is found with hasReservedBalance
		- Calls the GET /accounts/{accountId}/reserved-balances endpoint 420 times
		- Expects a 200 response in all requests - validates the response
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
		"resource.brazilCpfOperational",
		"resource.brazilCnpjOperationalBusiness",
		"resource.first_account_id",
		"resource.offersReservedBalances",
	}
)
public class AccountsApiReservedBalancesOperationalLimitsTestModuleV2n5n1 extends AbstractAccountsApiReservedBalancesOperationalLimitsTestModule {

	@Override
	protected void configureClient() {
		callAndStopOnFailure(CheckOffersReservedBalances.class);
		if (!"true".equals(env.getString(AbstractProductOfferedGate.IS_PRODUCT_OFFERED_ENV_KEY))) {
			fireTestSkipped("'Accounts - Offers Reserved Balances' is set to False in the test configuration; "
				+ "this module only applies when the institution offers reserved balances.");
		}
		super.configureClient();
		callAndStopOnFailure(GetAccountsReservedBalancesEndpointV25n.class);
		callAndStopOnFailure(EnsureReservedBalancesEndpointIsRegistered.class);
	}

	@Override
	protected void onNoReservedBalanceAccount() {
		throw new TestFailureException(getId(),
			"You set 'Accounts - Offers Reserved Balances' to True in the test configuration, "
			+ "but no account with hasReservedBalance=true was found. "
			+ "If you do not offer reserved balances, set the field to False.");
	}

	@Override
	protected Class<? extends OpenApiValidator> getPostConsentValidator() {
		return PostConsentOASValidatorV3n3.class;
	}

	@Override
	protected Class<? extends Condition> getAccountsListValidator() {
		return GetAccountsListOASValidatorV2n5n1.class;
	}

	@Override
	protected Class<? extends Condition> getAccountsBalancesValidator() {
		return GetAccountsBalancesOASValidatorV2n5n1.class;
	}

	@Override
	protected Class<? extends Condition> getReservedBalancesValidator() {
		return GetAccountsReservedBalancesOASValidatorV2n5n1.class;
	}

	@Override
	protected void validateVersionHeader() {
		callAndContinueOnFailure(ValidateVersionHeader2d5d1.class, Condition.ConditionResult.FAILURE);
	}
}
