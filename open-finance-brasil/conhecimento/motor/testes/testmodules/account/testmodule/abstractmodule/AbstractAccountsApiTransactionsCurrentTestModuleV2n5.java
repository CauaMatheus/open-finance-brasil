package net.openid.conformance.openbanking_brasil.testmodules.account.testmodule.abstractmodule;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.testmodules.account.PrepareUrlForFetchingCurrentAccountTransactions;
import net.openid.conformance.openbanking_brasil.testmodules.support.AccountSelector;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddBookingDates20To30DaysAgo;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddBookingDates50To150DaysAhead;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddCurrentTransactionsBookingDateLastSevenDays;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddToAndFromBookingDateParametersToProtectedResourceUrl;
import net.openid.conformance.openbanking_brasil.testmodules.support.CheckExpectedBookingDateTimeResponse;
import net.openid.conformance.openbanking_brasil.testmodules.support.CopyResourceEndpointResponse;
import net.openid.conformance.openbanking_brasil.testmodules.support.EnsureTransactionsDateTimeIsNoFurtherAheadThan150Days;
import net.openid.conformance.openbanking_brasil.testmodules.support.EnsureTransactionsDateTimeIsNoOlderThan7Days;
import net.openid.conformance.openbanking_brasil.testmodules.support.EnsureTransactionsDateTimeIsSetToToday;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.validateVersionHeader.ValidateVersionHeader2d5d0;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas200;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas422;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"client.org_jwks", "resource.consentUrl"
})

public abstract class AbstractAccountsApiTransactionsCurrentTestModuleV2n5 extends AbstractAccountsApiTransactionsCurrentTestModule {

	@Override
	protected abstract Class<? extends Condition> getAccountListValidator();

	@Override
	protected void validateResponse() {
		callAndContinueOnFailure(getAccountListValidator(), Condition.ConditionResult.FAILURE);
		validateVersionHeader();
		callAndStopOnFailure(AccountSelector.class);
		callAndStopOnFailure(PrepareUrlForFetchingCurrentAccountTransactions.class);

//		 Call without parameters
		runInBlock("Fetch Account Current transactions V2", () -> call(getPreCallProtectedResourceSequence()));
		runInBlock("Validate Account Current Transactions V2",
			() -> call(getValidationSequence()
				.then(condition(EnsureTransactionsDateTimeIsSetToToday.class).dontStopOnFailure()))
		);
		validateVersionHeader();

		// Call with full range parameters | Anti Cheat
		callAndStopOnFailure(AddCurrentTransactionsBookingDateLastSevenDays.class);
		runInBlock("Fetch Account Current transactions with full range date parameters",
			() -> call(getPreCallProtectedResourceSequence()
				.then(condition(CopyResourceEndpointResponse.class)))
		);
		env.mapKey("full_range_response", "resource_endpoint_response_full_copy");
		runInBlock("Validate Account Current Transactions",
			() -> call(getValidationSequence()
				.then(condition(CheckExpectedBookingDateTimeResponse.class))
				.then(condition(EnsureTransactionsDateTimeIsNoOlderThan7Days.class).dontStopOnFailure()))
		);
		validateVersionHeader();

		// Call with valid  parameters
		callAndStopOnFailure(AddBookingDates50To150DaysAhead.class);

		callAndStopOnFailure(PrepareUrlForFetchingCurrentAccountTransactions.class);
		callAndStopOnFailure(AddToAndFromBookingDateParametersToProtectedResourceUrl.class);
		runInBlock("Fetch Account Current transactions with valid date parameters", () -> call(getPreCallProtectedResourceSequence()));
		runInBlock("Validate Account Current Transactions",
			() -> call(getValidationSequence()
				.then(condition(CheckExpectedBookingDateTimeResponse.class))
				.then(condition(EnsureTransactionsDateTimeIsNoFurtherAheadThan150Days.class).dontStopOnFailure()))
		);
		validateVersionHeader();

		// Call with invalid  parameters
		callAndStopOnFailure(AddBookingDates20To30DaysAgo.class);

		callAndStopOnFailure(PrepareUrlForFetchingCurrentAccountTransactions.class);
		callAndStopOnFailure(AddToAndFromBookingDateParametersToProtectedResourceUrl.class);
		runInBlock("Fetch Account Current transactions with invalid date parameters",
			() -> call(getPreCallProtectedResourceSequence()
				.replace(EnsureResourceResponseCodeWas200.class, condition(EnsureResourceResponseCodeWas422.class)))
		);
		callAndContinueOnFailure(getAccountTransactionCurrentValidator(), Condition.ConditionResult.FAILURE);
	}

	@Override
	protected void validateVersionHeader() {
		callAndContinueOnFailure(ValidateVersionHeader2d5d0.class, Condition.ConditionResult.FAILURE);
	}

}
