package net.openid.conformance.openbanking_brasil.testmodules.account.testmodule.abstractmodule;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.testmodules.account.PrepareUrlForFetchingAccountBalances;
import net.openid.conformance.openbanking_brasil.testmodules.phase2.AbstractPhase2TestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.ExtractAllSpecifiedApiIds;
import net.openid.conformance.openbanking_brasil.testmodules.support.ExtractHasReservedBalanceFlag;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.validateVersionHeader.ValidateVersionHeader2d5d0;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetAccountsV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.v3.GetConsentV3Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.accounts.v2n5.GetAccountsBalancesOASValidatorV2n5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.accounts.v2n5.GetAccountsListOASValidatorV2n5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n3.PostConsentOASValidatorV3n3;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.OIDFJSON;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"client.org_jwks", "resource.consentUrl"
})
public abstract class AbstractAccountsApiReservedBalancesTestModule extends AbstractPhase2TestModule {

	@Override
	protected ConditionSequence getConsentAndResourceV2EndpointSequence() {
		return sequenceOf(
			condition(GetConsentV3Endpoint.class),
			condition(GetAccountsV2Endpoint.class)
		);
	}

	@Override
	protected Class<? extends Condition> getPostConsentValidator() {
		return PostConsentOASValidatorV3n3.class;
	}

	protected Class<? extends Condition> getAccountsListValidator() {
		return GetAccountsListOASValidatorV2n5.class;
	}

	protected Class<? extends Condition> getAccountsBalancesValidator() {
		return GetAccountsBalancesOASValidatorV2n5.class;
	}

	protected Class<? extends Condition> getVersionHeaderValidator() {
		return ValidateVersionHeader2d5d0.class;
	}

	protected void validateAccountsList() {
		callAndContinueOnFailure(getAccountsListValidator(), Condition.ConditionResult.FAILURE);
		callAndContinueOnFailure(getVersionHeaderValidator(), Condition.ConditionResult.FAILURE);
	}

	protected String findAccountByReservedBalanceFlag(JsonArray accountIds, boolean targetValue) {
		for (JsonElement accountIdElem : accountIds) {
			String accountId = OIDFJSON.getString(accountIdElem);
			env.putString("accountId", accountId);

			callAndStopOnFailure(PrepareUrlForFetchingAccountBalances.class);
			preCallProtectedResource("Fetch Account balances for " + accountId);
			callAndContinueOnFailure(getAccountsBalancesValidator(), Condition.ConditionResult.FAILURE);
			callAndContinueOnFailure(getVersionHeaderValidator(), Condition.ConditionResult.FAILURE);

			callAndStopOnFailure(ExtractHasReservedBalanceFlag.class);
			String hasReservedBalance = env.getString("hasReservedBalance");

			if (String.valueOf(targetValue).equals(hasReservedBalance)) {
				return accountId;
			}
		}
		return null;
	}

	protected JsonArray extractAllAccountIds() {
		env.putString("apiIdName", "accountId");
		callAndStopOnFailure(ExtractAllSpecifiedApiIds.class);
		return env.getObject("extracted_api_ids").getAsJsonArray("extractedApiIds");
	}
}
