package net.openid.conformance.openbanking_brasil.testmodules.opendata.investementsAPI.v1n1;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.AbstractNoAuthFunctionalTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.opendata.investementsAPI.utils.PrepareInvestmentsUrl;
import net.openid.conformance.openbanking_brasil.testmodules.support.DoNotStopOnFailure;
import net.openid.conformance.openbanking_brasil.testmodules.support.LogOnlyFailure;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.investments.creditFixedIncomes.v1n1.GetInvestmentsCreditFixedIncomesOASValidatorV1n1;
import net.openid.conformance.openinsurance.testplan.utils.CallNoCacheResource;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.ClientAuthType;

import java.util.List;

@PublishTestPlan(
	testPlanName = "opendata-investments-credit-fixed-income_test-plan_v1n1",
	profile = OBBProfile.OBB_PROFIlE_PHASE1_AND_PHASE4,
	specFamily = "Open Finance Brasil",
	displayName = "Investments - Credit Fixed Incomes API - v1.1.0 - Conformance Suite",
	summary = "Structural and logical tests for Investments API"
)
public class GetFixedIncomeCreditTestPlanV1n1 implements TestPlan {
	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new ModuleListEntry(
				List.of(FixedIncomeCreditTestModuleV1n1.class),
				List.of(new Variant(ClientAuthType.class, "none"))
			)
		);
	}

	@PublishTestModule(
		testName = "opendata-investments-credit-fixed-income_api_structural_test-module_v1n1",
		displayName = "Validate structure of Investments Credit Fixed Incomes response",
		summary = "Validate structure of Investments Credit Fixed Incomes response",
		profile = OBBProfile.OBB_PROFIlE_PHASE1_AND_PHASE4
	)
	public static class FixedIncomeCreditTestModuleV1n1 extends AbstractNoAuthFunctionalTestModule {
		@Override
		protected void runTests() {
			runInBlock("Validate Investments Credit Fixed Incomes response", () -> {
				callAndStopOnFailure(PrepareInvestmentsUrl.class);
				callAndStopOnFailure(CallNoCacheResource.class);
				callAndContinueOnFailure(DoNotStopOnFailure.class, Condition.ConditionResult.FAILURE);
				callAndContinueOnFailure(LogOnlyFailure.class, Condition.ConditionResult.FAILURE);
				callAndContinueOnFailure(GetInvestmentsCreditFixedIncomesOASValidatorV1n1.class, Condition.ConditionResult.FAILURE);
			});
		}
	}
}
