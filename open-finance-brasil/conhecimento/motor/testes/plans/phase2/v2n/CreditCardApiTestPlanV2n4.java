package net.openid.conformance.openbanking_brasil.plans.phase2.v2n;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.plans.PlanNames;
import net.openid.conformance.openbanking_brasil.testmodules.creditCardApi.testmodule.v2n4.CreditCardApiInstalmentsTestModuleV2n4;
import net.openid.conformance.openbanking_brasil.testmodules.creditCardApi.testmodule.v2n4.CreditCardApiMaxPageSizePagingTestModuleV2n4;
import net.openid.conformance.openbanking_brasil.testmodules.creditCardApi.testmodule.v2n4.CreditCardApiPageSizeTestModuleV2n4;
import net.openid.conformance.openbanking_brasil.testmodules.creditCardApi.testmodule.v2n4.CreditCardApiPageSizeTooLargeTestModuleV2n4;
import net.openid.conformance.openbanking_brasil.testmodules.creditCardApi.testmodule.v2n4.CreditCardApiResourcesTestModuleV2n4;
import net.openid.conformance.openbanking_brasil.testmodules.creditCardApi.testmodule.v2n4.CreditCardApiTestModuleV2n4;
import net.openid.conformance.openbanking_brasil.testmodules.creditCardApi.testmodule.v2n4.CreditCardApiTransactionCurrentTestModuleV2n4;
import net.openid.conformance.openbanking_brasil.testmodules.creditCardApi.testmodule.v2n4.CreditCardApiValidateBillForecastDateTestModuleV2n4;
import net.openid.conformance.openbanking_brasil.testmodules.creditCardApi.testmodule.v2n4.CreditCardApiWrongPermissionsTestModuleV2n4;
import net.openid.conformance.openbanking_brasil.testmodules.creditCardApi.testmodule.v2n4.CreditCardsApiOperationalLimitsTestModuleV2n4;
import net.openid.conformance.openbanking_brasil.testmodules.v2.PreFlightCheckV2Module;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;

import java.util.List;

@PublishTestPlan(
	testPlanName = "credit-cards_test-plan_v2-4",
	profile = OBBProfile.OBB_PROFIlE_PHASE2_VERSION2,
	displayName = PlanNames.CREDIT_CARDS_API_PLAN_NAME_V2_4,
	summary = PlanNames.CREDIT_CARDS_API_PLAN_NAME_V2_4,
	specFamily = "Open Finance Brasil"
)

public class CreditCardApiTestPlanV2n4 implements TestPlan {
	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new ModuleListEntry(
				List.of(
					PreFlightCheckV2Module.class,
					CreditCardApiTransactionCurrentTestModuleV2n4.class,
					CreditCardApiTestModuleV2n4.class,
					CreditCardApiWrongPermissionsTestModuleV2n4.class,
					CreditCardApiPageSizeTestModuleV2n4.class,
					CreditCardApiPageSizeTooLargeTestModuleV2n4.class,
					CreditCardApiMaxPageSizePagingTestModuleV2n4.class,
					CreditCardApiResourcesTestModuleV2n4.class,
					CreditCardsApiOperationalLimitsTestModuleV2n4.class,
					CreditCardApiInstalmentsTestModuleV2n4.class,
					CreditCardApiValidateBillForecastDateTestModuleV2n4.class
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
