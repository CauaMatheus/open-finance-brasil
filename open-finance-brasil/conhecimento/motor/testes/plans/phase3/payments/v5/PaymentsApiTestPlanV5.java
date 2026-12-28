package net.openid.conformance.openbanking_brasil.plans.phase3.payments.v5;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.plans.PlanNames;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentApiNoDebtorProvidedTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsApiAccountTypeTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsApiCancTemporizationTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsApiConsentsRejectionReasonTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsApiContentTypeJwtRefreshTokenTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsApiE2EIDTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsApiINICPixResponseTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsApiIncorrectCPFProxyTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsApiInvalidTokenTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsApiMultipleConsentsConditionalTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsApiMultipleConsentsNoFundsConditionalTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsApiNegativeTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsApiPixSchedulingDatesUnhappyTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsApiPixSchedulingEndToEndUnhappyTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsApiPixSchedulingPatchDetentoraTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsApiPixSchedulingPatchIniciadoraTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsApiPixSchedulingPatchUnhappyV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsApiPixSchedulingSchdAcceptedTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsApiQRESGoodEmailProxyTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsApiQRESGoodPhoneNumberProxyTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsApiQRESMismatchedConsentPaymentTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsApiQRESMismatchedProxyTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsApiQRESWithTransactionIdentifierTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsApiQRESWrongAmountProxyTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsApiRealEmailInvalidCreditorProxyTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsApiRecurringPaymentsConsentLimitTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsApiRecurringPaymentsCustomCoreTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsApiRecurringPaymentsDailyCoreTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsApiRecurringPaymentsHigherQuantityTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsApiRecurringPaymentsInvalidE2EidStartDateTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsApiRecurringPaymentsLargeBatchTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsApiRecurringPaymentsLowerQuantityTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsApiRecurringPaymentsMonthlyCoreTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsApiRecurringPaymentsUnhappyDateAdjustmentTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsApiRecurringPaymentsWeeklyCoreTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsApiRecurringPaymentsWrongAmountTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsApiRecurringPaymentsWrongCustomQuantityTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsApiUnmatchingLoggedUserTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsApiWrongEmailAddressProxyTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsApiXFapiTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsConsentsApiDICTPixResponseTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsConsentsApiEnforceDICTTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsConsentsApiEnforceMANUTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsConsentsApiEnforceQRESTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsConsentsApiForceCheckBadSignatureTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsIdempotencyTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsConsentsApiMANUPixResponseTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsConsentsApiNegativeTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsConsentsApiPhoneNumberProxyTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsConsentsJsonAcceptHeaderJwtReturnedTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsConsentsReuseJtiTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsConsumedConsentsTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsNoFundsTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsPurposeValidationUnhappyPathTestModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PreFlightCertCheckPaymentsModuleV5;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.PaymentsApiTemporizationConditionalTestModuleV5;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;

import java.util.List;

