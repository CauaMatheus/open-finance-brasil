package net.openid.conformance.openbanking_brasil.plans.phase2.v3n;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.plans.PlanNames;
import net.openid.conformance.openbanking_brasil.testmodules.v3.PreFlightCheckV3Module;
import net.openid.conformance.openbanking_brasil.testmodules.v3n.resources.ResourcesApiOperationalLimitsTestModuleV3n1;
import net.openid.conformance.openbanking_brasil.testmodules.v3n.resources.ResourcesApiTestModuleCorrect200V3n1;
import net.openid.conformance.openbanking_brasil.testmodules.v3n.resources.ResourcesApiTestModuleUnavailableV3n1;
import net.openid.conformance.openbanking_brasil.testmodules.v3n.resources.ResourcesApiTestModuleV3n1;
import net.openid.conformance.openbanking_brasil.testmodules.v3n.resources.ResourcesApiXFapiTestModuleV3n1;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;

import java.util.List;

@PublishTestPlan(
	testPlanName = "resources_test-plan_v3-1",
	profile = OBBProfile.OBB_PROFIlE_PHASE2_VERSION3,
	displayName = PlanNames.RESOURCES_API_PLAN_NAME_V3_1,
	summary = PlanNames.RESOURCES_API_PLAN_NAME_V3_1,
	specFamily = "Open Finance Brasil"
)
public class ResourcesApiTestPlanV3n1 implements TestPlan {
	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new ModuleListEntry(
				List.of(
					PreFlightCheckV3Module.class,
					ResourcesApiTestModuleV3n1.class,
					ResourcesApiTestModuleCorrect200V3n1.class,
					ResourcesApiXFapiTestModuleV3n1.class,
					ResourcesApiTestModuleUnavailableV3n1.class,
					ResourcesApiOperationalLimitsTestModuleV3n1.class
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
