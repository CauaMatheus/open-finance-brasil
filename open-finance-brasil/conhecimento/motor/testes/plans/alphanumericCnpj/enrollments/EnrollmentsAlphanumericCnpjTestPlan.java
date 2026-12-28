package net.openid.conformance.openbanking_brasil.plans.alphanumericCnpj.enrollments;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.plans.PlanNames;
import net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.enrollments.AlphanumericCnpjAutomaticPaymentsEnrollmentTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.enrollments.AlphanumericCnpjCoreEnrollmentTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.enrollments.AlphanumericCnpjPaymentsCoreEnrollmentTestModuleV2n3;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;

import java.util.List;


@PublishTestPlan(
	testPlanName = "enrollments_alphanumeric-cnpj_test-plan",
	profile = OBBProfile.OBB_PROFIlE_PHASE3,
	displayName = PlanNames.ENROLLMENTS_ALPHANUMERIC_CNPJ_TEST_PLAN,
	summary = PlanNames.ENROLLMENTS_ALPHANUMERIC_CNPJ_TEST_PLAN,
	specFamily = "Open Finance Brasil")
public class EnrollmentsAlphanumericCnpjTestPlan implements TestPlan {
	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new ModuleListEntry(
				List.of(
					AlphanumericCnpjCoreEnrollmentTestModuleV2n3.class,
					AlphanumericCnpjPaymentsCoreEnrollmentTestModuleV2n3.class,
					AlphanumericCnpjAutomaticPaymentsEnrollmentTestModuleV2n3.class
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