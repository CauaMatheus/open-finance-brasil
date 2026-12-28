package net.openid.conformance.openbanking_brasil.plans.noredirectpayments;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.plans.PlanNames;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3.EnrollmentsApiExcessiveDailyLimitSchdTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3.EnrollmentsApiExcessiveDailyLimitTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3.EnrollmentsApiExcessiveTransactionLimitTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3.EnrollmentsApiInvalidStatusSignOptionsTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3.EnrollmentsApiMultipleConsentsCoreTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3.EnrollmentsApiPaymentsCoreTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3.EnrollmentsApiPaymentsKeysSwapTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3.EnrollmentsApiPaymentsPreAccountHolderValidationTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3.EnrollmentsApiPaymentsPreEnrollmentTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3.EnrollmentsApiPaymentsUnmatchingFieldsTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3.EnrollmentsApiRevokedEnrollmentTestModuleV2n3;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;

import java.util.List;

@PublishTestPlan(
	testPlanName = "no-redirect-payments_api_test-plan_v2-3",
	profile = OBBProfile.OBB_PROFIlE_PHASE3,
	displayName = PlanNames.NO_REDIRECT_PAYMENTS_API_PHASE_3_V2_3_TEST_PLAN,
	summary = PlanNames.NO_REDIRECT_PAYMENTS_API_PHASE_3_V2_3_TEST_PLAN,
	specFamily = "Open Finance Brasil"
)
public class NoRedirectPaymentsApiTestPlanV2n3 implements TestPlan {
	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new ModuleListEntry(
				List.of(
					EnrollmentsApiInvalidStatusSignOptionsTestModuleV2n3.class,
					EnrollmentsApiPaymentsPreAccountHolderValidationTestModuleV2n3.class,
					EnrollmentsApiPaymentsPreEnrollmentTestModuleV2n3.class,
					EnrollmentsApiPaymentsCoreTestModuleV2n3.class,
					EnrollmentsApiRevokedEnrollmentTestModuleV2n3.class,
					EnrollmentsApiPaymentsKeysSwapTestModuleV2n3.class,
					EnrollmentsApiPaymentsUnmatchingFieldsTestModuleV2n3.class,
					EnrollmentsApiExcessiveTransactionLimitTestModuleV2n3.class,
					EnrollmentsApiExcessiveDailyLimitTestModuleV2n3.class,
					EnrollmentsApiExcessiveDailyLimitSchdTestModuleV2n3.class,
					EnrollmentsApiMultipleConsentsCoreTestModuleV2n3.class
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
