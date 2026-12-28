package net.openid.conformance.openbanking_brasil.testmodules.account.testmodule.v2n5n1;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.account.testmodule.abstractmodule.AbstractAccountApiBookingDateTest;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.accounts.v2n5n1.GetAccountTransactionsOASValidatorV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.accounts.v2n5n1.GetAccountsIdentificationOASValidatorV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.accounts.v2n5n1.GetAccountsListOASValidatorV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n3.PostConsentOASValidatorV3n3;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "accounts_api_bookingdate_test-module_v2-5-1",
	displayName = "Test the max date of a payment V2-5-1",
	summary = """
		Testing that the server is respecting the BookingDate filter rules

		- Creates a consent with only ACCOUNTS permissions
		- 201 code and successful redirect
		- Using the consent created, call the Accounts API V2-5-1
		- Call GET Accounts Transactions API V2-5-1, send query parameters fromBookingDate and toBookingDate using 6 months before current date (From D to D-180)
		- Expect success, fetch a transaction, get the transactionDateTime, make sure this transaction is within the range above
		- Call GET Accounts Transactions API V2-5-1, send query parameters fromBookingDate and toBookingDate using 6 months older than current date (From D-180 to D-360)
		- Expect success, fetch a transaction, get the transactionDateTime, make sure this transaction is within the range above - Save the date from one of the transactions returned on that API Call - Save its date
		- Call GET Accounts Transactions API V2-5-1, send query parameters fromBookingDate and toBookingDate to be the transactionDateTime saved on the step above
		- Expect success, make sure that the returned transactions are from exactly the date returned above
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
public class AccountApiBookingDateTestV2n5n1 extends AbstractAccountApiBookingDateTest {

	@Override
	protected Class<? extends Condition> getAccountListValidator() {
		return GetAccountsListOASValidatorV2n5n1.class;
	}

	@Override
	protected Class<? extends Condition> getAccountIdentificationResponseValidator() {
		return GetAccountsIdentificationOASValidatorV2n5n1.class;
	}

	@Override
	protected Class<? extends Condition> getAccountTransactionsValidator() {
		return GetAccountTransactionsOASValidatorV2n5n1.class;
	}

	@Override
	protected Class<? extends Condition> getPostConsentValidator() {
		return PostConsentOASValidatorV3n3.class;
	}
}
