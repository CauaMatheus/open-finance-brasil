package net.openid.conformance.openbanking_brasil.testmodules.creditCardApi.testmodule.v2n4;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.creditCardApi.testmodule.abstractModule.AbstractCreditCardApiValidateBillForecastDateTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n2.PostConsentOASValidatorV3n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditCard.v2.GetCreditCardAccountsListOASValidatorV2n4;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditCard.v2.GetCreditCardAccountsTransactionsOASValidatorV2n4;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "credit-cards_api_validate_billForecastDate_test-module_v2-4",
	displayName = "Test whether the service is correctly populated in the billForecastDate field.",
	summary = """
		Check if the service is correctly populated in the billForecastDate field. For test execution, endpoint transactions must return in your list of installment purchases. Therefore, we suggest using a specific data set for this scenario.

		- Create a consent with permissions only for Credit Cards
		- Expected code 201 and successful redirection
		- Using the authorized consent, call the Credit Cards API
		- Call the Credit Card Accounts V2 GET API
		- Expected OK 200 - Validate all API fields - Search for account ID that has installment purchases to be used in the transaction API call
		- Call the Credit Card Transactions V2 GET API
		- Expected OK 200 - Validate all API fields - Ensure that a installment purchase is returned, paymentType A_PRAZO, and that the billForecastDate field is filled following the pattern and value between installments is different.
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
public class CreditCardApiValidateBillForecastDateTestModuleV2n4 extends AbstractCreditCardApiValidateBillForecastDateTestModule {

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

