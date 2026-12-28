package net.openid.conformance.openbanking_brasil.plans.phase4;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.plans.PlanNames;
import net.openid.conformance.openbanking_brasil.testmodules.phase4.PreFlightCheckV4Module;
import net.openid.conformance.openbanking_brasil.testmodules.phase4.exchanges.ExchangeApiCoreTestModuleV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.phase4.exchanges.ExchangeApiEventsPaginationTestModuleV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.phase4.exchanges.ExchangeApiOperationalLimitsTestModuleV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.phase4.exchanges.ExchangeApiPaginationListTestModuleV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.phase4.exchanges.ExchangeApiResourcesTestModuleV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.phase4.exchanges.ExchangeApiWrongPermissionsTestModuleV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.phase4.exchanges.ExchangeApiXFapiTestModuleV1n1;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;

import java.util.List;

@PublishTestPlan(
	testPlanName = "exchanges_test-plan_v1-1",
	profile = OBBProfile.OBB_PROFIlE_PHASE4B,
	displayName = PlanNames.EXCHANGE_API_PHASE_4B_TEST_PLAN_V1_1,
	summary = PlanNames.EXCHANGE_API_PHASE_4B_TEST_PLAN_V1_1,
	specFamily = "Open Finance Brasil"
)
public class ExchangesTestPlanV1n1 implements TestPlan {
	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new ModuleListEntry(
				List.of(
					PreFlightCheckV4Module.class,
					ExchangeApiCoreTestModuleV1n1.class,
					ExchangeApiResourcesTestModuleV1n1.class,
					ExchangeApiXFapiTestModuleV1n1.class,
					ExchangeApiWrongPermissionsTestModuleV1n1.class,
					ExchangeApiOperationalLimitsTestModuleV1n1.class,
					ExchangeApiPaginationListTestModuleV1n1.class,
					ExchangeApiEventsPaginationTestModuleV1n1.class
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
