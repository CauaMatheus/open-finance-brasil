package net.openid.conformance.openbanking_brasil.testmodules.account.testmodule.v2n5n1;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.account.testmodule.abstractmodule.AbstractAccountsApiTransactionsCurrentTestModuleV2n5;
import net.openid.conformance.openbanking_brasil.testmodules.support.EnsureTransactionsAreOrderedFromNewestToOldest;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.validateVersionHeader.ValidateVersionHeader2d5d1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.accounts.v2n5n1.GetAccountTransactionsCurrentOASValidatorV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.accounts.v2n5n1.GetAccountsListOASValidatorV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n3.PostConsentOASValidatorV3n3;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "accounts_api_current-transactions_test-module_v2-5-1",
	displayName = "Test that the server has correctly implemented the current transactions resource V2-5-1",
	summary = """
		Test that the server has correctly implemented the current transactions resource V2-5-1

		- Creates a consent with only Accounts permissions
		- Expect 201 code and successful redirect
		- Using the consent created, call the Accounts API V2-5-1
		- Call the GET Accounts API V2-5-1
		- Expect OK 200 - Validate all fields of the API and validate the presence of the x-v header with version 2.5.1 - Fetch the first returned account ids to be used on the transactions API Call
		- Call the GET Current Accounts Transactions API V2-5-1
		- Expect OK 200 - Validate all fields of the API and validate the presence of the x-v header with version 2.5.1 - Make sure that any transaction returned has today's date on it - Test can also expect an empty list
		- Call the GET Current Accounts Transactions V2 API, send the query parameters fromBookingDate and toBookingDate using a maximum period of 7 days in the past.
		- Expect OK 200 - Validate all fields of the API and validate the presence of the x-v header with version 2.5.1 - Make sure if transactions are found that none of them are more than 1 week older and that they are ordered from newest to oldest
		- Call the GET transactions current v2 API, sending the query parameters fromBookingDate (D+50) and toBookingDate (D+150).
		- Expect 200. Validate all API fields and ensure that the returned transactions are within the query time interval and ordered from newest to oldest.
		- Call the GET Current Accounts Transactions API V2-5-1, send query parameters fromBookingDate and toBookingDate using a period that exceeds the expected valid period
		- Expect 422 Unprocessable Entity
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
public class AccountsApiTransactionsCurrentTestModuleV2n5n1 extends AbstractAccountsApiTransactionsCurrentTestModuleV2n5 {

	@Override
	protected Class<? extends Condition> getAccountListValidator() {
		return GetAccountsListOASValidatorV2n5n1.class;
	}

	@Override
	protected Class<? extends Condition> getAccountTransactionsValidator() {
		return GetAccountTransactionsCurrentOASValidatorV2n5n1.class;
	}

	@Override
	protected Class<? extends OpenApiValidator> getAccountTransactionCurrentValidator() {
		return GetAccountTransactionsCurrentOASValidatorV2n5n1.class;
	}

	@Override
	protected Class<? extends Condition> getPostConsentValidator() {
		return PostConsentOASValidatorV3n3.class;
	}

	@Override
	protected void validateVersionHeader() {
		callAndContinueOnFailure(ValidateVersionHeader2d5d1.class, Condition.ConditionResult.FAILURE);
	}

	@Override
	protected ConditionSequence getValidationSequence() {
		return super.getValidationSequence()
			.then(condition(EnsureTransactionsAreOrderedFromNewestToOldest.class).dontStopOnFailure());
	}
}
