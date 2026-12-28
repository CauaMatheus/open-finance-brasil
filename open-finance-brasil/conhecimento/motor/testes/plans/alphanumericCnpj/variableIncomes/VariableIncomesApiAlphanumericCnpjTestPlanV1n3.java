package net.openid.conformance.openbanking_brasil.plans.alphanumericCnpj.variableIncomes;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.plans.PlanNames;
import net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.variableIncomes.VariableIncomesApiAlphanumericCnpjTestModuleV1n3;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;

import java.util.List;

@PublishTestPlan(
	testPlanName = "variable-incomes-alphanumeric-cnpj_test-plan_v1-3",
	profile = OBBProfile.OBB_PROFIlE_PHASE4B,
	displayName = PlanNames.VARIABLE_INCOMES_ALPHANUMERIC_CNPJ_TEST_PLAN_V1_3,
	summary = PlanNames.VARIABLE_INCOMES_ALPHANUMERIC_CNPJ_TEST_PLAN_V1_3,
	specFamily = "Open Finance Brasil"
)
public class VariableIncomesApiAlphanumericCnpjTestPlanV1n3 implements TestPlan {

	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new ModuleListEntry(
				List.of(
					VariableIncomesApiAlphanumericCnpjTestModuleV1n3.class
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
