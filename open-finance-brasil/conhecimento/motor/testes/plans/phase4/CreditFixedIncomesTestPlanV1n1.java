package net.openid.conformance.openbanking_brasil.plans.phase4;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.plans.PlanNames;
import net.openid.conformance.openbanking_brasil.testmodules.phase4.PreFlightCheckV4Module;
import net.openid.conformance.openbanking_brasil.testmodules.phase4.investmentsApi.OperationalLimitsTestModule.CreditFixedIncomesApiOperationalLimitsTestModuleV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.phase4.investmentsApi.coreTestModule.CreditFixedIncomesApiCoreTestModuleV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.phase4.investmentsApi.paginationListConditionalTestModules.CreditFixedIncomesApiPaginationListConditionalTestModuleV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.phase4.investmentsApi.paginationTestModules.CreditFixedIncomesApiPaginationTestModuleV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.phase4.investmentsApi.paginationTestModules.CreditFixedIncomesApiPaginationTransactionsCurrentTestModuleV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.phase4.investmentsApi.resourcesTestModules.CreditFixedIncomesApiResourcesTestModuleV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.phase4.investmentsApi.transactionDateTestModule.CreditFixedIncomesApiTransactionDateTestModuleV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.phase4.investmentsApi.wrongPermissionsTestModules.CreditFixedIncomesApiWrongPermissionsTestModuleV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.phase4.investmentsApi.xFapiTestModules.CreditFixedIncomesApiXFapiTestModuleV1n1;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;

import java.util.List;

@PublishTestPlan(
	testPlanName = "credit-fixed-incomes_test-plan_v1_1",
	profile = OBBProfile.OBB_PROFIlE_PHASE4B,
	displayName = PlanNames.CREDIT_FIXED_INCOMES_API_PHASE_4B_TEST_PLAN_V1_1,
	summary = PlanNames.CREDIT_FIXED_INCOMES_API_PHASE_4B_TEST_PLAN_V1_1,
	specFamily = "Open Finance Brasil"
)
public class CreditFixedIncomesTestPlanV1n1 implements TestPlan {
	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new ModuleListEntry(
				List.of(
					PreFlightCheckV4Module.class,
					CreditFixedIncomesApiCoreTestModuleV1n1.class,
					CreditFixedIncomesApiTransactionDateTestModuleV1n1.class,
					CreditFixedIncomesApiResourcesTestModuleV1n1.class,
					CreditFixedIncomesApiWrongPermissionsTestModuleV1n1.class,
					CreditFixedIncomesApiOperationalLimitsTestModuleV1n1.class,
					CreditFixedIncomesApiPaginationTestModuleV1n1.class,
					CreditFixedIncomesApiPaginationTransactionsCurrentTestModuleV1n1.class,
					CreditFixedIncomesApiPaginationListConditionalTestModuleV1n1.class,
					CreditFixedIncomesApiXFapiTestModuleV1n1.class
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
