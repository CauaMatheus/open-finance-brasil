package net.openid.conformance.openbanking_brasil.plans.yacs.payments.openFvp;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.plans.PlanNames;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.openFvp.FvpPaymentsApiRecurringPaymentsCustomCoreOpenTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.openFvp.FvpPaymentsApiRecurringPaymentsCustomNotCancelledOpenTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.openFvp.FvpPaymentsApiRecurringPaymentsMonthlyCoreOpenTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.openFvp.FvpPaymentsApiRecurringPaymentsPatchOpenTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.openFvp.PaymentApiNoDebtorProvidedOpenTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.openFvp.PaymentsApiWrongEmailAddressProxyOpenTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.openFvp.YACSPreFlightCertCheckPaymentsV5;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.openbanking_brasil.plans.yacs.RunMetadataConfigurationFields;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;

import java.util.List;

@PublishTestPlan(
	testPlanName = "fvp-payments-e2e_open_test-plan-v5",
	profile = OBBProfile.OBB_PROFILE_PROD_FVP,
	displayName = PlanNames.OBB_PROD_FVP_PAYMENTS_V5_E2E,
	summary = "Open Finance Brasil Functional Production Tests - FVP - Payments V5 E2E",
	specFamily = "Open Finance Brasil",
	configurationFields = {
		RunMetadataConfigurationFields.TYPE,
		RunMetadataConfigurationFields.CYCLE,
		RunMetadataConfigurationFields.SD_TICKET
	}
)
public class YACSPaymentsProductionE2EOpenV5TestPlan implements TestPlan {
	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new ModuleListEntry(
				List.of(
					YACSPreFlightCertCheckPaymentsV5.class,
					PaymentApiNoDebtorProvidedOpenTestModuleV5.class,
					PaymentsApiWrongEmailAddressProxyOpenTestModuleV5.class,
					FvpPaymentsApiRecurringPaymentsCustomCoreOpenTestModuleV5.class,
					FvpPaymentsApiRecurringPaymentsPatchOpenTestModuleV5.class,
					FvpPaymentsApiRecurringPaymentsMonthlyCoreOpenTestModuleV5.class,
					FvpPaymentsApiRecurringPaymentsCustomNotCancelledOpenTestModuleV5.class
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

