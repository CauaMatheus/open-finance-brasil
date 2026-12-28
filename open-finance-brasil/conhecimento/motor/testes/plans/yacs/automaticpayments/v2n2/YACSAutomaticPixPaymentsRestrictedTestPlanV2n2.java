package net.openid.conformance.openbanking_brasil.plans.yacs.automaticpayments.v2n2;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.plans.PlanNames;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiAutomaticPixScheduling12TestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiAutomaticPixSchedulingRetry1Of3TestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiAutomaticPixSchedulingRetry2Of3TestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiAutomaticPixSchedulingRetry3Of3TestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiAutomaticPixSchedulingSuccessfulRetry1Of3TestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiAutomaticPixSchedulingSuccessfulRetry2Of3TestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiAutomaticPixSchedulingSuccessfulRetry3Of3TestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiAutomaticPixVerification22TestModuleV2n2;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.openbanking_brasil.plans.yacs.RunMetadataConfigurationFields;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;

import java.util.List;

@PublishTestPlan(
	testPlanName = "fvp-automatic-pix-payments_restricted_test-plan-v2-2-1",
	profile = OBBProfile.OBB_PROFILE_PROD_RESTRICTED_FVP,
	displayName = PlanNames.OBB_PROD_FVP_AUTOMATIC_PIX_PAYMENTS_RESTRICTED_V2_2,
	summary = "Open Finance Brasil Functional Production Tests - FVP - Automatic Pix Payments API - Version: v2.2.1",
	specFamily = "Open Finance Brasil",
	configurationFields = {
		RunMetadataConfigurationFields.TYPE,
		RunMetadataConfigurationFields.CYCLE,
		RunMetadataConfigurationFields.SD_TICKET
	}
)
public class YACSAutomaticPixPaymentsRestrictedTestPlanV2n2 implements TestPlan {
	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new ModuleListEntry(
				List.of(
					AutomaticPaymentsApiAutomaticPixScheduling12TestModuleV2n2.class,
					AutomaticPaymentsApiAutomaticPixVerification22TestModuleV2n2.class,
					AutomaticPaymentsApiAutomaticPixSchedulingRetry1Of3TestModuleV2n2.class,
					AutomaticPaymentsApiAutomaticPixSchedulingRetry2Of3TestModuleV2n2.class,
					AutomaticPaymentsApiAutomaticPixSchedulingRetry3Of3TestModuleV2n2.class,
					AutomaticPaymentsApiAutomaticPixSchedulingSuccessfulRetry1Of3TestModuleV2n2.class,
					AutomaticPaymentsApiAutomaticPixSchedulingSuccessfulRetry2Of3TestModuleV2n2.class,
					AutomaticPaymentsApiAutomaticPixSchedulingSuccessfulRetry3Of3TestModuleV2n2.class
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
