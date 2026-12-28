package net.openid.conformance.openbanking_brasil.plans.dcr;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.plans.PlanNames;
import net.openid.conformance.openbanking_brasil.testmodules.v2.resources.ResourcesApiDcrHappyFlowTestModuleV2;
import net.openid.conformance.openbanking_brasil.testmodules.v2.resources.ResourcesApiDcrTestModuleAttemptClientTakeoverV2;
import net.openid.conformance.openbanking_brasil.testmodules.v2.resources.ResourcesApiDcrTestModuleUnauthorizedClientV2;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;

import java.util.List;

@PublishTestPlan(
	testPlanName = "dcr-dados_test-plan",
	profile = OBBProfile.OBB_PROFILE_DCR,
	displayName = PlanNames.CUSTOMER_DATA_DCR,
	summary = "Functional tests for DCR with Open Banking Brasil customer data APIs",
	specFamily = "Open Finance Brasil"
)
public class CustomerDataDCRFunctionalTestPlan implements TestPlan {

	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new ModuleListEntry(
				List.of(
					ResourcesApiDcrHappyFlowTestModuleV2.class,
					ResourcesApiDcrTestModuleUnauthorizedClientV2.class,
					ResourcesApiDcrTestModuleAttemptClientTakeoverV2.class
				),
				List.of(
					new Variant(FAPI1FinalOPProfile.class, "openbanking_brazil"),
					new Variant(FAPIResponseMode.class, FAPIResponseMode.PLAIN_RESPONSE.toString()),
					new TestPlan.Variant(ClientAuthType.class, ClientAuthType.PRIVATE_KEY_JWT.toString()),
					new TestPlan.Variant(FAPIAuthRequestMethod.class, FAPIAuthRequestMethod.PUSHED.toString())
				)
			)
		);
	}
}
