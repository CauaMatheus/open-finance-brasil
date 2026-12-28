package net.openid.conformance.openbanking_brasil.plans.phase3.optimisedjourney;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.plans.PlanNames;
import net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.OptimisedJourneyApiInvalidPermissionsTestModuleV1;
import net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.OptimisedJourneyApiPaymentsTestModuleV1;
import net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.OptimisedJourneyApiPixPaymentsTestModuleV1;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;

import java.util.List;

@PublishTestPlan(
	testPlanName = "optimised-journey_test-plan_v1",
	profile = OBBProfile.OBB_PROFILE_OPTIMISED_JOURNEY,
	displayName = PlanNames.OPTIMISED_JOURNEY_API_V1,
	summary = PlanNames.OPTIMISED_JOURNEY_API_V1,
	specFamily = "Open Finance Brasil"
)

public class OptimisedJourneyTestPlanV1 implements TestPlan {

	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new ModuleListEntry(
				List.of(
					OptimisedJourneyApiPixPaymentsTestModuleV1.class,
					OptimisedJourneyApiInvalidPermissionsTestModuleV1.class,
					OptimisedJourneyApiPaymentsTestModuleV1.class
				),
				List.of(
					new Variant(FAPI1FinalOPProfile.class, "openbanking_brazil"),
					new Variant(FAPIResponseMode.class, FAPIResponseMode.PLAIN_RESPONSE.toString()),
					new Variant(ClientAuthType.class, ClientAuthType.PRIVATE_KEY_JWT.toString()),
					new Variant(FAPIAuthRequestMethod.class, FAPIAuthRequestMethod.PUSHED.toString())
				)
			)
		);
	}
}
