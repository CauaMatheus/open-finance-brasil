package net.openid.conformance.openbanking_brasil.testmodules.creditCardApi.testmodule.abstractModule;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.testmodules.creditCardApi.PrepareUrlForFetchingCardTransactions;
import net.openid.conformance.openbanking_brasil.testmodules.phase2.AbstractPhase2TestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddToAndFromTransactionDateParametersToProtectedResourceUrl;
import net.openid.conformance.openbanking_brasil.testmodules.support.EnsureMoreThanOneAPrazoTransaction;
import net.openid.conformance.openbanking_brasil.testmodules.support.EnsureRequiredAPrazoTransactionsWereFound;
import net.openid.conformance.openbanking_brasil.testmodules.support.EnsureTransactionBillForecastDateNextMonth;
import net.openid.conformance.openbanking_brasil.testmodules.support.EnsureTransactionsMoreThanOne;
import net.openid.conformance.openbanking_brasil.testmodules.support.ExtractAccountIds;
import net.openid.conformance.openbanking_brasil.testmodules.support.ExtractTransactions;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetProtectedResourceUrlAsNextLinkOrStopPolling;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetCreditCardsAccountsV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.v3.GetConsentV3Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas200;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.ScopesAndPermissionsBuilder;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFCategoryEnum;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFScopesEnum;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.OIDFJSON;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"client.org_jwks", "resource.consentUrl"
})
public abstract class AbstractCreditCardApiInstalmentsTestModule extends AbstractPhase2TestModule {

	protected abstract Class<? extends Condition> getCardAccountsListValidator();
	protected abstract Class<? extends Condition> getCardAccountsTransactionsValidator();

	@Override
	protected ConditionSequence getConsentAndResourceV2EndpointSequence() {
		return sequenceOf(
			condition(GetCreditCardsAccountsV2Endpoint.class),
			condition(GetConsentV3Endpoint.class)
		);
	}

	private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

	@Override
	protected void configureClient(){
		super.configureClient();
		LocalDate currentDate = LocalDate.now(ZoneId.of("America/Sao_Paulo"));
		env.putString("fromTransactionDate", currentDate.minusDays(360).format(FORMATTER));
		env.putString("toTransactionDate", currentDate.format(FORMATTER));
		env.putString("fromDueDate", currentDate.minusDays(360).format(FORMATTER));
		env.putString("toDueDate", currentDate.format(FORMATTER));
	}

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		super.onConfigure(config, baseUrl);
		ScopesAndPermissionsBuilder scopesAndPermissionsBuilder = new ScopesAndPermissionsBuilder(env,eventLog);
		scopesAndPermissionsBuilder.addPermissionsBasedOnCategory(OPFCategoryEnum.CREDIT_CARDS_ACCOUNTS).addScopes(OPFScopesEnum.CREDIT_CARDS_ACCOUNTS, OPFScopesEnum.OPEN_ID).build();

	}

	@Override
	protected void validateResponse() {
		runInBlock("Validate Credit Cards Accounts API V2 response", () -> {
			callAndContinueOnFailure(getCardAccountsListValidator(), Condition.ConditionResult.FAILURE);
			callAndStopOnFailure(ExtractAccountIds.class);
		});

		getTransactionByPaymentType();
		validateTransaction();
	}

	private void getTransactionByPaymentType() {
		JsonObject wrapper = env.getObject("accountIds");
		JsonArray accountIds = wrapper.getAsJsonArray("accountIds");

		for(JsonElement jsonElement : accountIds){
			env.putString("accountId", OIDFJSON.getString(jsonElement));
			callAndStopOnFailure(PrepareUrlForFetchingCardTransactions.class);
			callAndStopOnFailure(AddToAndFromTransactionDateParametersToProtectedResourceUrl.class);

			boolean hasMorePages = true;
			while(hasMorePages) {
				preCallProtectedResource("Fetch card transactions V2");
				callAndStopOnFailure(EnsureResourceResponseCodeWas200.class);

				callAndStopOnFailure(ExtractTransactions.class);
				callAndStopOnFailure(EnsureMoreThanOneAPrazoTransaction.class);
				if(env.getString("APrazoTransactionPresent").equals("true")){
					return;
				}

				callAndStopOnFailure(SetProtectedResourceUrlAsNextLinkOrStopPolling.class);
				hasMorePages = !env.getBoolean("no_next");
			}
		}

		callAndStopOnFailure(EnsureRequiredAPrazoTransactionsWereFound.class);
	}

	private void validateTransaction() {
		runInBlock("Validate Credit Cards Transactions API V2 response", () -> {
			callAndContinueOnFailure(getCardAccountsTransactionsValidator(), Condition.ConditionResult.FAILURE);
			callAndStopOnFailure(EnsureTransactionsMoreThanOne.class);
			callAndStopOnFailure(EnsureTransactionBillForecastDateNextMonth.class);
		});
	}

}
