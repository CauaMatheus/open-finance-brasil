package net.openid.conformance.openbanking_brasil.plans.phase3.payments.v5;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.plans.PlanNames;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.timezone.PaymentsApiConsentBulkCancelNegativeTimezoneTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.timezone.PaymentsApiMultipleConsentsTimezoneConditionalTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.timezone.PaymentsApiRecurringPaymentsPatchTimezoneTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.timezone.PaymentsApiTimezoneTestModuleV5;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;

import java.util.List;

@PublishTestPlan(
	testPlanName = "payments-timezone_test-plan_v5",
	profile = OBBProfile.OBB_PROFIlE_PHASE3,
	displayName = PlanNames.PAYMENTS_API_TIMEZONE_PHASE_3_V5_TEST_PLAN,
	summary = "Functional test for Open Finance Brasil payments API, including timezone tests. " +
		"These tests are designed to validate the payment initiation in different timezones, ensuring " +
		"structural integrity and content validation. The tests are based on the Phase 3v5 Specifications. ",
	specFamily = "Open Finance Brasil"
)
public class PaymentsApiTimeZoneTestPlanV5 implements TestPlan {

	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new ModuleListEntry(
				List.of(
					PaymentsApiTimezoneTestModuleV5.class,
					PaymentsApiMultipleConsentsTimezoneConditionalTestModuleV5.class,
					PaymentsApiConsentBulkCancelNegativeTimezoneTestModuleV5.class,
					PaymentsApiRecurringPaymentsPatchTimezoneTestModuleV5.class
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
