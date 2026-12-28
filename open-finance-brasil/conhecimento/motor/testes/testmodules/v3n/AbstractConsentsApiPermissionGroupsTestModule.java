package net.openid.conformance.openbanking_brasil.testmodules.v3n;

import com.google.common.base.Strings;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.AddFAPIInteractionIdToResourceEndpointRequest;
import net.openid.conformance.condition.client.CreateRandomFAPIInteractionId;
import net.openid.conformance.condition.client.FAPIBrazilAddExpirationToConsentRequest;
import net.openid.conformance.condition.client.FAPIBrazilOpenBankingCreateConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.AbstractClientCredentialsGrantFunctionalTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.*;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.v3.GetConsentV3Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureConsentResponseCodeWas201;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureConsentResponseCodeWas422;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas204;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureErrorResponse.EnsureErrorResponseCodeWasSemPermissoesFuncionaisRestantes;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.ValidateRegisteredEndpoints;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.ValidateWellKnownUriSteps;
import net.openid.conformance.testmodule.OIDFJSON;
import net.openid.conformance.testmodule.TestFailureException;

public abstract class AbstractConsentsApiPermissionGroupsTestModule extends AbstractClientCredentialsGrantFunctionalTestModule {


	protected abstract Class<? extends Condition> getPostConsentValidator();

	private boolean passed = false;

	@Override
	public void configure(JsonObject config, String baseUrl, String externalUrlOverride, String baseMtlsUrl){
		toggleSkipPagination(true);
		env.putString("metaOnlyRequestDateTime", "true");
		super.configure(config,baseUrl,externalUrlOverride, baseMtlsUrl);
	}