@PublishTestPlan(
	testPlanName = "payments_test-plan_v5",
	profile = OBBProfile.OBB_PROFIlE_PHASE3,
	displayName = PlanNames.PAYMENTS_API_PHASE_3_V5_TEST_PLAN,
	summary = "Functional test for Open Finance Brasil payments API, including QR code and Pix Scheduling tests. " +
		"These tests are designed to validate the payment initiation of types MANU, DICT, INIC, QRES and QRDN ensuring " +
		"structural integrity and content validation. The tests are based on the Phase 3v5 Specifications.",
	specFamily = "Open Finance Brasil"
)
public class PaymentsApiTestPlanV5 implements TestPlan {

	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new ModuleListEntry(
				List.of(
					PreFlightCertCheckPaymentsModuleV5.class,
					PaymentApiNoDebtorProvidedTestModuleV5.class,
					PaymentsApiAccountTypeTestModuleV5.class,
					PaymentsApiConsentsRejectionReasonTestModuleV5.class,
					PaymentsApiContentTypeJwtRefreshTokenTestModuleV5.class,
					PaymentsApiE2EIDTestModuleV5.class,
					PaymentsApiIncorrectCPFProxyTestModuleV5.class,
					PaymentsApiINICPixResponseTestModuleV5.class,
					PaymentsApiInvalidTokenTestModuleV5.class,
					PaymentsApiNegativeTestModuleV5.class,
					PaymentsApiPixSchedulingDatesUnhappyTestModuleV5.class,
					PaymentsApiPixSchedulingEndToEndUnhappyTestModuleV5.class,
					PaymentsApiPixSchedulingPatchDetentoraTestModuleV5.class,
					PaymentsApiPixSchedulingPatchIniciadoraTestModuleV5.class,
					PaymentsApiPixSchedulingPatchUnhappyV5.class,
					PaymentsApiPixSchedulingSchdAcceptedTestModuleV5.class,
					PaymentsApiQRESGoodEmailProxyTestModuleV5.class,
					PaymentsApiQRESGoodPhoneNumberProxyTestModuleV5.class,
					PaymentsApiQRESMismatchedConsentPaymentTestModuleV5.class,
					PaymentsApiQRESMismatchedProxyTestModuleV5.class,
					PaymentsApiQRESWithTransactionIdentifierTestModuleV5.class,
					PaymentsApiQRESWrongAmountProxyTestModuleV5.class,
					PaymentsApiRealEmailInvalidCreditorProxyTestModuleV5.class,
					PaymentsApiWrongEmailAddressProxyTestModuleV5.class,
					PaymentsApiXFapiTestModuleV5.class,
					PaymentsConsentsApiDICTPixResponseTestModuleV5.class,
					PaymentsConsentsApiEnforceDICTTestModuleV5.class,
					PaymentsConsentsApiEnforceMANUTestModuleV5.class,
					PaymentsConsentsApiEnforceQRESTestModuleV5.class,
					PaymentsConsentsApiForceCheckBadSignatureTestModuleV5.class,
					PaymentsConsentsApiMANUPixResponseTestModuleV5.class,
					PaymentsConsentsApiNegativeTestModuleV5.class,
					PaymentsConsentsApiPhoneNumberProxyTestModuleV5.class,
					PaymentsConsentsJsonAcceptHeaderJwtReturnedTestModuleV5.class,
					PaymentsConsentsReuseJtiTestModuleV5.class,
					PaymentsConsumedConsentsTestModuleV5.class,
					PaymentsIdempotencyTestModuleV5.class,
					PaymentsNoFundsTestModuleV5.class,
					PaymentsApiMultipleConsentsConditionalTestModuleV5.class,
					PaymentsApiMultipleConsentsNoFundsConditionalTestModuleV5.class,
					PaymentsApiTemporizationConditionalTestModuleV5.class,
					PaymentsApiCancTemporizationTestModuleV5.class,
					PaymentsApiRecurringPaymentsConsentLimitTestModuleV5.class,
					PaymentsApiRecurringPaymentsCustomCoreTestModuleV5.class,
					PaymentsApiRecurringPaymentsDailyCoreTestModuleV5.class,
					PaymentsApiRecurringPaymentsHigherQuantityTestModuleV5.class,
					PaymentsApiRecurringPaymentsInvalidE2EidStartDateTestModuleV5.class,
					PaymentsApiRecurringPaymentsLargeBatchTestModuleV5.class,
					PaymentsApiRecurringPaymentsMonthlyCoreTestModuleV5.class,
					PaymentsApiRecurringPaymentsUnhappyDateAdjustmentTestModuleV5.class,
					PaymentsApiRecurringPaymentsWeeklyCoreTestModuleV5.class,
					PaymentsApiRecurringPaymentsWrongAmountTestModuleV5.class,
					PaymentsApiRecurringPaymentsLowerQuantityTestModuleV5.class,
					PaymentsApiRecurringPaymentsWrongCustomQuantityTestModuleV5.class,
					PaymentsApiUnmatchingLoggedUserTestModuleV5.class,
					PaymentsPurposeValidationUnhappyPathTestModuleV5.class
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
