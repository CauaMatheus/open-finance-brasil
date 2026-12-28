package net.openid.conformance.openbanking_brasil.testmodules.account.testmodule.v2n5n1;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.account.testmodule.abstractmodule.AbstractAccountApiTestModuleV2n5;
import net.openid.conformance.openbanking_brasil.testmodules.support.CleanBrazilIds;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.accounts.v2n5n1.GetAccountTransactionsCurrentOASValidatorV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.accounts.v2n5n1.GetAccountTransactionsOASValidatorV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.accounts.v2n5n1.GetAccountsBalancesOASValidatorV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.accounts.v2n5n1.GetAccountsIdentificationOASValidatorV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.accounts.v2n5n1.GetAccountsLimitsOASValidatorV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.accounts.v2n5n1.GetAccountsListOASValidatorV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.accounts.v2n5n1.GetAccountsReservedBalancesOASValidatorV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n3.PostConsentOASValidatorV3n3;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "accounts_api_core_consents_v3_test-module_v2-5-1",
	displayName = "Validate structure of all accounts API resources V2 with consents V3-3-1",
	summary = """
		Validate the structure of all account API resources V2 with consents V3-3-1

		- Call the POST Consents API with all of the existing permissions.
		- Expects a 201 - Checks all of the fields sent on the consent API are specification compliant
		- Redirect User to Authorize the Consent and obtain valid access token
		- Call the GET Accounts List Endpoint
		- Expects a 200 - Validate Response and extract the AccountId
		- Call the GET Accounts {accountId} Endpoint
		- Expects a 200 - Validate Response
		- Call the GET Accounts {accountId} Balances Endpoint
		- Expects a 200 - Validate Response
		- Call the GET Accounts {accountId} Transactions Endpoint
		- Expects a 200 - Validate Response
		- Call the GET Accounts {accountId} Transactions Current Endpoint
		- Expects a 200 - Validate Response
		- Call the GET Accounts {accountId} overdraft-limits Endpoint
		- Expects a 200 - Validate Response
		- Call the GET Accounts {accountId} Reserved Balances Endpoint
		- If the Authorization Server has the endpoint, expect a 200 - Validate Response
		- If the Authorization Server does not have the endpoint, expect a 404 NOT FOUND - Validate Response
		- Call the DELETE Consents API
		- Expects a 204
		"""
		,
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
public class AccountApiConsentsV3TestModuleV2n5n1 extends AbstractAccountApiTestModuleV2n5 {

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		callAndStopOnFailure(CleanBrazilIds.class, Condition.ConditionResult.FAILURE);
		super.onConfigure(config, baseUrl);
	}

	@Override
	protected Class<? extends Condition> getAccountListValidator() {
		return GetAccountsListOASValidatorV2n5n1.class;
	}

	@Override
	protected Class<? extends Condition> getAccountTransactionsValidator() {
		return GetAccountTransactionsOASValidatorV2n5n1.class;
	}

	@Override
	protected Class<? extends Condition> getAccountTransactionsCurrentValidator() {
		return GetAccountTransactionsCurrentOASValidatorV2n5n1.class;
	}

	@Override
	protected Class<? extends Condition> getAccountsReservedBalancesValidator() {
		return GetAccountsReservedBalancesOASValidatorV2n5n1.class;
	}

	@Override
	protected Class<? extends Condition> getAccountIdentificationValidator() {
		return GetAccountsIdentificationOASValidatorV2n5n1.class;
	}

	@Override
	protected Class<? extends Condition> getAccountBalancesValidator() {
		return GetAccountsBalancesOASValidatorV2n5n1.class;
	}

	@Override
	protected Class<? extends Condition> getAccountLimitsValidator() {
		return GetAccountsLimitsOASValidatorV2n5n1.class;
	}

	@Override
	protected Class<? extends Condition> getPostConsentValidator() {
		return PostConsentOASValidatorV3n3.class;
	}
}
