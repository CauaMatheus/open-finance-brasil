package net.openid.conformance.openbanking_brasil.plans.yacs.payments.openFvp;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.plans.PlanNames;
import net.openid.conformance.openbanking_brasil.plans.yacs.RunMetadataConfigurationFields;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.fvp.v2n3.FvpEnrollmentsApiAutomaticPaymentsAuthorisedTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.fvp.v2n3.FvpEnrollmentsApiAutomaticPaymentsLimitNegativeTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.fvp.v2n3.FvpEnrollmentsApiAutomaticPaymentsLimitTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.fvp.v2n3.FvpEnrollmentsApiAutomaticPaymentsSweepingConsentNotAuthorisedTestModuleV2n3;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;

import java.util.List;

@PublishTestPlan(
	testPlanName = "fvp-no-redirect-automatic-pix-payments_open_test-plan-v2-3",
	profile = OBBProfile.OBB_PROFILE_PROD_FVP,
	displayName = PlanNames.OBB_PROD_FVP_NO_REDIRECT_AUTOMATIC_PIX_PAYMENTS_V2_3,
	summary = "Open Finance Brasil Functional Production Tests - FVP - No Redirect Automatic Pix Payments Version 2.3",
	specFamily = "Open Finance Brasil",
	configurationFields = {
		RunMetadataConfigurationFields.TYPE,
		RunMetadataConfigurationFields.CYCLE,
		RunMetadataConfigurationFields.SD_TICKET
	}
)
public class YACSNRJAutomaticPixPaymentsOpenV2n3TestPlan implements TestPlan {
	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new ModuleListEntry(
				List.of(
					FvpEnrollmentsApiAutomaticPaymentsAuthorisedTestModuleV2n3.class,
					FvpEnrollmentsApiAutomaticPaymentsLimitNegativeTestModuleV2n3.class,
					FvpEnrollmentsApiAutomaticPaymentsLimitTestModuleV2n3.class,
					FvpEnrollmentsApiAutomaticPaymentsSweepingConsentNotAuthorisedTestModuleV2n3.class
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
