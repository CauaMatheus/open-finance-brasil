package net.openid.conformance.openbanking_brasil.testmodules.opendata.exchange.v1n1;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.opendata.oasValidators.exchange.v1n1.GetExchangeOnlineRateOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.AbstractNoAuthFunctionalTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.opendata.utils.PrepareToGetOpenDataApi;
import net.openid.conformance.openbanking_brasil.testmodules.support.DoNotStopOnFailure;
import net.openid.conformance.openbanking_brasil.testmodules.support.LogOnlyFailure;
import net.openid.conformance.openinsurance.testplan.utils.CallNoCacheResource;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.ClientAuthType;

import java.util.List;

@PublishTestPlan(
	testPlanName = "opendata-exchange-online-rate_test-plan_v1n1",
	profile = OBBProfile.OBB_PROFIlE_PHASE1_AND_PHASE4,
	specFamily = "Open Finance Brasil",
	displayName = "Exchange - Online Rate API - v1.1.0 - Conformance Suite",
	summary = "Structural and logical tests for Exchange API"
)
public class ExchangeOnlineRateTestPlanV1n1 implements TestPlan {
	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new ModuleListEntry(
				List.of(ExchangeOnlineRateTestModuleV1n1.class),
				List.of(new Variant(ClientAuthType.class, "none"))
			)
		);
	}

	@PublishTestModule(
		testName = "opendata-exchange-online-rate_api_structural_test-module_v1n1",
		displayName = "Validate structure of Exchange Online Rate response",
		summary = "Validate structure of Exchange Online Rate response",
		profile = OBBProfile.OBB_PROFIlE_PHASE1_AND_PHASE4
	)
	public static class ExchangeOnlineRateTestModuleV1n1 extends AbstractNoAuthFunctionalTestModule {

		@Override
		protected void runTests() {
			runInBlock("Validate ProductsNServices Exchange Online Rate response", () -> {
				callAndStopOnFailure(PrepareToGetOpenDataApi.class);
				callAndStopOnFailure(CallNoCacheResource.class);
				callAndContinueOnFailure(DoNotStopOnFailure.class, Condition.ConditionResult.FAILURE);
				callAndContinueOnFailure(LogOnlyFailure.class, Condition.ConditionResult.FAILURE);
				callAndContinueOnFailure(GetExchangeOnlineRateOASValidatorV1n1.class, Condition.ConditionResult.FAILURE);
			});
		}
	}
}
