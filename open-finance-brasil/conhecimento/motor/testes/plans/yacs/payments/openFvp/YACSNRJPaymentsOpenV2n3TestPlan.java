package net.openid.conformance.openbanking_brasil.plans.yacs.payments.openFvp;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.plans.PlanNames;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.fvp.openFvp.v2n3.FvpEnrollmentsApiCustomHighTransactionLimitOpenTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.fvp.openFvp.v2n3.FvpEnrollmentsApiEmbeddedCrossOriginFlowOpenTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.fvp.openFvp.v2n3.FvpEnrollmentsApiEmbeddedUntrustedTopOriginRejectionOpenTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.fvp.openFvp.v2n3.FvpEnrollmentsApiInvalidChallengeOpenTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.fvp.openFvp.v2n3.FvpEnrollmentsApiInvalidOriginOpenTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.fvp.openFvp.v2n3.FvpEnrollmentsApiInvalidPublicKeyOpenTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.fvp.openFvp.v2n3.FvpEnrollmentsApiInvalidRpIdOpenTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.fvp.openFvp.v2n3.FvpEnrollmentsApiInvalidStatusSignOptionsOpenTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.fvp.openFvp.v2n3.FvpEnrollmentsApiOptionalLimitAbsenceOpenTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.fvp.openFvp.v2n3.FvpEnrollmentsApiPaymentsCoreOpenTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.fvp.openFvp.v2n3.FvpEnrollmentsApiPaymentsKeysSwapOpenTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.fvp.openFvp.v2n3.FvpEnrollmentsApiPaymentsPreEnrollmentOpenTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.fvp.openFvp.v2n3.FvpEnrollmentsApiPaymentsUnmatchingFieldsOpenTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.fvp.openFvp.v2n3.FvpEnrollmentsApiPreFlightTestModuleV2n3;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.openbanking_brasil.plans.yacs.RunMetadataConfigurationFields;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;

import java.util.List;

@PublishTestPlan(
	testPlanName = "fvp-no_redirect_payments_open_test-plan-v2-3",
	profile = OBBProfile.OBB_PROFILE_PROD_FVP,
	displayName = PlanNames.OBB_PROD_FVP_NO_REDIRECT_PAYMENTS_V2_3,
	summary = "Open Finance Brasil Functional Production Tests - FVP - No Redirect Payments Version 2.3",
	specFamily = "Open Finance Brasil",
	configurationFields = {
		RunMetadataConfigurationFields.TYPE,
		RunMetadataConfigurationFields.CYCLE,
		RunMetadataConfigurationFields.SD_TICKET
	}
)
public class YACSNRJPaymentsOpenV2n3TestPlan implements TestPlan {
	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new ModuleListEntry(
				List.of(
					FvpEnrollmentsApiPreFlightTestModuleV2n3.class,
					FvpEnrollmentsApiPaymentsCoreOpenTestModuleV2n3.class,
					FvpEnrollmentsApiInvalidChallengeOpenTestModuleV2n3.class,
					FvpEnrollmentsApiInvalidOriginOpenTestModuleV2n3.class,
					FvpEnrollmentsApiInvalidPublicKeyOpenTestModuleV2n3.class,
					FvpEnrollmentsApiInvalidRpIdOpenTestModuleV2n3.class,
					FvpEnrollmentsApiInvalidStatusSignOptionsOpenTestModuleV2n3.class,
					FvpEnrollmentsApiPaymentsPreEnrollmentOpenTestModuleV2n3.class,
					FvpEnrollmentsApiPaymentsUnmatchingFieldsOpenTestModuleV2n3.class,
					FvpEnrollmentsApiPaymentsKeysSwapOpenTestModuleV2n3.class,
					FvpEnrollmentsApiEmbeddedCrossOriginFlowOpenTestModuleV2n3.class,
					FvpEnrollmentsApiEmbeddedUntrustedTopOriginRejectionOpenTestModuleV2n3.class,
					FvpEnrollmentsApiCustomHighTransactionLimitOpenTestModuleV2n3.class,
					FvpEnrollmentsApiOptionalLimitAbsenceOpenTestModuleV2n3.class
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

