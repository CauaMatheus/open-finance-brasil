package net.openid.conformance.openbanking_brasil.plans.alphanumericCnpj.customerData;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.plans.PlanNames;
import net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.customerData.CustomerBusinessDataAlphanumericCnpjTestModuleV2n3;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;

import java.util.List;

@PublishTestPlan(
	testPlanName = "customer-business-alphanumeric-cnpj_test-plan_v2-3",
	profile = OBBProfile.OBB_PROFIlE_PHASE2_VERSION2,
	displayName = PlanNames.CUSTOMER_BUSINESS_ALPHANUMERIC_CNPJ_TEST_PLAN_V2_3,
	summary = PlanNames.CUSTOMER_BUSINESS_ALPHANUMERIC_CNPJ_TEST_PLAN_V2_3,
	specFamily = "Open Finance Brasil"
)
public class CustomerBusinessDataApiAlphanumericCnpjTestPlanV2n3 implements TestPlan {

	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new ModuleListEntry(
				List.of(
					CustomerBusinessDataAlphanumericCnpjTestModuleV2n3.class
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
