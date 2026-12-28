package net.openid.conformance.openbanking_brasil.plans.phase3.automaticpayments.v2n2;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.plans.PlanNames;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiAutomaticPixAnualCoreTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiAutomaticPixConsentEditionAccountHolderTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiAutomaticPixConsentEditionNegativeTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiAutomaticPixConsentEditionPermissiveTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiAutomaticPixConsentEditionRestrictiveTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiAutomaticPixFailedFirstPaymentTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiAutomaticPixFirstPaymentInvalidCreditorTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiAutomaticPixFixedAmountTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiAutomaticPixInvalidCreditorTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiAutomaticPixInvalidDatesLaterTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiAutomaticPixInvalidFirstPaymentLocalInstrumentTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiAutomaticPixInvalidRecurringLocalInstrumentTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiAutomaticPixInvalidDatesSoonerTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiAutomaticPixInvalidParametersTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiAutomaticPixMaximumVariableAmountTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiAutomaticPixMensalCoreTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiAutomaticPixMinimumVariableAmountTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiAutomaticPixNegativeConsentTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiAutomaticPixNoLimitsTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiAutomaticPixReferenceStartDateTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiAutomaticPixRevokedTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiAutomaticPixScheduledFirstPaymentTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiAutomaticPixSchedulingBeforeFirstPaymentTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiAutomaticPixSemanalCoreTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiAutomaticPixSemestralCoreTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiAutomaticPixTrimestralCoreTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiAutomaticPixUnmatchingCreditorTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiAutomaticPixUnmatchingLoggedUserTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2.AutomaticPaymentsApiAutomaticPixWrongCreditorTestModuleV2n2;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;

import java.util.List;

@PublishTestPlan(
	testPlanName = "automatic-pix-payments_test-plan_v2-2-1",
	profile = OBBProfile.OBB_PROFIlE_PHASE3,
	displayName = PlanNames.AUTOMATIC_PIX_PAYMENTS_API_PHASE_3_V2_2_TEST_PLAN,
	summary = "Functional test for Open Finance Brasil Automatic Pix Payments API. " +
		"These tests are designed to validate the payment initiation using Automatic Pix Payments API and ensuring " +
		"structural integrity and content validation. The tests are based on the Automatic Payments v2 Specifications.",
	specFamily = "Open Finance Brasil"
)
public class AutomaticPixPaymentsTestPlanV2n2 implements TestPlan {

	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new ModuleListEntry(
				List.of(
					AutomaticPaymentsApiAutomaticPixInvalidCreditorTestModuleV2n2.class,
					AutomaticPaymentsApiAutomaticPixInvalidParametersTestModuleV2n2.class,
					AutomaticPaymentsApiAutomaticPixNegativeConsentTestModuleV2n2.class,
					AutomaticPaymentsApiAutomaticPixSemanalCoreTestModuleV2n2.class,
					AutomaticPaymentsApiAutomaticPixMensalCoreTestModuleV2n2.class,
					AutomaticPaymentsApiAutomaticPixTrimestralCoreTestModuleV2n2.class,
					AutomaticPaymentsApiAutomaticPixSemestralCoreTestModuleV2n2.class,
					AutomaticPaymentsApiAutomaticPixAnualCoreTestModuleV2n2.class,
					AutomaticPaymentsApiAutomaticPixNoLimitsTestModuleV2n2.class,
					AutomaticPaymentsApiAutomaticPixRevokedTestModuleV2n2.class,
					AutomaticPaymentsApiAutomaticPixFailedFirstPaymentTestModuleV2n2.class,
					AutomaticPaymentsApiAutomaticPixWrongCreditorTestModuleV2n2.class,
					AutomaticPaymentsApiAutomaticPixFirstPaymentInvalidCreditorTestModuleV2n2.class,
					AutomaticPaymentsApiAutomaticPixScheduledFirstPaymentTestModuleV2n2.class,
					AutomaticPaymentsApiAutomaticPixInvalidDatesSoonerTestModuleV2n2.class,
					AutomaticPaymentsApiAutomaticPixInvalidFirstPaymentLocalInstrumentTestModuleV2n2.class,
					AutomaticPaymentsApiAutomaticPixInvalidRecurringLocalInstrumentTestModuleV2n2.class,
					AutomaticPaymentsApiAutomaticPixInvalidDatesLaterTestModuleV2n2.class,
					AutomaticPaymentsApiAutomaticPixFixedAmountTestModuleV2n2.class,
					AutomaticPaymentsApiAutomaticPixMinimumVariableAmountTestModuleV2n2.class,
					AutomaticPaymentsApiAutomaticPixMaximumVariableAmountTestModuleV2n2.class,
					AutomaticPaymentsApiAutomaticPixReferenceStartDateTestModuleV2n2.class,
					AutomaticPaymentsApiAutomaticPixUnmatchingCreditorTestModuleV2n2.class,
					AutomaticPaymentsApiAutomaticPixSchedulingBeforeFirstPaymentTestModuleV2n2.class,
					AutomaticPaymentsApiAutomaticPixConsentEditionPermissiveTestModuleV2n2.class,
					AutomaticPaymentsApiAutomaticPixConsentEditionRestrictiveTestModuleV2n2.class,
					AutomaticPaymentsApiAutomaticPixConsentEditionAccountHolderTestModuleV2n2.class,
					AutomaticPaymentsApiAutomaticPixConsentEditionNegativeTestModuleV2n2.class,
					AutomaticPaymentsApiAutomaticPixUnmatchingLoggedUserTestModuleV2n2.class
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
