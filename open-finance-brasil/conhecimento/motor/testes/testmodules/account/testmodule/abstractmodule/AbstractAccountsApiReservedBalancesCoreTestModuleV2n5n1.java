package net.openid.conformance.openbanking_brasil.testmodules.account.testmodule.abstractmodule;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.testmodules.support.AbstractProductOfferedGate;
import net.openid.conformance.openbanking_brasil.testmodules.support.CheckOffersReservedBalances;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.validateVersionHeader.ValidateVersionHeader2d5d1;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.EnsureReservedBalancesEndpointIsRegistered;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetAccountsReservedBalancesEndpointV25n;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.accounts.v2n5n1.GetAccountsBalancesOASValidatorV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.accounts.v2n5n1.GetAccountsListOASValidatorV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.accounts.v2n5n1.GetAccountsReservedBalancesOASValidatorV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.ScopesAndPermissionsBuilder;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFGroupingEnum;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFScopesEnum;

public abstract class AbstractAccountsApiReservedBalancesCoreTestModuleV2n5n1 extends AbstractAccountsApiReservedBalancesCoreTestModule {

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		super.onConfigure(config, baseUrl);
		ScopesAndPermissionsBuilder scopesAndPermissionsBuilder = new ScopesAndPermissionsBuilder(env, eventLog);
		scopesAndPermissionsBuilder
			.addPermissionsBasedOnGrouping(OPFGroupingEnum.ACCOUNTS_BALANCES)
			.addScopes(OPFScopesEnum.ACCOUNTS, OPFScopesEnum.OPEN_ID)
			.build();
	}

	@Override
	protected void configureClient() {
		callAndStopOnFailure(CheckOffersReservedBalances.class);
		if (!"true".equals(env.getString(AbstractProductOfferedGate.IS_PRODUCT_OFFERED_ENV_KEY))) {
			fireTestSkipped("'Accounts - Offers Reserved Balances' is set to False in the test configuration; "
				+ "this module only applies when the institution offers reserved balances.");
		}
		super.configureClient();
		callAndStopOnFailure(GetAccountsReservedBalancesEndpointV25n.class);
		callAndStopOnFailure(EnsureReservedBalancesEndpointIsRegistered.class);
	}

	@Override
	public void cleanup() {
		if (env.getObject("consents_access_token") != null) {
			super.cleanup();
		}
	}

	@Override
	protected Class<? extends Condition> getAccountsListValidator() {
		return GetAccountsListOASValidatorV2n5n1.class;
	}

	@Override
	protected Class<? extends Condition> getAccountsBalancesValidator() {
		return GetAccountsBalancesOASValidatorV2n5n1.class;
	}

	@Override
	protected Class<? extends Condition> getVersionHeaderValidator() {
		return ValidateVersionHeader2d5d1.class;
	}

	@Override
	protected Class<? extends Condition> getReservedBalancesValidator() {
		return GetAccountsReservedBalancesOASValidatorV2n5n1.class;
	}

	@Override
	protected void validateVersionHeader() {
		callAndContinueOnFailure(ValidateVersionHeader2d5d1.class, Condition.ConditionResult.FAILURE);
	}
}
