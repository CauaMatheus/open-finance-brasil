package net.openid.conformance.openbanking_brasil.testmodules.creditCardApi.testmodule.abstractModule;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.testmodules.creditCardApi.PrepareUrlForFetchingCardTransactionsCurrent;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddToAndFromTransactionDateParametersToProtectedResourceUrl;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

import java.time.format.DateTimeFormatter;

@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"client.org_jwks", "resource.consentUrl"
})
public abstract class AbstractCreditCardApiTestModuleV2n4 extends AbstractCreditCardApiTestModule {
	private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
	protected abstract Class<? extends Condition> getCardAccountsTransactionsCurrentValidator();

	@Override
	protected void validateCurrentTransactionsResponse() {

		callAndStopOnFailure(PrepareUrlForFetchingCardTransactionsCurrent.class);
		env.putString("fromTransactionDate", currentDate.minusDays(6).format(FORMATTER));
		callAndStopOnFailure(AddToAndFromTransactionDateParametersToProtectedResourceUrl.class);
		preCallProtectedResource("Fetch card transactions current V2");
		runInBlock("Validate Credit Cards Transactions Current API V2 response", () -> {
			if (shouldCheckVersionHeader()) {
				callAndContinueOnFailure(validateVersionHeaderCondition().getClass(), Condition.ConditionResult.FAILURE);
			}
			callAndContinueOnFailure(getCardAccountsTransactionsCurrentValidator(), Condition.ConditionResult.FAILURE);
		});
	}
}
