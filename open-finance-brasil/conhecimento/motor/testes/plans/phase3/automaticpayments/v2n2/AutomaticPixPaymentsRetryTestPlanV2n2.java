package net.openid.conformance.openbanking_brasil.plans.phase3.automaticpayments.v2n2;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.plans.PlanNames;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiAutomaticPixRetry422ValidationTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiAutomaticPixRetryExtradayCoreTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiAutomaticPixRetryExtradayRetryUnacceptedTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiAutomaticPixRetryIntradayCoreTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiAutomaticPixRetryIntradayTimezoneTestModuleV2n2;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;

import java.util.List;

@PublishTestPlan(
	testPlanName = "automatic-pix-payments-retry_test-plan_v2-2-1",
	profile = OBBProfile.OBB_PROFIlE_PHASE3,
	displayName = PlanNames.AUTOMATIC_PIX_PAYMENTS_API_RETRY_PHASE_3_V2_2_TEST_PLAN,
	summary = "Functional test for Open Finance Brasil Automatic Pix Payments API Retry. " +
		"These tests are designed to test the behavior of retrying recurring-payment initiation for Automatic Pix Payments API. " +
		"The tests are based on the Automatic Payments v2 Specifications.",
	specFamily = "Open Finance Brasil"
)
public class AutomaticPixPaymentsRetryTestPlanV2n2 implements TestPlan {

	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new ModuleListEntry(
				List.of(
					AutomaticPaymentsApiAutomaticPixRetryIntradayCoreTestModuleV2n2.class,
					AutomaticPaymentsApiAutomaticPixRetryIntradayTimezoneTestModuleV2n2.class,
					AutomaticPaymentsApiAutomaticPixRetryExtradayCoreTestModuleV2n2.class,
					AutomaticPaymentsApiAutomaticPixRetryExtradayRetryUnacceptedTestModuleV2n2.class,
					AutomaticPaymentsApiAutomaticPixRetry422ValidationTestModuleV2n2.class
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
