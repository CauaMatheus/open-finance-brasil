package net.openid.conformance.openbanking_brasil.plans.yacs.automaticpayments.v2n2;


import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.plans.PlanNames;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.openFvp.YACSAutomaticPaymentsApiExpirationDateTimeOpenTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.openFvp.YACSAutomaticPaymentsApiInvalidScopeOpenTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.openFvp.YACSAutomaticPaymentsApiRevokedConsentOpenTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.openFvp.YACSAutomaticPaymentsApiStartDateTimeOpenTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.openFvp.YACSAutomaticPaymentsApiSweepingAccountsConsentEditionOpenTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.openFvp.YACSAutomaticPaymentsApiSweepingAccountsConsentsCoreOpenTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.openFvp.YACSAutomaticPaymentsApiSweepingAccountsCoreOpenTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.openFvp.YACSAutomaticPaymentsApiSweepingAccountsTotalAllowedAmountOpenTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.openFvp.YACSAutomaticPaymentsApiSweepingAccountsWrongCreditorOpenTestModuleV2n2;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.openbanking_brasil.plans.yacs.RunMetadataConfigurationFields;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;

import java.util.List;

@PublishTestPlan(
	testPlanName = "fvp-automatic-sweeping-payments_open_test-plan-v2-2-1",
	profile = OBBProfile.OBB_PROFILE_PROD_FVP,
	displayName = PlanNames.OBB_PROD_FVP_AUTOMATIC_SWEEPING_PAYMENTS_V2_2,
	summary = "Open Finance Brasil Functional Production Tests - FVP - Automatic Sweeping Payments API - Version: v2.2.1",
	specFamily = "Open Finance Brasil",
	configurationFields = {
		RunMetadataConfigurationFields.TYPE,
		RunMetadataConfigurationFields.CYCLE,
		RunMetadataConfigurationFields.SD_TICKET
	}
)
public class YACSAutomaticPaymentsSweepingOpenProductionTestPlanV2n2 implements TestPlan {
	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new ModuleListEntry(
				List.of(
					YACSAutomaticPaymentsApiRevokedConsentOpenTestModuleV2n2.class,
					YACSAutomaticPaymentsApiSweepingAccountsConsentEditionOpenTestModuleV2n2.class,
					YACSAutomaticPaymentsApiSweepingAccountsCoreOpenTestModuleV2n2.class,
					YACSAutomaticPaymentsApiSweepingAccountsTotalAllowedAmountOpenTestModuleV2n2.class,
					YACSAutomaticPaymentsApiExpirationDateTimeOpenTestModuleV2n2.class,
					YACSAutomaticPaymentsApiInvalidScopeOpenTestModuleV2n2.class,
					YACSAutomaticPaymentsApiStartDateTimeOpenTestModuleV2n2.class,
					YACSAutomaticPaymentsApiSweepingAccountsConsentsCoreOpenTestModuleV2n2.class,
					YACSAutomaticPaymentsApiSweepingAccountsWrongCreditorOpenTestModuleV2n2.class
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

