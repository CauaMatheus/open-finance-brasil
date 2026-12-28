package net.openid.conformance.openbanking_brasil.plans.channels.v2n1;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.plans.PlanNames;
import net.openid.conformance.openbanking_brasil.testmodules.channels.v2n1.ChannelsSharedAutomatedTellerMachinesApiTestModuleV2n1;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.variant.ClientAuthType;

import java.util.List;

@PublishTestPlan(
	testPlanName = "channels-shared-automated-teller-machines_test-plan_v2n1",
	profile = OBBProfile.OBB_PROFIlE_PHASE1_AND_PHASE4,
	specFamily = "Open Finance Brasil",
	displayName = PlanNames.SHARED_AUTOMATED_TELLER_MACHINES_API_TEST_PLAN_V2N1,
	summary = PlanNames.SHARED_AUTOMATED_TELLER_MACHINES_API_TEST_PLAN_V2N1
)
public class ChannelsSharedAutomatedTellerMachinesApiTestPlanV2n1 implements TestPlan {
	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new ModuleListEntry(
				List.of(
					ChannelsSharedAutomatedTellerMachinesApiTestModuleV2n1.class
				),
				List.of(
					new Variant(ClientAuthType.class, "none")
				)
			)
		);
	}
}
