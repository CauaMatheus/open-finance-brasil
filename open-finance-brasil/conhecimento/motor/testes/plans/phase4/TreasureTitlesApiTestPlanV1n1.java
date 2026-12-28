package net.openid.conformance.openbanking_brasil.plans.phase4;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.plans.PlanNames;
import net.openid.conformance.openbanking_brasil.testmodules.phase4.PreFlightCheckV4Module;
import net.openid.conformance.openbanking_brasil.testmodules.phase4.investmentsApi.OperationalLimitsTestModule.TreasureTitlesApiOperationalLimitsTestModuleV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.phase4.investmentsApi.coreTestModule.TreasureTitlesApiCoreTestModuleV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.phase4.investmentsApi.paginationListConditionalTestModules.TreasureTitlesApiPaginationListConditionalTestModuleV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.phase4.investmentsApi.paginationTestModules.TreasureTitlesApiPaginationTestModuleV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.phase4.investmentsApi.paginationTestModules.TreasureTitlesApiPaginationTransactionsCurrentTestModuleV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.phase4.investmentsApi.resourcesTestModules.TreasureTitlesApiResourcesTestModuleV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.phase4.investmentsApi.transactionDateTestModule.TreasureTitlesApiTransactionDateTestModuleV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.phase4.investmentsApi.wrongPermissionsTestModules.TreasureTitlesApiWrongPermissionsTestModuleV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.phase4.investmentsApi.xFapiTestModules.TreasureTitlesApiXFapiTestModuleV1n1;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;

import java.util.List;

@PublishTestPlan(
	testPlanName = "treasure-titles_test-plan_v1n1",
	profile = OBBProfile.OBB_PROFIlE_PHASE4B,
	displayName = PlanNames.TREASURE_TITLES_API_PHASE_4B_TEST_PLAN_V1,
	summary = PlanNames.TREASURE_TITLES_API_PHASE_4B_TEST_PLAN_V1,
	specFamily = "Open Finance Brasil"
)
public class TreasureTitlesApiTestPlanV1n1 implements TestPlan {
	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new ModuleListEntry(
				List.of(
					PreFlightCheckV4Module.class,
					TreasureTitlesApiCoreTestModuleV1n1.class,
					TreasureTitlesApiTransactionDateTestModuleV1n1.class,
					TreasureTitlesApiResourcesTestModuleV1n1.class,
					TreasureTitlesApiWrongPermissionsTestModuleV1n1.class,
					TreasureTitlesApiOperationalLimitsTestModuleV1n1.class,
					TreasureTitlesApiPaginationTestModuleV1n1.class,
					TreasureTitlesApiPaginationTransactionsCurrentTestModuleV1n1.class,
					TreasureTitlesApiPaginationListConditionalTestModuleV1n1.class,
					TreasureTitlesApiXFapiTestModuleV1n1.class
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
