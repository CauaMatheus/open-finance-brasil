package net.openid.conformance.openbanking_brasil.plans.phase3.automaticpayments.v2n2;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.plans.PlanNames;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiExpirationDateTimeTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiInvalidScopeTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiMultipleConsentsCoreTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiNegativeConsentsTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiRejectedConsentTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiRevokedConsentTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiStartDateTimeTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiSweepingAccountsConsentEditionTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiSweepingAccountsConsentsCoreTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiSweepingAccountsCoreTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiSweepingAccountsInvalidCnpjTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiSweepingAccountsInvalidCreditorTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiSweepingAccountsLimitsTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiSweepingAccountsRootCnpjTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiSweepingAccountsTotalAllowedAmountTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiSweepingAccountsWrongCreditorTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiNegativePaymentTestModuleV2n2;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;

import java.util.List;

@PublishTestPlan(
	testPlanName = "automatic-payments_test-plan_v2-2-1",
	profile = OBBProfile.OBB_PROFIlE_PHASE3,
	displayName = PlanNames.AUTOMATIC_PAYMENTS_API_PHASE_3_V2_2_TEST_PLAN,
	summary = "Functional test for Open Finance Brasil Automatic Payments API. " +
		"These tests are designed to validate the payment initiation using Automatic Payments API and ensuring " +
		"structural integrity and content validation. The tests are based on the Automatic Payments v2 Specifications.",
	specFamily = "Open Finance Brasil"
)
public class AutomaticPaymentsTestPlanV2n2 implements TestPlan {

	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new ModuleListEntry(
				List.of(
					AutomaticPaymentsApiExpirationDateTimeTestModuleV2n2.class,
					AutomaticPaymentsApiInvalidScopeTestModuleV2n2.class,
					AutomaticPaymentsApiMultipleConsentsCoreTestModuleV2n2.class,
					AutomaticPaymentsApiNegativeConsentsTestModuleV2n2.class,
					AutomaticPaymentsApiRejectedConsentTestModuleV2n2.class,
					AutomaticPaymentsApiRevokedConsentTestModuleV2n2.class,
					AutomaticPaymentsApiStartDateTimeTestModuleV2n2.class,
					AutomaticPaymentsApiSweepingAccountsConsentEditionTestModuleV2n2.class,
					AutomaticPaymentsApiSweepingAccountsConsentsCoreTestModuleV2n2.class,
					AutomaticPaymentsApiSweepingAccountsCoreTestModuleV2n2.class,
					AutomaticPaymentsApiSweepingAccountsInvalidCnpjTestModuleV2n2.class,
					AutomaticPaymentsApiSweepingAccountsInvalidCreditorTestModuleV2n2.class,
					AutomaticPaymentsApiSweepingAccountsLimitsTestModuleV2n2.class,
					AutomaticPaymentsApiSweepingAccountsRootCnpjTestModuleV2n2.class,
					AutomaticPaymentsApiSweepingAccountsTotalAllowedAmountTestModuleV2n2.class,
					AutomaticPaymentsApiSweepingAccountsWrongCreditorTestModuleV2n2.class,
					AutomaticPaymentsApiNegativePaymentTestModuleV2n2.class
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
