package net.openid.conformance.openbanking_brasil.plans.dcr;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.plans.PlanNames;
import net.openid.conformance.openbanking_brasil.testmodules.v2.payments.webhook.v5.PaymentsWebhookAcscDcrTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.v2.payments.webhook.v5.PaymentsWebhookRemoveWebhookWithDcmV5;
import net.openid.conformance.openbanking_brasil.testmodules.v2.payments.webhook.v5.PaymentsWebhookSchdDcrTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.v2.payments.webhook.v5.PaymentsWebhookWithDcmTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.v2.payments.webhook.v5.PaymentsWebhookWithDcmWrongWebhookTestModuleV5;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;

import java.util.List;

@PublishTestPlan(
	testPlanName = "dcr-dcm-pagto_test-plan-v5",
	profile = OBBProfile.OBB_PROFILE_DCR,
	displayName = PlanNames.PAYMENTS_API_DCR_DCM_v5,
	summary = "For servers that support MTLS client authentication, check that subjectdn can be updated using the dynamic client management endpoint.",
	specFamily = "Open Finance Brasil"
)
public class PaymentsWebhookDcrDcmTestPlanV5 implements TestPlan {
	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new ModuleListEntry(
				List.of(
					PaymentsWebhookAcscDcrTestModuleV5.class,
					PaymentsWebhookSchdDcrTestModuleV5.class,
					PaymentsWebhookWithDcmTestModuleV5.class,
					PaymentsWebhookRemoveWebhookWithDcmV5.class,
					PaymentsWebhookWithDcmWrongWebhookTestModuleV5.class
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
