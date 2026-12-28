package net.openid.conformance.openbanking_brasil.plans.phase4;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.plans.PlanNames;
import net.openid.conformance.openbanking_brasil.testmodules.phase4.investmentsApi.transactionCurrentTimezoneTestModules.VariableIncomesApiTransactionsCurrentTimezoneTestModuleV1n3;
import net.openid.conformance.openbanking_brasil.testmodules.phase4.investmentsApi.transactionsTimezoneTestModules.VariableIncomesApiTransactionsTimezoneTestModuleV1n3;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;

import java.util.List;

@PublishTestPlan(
	testPlanName = "variable-incomes-timezone_test_plan_V1-3-0",
	profile = OBBProfile.OBB_PROFIlE_PHASE4B,
	displayName = PlanNames.VARIABLE_INCOMES_API_PHASE_4B_TIMEZONE_TEST_PLAN_V1N3,
	summary = PlanNames.VARIABLE_INCOMES_API_PHASE_4B_TIMEZONE_TEST_PLAN_V1N3,
	specFamily = "Open Finance Brasil"
)
public class VariableIncomesTimezoneTestPlanV1n3 implements TestPlan {

	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new ModuleListEntry(
				List.of(
					VariableIncomesApiTransactionsTimezoneTestModuleV1n3.class,
					VariableIncomesApiTransactionsCurrentTimezoneTestModuleV1n3.class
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
