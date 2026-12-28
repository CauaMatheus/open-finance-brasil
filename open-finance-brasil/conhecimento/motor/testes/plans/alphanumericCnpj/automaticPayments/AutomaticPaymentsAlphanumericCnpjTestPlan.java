package net.openid.conformance.openbanking_brasil.plans.alphanumericCnpj.automaticPayments;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.plans.PlanNames;
import net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.automaticPayments.AutomaticPaymentsApiAutomaticPixRevokedAlphanumericCnpjTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.automaticPayments.AutomaticPaymentsApiAutomaticPixSemanalCoreAlphanumericCnpjTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.automaticPayments.AutomaticPaymentsApiMultipleConsentsCoreAlphanumericCnpjTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.automaticPayments.AutomaticPaymentsApiSweepingAccountsCoreAlphanumericCnpjTestModuleV2n2;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;

import java.util.List;


@PublishTestPlan(
	testPlanName = "automatic-payments_alphanumeric-cnpj_test-plan",
	profile = OBBProfile.OBB_PROFIlE_PHASE3,
	displayName = PlanNames.AUTOMATIC_PAYMENTS_ALPHANUMERIC_CNPJ_TEST_PLAN,
	summary = PlanNames.AUTOMATIC_PAYMENTS_ALPHANUMERIC_CNPJ_TEST_PLAN,
	specFamily = "Open Finance Brasil")
public class AutomaticPaymentsAlphanumericCnpjTestPlan implements TestPlan {
	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new ModuleListEntry(
				List.of(
					AutomaticPaymentsApiAutomaticPixSemanalCoreAlphanumericCnpjTestModuleV2n2.class,
					AutomaticPaymentsApiAutomaticPixRevokedAlphanumericCnpjTestModuleV2n2.class,
					AutomaticPaymentsApiMultipleConsentsCoreAlphanumericCnpjTestModuleV2n2.class,
					AutomaticPaymentsApiSweepingAccountsCoreAlphanumericCnpjTestModuleV2n2.class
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