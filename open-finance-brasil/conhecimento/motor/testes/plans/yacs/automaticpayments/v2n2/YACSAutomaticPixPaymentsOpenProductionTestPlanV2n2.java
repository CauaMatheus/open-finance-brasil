package net.openid.conformance.openbanking_brasil.plans.yacs.automaticpayments.v2n2;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.plans.PlanNames;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.openFvp.YACSAutomaticPaymentsApiAutomaticPixConsentEditionNegativeOpenTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.openFvp.YACSAutomaticPaymentsApiAutomaticPixConsentEditionPermissiveOpenTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.openFvp.YACSAutomaticPaymentsApiAutomaticPixFailedFirstPaymentOpenTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.openFvp.YACSAutomaticPaymentsApiAutomaticPixFirstPaymentInvalidCreditorOpenTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.openFvp.YACSAutomaticPaymentsApiAutomaticPixFixedAmountOpenTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.openFvp.YACSAutomaticPaymentsApiAutomaticPixInvalidDatesLaterOpenTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.openFvp.YACSAutomaticPaymentsApiAutomaticPixInvalidDatesSoonerOpenTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.openFvp.YACSAutomaticPaymentsApiAutomaticPixMaximumVariableAmountOpenTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.openFvp.YACSAutomaticPaymentsApiAutomaticPixNoLimitsOpenTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.openFvp.YACSAutomaticPaymentsApiAutomaticPixReferenceStartDateOpenTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.openFvp.YACSAutomaticPaymentsApiAutomaticPixRevokedOpenTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.openFvp.YACSAutomaticPaymentsApiAutomaticPixScheduledFirstPaymentOpenTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.openFvp.YACSAutomaticPaymentsApiAutomaticPixSchedulingBeforeFirstPaymentOpenTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.openFvp.YACSAutomaticPaymentsApiAutomaticPixSemanalCoreOpenTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.openFvp.YACSAutomaticPaymentsApiAutomaticPixUnmatchingCreditorTestModuleV2n2;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.openbanking_brasil.plans.yacs.RunMetadataConfigurationFields;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;

import java.util.List;

@PublishTestPlan(
	testPlanName = "fvp-automatic-pix-payments_open_test-plan-v2-2-1",
	profile = OBBProfile.OBB_PROFILE_PROD_FVP,
	displayName = PlanNames.OBB_PROD_FVP_AUTOMATIC_PIX_PAYMENTS_V2_2,
	summary = "Open Finance Brasil Functional Production Tests - FVP - Automatic Pix Payments API - Version: v2.2.1",
	specFamily = "Open Finance Brasil",
	configurationFields = {
		RunMetadataConfigurationFields.TYPE,
		RunMetadataConfigurationFields.CYCLE,
		RunMetadataConfigurationFields.SD_TICKET
	}
)
public class YACSAutomaticPixPaymentsOpenProductionTestPlanV2n2 implements TestPlan {
	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new ModuleListEntry(
				List.of(
					YACSAutomaticPaymentsApiAutomaticPixSemanalCoreOpenTestModuleV2n2.class,
					YACSAutomaticPaymentsApiAutomaticPixScheduledFirstPaymentOpenTestModuleV2n2.class,
					YACSAutomaticPaymentsApiAutomaticPixConsentEditionPermissiveOpenTestModuleV2n2.class,
					YACSAutomaticPaymentsApiAutomaticPixFailedFirstPaymentOpenTestModuleV2n2.class,
					YACSAutomaticPaymentsApiAutomaticPixRevokedOpenTestModuleV2n2.class,
					YACSAutomaticPaymentsApiAutomaticPixConsentEditionNegativeOpenTestModuleV2n2.class,
					YACSAutomaticPaymentsApiAutomaticPixFirstPaymentInvalidCreditorOpenTestModuleV2n2.class,
					YACSAutomaticPaymentsApiAutomaticPixMaximumVariableAmountOpenTestModuleV2n2.class,
					YACSAutomaticPaymentsApiAutomaticPixNoLimitsOpenTestModuleV2n2.class,
					YACSAutomaticPaymentsApiAutomaticPixInvalidDatesLaterOpenTestModuleV2n2.class,
					YACSAutomaticPaymentsApiAutomaticPixReferenceStartDateOpenTestModuleV2n2.class,
					YACSAutomaticPaymentsApiAutomaticPixSchedulingBeforeFirstPaymentOpenTestModuleV2n2.class,
					YACSAutomaticPaymentsApiAutomaticPixInvalidDatesSoonerOpenTestModuleV2n2.class,
					YACSAutomaticPaymentsApiAutomaticPixUnmatchingCreditorTestModuleV2n2.class,
					YACSAutomaticPaymentsApiAutomaticPixFixedAmountOpenTestModuleV2n2.class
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
