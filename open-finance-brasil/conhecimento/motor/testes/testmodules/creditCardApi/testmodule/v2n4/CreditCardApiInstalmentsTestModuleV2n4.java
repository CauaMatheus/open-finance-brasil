package net.openid.conformance.openbanking_brasil.testmodules.creditCardApi.testmodule.v2n4;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.creditCardApi.testmodule.abstractModule.AbstractCreditCardApiInstalmentsTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n2.PostConsentOASValidatorV3n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditCard.v2.GetCreditCardAccountsListOASValidatorV2n4;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditCard.v2.GetCreditCardAccountsTransactionsOASValidatorV2n4;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "credit-cards_api_instalment_test-module_v2-4",
	displayName = "Ensures the billForecastDate field is correctly populated for installment credit card transactions",
	summary = """
		Ensures the billForecastDate field is correctly populated for installment credit card transactions

		Payload Restriction: This test will require a account containing transactions of paymentType "A_PRAZO"

		- Create a Consent with permissions only for the Credit Cards permission group (["CREDIT_CARDS_ACCOUNTS_READ", "CREDIT_CARDS_ACCOUNTS_TRANSACTIONS_READ", "RESOURCES_READ"])
		- Expects a success 201 - Expects a success on Redirect as well
		- Using the authorized Consent, call the Credit Cards APIs
		- Calls GET Credit Cards Accounts API V2
		- Expects a 200 response –Validate the response and retrieve all AccountIds
		- Calls GET Credit Cards Accounts Transactions endpoint for each accountId until one is found that has transaction paymentType set to "A_PRAZO"
		- Expects a 200 response – Ensure more than one correlated transaction is present (same transactionDateTime), billForecastDate field is present and corresponds to the next consecutive months for first installment transactions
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
		"resource.brazilCpf",
	}
)
@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"client.org_jwks", "resource.consentUrl"
})
public class CreditCardApiInstalmentsTestModuleV2n4 extends AbstractCreditCardApiInstalmentsTestModule {
	@Override
	protected Class<? extends Condition> getCardAccountsListValidator() {
		return GetCreditCardAccountsListOASValidatorV2n4.class;
	}

	@Override
	protected Class<? extends Condition> getCardAccountsTransactionsValidator() {
		return GetCreditCardAccountsTransactionsOASValidatorV2n4.class;
	}

	@Override
	protected Class<? extends Condition> getPostConsentValidator() {
		return PostConsentOASValidatorV3n2.class;
	}

}


