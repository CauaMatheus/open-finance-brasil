package net.openid.conformance.openbanking_brasil.plans.ciba;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.plans.PlanNames;
import net.openid.conformance.openbanking_brasil.testmodules.ciba.CibaConsentApprovalPingHappyPathPjTestModuleV2n1;
import net.openid.conformance.openbanking_brasil.testmodules.ciba.CibaConsentApprovalPingHappyPathTestModuleV2n1;
import net.openid.conformance.openbanking_brasil.testmodules.ciba.CibaConsentApprovalPingUnhappyPathPjTestModuleV2n1;
import net.openid.conformance.openbanking_brasil.testmodules.ciba.CibaOptimisedJourneyPingRejectedPjTestModuleV2n1;
import net.openid.conformance.openbanking_brasil.testmodules.ciba.CibaOptimisedJourneyPingRejectedTestModuleV2n1;
import net.openid.conformance.openbanking_brasil.testmodules.ciba.CibaPingToPollFallbackPjTestModuleV2n1;
import net.openid.conformance.openbanking_brasil.testmodules.ciba.CibaPingToPollFallbackTestModuleV2n1;
import net.openid.conformance.openbanking_brasil.testmodules.ciba.CibaRedirectStartCibaFallbackPjTestModuleV2n1;
import net.openid.conformance.openbanking_brasil.testmodules.ciba.CibaRedirectStartCibaFallbackTestModuleV2n1;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;

import java.util.List;

@PublishTestPlan(
	testPlanName = "ciba_customer-data_PF-PJ_test-plan_v2-1",
	profile = OBBProfile.OBB_PROFIlE_PHASE2_VERSION3,
	displayName = PlanNames.CIBA_CUSTOMER_DATA_V2_1,
	summary = PlanNames.CIBA_CUSTOMER_DATA_V2_1,
	specFamily = "Open Finance Brasil",
	configurationFields = {
		"automated_ciba_approval_url",
		"automated_ciba_approval_secret"
	}
)
public class CibaCustomerDataTestPlanV2n1 implements TestPlan {

	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new ModuleListEntry(
				List.of(
					CibaConsentApprovalPingHappyPathTestModuleV2n1.class,
					CibaConsentApprovalPingHappyPathPjTestModuleV2n1.class,
					CibaConsentApprovalPingUnhappyPathPjTestModuleV2n1.class,
					CibaRedirectStartCibaFallbackTestModuleV2n1.class,
					CibaRedirectStartCibaFallbackPjTestModuleV2n1.class,
					CibaPingToPollFallbackTestModuleV2n1.class,
					CibaPingToPollFallbackPjTestModuleV2n1.class,
					CibaOptimisedJourneyPingRejectedTestModuleV2n1.class,
					CibaOptimisedJourneyPingRejectedPjTestModuleV2n1.class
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
