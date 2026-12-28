package net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.creditCards;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.AbstractAlphanumericCnpjTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.creditCardApi.PrepareUrlForCreditCardRoot;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetCreditCardsAccountsV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditCard.v2.GetCreditCardAccountsListOASValidatorV2n4;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

import java.util.List;

@PublishTestModule(
	testName = "credit-cards_api_alphanumeric_cnpj_test-module_v2-4",
	displayName = "credit-cards_api_alphanumeric_cnpj_test-module_v2-4",
	summary = """
		Using a Software Statement from Open Finance Brasil - CNPJ Test org, register a new client on the target authorization server and perform an authorization flow. Note that this test overrides the 'alias' value in the configuration, so you may see your test being interrupted if other users are testing.

		**Prerequisites:** PJ client with an alphanumeric CNPJ containing both letters and numbers. Must return at least one credit card account with an alphanumeric companyCnpj.

		- Performs a DCR on the provided authorization server
		- Expects a successful registration granting the requested scopes
		- Create a consent with all credit card permissions (CREDIT_CARDS_ACCOUNTS_READ, CREDIT_CARDS_ACCOUNTS_BILLS_READ, CREDIT_CARDS_ACCOUNTS_BILLS_TRANSACTIONS_READ, CREDIT_CARDS_ACCOUNTS_LIMITS_READ, CREDIT_CARDS_ACCOUNTS_TRANSACTIONS_READ, RESOURCES_READ)
		- Expect status 201
		- Call GET /credit-cards-accounts
		- Expect status 200
		- Validate response — companyCnpj field must return an alphanumeric CNPJ
		- Delete the registered client
		""",
	profile = OBBProfile.OBB_PROFILE_ALPHANUMERIC_CNPJ,
	configurationFields = {
		"server.discoveryUrl"
	}
)
@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"client.org_jwks",
	"resource.brazilPixPayment",
	"directory.client_id"
})
public class CreditCardsApiAlphanumericCnpjTestModuleV2n4 extends AbstractAlphanumericCnpjTestModule {

	@Override
	protected String getModuleScope() {
		return "openid consents credit-cards-accounts resources";
	}

	@Override
	protected void performAuthorizationFlow() {
		performConsentCreationAndRedirect("Create consent with all credit card permissions", () ->
			env.putString("consent_permissions", "CREDIT_CARDS_ACCOUNTS_READ CREDIT_CARDS_ACCOUNTS_BILLS_READ CREDIT_CARDS_ACCOUNTS_BILLS_TRANSACTIONS_READ CREDIT_CARDS_ACCOUNTS_LIMITS_READ CREDIT_CARDS_ACCOUNTS_TRANSACTIONS_READ RESOURCES_READ")
		);
	}

	@Override
	protected void runTests() {
		resolveResourceUrlFromRegisteredEndpoint(GetCreditCardsAccountsV2Endpoint.class);
		runInBlock("Validate GET /credit-cards-accounts response", () ->
			callResourceEndpointAndValidateCnpj(
				PrepareUrlForCreditCardRoot.class,
				GetCreditCardAccountsListOASValidatorV2n4.class,
				List.of("$.data[*].companyCnpj")
			)
		);
	}

}