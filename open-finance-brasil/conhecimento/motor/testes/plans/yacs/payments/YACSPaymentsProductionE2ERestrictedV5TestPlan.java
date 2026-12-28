package net.openid.conformance.openbanking_brasil.plans.yacs.payments;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.plans.PlanNames;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.async.PaymentsApiScheduledPixAsynchronousVerification22TestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.async.PaymentsApiScheduledPixVerification12TestModuleV5;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.openbanking_brasil.plans.yacs.RunMetadataConfigurationFields;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;

import java.util.List;

@PublishTestPlan(
	testPlanName = "fvp-payments-e2e_restricted_test-plan-v5",
	profile = OBBProfile.OBB_PROFILE_PROD_RESTRICTED_FVP,
	displayName = PlanNames.OBB_PROD_FVP_PAYMENTS_V5_E2E_RESTRICTED,
	summary = "Open Finance Brasil Functional Production Tests - FVP - Payments V5 E2E Scheduling",
	specFamily = "Open Finance Brasil",
	configurationFields = {
		RunMetadataConfigurationFields.TYPE,
		RunMetadataConfigurationFields.CYCLE,
		RunMetadataConfigurationFields.SD_TICKET
	}
)
public class YACSPaymentsProductionE2ERestrictedV5TestPlan implements TestPlan {
	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new ModuleListEntry(
				List.of(
					PaymentsApiScheduledPixVerification12TestModuleV5.class,
					PaymentsApiScheduledPixAsynchronousVerification22TestModuleV5.class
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

