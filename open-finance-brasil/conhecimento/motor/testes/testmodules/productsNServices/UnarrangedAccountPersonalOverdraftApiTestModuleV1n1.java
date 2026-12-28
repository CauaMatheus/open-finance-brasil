package net.openid.conformance.openbanking_brasil.testmodules.productsNServices.v1n1.unarrangedAccountOverdraft;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.unarrangedAccountOverdraft.v1n1.GetUnarrangedAccountPersonalOverdraftOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.AbstractNoAuthFunctionalTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.DoNotStopOnFailure;
import net.openid.conformance.openbanking_brasil.testmodules.support.LogOnlyFailure;
import net.openid.conformance.openbanking_brasil.testmodules.support.PrepareToGetProductsNChannelsApi;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "unarranged_account_personal_overdraft_api_structural_test-module_v1n1",
	displayName = "Validate structure of ProductsNServices Unarranged Account Personal Overdraft Api resources",
	summary = """
		- Make an unauthenticated request at the required Endpoint
		- Expect 200 - Validate Response
		""",
	profile = OBBProfile.OBB_PROFIlE_PHASE1_AND_PHASE4
)
public class UnarrangedAccountPersonalOverdraftApiTestModuleV1n1 extends AbstractNoAuthFunctionalTestModule {

	@Override
	protected void runTests() {
		runInBlock("Validate ProductsNServices Personal Unarranged Account Overdraft response",
			() -> {
				callAndStopOnFailure(PrepareToGetProductsNChannelsApi.class);
				preCallResource();
				callAndContinueOnFailure(DoNotStopOnFailure.class, Condition.ConditionResult.FAILURE);
				callAndContinueOnFailure(LogOnlyFailure.class, Condition.ConditionResult.FAILURE);
				callAndContinueOnFailure(GetUnarrangedAccountPersonalOverdraftOASValidatorV1n1.class,
					Condition.ConditionResult.FAILURE);
			});
	}
}
