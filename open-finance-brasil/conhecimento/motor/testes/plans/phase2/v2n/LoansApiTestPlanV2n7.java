package net.openid.conformance.openbanking_brasil.plans.phase2.v2n;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.plans.PlanNames;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.loans.testmodules.v2n7.LoansApiCreditPortabilityTestModuleV2n7;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.loans.testmodules.v2n7.LoansApiOperationalLimitsTestModuleV2n7;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.loans.testmodules.v2n7.LoansApiResourcesTestModuleV2n7;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.loans.testmodules.v2n7.LoansApiTestModuleV2n7;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.loans.testmodules.v2n7.LoansApiWrongPermissionsTestModuleV2n7;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.loans.testmodules.v2n7.LoansApiXFapiTestModuleV2n7;
import net.openid.conformance.openbanking_brasil.testmodules.v2.PreFlightCheckV2Module;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;

import java.util.List;

@PublishTestPlan(
	testPlanName = "loans_test-plan_v2-7",
	profile = OBBProfile.OBB_PROFIlE_PHASE2_VERSION2,
	displayName = PlanNames.LOANS_API_PLAN_NAME_V2_7,
	summary = PlanNames.LOANS_API_PLAN_NAME_V2_7,
	specFamily = "Open Finance Brasil"
)
public class LoansApiTestPlanV2n7 implements TestPlan {
	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new ModuleListEntry(
				List.of(
					PreFlightCheckV2Module.class,
					LoansApiTestModuleV2n7.class,
					LoansApiWrongPermissionsTestModuleV2n7.class,
					LoansApiResourcesTestModuleV2n7.class,
					LoansApiOperationalLimitsTestModuleV2n7.class,
					LoansApiXFapiTestModuleV2n7.class,
					LoansApiCreditPortabilityTestModuleV2n7.class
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
