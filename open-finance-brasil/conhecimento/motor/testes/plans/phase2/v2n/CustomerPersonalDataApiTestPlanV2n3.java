package net.openid.conformance.openbanking_brasil.plans.phase2.v2n;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.plans.PlanNames;
import net.openid.conformance.openbanking_brasil.testmodules.customerAPI.testmodule.v2n3.CustomerPersonalApiXFapiTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.customerAPI.testmodule.v2n3.CustomerPersonalApiOperationalLimitsTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.customerAPI.testmodule.v2n3.CustomerPersonalConditionalEmployerDataTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.customerAPI.testmodule.v2n3.CustomerPersonalDataApiTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.customerAPI.testmodule.v2n3.CustomerPersonalDataPortabilityApiTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.customerAPI.testmodule.v2n3.CustomerPersonalWrongPermissionsTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.v2.PreFlightCheckCustomerV2Module;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;

import java.util.List;

@PublishTestPlan(
	testPlanName = "customer-personal_test-plan_v2-3",
	profile = OBBProfile.OBB_PROFIlE_PHASE2_VERSION2,
	displayName = PlanNames.CUSTOMER_PERSONAL_DATA_API_PLAN_NAME_V2_3,
	summary = PlanNames.CUSTOMER_PERSONAL_DATA_API_PLAN_NAME_V2_3,
	specFamily = "Open Finance Brasil"
)
public class CustomerPersonalDataApiTestPlanV2n3 implements TestPlan {

	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new ModuleListEntry(
				List.of(
					PreFlightCheckCustomerV2Module.class,
					CustomerPersonalDataApiTestModuleV2n3.class,
					CustomerPersonalWrongPermissionsTestModuleV2n3.class,
					CustomerPersonalApiOperationalLimitsTestModuleV2n3.class,
					CustomerPersonalDataPortabilityApiTestModuleV2n3.class,
					CustomerPersonalConditionalEmployerDataTestModuleV2n3.class,
					CustomerPersonalApiXFapiTestModuleV2n3.class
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
