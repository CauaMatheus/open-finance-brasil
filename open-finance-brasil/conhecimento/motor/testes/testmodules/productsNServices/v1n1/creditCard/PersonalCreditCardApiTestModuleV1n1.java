package net.openid.conformance.openbanking_brasil.testmodules.productsNServices.v1n1.creditCard;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.AbstractNoAuthFunctionalTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.DoNotStopOnFailure;
import net.openid.conformance.openbanking_brasil.testmodules.support.LogOnlyFailure;
import net.openid.conformance.openbanking_brasil.testmodules.support.PrepareToGetProductsNChannelsApi;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.opendata.creditCards.v1n1.GetPersonalCreditCardsOASValidatorV1n1;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "personal-credit_card_api_structural_test-module_v1n1",
	displayName = "Validate structure of ProductsNServices Personal Credit Card Api resources",
	summary = """
		- Make an unauthenticated request at the required Endpoint
		- Expect 200 - Validate Response
		""",
	profile = OBBProfile.OBB_PROFIlE_PHASE1_AND_PHASE4
)
public class PersonalCreditCardApiTestModuleV1n1 extends AbstractNoAuthFunctionalTestModule {

	@Override
	protected void runTests() {
		runInBlock("Validate ProductsNServices Personal Credit Cards response", () -> {
			callAndStopOnFailure(PrepareToGetProductsNChannelsApi.class);
			preCallResource();
			callAndContinueOnFailure(DoNotStopOnFailure.class, Condition.ConditionResult.FAILURE);
			callAndContinueOnFailure(LogOnlyFailure.class, Condition.ConditionResult.FAILURE);
			callAndContinueOnFailure(GetPersonalCreditCardsOASValidatorV1n1.class, Condition.ConditionResult.FAILURE);
		});
	}
}
