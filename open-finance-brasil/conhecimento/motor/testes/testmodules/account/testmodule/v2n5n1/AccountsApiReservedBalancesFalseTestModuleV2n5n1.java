package net.openid.conformance.openbanking_brasil.testmodules.account.testmodule.v2n5n1;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.account.testmodule.abstractmodule.AbstractAccountsApiReservedBalancesCoreTestModuleV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddReservedBalancesFalseUserToConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.EnsureDataArrayIsEmpty;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureNumberOfTotalRecords.EnsureNumberOfTotalRecordsIs0FromMeta;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.testmodule.TestFailureException;

@PublishTestModule(
	testName = "accounts_api_reserved_balances_false_test-module_v2-5-1",
	displayName = "Validate reserved balances endpoint returns an empty list V2-5-1",
	summary = """
		Ensure that a Reserved Balances request for an account with no reserved balance returns an empty list.

		This module runs only when 'Accounts - Offers Reserved Balances' is set to True in the test configuration; when set to False it is skipped.

		This test requires the user to have at least one Account with 'hasReservedBalance' set to 'FALSE'. If the field is set to True but no account of that kind is found, the test fails.

		- Validates that the Authorisation Server exposes a reserved-balances endpoint - if it does not, the test fails (the field contradicts the registration)
		- Call the POST Consents endpoint with the account permission group ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ")
		- Expect 201 - Validate the response and ensure the status is AWAITING_AUTHORISATION
		- Redirect the user to Authorize the Consent - Expect a successful redirect
		- Calls the GET /accounts endpoint
		- Expect 200 - Validate the response and retrieve all accountIds
		- Calls the GET accounts balances endpoint for each accountId until one is found with hasReservedBalance field set to 'FALSE'
		- Calls the GET accounts reserved-balances endpoint for that accountId
		- Expects a 200 response with an empty list and meta.totalRecords equal to 0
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
		"resource.brazilCpfReservedBalancesFalse",
		"resource.offersReservedBalances",
	}
)
public class AccountsApiReservedBalancesFalseTestModuleV2n5n1 extends AbstractAccountsApiReservedBalancesCoreTestModuleV2n5n1 {

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		callAndStopOnFailure(AddReservedBalancesFalseUserToConfig.class);
		super.onConfigure(config, baseUrl);
	}

	@Override
	protected boolean getTargetReservedBalanceFlag() {
		return false;
	}

	@Override
	protected void validateReservedBalancesPayload() {
		callAndContinueOnFailure(EnsureDataArrayIsEmpty.class, Condition.ConditionResult.FAILURE);
		callAndContinueOnFailure(EnsureNumberOfTotalRecordsIs0FromMeta.class, Condition.ConditionResult.FAILURE);
	}

	@Override
	protected void onNoReservedBalanceAccount(String targetValue) {
		throw new TestFailureException(getId(),
			"No account with hasReservedBalance=false was found for the informed holder. "
			+ "This test requires the user to have at least one Account with 'hasReservedBalance' set to 'FALSE'. "
			+ "Use the 'brazilCpf for Reserved Balances False' field to inform a holder that has one.");
	}
}
