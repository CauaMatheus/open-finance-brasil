package net.openid.conformance.openbanking_brasil.plans.yacs.optimisedjourney;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.plans.PlanNames;
import net.openid.conformance.openbanking_brasil.plans.yacs.RunMetadataConfigurationFields;
import net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.fvp.FvpOptimisedJourneyEnrollmentsInvalidParTestModuleV1;
import net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.fvp.FvpOptimisedJourneyEnrollmentsInvalidRequestTestModuleV1;
import net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.fvp.enrollments.FvpOptimisedJourneyEnrollmentsBalancesTestModuleV1;
import net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.fvp.enrollments.FvpOptimisedJourneyEnrollmentsRevokedConsentPaymentsTestModuleV1;
import net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.fvp.enrollments.FvpOptimisedJourneyEnrollmentsRevokedEnrollmentTestModuleV1;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;

import java.util.List;

@PublishTestPlan(
	testPlanName = "fvp-optimised-journey_no-redirect-payments_test-plan_v1",
	profile = OBBProfile.OBB_PROFILE_PROD_FVP,
	displayName = PlanNames.OBB_PROD_FVP_OPTIMISED_JOURNEY_NO_REDIRECT_PAYMENTS_V1,
	summary = PlanNames.OBB_PROD_FVP_OPTIMISED_JOURNEY_NO_REDIRECT_PAYMENTS_V1,
	specFamily = "Open Finance Brasil",
	configurationFields = {
		RunMetadataConfigurationFields.TYPE,
		RunMetadataConfigurationFields.CYCLE,
		RunMetadataConfigurationFields.SD_TICKET
	}
)
public class FvpOptimisedJourneyNoRedirectPaymentsTestPlanV1 implements TestPlan {

	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new ModuleListEntry(
				List.of(
					FvpOptimisedJourneyEnrollmentsBalancesTestModuleV1.class,
					FvpOptimisedJourneyEnrollmentsRevokedConsentPaymentsTestModuleV1.class,
					FvpOptimisedJourneyEnrollmentsRevokedEnrollmentTestModuleV1.class,
					FvpOptimisedJourneyEnrollmentsInvalidRequestTestModuleV1.class,
					FvpOptimisedJourneyEnrollmentsInvalidParTestModuleV1.class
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
