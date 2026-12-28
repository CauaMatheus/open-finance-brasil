package net.openid.conformance.openbanking_brasil.plans.phase2.v2n;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.plans.PlanNames;
import net.openid.conformance.openbanking_brasil.testmodules.account.testmodule.v2n5n1.AccountApiBookingDateTestV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.account.testmodule.v2n5n1.AccountApiTestModuleV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.account.testmodule.v2n5n1.AccountsApiMaxPageSizePagingTestModuleV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.account.testmodule.v2n5n1.AccountsApiOperationalLimitsTestModuleV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.account.testmodule.v2n5n1.AccountsApiPageSizeTestModuleV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.account.testmodule.v2n5n1.AccountsApiPageSizeTooLargeTestModuleV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.account.testmodule.v2n5n1.AccountsApiReadPermissionsAreRestrictedV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.account.testmodule.v2n5n1.AccountsApiReservedBalancesFalseTestModuleV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.account.testmodule.v2n5n1.AccountsApiReservedBalancesNotFoundTestModuleV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.account.testmodule.v2n5n1.AccountsApiReservedBalancesOperationalLimitsTestModuleV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.account.testmodule.v2n5n1.AccountsApiReservedBalancesPermissionsTestModuleV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.account.testmodule.v2n5n1.AccountsApiReservedBalancesTestModuleV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.account.testmodule.v2n5n1.AccountsApiTransactionsCurrentTestModuleV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.account.testmodule.v2n5n1.AccountsApiUXScreenshotsV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.account.testmodule.v2n5n1.AccountsApiWrongPermissionsTestModuleV2n5n1;
import net.openid.conformance.openbanking_brasil.testmodules.v2.PreFlightCheckV2Module;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;

import java.util.List;

@PublishTestPlan(
	testPlanName = "accounts_test-plan_v2-5-1",
	profile = OBBProfile.OBB_PROFIlE_PHASE2_VERSION2,
	displayName = PlanNames.ACCOUNT_API_NAME_V2_5_1,
	summary = PlanNames.ACCOUNT_API_NAME_V2_5_1,
	specFamily = "Open Finance Brasil"
)
public class AccountsApiTestPlanV2n5n1 implements TestPlan {

	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new TestPlan.ModuleListEntry(
				List.of(
					PreFlightCheckV2Module.class,
					AccountApiTestModuleV2n5n1.class,
					AccountsApiTransactionsCurrentTestModuleV2n5n1.class,
					AccountsApiWrongPermissionsTestModuleV2n5n1.class,
					AccountsApiReadPermissionsAreRestrictedV2n5n1.class,
					AccountsApiUXScreenshotsV2n5n1.class,
					AccountsApiPageSizeTestModuleV2n5n1.class,
					AccountsApiPageSizeTooLargeTestModuleV2n5n1.class,
					AccountsApiMaxPageSizePagingTestModuleV2n5n1.class,
					AccountApiBookingDateTestV2n5n1.class,
					AccountsApiOperationalLimitsTestModuleV2n5n1.class,
					AccountsApiReservedBalancesTestModuleV2n5n1.class,
					AccountsApiReservedBalancesFalseTestModuleV2n5n1.class,
					AccountsApiReservedBalancesPermissionsTestModuleV2n5n1.class,
					AccountsApiReservedBalancesOperationalLimitsTestModuleV2n5n1.class,
					AccountsApiReservedBalancesNotFoundTestModuleV2n5n1.class
				),
				List.of(
					new TestPlan.Variant(FAPI1FinalOPProfile.class, "openbanking_brazil"),
					new TestPlan.Variant(FAPIResponseMode.class, FAPIResponseMode.PLAIN_RESPONSE.toString()),
					new TestPlan.Variant(ClientAuthType.class, ClientAuthType.PRIVATE_KEY_JWT.toString()),
					new TestPlan.Variant(FAPIAuthRequestMethod.class, FAPIAuthRequestMethod.PUSHED.toString())
				)
			)
		);
	}
}