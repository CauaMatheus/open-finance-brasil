package net.openid.conformance.openbanking_brasil.testmodules.account.testmodule.v2n5n1;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.FAPIBrazilAddExpirationToConsentRequest;
import net.openid.conformance.condition.client.SetProtectedResourceUrlToSingleResourceEndpoint;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.account.testmodule.abstractmodule.AbstractAccountApiTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.CleanBrazilIds;
import net.openid.conformance.openbanking_brasil.testmodules.support.EnsureExpirationWasNotReturned;
import net.openid.conformance.openbanking_brasil.testmodules.support.EnsureSpecificPermissionsWereReturned;
import net.openid.conformance.openbanking_brasil.testmodules.support.LoadProtectedResourceAccessToken;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.ensureConsentStatusWas.EnsureConsentWasAuthorised;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.ensureConsentStatusWas.EnsureConsentWasAwaitingAuthorisation;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.accounts.v2n5n1.GetAccountTransactionsOASValidatorV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.accounts.v2n5n1.GetAccountsBalancesOASValidatorV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.accounts.v2n5n1.GetAccountsIdentificationOASValidatorV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.accounts.v2n5n1.GetAccountsLimitsOASValidatorV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.accounts.v2n5n1.GetAccountsListOASValidatorV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n3.PostConsentOASValidatorV3n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.ScopesAndPermissionsBuilder;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFCategoryEnum;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFScopesEnum;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "fvp-accounts_api_core_consents_all_permissions_v3-3_test-module_v2-5-1",
	displayName = "Validate structure of all accounts API resources V2 with consents V3-3-1",
	summary = """
		Validates the structure of all account API resources V2 with consents V3-3-1

		- Call the POST Consents API with all of the existing permissions, and do not send the expirationDateTime
		- Expects a 201 - Checks all of the fields sent on the consent API are specification compliant
		- Call the GET Consents API with a client_credentials issued token
		- Expects a 200 - Make sure consent is “AWAITING_AUTHORISATION” - Validate response payload and ensure that Credit Operations, Investments and Exchanges Permissions are present, and that expirationDateTime is not present in the response
		- Redirect User to Authorize the Consent and obtain valid access token
		- Call the GET Consents API with a client_credentials issued token
		- Expects a 200 - Make sure consent is “AUTHORISED” - Validate response payload and ensure that Credit Operations, Investments and Exchanges Permissions are present, and that expirationDateTime is not present in the response
		- Call the GET Accounts List Endpoint
		- Expects a 200 - Validate Response and extract the AccountId
		- Call the GET Accounts {accountId} Endpoint
		- Expects a 200 - Validate Response
		- Call the GET Accounts {accountId} Balances Endpoint
		- Expects a 200 - Validate Response
		- Call the GET Accounts {accountId} Transactions Endpoint
		- Expects a 200 - Validate Response
		- Call the GET Accounts {accountId} overdraft-limits Endpoint
		- Expects a 200 - Validate Response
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
public class FvpAccountApiConsentsAllPermissionsV3TestModuleV2n5n1 extends AbstractAccountApiTestModule {

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		callAndStopOnFailure(CleanBrazilIds.class, Condition.ConditionResult.FAILURE);
		super.onConfigure(config, baseUrl);
		ScopesAndPermissionsBuilder scopesAndPermissionsBuilder = new ScopesAndPermissionsBuilder(env,eventLog);
		scopesAndPermissionsBuilder
			.addPermissionsBasedOnCategory(OPFCategoryEnum.ACCOUNTS)
			.addPermissionsBasedOnCategory(OPFCategoryEnum.CREDIT_CARDS_ACCOUNTS)
			.addPermissionsBasedOnCategory(OPFCategoryEnum.CREDIT_OPERATIONS)
			.addPermissionsBasedOnCategory(OPFCategoryEnum.INVESTMENTS)
			.addPermissionsBasedOnCategory(OPFCategoryEnum.EXCHANGES)
			.addScopes(OPFScopesEnum.ACCOUNTS, OPFScopesEnum.OPEN_ID)
			.build();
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

	@Override
	protected void performPreAuthorizationSteps() {
		super.performPreAuthorizationSteps();
		fetchConsentToCheckStatus("AWAITING_AUTHORISATION", new EnsureConsentWasAwaitingAuthorisation());
		callAndStopOnFailure(EnsureExpirationWasNotReturned.class);
	}

	@Override
	protected void requestProtectedResource() {
		if(!validationStarted) {
			env.mapKey("consent_endpoint_response_full", "resource_endpoint_response_full");
			fetchConsentToCheckStatus("AUTHORISED", new EnsureConsentWasAuthorised());
			callAndStopOnFailure(EnsureExpirationWasNotReturned.class);
			env.unmapKey("resource_endpoint_response_full");
			callAndStopOnFailure(EnsureSpecificPermissionsWereReturned.class);
			callAndStopOnFailure(SetProtectedResourceUrlToSingleResourceEndpoint.class);
			callAndStopOnFailure(LoadProtectedResourceAccessToken.class);
			super.requestProtectedResource();
			eventLog.endBlock();
		}
	}

	@Override
	protected ConditionSequence createOBBPreauthSteps() {
		return super.createOBBPreauthSteps()
			.skip(FAPIBrazilAddExpirationToConsentRequest.class,"testing infinite consent");
	}

}
