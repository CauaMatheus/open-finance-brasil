package net.openid.conformance.openbanking_brasil.plans.phase2.v2n;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.plans.PlanNames;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.advances.testmodules.v2n5.UnarrangedAccountsOverdraftApiOperationalLimitsTestModuleV2n5;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.advances.testmodules.v2n5.UnarrangedAccountsOverdraftApiResourcesTestModuleV2n5;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.advances.testmodules.v2n5.UnarrangedAccountsOverdraftApiTestModuleV2n5;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.advances.testmodules.v2n5.UnarrangedAccountsOverdraftApiWrongPermissionsTestModuleV2n5;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.advances.testmodules.v2n5.UnarrangedAccountsOverdraftApiXFapiTestModuleV2n5;
import net.openid.conformance.openbanking_brasil.testmodules.v2.PreFlightCheckV2Module;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;

import java.util.List;

@PublishTestPlan(
	testPlanName = "unarranged-accounts-overdraft_test-plan_v2-5",
	profile = OBBProfile.OBB_PROFIlE_PHASE2_VERSION2,
	displayName = PlanNames.CREDIT_OPERATIONS_ADVANCES_API_PLAN_NAME_V2_5,
	summary = PlanNames.CREDIT_OPERATIONS_ADVANCES_API_PLAN_NAME_V2_5,
	specFamily = "Open Finance Brasil"
)
public class UnarrangedAccountsOverdraftApiTestPlanV2n5 implements TestPlan {
	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new ModuleListEntry(
				List.of(
					PreFlightCheckV2Module.class,
					UnarrangedAccountsOverdraftApiTestModuleV2n5.class,
					UnarrangedAccountsOverdraftApiOperationalLimitsTestModuleV2n5.class,
					UnarrangedAccountsOverdraftApiResourcesTestModuleV2n5.class,
					UnarrangedAccountsOverdraftApiWrongPermissionsTestModuleV2n5.class,
					UnarrangedAccountsOverdraftApiXFapiTestModuleV2n5.class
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
