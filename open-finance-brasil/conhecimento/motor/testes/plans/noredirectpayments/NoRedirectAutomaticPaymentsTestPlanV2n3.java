package net.openid.conformance.openbanking_brasil.plans.noredirectpayments;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.plans.PlanNames;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3.EnrollmentsApiAutomaticPaymentEnrollmentLimitsNegativeTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3.EnrollmentsApiAutomaticPaymentSignOptionsInvalidPermissionTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3.EnrollmentsApiAutomaticPaymentsAuthorisedTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3.EnrollmentsApiAutomaticPaymentsLimitTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3.EnrollmentsApiAutomaticPaymentsSweepingConsentNotAuthorisedTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3.EnrollmentsApiAutomaticPaymentsUnmatchingFieldsTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3.EnrollmentsApiDebtorAccountMismatchTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3.EnrollmentsApiRecurringIniateUnhappyMissingPermissionSignOptionsV2n3;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;

import java.util.List;

@PublishTestPlan(
	testPlanName = "no-redirect-automatic-payments_api_test-plan_v2-3",
	profile = OBBProfile.OBB_PROFIlE_PHASE3,
	displayName = PlanNames.NO_REDIRECT_AUTOMATIC_PAYMENTS_API_PHASE_3_V2_3_TEST_PLAN,
	summary = PlanNames.NO_REDIRECT_AUTOMATIC_PAYMENTS_API_PHASE_3_V2_3_TEST_PLAN,
	specFamily = "Open Finance Brasil"
)
public class NoRedirectAutomaticPaymentsTestPlanV2n3 implements TestPlan {
	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new ModuleListEntry(
				List.of(
					EnrollmentsApiAutomaticPaymentsAuthorisedTestModuleV2n3.class,
					EnrollmentsApiAutomaticPaymentEnrollmentLimitsNegativeTestModuleV2n3.class,
					EnrollmentsApiDebtorAccountMismatchTestModuleV2n3.class,
					EnrollmentsApiAutomaticPaymentsUnmatchingFieldsTestModuleV2n3.class,
					EnrollmentsApiAutomaticPaymentsSweepingConsentNotAuthorisedTestModuleV2n3.class,
					EnrollmentsApiAutomaticPaymentsLimitTestModuleV2n3.class,
					EnrollmentsApiAutomaticPaymentSignOptionsInvalidPermissionTestModuleV2n3.class,
					EnrollmentsApiRecurringIniateUnhappyMissingPermissionSignOptionsV2n3.class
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
