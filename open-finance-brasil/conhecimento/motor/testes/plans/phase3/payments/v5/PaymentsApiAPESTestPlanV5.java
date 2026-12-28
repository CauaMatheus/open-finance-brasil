package net.openid.conformance.openbanking_brasil.plans.phase3.payments.v5;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.plans.PlanNames;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.apes.PaymentsApiAPESGoodHappyPathWithTxIdTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.apes.PaymentsApiAPESGoodHappyPathWithoutTxIdTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.apes.PaymentsApiAPESMismatchedConsentPaymentTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.apes.PaymentsApiAPESUnhappyPathTestModuleV5;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;

import java.util.List;

@PublishTestPlan(
	testPlanName = "payments-apes_test-plan_v5",
	profile = OBBProfile.OBB_PROFIlE_PHASE3,
	displayName = PlanNames.PAYMENTS_API_APES_PHASE_3_V5_TEST_PLAN,
	summary = "Functional APES for Open Finance Brasil payments API."  +
		"This tests is designed to validate the payment initiation with APES ensuring " +
		"structural integrity and content validation. This test is based on the Phase 3v5 Specifications. ",
	specFamily = "Open Finance Brasil"
)
public class PaymentsApiAPESTestPlanV5 implements TestPlan {

	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new ModuleListEntry(
				List.of(
					PaymentsApiAPESGoodHappyPathWithTxIdTestModuleV5.class,
					PaymentsApiAPESGoodHappyPathWithoutTxIdTestModuleV5.class,
					PaymentsApiAPESMismatchedConsentPaymentTestModuleV5.class,
					PaymentsApiAPESUnhappyPathTestModuleV5.class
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
