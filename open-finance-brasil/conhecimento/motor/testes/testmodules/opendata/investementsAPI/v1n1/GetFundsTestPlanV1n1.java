package net.openid.conformance.openbanking_brasil.testmodules.opendata.investementsAPI.v1n1;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.AbstractNoAuthFunctionalTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.opendata.investementsAPI.utils.PrepareInvestmentsUrl;
import net.openid.conformance.openbanking_brasil.testmodules.support.DoNotStopOnFailure;
import net.openid.conformance.openbanking_brasil.testmodules.support.LogOnlyFailure;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.investments.funds.v1n1.GetInvestmentsFundsOASValidatorV1n1;
import net.openid.conformance.openinsurance.testplan.utils.CallNoCacheResource;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.ClientAuthType;

import java.util.List;

@PublishTestPlan(
	testPlanName = "opendata-investments-funds_test-plan_v1n1",
	profile = OBBProfile.OBB_PROFIlE_PHASE1_AND_PHASE4,
	specFamily = "Open Finance Brasil",
	displayName = "Investments - Funds API - v1.1.0 - Conformance Suite",
	summary = "Structural and logical tests for Investments API"
)
public class GetFundsTestPlanV1n1 implements TestPlan {
	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new ModuleListEntry(
				List.of(FundsTestModuleV1n1.class),
				List.of(new Variant(ClientAuthType.class, "none"))
			)
		);
	}

	@PublishTestModule(
		testName = "opendata-investments-funds_api_structural_test-module_v1n1",
		displayName = "Validate structure of Investments Funds response",
		summary = "Validate structure of Investments Funds response",
		profile = OBBProfile.OBB_PROFIlE_PHASE1_AND_PHASE4
	)
	public static class FundsTestModuleV1n1 extends AbstractNoAuthFunctionalTestModule {
		@Override
		protected void runTests() {
			runInBlock("Validate Investments Funds response", () -> {
				callAndStopOnFailure(PrepareInvestmentsUrl.class);
				callAndStopOnFailure(CallNoCacheResource.class);
				callAndContinueOnFailure(DoNotStopOnFailure.class, Condition.ConditionResult.FAILURE);
				callAndContinueOnFailure(LogOnlyFailure.class, Condition.ConditionResult.FAILURE);
				callAndContinueOnFailure(GetInvestmentsFundsOASValidatorV1n1.class, Condition.ConditionResult.FAILURE);
			});
		}
	}
}
