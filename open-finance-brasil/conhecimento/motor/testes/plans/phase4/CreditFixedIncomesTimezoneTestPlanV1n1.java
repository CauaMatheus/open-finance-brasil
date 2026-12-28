package net.openid.conformance.openbanking_brasil.plans.phase4;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.plans.PlanNames;
import net.openid.conformance.openbanking_brasil.testmodules.phase4.investmentsApi.transactionCurrentTimezoneTestModules.CreditFixedIncomesApiTransactionsCurrentTimezoneTestModuleV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.phase4.investmentsApi.transactionsTimezoneTestModules.CreditFixedIncomesApiTransactionsTimezoneTestModuleV1n1;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;

import java.util.List;

@PublishTestPlan(
    testPlanName = "credit-fixed-incomes-timezone_test-plan_v1_1",
    profile = OBBProfile.OBB_PROFIlE_PHASE4B,
    displayName = PlanNames.CREDIT_FIXED_INCOMES_API_PHASE_4B_TIMEZONE_TEST_PLAN_V1_1,
    summary = PlanNames.CREDIT_FIXED_INCOMES_API_PHASE_4B_TIMEZONE_TEST_PLAN_V1_1,
    specFamily = "Open Finance Brasil"
)
public class CreditFixedIncomesTimezoneTestPlanV1n1 implements TestPlan {

    @Override
    public List<ModuleListEntry> testModulesWithVariants() {
        return List.of(
            new ModuleListEntry(
                List.of(
                    CreditFixedIncomesApiTransactionsTimezoneTestModuleV1n1.class,
                    CreditFixedIncomesApiTransactionsCurrentTimezoneTestModuleV1n1.class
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
