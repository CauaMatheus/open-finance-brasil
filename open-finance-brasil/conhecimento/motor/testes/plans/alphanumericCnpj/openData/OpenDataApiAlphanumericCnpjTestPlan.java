package net.openid.conformance.openbanking_brasil.plans.alphanumericCnpj.openData;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.plans.PlanNames;
import net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.openData.OpenDataInsuranceAlphanumericTestModuleV2n1;
import net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.openData.OpenDataInvestmentsAlphanumericTestModuleV1n1;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.variant.ClientAuthType;

import java.util.List;


@PublishTestPlan(
	testPlanName = "open-data_alphanumeric-cnpj_test-plan",
	profile = OBBProfile.OBB_PROFILE_ALPHANUMERIC_CNPJ,
	displayName = PlanNames.OPEN_DATA_ALPHANUMERIC_CNPJ_TEST_PLAN,
	summary = PlanNames.OPEN_DATA_ALPHANUMERIC_CNPJ_TEST_PLAN,
	specFamily = "Open Finance Brasil"
)
public class OpenDataApiAlphanumericCnpjTestPlan implements TestPlan {
	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new ModuleListEntry(
				List.of(
					OpenDataInvestmentsAlphanumericTestModuleV1n1.class,
					OpenDataInsuranceAlphanumericTestModuleV2n1.class
				),
				List.of(
					new Variant(ClientAuthType.class, "none")
				)
			)
		);
	}
}
