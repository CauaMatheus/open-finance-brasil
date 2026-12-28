package net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.accounts;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.account.PrepareUrlForAccountsRoot;
import net.openid.conformance.openbanking_brasil.testmodules.account.PrepareUrlForFetchingAccountTransactions;
import net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.AbstractAlphanumericCnpjTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddCurrentTransactionsBookingDateLastSevenDays;
import net.openid.conformance.openbanking_brasil.testmodules.support.ExtractAllSpecifiedApiIds;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetAccountsV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.accounts.v2n5n1.GetAccountTransactionsCurrentOASValidatorV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.accounts.v2n5n1.GetAccountTransactionsOASValidatorV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.accounts.v2n5n1.GetAccountsListOASValidatorV2n5n1;
import net.openid.conformance.testmodule.OIDFJSON;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

import java.util.List;

@PublishTestModule(
	testName = "accounts_api_alphanumeric_cnpj_test-module_v2-5-1",
	displayName = "accounts_api_alphanumeric_cnpj_test-module_v2-5-1",
	summary = """
		Using a Software Statement from Open Finance Brasil - CNPJ Test org, register a new client on the target authorization server and perform an authorization flow. Note that this test overrides the 'alias' value in the configuration, so you may see your test being interrupted if other users are testing.

		**Prerequisites:** At least one identified counterparty in payment transactions must have an alphanumeric CNPJ.

		- Perform a DCR on the provided authorization server
		- Expect a successful registration granting the requested scopes
		- Create a consent with all account permissions
		- Call GET /accounts
		- Expect status 200
		- Validate response
		- Save the listed accountId values
		- Call GET /accounts/{accountId}/transactions with saved IDs
		- Expect status 200
		- Validate response: at least one accountId must return partieCnpjCpf with an alphanumeric CNPJ
		- Call GET /accounts/{accountId}/transactions-current with saved IDs
		- Expect status 200
		- Validate response: at least one accountId must return partieCnpjCpf with an alphanumeric CNPJ
		- Delete the registered client
		""",
	profile = OBBProfile.OBB_PROFIlE_PHASE2_VERSION2,
	configurationFields = {
		"server.discoveryUrl"
	}
)
@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"client.org_jwks",
	"resource.brazilPixPayment",
	"directory.client_id"
})
public class AccountsApiAlphanumericCnpjTestModuleV2n5n1 extends AbstractAlphanumericCnpjTestModule {

	@Override
	protected String getModuleScope() {
		return "openid consents accounts resources";
	}

	@Override
	protected void performAuthorizationFlow() {
		performConsentCreationAndRedirect("Create consent with account permissions", () ->
			env.putString("consent_permissions", "ACCOUNTS_READ ACCOUNTS_BALANCES_READ ACCOUNTS_OVERDRAFT_LIMITS_READ ACCOUNTS_TRANSACTIONS_READ RESOURCES_READ")
		);
	}

	@Override
	protected void runTests() {
		resolveResourceUrlFromRegisteredEndpoint(GetAccountsV2Endpoint.class);
		runInBlock("Validate GET /accounts response", () ->
			callResourceEndpointAndValidateCnpj(
				PrepareUrlForAccountsRoot.class,
				GetAccountsListOASValidatorV2n5n1.class,
				List.of()
			)
		);

		env.putString("apiIdName", "accountId");
		callAndStopOnFailure(ExtractAllSpecifiedApiIds.class);

		JsonArray accountIds = env.getObject("extracted_api_ids").getAsJsonArray("extractedApiIds");

		for (JsonElement accountIdElement : accountIds) {
			String accountId = OIDFJSON.getString(accountIdElement);
			env.putString("accountId", accountId);

			runInBlock("Validate GET /accounts/" + accountId + "/transactions response", () ->
				callResourceEndpointAndValidateCnpj(
					PrepareUrlForFetchingAccountTransactions.class,
					GetAccountTransactionsOASValidatorV2n5n1.class,
					List.of(),
					List.of("$.data[*].partieCnpjCpf")
				)
			);

			runInBlock("Validate GET /accounts/" + accountId + "/transactions-current response", () ->
				callResourceEndpointAndValidateCnpj(
					AddCurrentTransactionsBookingDateLastSevenDays.class,
					GetAccountTransactionsCurrentOASValidatorV2n5n1.class,
					List.of(),
					List.of("$.data[*].partieCnpjCpf")
				)
			);
		}

		runInBlock("Ensure at least one transaction returned an alphanumeric partieCnpjCpf", () ->
			ensureAtLeastOneAlphanumericCnpjFound("$.data[*].partieCnpjCpf")
		);
	}

}
