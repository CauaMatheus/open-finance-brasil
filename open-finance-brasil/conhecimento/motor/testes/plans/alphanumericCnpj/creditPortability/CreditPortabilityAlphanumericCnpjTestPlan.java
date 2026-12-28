package net.openid.conformance.openbanking_brasil.plans.alphanumericCnpj.creditPortability;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.plans.PlanNames;
import net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.creditPortability.CreditPortabilityApiPortabilityPaymentCoreAlphanumericCnpjTestModuleV1n1;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;

import java.util.List;


@PublishTestPlan(
	testPlanName = "credit-portability_alphanumeric-cnpj_test-plan",
	profile = OBBProfile.OBB_PROFIlE_CREDIT_PORTABILITY,
	displayName = PlanNames.CREDIT_PORTABILITY_ALPHANUMERIC_CNPJ_TEST_PLAN,
	summary = PlanNames.CREDIT_PORTABILITY_ALPHANUMERIC_CNPJ_TEST_PLAN,
	specFamily = "Open Finance Brasil")
public class CreditPortabilityAlphanumericCnpjTestPlan implements TestPlan {
	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new ModuleListEntry(
				List.of(
					CreditPortabilityApiPortabilityPaymentCoreAlphanumericCnpjTestModuleV1n1.class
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