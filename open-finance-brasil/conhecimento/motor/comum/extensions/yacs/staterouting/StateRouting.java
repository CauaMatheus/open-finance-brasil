package net.openid.conformance.extensions.yacs.staterouting;

import net.openid.conformance.openbanking_brasil.plans.phase2.v2n.FvpCreditPortabilityRestrictedTestPlanV1;
import net.openid.conformance.openbanking_brasil.plans.yacs.automaticpayments.v2n2.YACSAutomaticPaymentsSweepingOpenProductionTestPlanV2n2;
import net.openid.conformance.openbanking_brasil.plans.yacs.automaticpayments.v2n2.YACSAutomaticPixPaymentsOpenProductionTestPlanV2n2;
import net.openid.conformance.openbanking_brasil.plans.yacs.automaticpayments.v2n2.YACSAutomaticPixPaymentsRestrictedTestPlanV2n2;
import net.openid.conformance.openbanking_brasil.plans.yacs.creditportability.YACSCreditPortabilityOpenTestPlan;
import net.openid.conformance.openbanking_brasil.plans.yacs.customerdata.YACSHappyPathOpenTestPlanV3;
import net.openid.conformance.openbanking_brasil.plans.yacs.onboarding.FvpOnboardingRestrictedTestPlan;
import net.openid.conformance.openbanking_brasil.plans.yacs.optimisedjourney.FvpOptimisedJourneyAutomaticPaymentsTestPlanV1;
import net.openid.conformance.openbanking_brasil.plans.yacs.optimisedjourney.FvpOptimisedJourneyNoRedirectPaymentsTestPlanV1;
import net.openid.conformance.openbanking_brasil.plans.yacs.optimisedjourney.FvpOptimisedJourneyTestPlanV1;
import net.openid.conformance.openbanking_brasil.plans.yacs.payments.YACSNRJAutomaticPixPaymentsV2n3TestPlan;
import net.openid.conformance.openbanking_brasil.plans.yacs.payments.YACSNRJPaymentsV2n3TestPlan;
import net.openid.conformance.openbanking_brasil.plans.yacs.payments.YACSPaymentsProductionE2ERestrictedV5TestPlan;
import net.openid.conformance.openbanking_brasil.plans.yacs.payments.openFvp.YACSNRJAutomaticPixPaymentsOpenV2n3TestPlan;
import net.openid.conformance.openbanking_brasil.plans.yacs.payments.openFvp.YACSNRJPaymentsOpenV2n3TestPlan;
import net.openid.conformance.openbanking_brasil.plans.yacs.payments.openFvp.YACSPaymentsProductionE2EOpenV5TestPlan;
import net.openid.conformance.plan.PublishTestPlan;

import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StateRouting {

	public static final String CONFIG_KEY = "state_routing_redirect_uri";
	public static final String CALLBACK_PATH = "/test/callback";

	private static final Set<String> STATE_ROUTED_PLANS = Stream.of(
			YACSHappyPathOpenTestPlanV3.class,
			YACSPaymentsProductionE2EOpenV5TestPlan.class,
			YACSPaymentsProductionE2ERestrictedV5TestPlan.class,
			YACSAutomaticPixPaymentsOpenProductionTestPlanV2n2.class,
			YACSAutomaticPixPaymentsRestrictedTestPlanV2n2.class,
			YACSAutomaticPaymentsSweepingOpenProductionTestPlanV2n2.class,
			YACSNRJPaymentsOpenV2n3TestPlan.class,
			YACSNRJPaymentsV2n3TestPlan.class,
			YACSNRJAutomaticPixPaymentsOpenV2n3TestPlan.class,
			YACSNRJAutomaticPixPaymentsV2n3TestPlan.class,
			FvpOptimisedJourneyTestPlanV1.class,
			FvpOptimisedJourneyAutomaticPaymentsTestPlanV1.class,
			FvpOptimisedJourneyNoRedirectPaymentsTestPlanV1.class,
			YACSCreditPortabilityOpenTestPlan.class,
			FvpCreditPortabilityRestrictedTestPlanV1.class,
			FvpOnboardingRestrictedTestPlan.class)
		.map(plan -> plan.getAnnotation(PublishTestPlan.class).testPlanName())
		.collect(Collectors.toUnmodifiableSet());

	private final boolean enabled;
	private final String redirectUri;

	public StateRouting(boolean enabled, String baseUrl) {
		this.enabled = enabled;
		this.redirectUri = baseUrl + CALLBACK_PATH;
	}

	public static StateRouting disabled() {
		return new StateRouting(false, "");
	}

	public boolean enabled() {
		return enabled;
	}

	public boolean appliesTo(String planName) {
		return enabled && planName != null && STATE_ROUTED_PLANS.contains(planName);
	}

	public String redirectUri() {
		return redirectUri;
	}
}
