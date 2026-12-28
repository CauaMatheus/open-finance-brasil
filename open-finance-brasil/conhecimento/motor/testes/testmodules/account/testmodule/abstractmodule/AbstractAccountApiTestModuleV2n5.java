package net.openid.conformance.openbanking_brasil.testmodules.account.testmodule.abstractmodule;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.testmodules.account.PrepareUrlForFetchingAccountReservedBalances;
import net.openid.conformance.openbanking_brasil.testmodules.account.PrepareUrlForFetchingAccountTransactionsCurrent;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddToAndFromBookingDateParametersToProtectedResourceUrl;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetAccountsReservedBalancesEndpointV25n;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas404;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.CallProtectedResourceExpectingFailureSequence;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"client.org_jwks", "resource.consentUrl"
})
public abstract class AbstractAccountApiTestModuleV2n5 extends AbstractAccountApiTestModule {
	private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
	protected abstract Class<? extends Condition> getAccountTransactionsCurrentValidator();
	protected abstract Class<? extends Condition> getAccountsReservedBalancesValidator();

	@Override
	protected void validateCurrentTransactionsResponse() {
		callAndStopOnFailure(PrepareUrlForFetchingAccountTransactionsCurrent.class);
		LocalDate currentDate = LocalDate.now(ZoneId.of("America/Sao_Paulo"));
		env.putString("fromBookingDate", currentDate.minusDays(6).format(FORMATTER));
		callAndStopOnFailure(AddToAndFromBookingDateParametersToProtectedResourceUrl.class);
		preCallProtectedResource("Fetch Account Current Transactions V2");
		callAndContinueOnFailure(getAccountTransactionsCurrentValidator(), Condition.ConditionResult.FAILURE);
		validateVersionHeader();
	}

	@Override
	protected void validateReservedBalancesResponse() {
		callAndStopOnFailure(GetAccountsReservedBalancesEndpointV25n.class);
		callAndStopOnFailure(PrepareUrlForFetchingAccountReservedBalances.class);
		if (Boolean.TRUE.equals(env.getBoolean(GetAccountsReservedBalancesEndpointV25n.RESERVED_BALANCES_ENDPOINT_NOT_FOUND))) {
			runInBlock("Fetch Account Reserved Balances V2 - endpoint not registered at the Directory, expecting 404", () -> {
				call(sequence(CallProtectedResourceExpectingFailureSequence.class));
				callAndStopOnFailure(EnsureResourceResponseCodeWas404.class);
				callAndContinueOnFailure(getAccountsReservedBalancesValidator(), Condition.ConditionResult.FAILURE);
			});
		} else {
			preCallProtectedResource("Fetch Account Reserved Balances V2");
			callAndContinueOnFailure(getAccountsReservedBalancesValidator(), Condition.ConditionResult.FAILURE);
		}
		validateVersionHeader();
	}

}