	@Override
	protected void runTests() {
		passed = false;
		call(new ValidateWellKnownUriSteps());
		call(new ValidateRegisteredEndpoints(GetConsentV3Endpoint.class));
		callAndStopOnFailure(AddProductTypeToPhase2Config.class);

		String[] personalRegistrationData = {"CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ","RESOURCES_READ"};
		String[] personalAdditionalInfo = {"CUSTOMERS_PERSONAL_ADITTIONALINFO_READ", "RESOURCES_READ"};
		String[] businessRegistrationData = {"CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ", "RESOURCES_READ"};
		String[] businessAdditionalInfo = {"CUSTOMERS_BUSINESS_ADITTIONALINFO_READ", "RESOURCES_READ"};
		String[] balances = {"ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ"};
		String[] limits = {"ACCOUNTS_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", "RESOURCES_READ"};
		String[] extras = {"ACCOUNTS_READ", "ACCOUNTS_TRANSACTIONS_READ", "RESOURCES_READ"};
		String[] creditCardLimits = {"CREDIT_CARDS_ACCOUNTS_READ", "CREDIT_CARDS_ACCOUNTS_LIMITS_READ", "RESOURCES_READ"};
		String[] creditCardTransactions = {"CREDIT_CARDS_ACCOUNTS_READ", "CREDIT_CARDS_ACCOUNTS_TRANSACTIONS_READ", "RESOURCES_READ"};
		String[] creditCardInvoices = {"CREDIT_CARDS_ACCOUNTS_READ", "CREDIT_CARDS_ACCOUNTS_BILLS_READ", "CREDIT_CARDS_ACCOUNTS_BILLS_TRANSACTIONS_READ", "RESOURCES_READ"};
		String[] creditOperationsContractData = {"LOANS_READ", "LOANS_WARRANTIES_READ", "LOANS_SCHEDULED_INSTALMENTS_READ", "LOANS_PAYMENTS_READ", "FINANCINGS_READ", "FINANCINGS_WARRANTIES_READ", "FINANCINGS_SCHEDULED_INSTALMENTS_READ", "FINANCINGS_PAYMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_WARRANTIES_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_SCHEDULED_INSTALMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_PAYMENTS_READ", "INVOICE_FINANCINGS_READ", "INVOICE_FINANCINGS_WARRANTIES_READ", "INVOICE_FINANCINGS_SCHEDULED_INSTALMENTS_READ", "INVOICE_FINANCINGS_PAYMENTS_READ", "RESOURCES_READ"};
		String[] investments = {"BANK_FIXED_INCOMES_READ", "CREDIT_FIXED_INCOMES_READ", "FUNDS_READ", "VARIABLE_INCOMES_READ", "TREASURE_TITLES_READ", "RESOURCES_READ"};
		String[] exchanges = {"EXCHANGES_READ", "RESOURCES_READ"};
		String[] combo = {"ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "CREDIT_CARDS_ACCOUNTS_READ", "CREDIT_CARDS_ACCOUNTS_LIMITS_READ", "RESOURCES_READ"};

		String brazilCnpj = env.getString("config", "resource.brazilCnpj");
		if(Strings.isNullOrEmpty(brazilCnpj)) {
			//No businessEntity, proceed with Personal permissions conditions
			eventLog.log("Business Permissions Checks skipped", "BusinessEntity not set, proceeding with Personal Permissions tests");
			validatePermissions(personalRegistrationData, "Personal Registration Data", false);
			validatePermissions(personalAdditionalInfo, "Personal Additional Information", false);
		} else {
			eventLog.log("Personal Permissions Checks skipped", "BusinessEntity has been set, proceeding with Business Permissions tests");
			validatePermissions(businessRegistrationData, "Business Registration Data", false);
			validatePermissions(businessAdditionalInfo, "Business Additional Information", false);
		}

		validatePermissions(balances, "Balances", false);
		validatePermissions(limits, "Limits", false);
		validatePermissions(extras, "Extras", false);
		validatePermissions(creditCardLimits, "Credit Card Limits", false);
		validatePermissions(creditCardTransactions, "Credit Card Transactions", false);
		validatePermissions(creditCardInvoices, "Credit Card Invoices", false);
		validatePermissions(creditOperationsContractData, "Credit Operations", true);
		validatePermissions(investments, "Investments", true);
		validatePermissions(exchanges, "Exchanges", true);
		validatePermissions(combo, "Balances & Credit Card Limits", false);

		//If all validates returned a 422
		if (!passed) {
			throw new TestFailureException(getId(), "All resources returned a 422 when at least one set of permissions should have passed");
		}
	}


	private void validatePermissions(String[] permissions, String name, boolean mustReturn201) {
		String logMessage = String.format("Validate consent api V3 request for '%s' permission group(s)", name);
		runInBlock(logMessage, () -> {

			callAndStopOnFailure(PrepareToPostConsentRequest.class);
			callAndStopOnFailure(SetContentTypeApplicationJson.class);
			env.putString("consent_permissions", String.join(" ", permissions));
			callAndStopOnFailure(FAPIBrazilOpenBankingCreateConsentRequest.class);
			callAndStopOnFailure(FAPIBrazilAddExpirationToConsentRequest.class);
			callAndStopOnFailure(CreateRandomFAPIInteractionId.class);
			callAndStopOnFailure(AddFAPIInteractionIdToResourceEndpointRequest.class);
			callAndContinueOnFailure(CallConsentEndpointWithBearerTokenAnyHttpMethod.class, Condition.ConditionResult.SUCCESS);
			call(exec().mapKey("resource_endpoint_response_full", "consent_endpoint_response_full"));

			if (OIDFJSON.getInt(env.getObject("consent_endpoint_response_full").get("status")) == 201) {
				passed = true;
				callAndContinueOnFailure(getPostConsentValidator(), Condition.ConditionResult.FAILURE);
				callAndContinueOnFailure(ValidateRequestedPermissionsAreNotWidened.class, Condition.ConditionResult.FAILURE);
				if (mustReturn201) {
					callAndContinueOnFailure(EnsureSpecificPermissionsWereReturned.class, Condition.ConditionResult.FAILURE);
				} else {
					callAndContinueOnFailure(EnsureReturnedPermissionsAreCompleteRequestedGroupings.class, Condition.ConditionResult.FAILURE);
				}
				callAndStopOnFailure(ConsentIdExtractor.class);
				callAndStopOnFailure(PrepareToFetchConsentRequest.class);
				callAndContinueOnFailure(PrepareToDeleteConsent.class, Condition.ConditionResult.FAILURE);
				callAndStopOnFailure(CreateRandomFAPIInteractionId.class);
				callAndStopOnFailure(AddFAPIInteractionIdToResourceEndpointRequest.class);
				callAndContinueOnFailure(CallConsentEndpointWithBearerTokenAnyHttpMethod.class, Condition.ConditionResult.FAILURE);
				callAndContinueOnFailure(EnsureResourceResponseCodeWas204.class, Condition.ConditionResult.FAILURE);
			} else if (mustReturn201) {
				eventLog.log("Mandatory permission group did not return 201",
					String.format("The '%s' permission group is maintained by product grouping and must always return a 201 response", name));
				callAndContinueOnFailure(EnsureConsentResponseCodeWas201.class, Condition.ConditionResult.FAILURE);
			} else {
				eventLog.log("422 error response", "Server does not support the sent group - expected 422");
				callAndContinueOnFailure(getPostConsentValidator(), Condition.ConditionResult.FAILURE);
				callAndStopOnFailure(EnsureConsentResponseCodeWas422.class, Condition.ConditionResult.FAILURE);
				env.mapKey(EnsureErrorResponseCodeWasSemPermissoesFuncionaisRestantes.RESPONSE_ENV_KEY, "consent_endpoint_response_full");
				callAndContinueOnFailure(EnsureErrorResponseCodeWasSemPermissoesFuncionaisRestantes.class, Condition.ConditionResult.FAILURE);
				env.unmapKey(EnsureErrorResponseCodeWasSemPermissoesFuncionaisRestantes.RESPONSE_ENV_KEY);
			}
		});
	}
}
