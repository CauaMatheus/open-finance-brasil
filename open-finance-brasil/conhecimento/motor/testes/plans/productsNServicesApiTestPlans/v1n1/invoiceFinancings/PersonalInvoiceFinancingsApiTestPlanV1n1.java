package net.openid.conformance.openbanking_brasil.plans.productsNServicesApiTestPlans.v1n1.invoiceFinancings;


import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.plans.PlanNames;
import net.openid.conformance.openbanking_brasil.testmodules.productsNServices.v1n1.invoiceFinancings.PersonalInvoiceFinancingsApiTestModuleV1n1;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.variant.ClientAuthType;

import java.util.List;

@PublishTestPlan(
	testPlanName = "personal-invoice_financings_test-plan_v1n1",
	profile = OBBProfile.OBB_PROFIlE_PHASE1_AND_PHASE4,
	specFamily = "Open Finance Brasil",
	displayName = PlanNames.PERSONAL_INVOICE_FINANCINGS_API_TEST_PLAN_V1N1,
	summary = PlanNames.PERSONAL_INVOICE_FINANCINGS_API_TEST_PLAN_V1N1
)
public class PersonalInvoiceFinancingsApiTestPlanV1n1 implements TestPlan {
	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new ModuleListEntry(
				List.of(
					PersonalInvoiceFinancingsApiTestModuleV1n1.class
				),
				List.of(
					new Variant(ClientAuthType.class, "none")
				)
			)
		);
	}
}
