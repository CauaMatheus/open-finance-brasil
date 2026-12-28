package net.openid.conformance.openbanking_brasil.testmodules.creditCardApi.testmodule.v2n4;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.creditCardApi.testmodule.abstractModule.AbstractCreditCardApiTestModuleV2n4;
import net.openid.conformance.openbanking_brasil.testmodules.support.CleanBrazilIds;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetCreditCardsAccountsV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.v3.GetConsentV3Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n3.PostConsentOASValidatorV3n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditCard.v2.GetCreditCardAccountsBillsOASValidatorV2n4;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditCard.v2.GetCreditCardAccountsBillsTransactionsOASValidatorV2n4;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditCard.v2.GetCreditCardAccountsIdentificationOASValidatorV2n4;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditCard.v2.GetCreditCardAccountsLimitsOASValidatorV2n4;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditCard.v2.GetCreditCardAccountsListOASValidatorV2n4;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditCard.v2.GetCreditCardAccountsTransactionsCurrentOASValidatorV2n4;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditCard.v2.GetCreditCardAccountsTransactionsOASValidatorV2n4;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "credit-cards_api_core_consents_v3-3_test-module_v2-4",
	displayName = "Validate structure of all credit card API resources V2 with consents V3-3-1",
	summary = """
		Validates the structure of all credit card API resources V2 with consents V3-3-1

		- Creates a Consent with the complete set of the credit cards permission group (["CREDIT_CARDS_ACCOUNTS_READ", "CREDIT_CARDS_ACCOUNTS_BILLS_READ", "CREDIT_CARDS_ACCOUNTS_BILLS_TRANSACTIONS_READ", "CREDIT_CARDS_ACCOUNTS_LIMITS_READ", "CREDIT_CARDS_ACCOUNTS_TRANSACTIONS_READ", "RESOURCES_READ"])
		- Expects a success 201 - Expects a success on Redirect as well
		- Calls GET Credit Cards Accounts API V2
		- Expects a 200 - Validate Response
		- Calls GET Credit Cards Accounts API V2 with CreditCardAccountId specified
		- Expects a 200 - Validate Response
		- Calls GET Credit Cards Accounts Limits API V2 with CreditCardAccountId specified
		- Expects a 200 - Validate Response
		- Calls GET Credit Cards Accounts Transactions API V2 with CreditCardAccountId specified
		- Expects a 200 - Validate Response
		- Calls GET Credit Cards Accounts Transactions Current API V2 with CreditCardAccountId specified
		- Expects a 200 - Validate Response
		- Calls GET Credit Cards Accounts Bills API V2 with CreditCardAccountId specified
		- Expects a 200 - Validate Response
		- Calls GET Credit Cards Accounts Bills Transactions V2 API with CreditCardAccountId specified
		- Expects a 200 - Validate Response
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
		"resource.brazilCpf",
	}
)
@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"client.org_jwks", "resource.consentUrl"
})
public class CreditCardApiConsentsV3TestModuleV2n4 extends AbstractCreditCardApiTestModuleV2n4 {

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		callAndStopOnFailure(CleanBrazilIds.class, Condition.ConditionResult.FAILURE);
		super.onConfigure(config, baseUrl);
	}

	@Override
	protected void configureClient() {
		super.configureClient();
	}


	@Override
	protected Class<? extends Condition> getCardBillsTransactionsValidator() {
		return GetCreditCardAccountsBillsTransactionsOASValidatorV2n4.class;
	}

	@Override
	protected Class<? extends Condition> getCardBillsValidator() {
		return GetCreditCardAccountsBillsOASValidatorV2n4.class;
	}

	@Override
	protected Class<? extends Condition> getCardIdentificationValidator() {
		return GetCreditCardAccountsIdentificationOASValidatorV2n4.class;
	}

	@Override
	protected Class<? extends Condition> getCardAccountsLimitsValidator() {
		return GetCreditCardAccountsLimitsOASValidatorV2n4.class;
	}

	@Override
	protected Class<? extends Condition> getCardAccountsTransactionsValidator() {
		return GetCreditCardAccountsTransactionsOASValidatorV2n4.class;
	}

	@Override
	protected Class<? extends Condition> getCardAccountsListValidator() {
		return GetCreditCardAccountsListOASValidatorV2n4.class;
	}

	@Override
	protected ConditionSequence getConsentAndResourceV2EndpointSequence() {
		return sequenceOf(condition(GetConsentV3Endpoint.class), condition(GetCreditCardsAccountsV2Endpoint.class));
	}

	@Override
	protected Class<? extends Condition> getPostConsentValidator() {
		return PostConsentOASValidatorV3n3.class;
	}

	@Override
	protected Class<? extends Condition> getCardAccountsTransactionsCurrentValidator() {
		return GetCreditCardAccountsTransactionsCurrentOASValidatorV2n4.class;
	}
}


