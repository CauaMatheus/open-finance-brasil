package net.openid.conformance.openbanking_brasil.plans.noredirectpayments;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.plans.PlanNames;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3.EnrollmentsApiCoreEnrollmentTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3.EnrollmentsApiCustomHighTransactionLimitTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3.EnrollmentsApiEmbeddedCrossOriginFlowTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3.EnrollmentsApiEmbeddedRevokedTopOriginRejectionTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3.EnrollmentsApiEmbeddedUntrustedTopOriginRejectionTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3.EnrollmentsApiExpiredPostAuthorisationEnrollmentTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3.EnrollmentsApiExpiredPreAuthorisationEnrollmentTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3.EnrollmentsApiExpiredPreRiskSignalEnrollmentTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3.EnrollmentsApiInvalidChallengeTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3.EnrollmentsApiInvalidOriginTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3.EnrollmentsApiInvalidParametersTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3.EnrollmentsApiInvalidPublicKeyTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3.EnrollmentsApiInvalidRpIdTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3.EnrollmentsApiInvalidStatusOptionsTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3.EnrollmentsApiMaxChallengesTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3.EnrollmentsApiMissingRequiredRiskSignalsTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3.EnrollmentsApiOptionalLimitAbsenceTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3.EnrollmentsApiPreflightTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3.EnrollmentsApiRejectedHolderMismatchTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3.EnrollmentsApiRejectedPostAuthorisationEnrollmentTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3.EnrollmentsApiRejectedPreAuthorisationEnrollmentTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3.EnrollmentsApiRiskSignalsTestModuleV2n3;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;

import java.util.List;

@PublishTestPlan(
	testPlanName = "enrollment_test-plan_v2-3",
	profile = OBBProfile.OBB_PROFIlE_PHASE3,
	displayName = PlanNames.ENROLLMENTS_API_PHASE_3_V2_3_TEST_PLAN,
	summary = "Functional test for Open Finance Brasil Enrollments API, covering the full account-linking " +
		"journey including risk signals, FIDO device binding, and expiration/rejection scenarios. The " +
		"cross-origin happy-path module must run before the revoked-top-origin module, which revokes that " +
		"access. The tests are based on the Phase 3 Enrollments v2.3.0 Specifications.",
	specFamily = "Open Finance Brasil"
)
public class EnrollmentsApiTestPlanV2n3 implements TestPlan {
	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new ModuleListEntry(
				List.of(
					EnrollmentsApiPreflightTestModuleV2n3.class,
					EnrollmentsApiExpiredPostAuthorisationEnrollmentTestModuleV2n3.class,
					EnrollmentsApiExpiredPreAuthorisationEnrollmentTestModuleV2n3.class,
					EnrollmentsApiExpiredPreRiskSignalEnrollmentTestModuleV2n3.class,
					EnrollmentsApiInvalidParametersTestModuleV2n3.class,
					EnrollmentsApiInvalidPublicKeyTestModuleV2n3.class,
					EnrollmentsApiInvalidStatusOptionsTestModuleV2n3.class,
					EnrollmentsApiRejectedPostAuthorisationEnrollmentTestModuleV2n3.class,
					EnrollmentsApiRejectedPreAuthorisationEnrollmentTestModuleV2n3.class,
					EnrollmentsApiInvalidOriginTestModuleV2n3.class,
					EnrollmentsApiInvalidChallengeTestModuleV2n3.class,
					EnrollmentsApiCoreEnrollmentTestModuleV2n3.class,
					EnrollmentsApiInvalidRpIdTestModuleV2n3.class,
					EnrollmentsApiRiskSignalsTestModuleV2n3.class,
					EnrollmentsApiMaxChallengesTestModuleV2n3.class,
					EnrollmentsApiRejectedHolderMismatchTestModuleV2n3.class,
					EnrollmentsApiMissingRequiredRiskSignalsTestModuleV2n3.class,
					EnrollmentsApiEmbeddedCrossOriginFlowTestModuleV2n3.class,
					EnrollmentsApiEmbeddedRevokedTopOriginRejectionTestModuleV2n3.class,
					EnrollmentsApiEmbeddedUntrustedTopOriginRejectionTestModuleV2n3.class,
					EnrollmentsApiOptionalLimitAbsenceTestModuleV2n3.class,
					EnrollmentsApiCustomHighTransactionLimitTestModuleV2n3.class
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
