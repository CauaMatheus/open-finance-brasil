package net.openid.conformance.openbanking_brasil.plans.fapibr;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.fapibr.FapiBrConsumptionAtAuthenticationTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.fapibr.FapiBrExpiredRequestUriTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.fapibr.FapiBrMinimumValidityTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.fapibr.FapiBrScreenLoadNoConsumeTestModule;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;

import java.util.List;

@PublishTestPlan(
	testPlanName = "fapi-br_test-plan_v2-2-1",
	profile = OBBProfile.OBB_PROFILE_FAPI_BR_V2_2_1,
	displayName = "FAPI-BR - v2.2.1 - Conformance Suite",
	summary = "FAPI-BR - v2.2.1 - Conformance Suite",
	specFamily = "Open Finance Brasil"
)
public class FapiBrTestPlanV2n2 implements TestPlan {

	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new ModuleListEntry(
				List.of(
					FapiBrMinimumValidityTestModule.class,
					FapiBrScreenLoadNoConsumeTestModule.class,
					FapiBrConsumptionAtAuthenticationTestModule.class,
					FapiBrExpiredRequestUriTestModule.class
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
