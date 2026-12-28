package net.openid.conformance.openbanking_brasil.plans.yacs.clientdeletion;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.plans.PlanNames;
import net.openid.conformance.openbanking_brasil.testmodules.manualClientDeletion.ManualClientDeletionCreditPortabilityTestModuleV1;
import net.openid.conformance.openbanking_brasil.testmodules.manualClientDeletion.ManualClientDeletionTestModuleV1;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.openbanking_brasil.plans.yacs.RunMetadataConfigurationFields;
import net.openid.conformance.plan.TestPlan;

import java.util.List;

@PublishTestPlan(
	testPlanName = "fvp-manual-client-deletion_test-plan-v1",
	profile = OBBProfile.OBB_PROFILE_PROD_RESTRICTED_FVP,
	displayName = PlanNames.OBB_PROD_FVP_MANUAL_CLIENT_DELETION,
	summary = "Open Finance Brasil Functional Production Tests - FVP - Manual Client Deletion V1",
	specFamily = "Open Finance Brasil",
	configurationFields = {
		RunMetadataConfigurationFields.TYPE,
		RunMetadataConfigurationFields.CYCLE,
		RunMetadataConfigurationFields.SD_TICKET
	}
)
public class YACSManualClientDeletionV1TestPlan implements TestPlan {
	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new ModuleListEntry(
				List.of(
					ManualClientDeletionTestModuleV1.class,
					ManualClientDeletionCreditPortabilityTestModuleV1.class
				),
				List.of()
			)
		);
	}
}
