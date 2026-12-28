package net.openid.conformance.openbanking_brasil.testmodules.opendata.capitalizationBonds.v2n1;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.plans.PlanNames;
import net.openid.conformance.openbanking_brasil.testmodules.AbstractNoAuthFunctionalTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.opendata.utils.PrepareToGetOpenDataApi;
import net.openid.conformance.openbanking_brasil.testmodules.support.DoNotStopOnFailure;
import net.openid.conformance.openbanking_brasil.testmodules.support.LogOnlyFailure;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.capitalizationBonds.v2n1.GetCapitalizationBondsOASValidatorV2n1;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.ClientAuthType;

import java.util.List;

@PublishTestPlan(
	testPlanName = "opendata-capitalization-bonds_test-plan_v2n1",
	profile = OBBProfile.OBB_PROFIlE_PHASE1_AND_PHASE4,
	specFamily = "Open Finance Brasil",
	displayName = PlanNames.CAPITALIZATION_BONDS_API_PHASE_4A_TEST_PLAN_V2N1,
	summary = PlanNames.CAPITALIZATION_BONDS_API_PHASE_4A_TEST_PLAN_V2N1
)
public class CapitalizationBondsTestPlanV2n1 implements TestPlan {
	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new ModuleListEntry(
				List.of(
					CapitalizationBondsApiTestModuleV2n1.class
				),
				List.of(
					new Variant(ClientAuthType.class, "none")
				)
			)
		);
	}

	@PublishTestModule(
		testName = "opendata-capitalization-bonds_api_structural_test-module_v2n1",
		displayName = "Validate structure of Opendata - Capitalization Bonds API Api resources",
		summary = "Validate structure of Opendata - Capitalization Bonds API resources",
		profile = OBBProfile.OBB_PROFIlE_PHASE1_AND_PHASE4)
	public static class CapitalizationBondsApiTestModuleV2n1 extends AbstractNoAuthFunctionalTestModule {

		@Override
		protected void runTests() {
			runInBlock("Validate Opendata - Capitalization Bonds response", () -> {
				callAndStopOnFailure(PrepareToGetOpenDataApi.class);
				preCallResource();
				callAndContinueOnFailure(DoNotStopOnFailure.class, Condition.ConditionResult.FAILURE);
				callAndContinueOnFailure(LogOnlyFailure.class, Condition.ConditionResult.FAILURE);
				callAndContinueOnFailure(GetCapitalizationBondsOASValidatorV2n1.class, Condition.ConditionResult.FAILURE);
			});
		}
	}
}

