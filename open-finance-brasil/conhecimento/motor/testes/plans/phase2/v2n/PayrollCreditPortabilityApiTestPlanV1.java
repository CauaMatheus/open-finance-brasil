package net.openid.conformance.openbanking_brasil.plans.phase2.v2n;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.plans.PlanNames;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.testmodules.v1.PayrollCreditPortabilityApiContractInvalidStatusTestModuleV1;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.testmodules.v1.PayrollCreditPortabilityApiContractNoSignTestModuleV1;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.testmodules.v1.PayrollCreditPortabilityApiCreditorRejectedPaymentErrorTestModuleV1;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.testmodules.v1.PayrollCreditPortabilityApiCreditorRejectedPaymentNoFoundTestModuleV1;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.testmodules.v1.PayrollCreditPortabilityApiCreditorRejectedPortabilityTestModuleV1;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.testmodules.v1.PayrollCreditPortabilityApiExpiredConsentTestModuleV1;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.testmodules.v1.PayrollCreditPortabilityApiInvalidConsentTestModuleV1;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.testmodules.v1.PayrollCreditPortabilityApiInvalidContractTermTestModuleV1;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.testmodules.v1.PayrollCreditPortabilityApiInvalidTokenTestModuleV1;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.testmodules.v1.PayrollCreditPortabilityApiPaymentIssueCompletedTestModuleV1;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.testmodules.v1.PayrollCreditPortabilityApiPortabilityCompletedTestModuleV1;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.testmodules.v1.PayrollCreditPortabilityApiPortabilityIdempotencyTestModuleV1;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.testmodules.v1.PayrollCreditPortabilityApiProposerRejectedDischargedTestModuleV1;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.testmodules.v1.PayrollCreditPortabilityApiProposerRejectedTestModuleV1;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.testmodules.v1.PayrollCreditPortabilityApiUserAcceptedCounterofferTestModuleV1;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.testmodules.v1.PayrollCreditPortabilityApiUserCancelledCounterofferProgressTestModuleV1;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.testmodules.v1.PayrollCreditPortabilityApiUserCancelledCounterofferTestModuleV1;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.testmodules.v1.PayrollCreditPortabilityApiUserCancelledPortabilityTestModuleV1;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.testmodules.v1.PayrollCreditPortabilityApiUserCancelledSettlementCompletedTestModuleV1;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.testmodules.v1.PayrollCreditPortabilityApiUserCreatePortabilityTestModuleV1;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.testmodules.v1.PayrollCreditPortabilityApiXFapiTestModuleV1;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;

import java.util.List;

@PublishTestPlan(
	testPlanName = "payroll-credit-portability_test-plan_v1",
	profile = OBBProfile.OBB_PROFIlE_CREDIT_PORTABILITY,
	displayName = PlanNames.PAYROLL_CREDIT_PORTABILITY_V1,
	summary = PlanNames.PAYROLL_CREDIT_PORTABILITY_V1,
	specFamily = "Open Finance Brasil"
)
public class PayrollCreditPortabilityApiTestPlanV1 implements TestPlan {
	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new ModuleListEntry(
				List.of(
					PayrollCreditPortabilityApiContractInvalidStatusTestModuleV1.class,
					PayrollCreditPortabilityApiInvalidContractTermTestModuleV1.class,
					PayrollCreditPortabilityApiContractNoSignTestModuleV1.class,
					PayrollCreditPortabilityApiUserCreatePortabilityTestModuleV1.class,
					PayrollCreditPortabilityApiXFapiTestModuleV1.class,
					PayrollCreditPortabilityApiExpiredConsentTestModuleV1.class,
					PayrollCreditPortabilityApiInvalidTokenTestModuleV1.class,
					PayrollCreditPortabilityApiPortabilityIdempotencyTestModuleV1.class,
					PayrollCreditPortabilityApiCreditorRejectedPortabilityTestModuleV1.class,
					PayrollCreditPortabilityApiUserCancelledPortabilityTestModuleV1.class,
					PayrollCreditPortabilityApiUserCancelledCounterofferTestModuleV1.class,
					PayrollCreditPortabilityApiUserCancelledCounterofferProgressTestModuleV1.class,
					PayrollCreditPortabilityApiUserAcceptedCounterofferTestModuleV1.class,
					PayrollCreditPortabilityApiUserCancelledSettlementCompletedTestModuleV1.class,
					PayrollCreditPortabilityApiCreditorRejectedPaymentNoFoundTestModuleV1.class,
					PayrollCreditPortabilityApiCreditorRejectedPaymentErrorTestModuleV1.class,
					PayrollCreditPortabilityApiProposerRejectedDischargedTestModuleV1.class,
					PayrollCreditPortabilityApiProposerRejectedTestModuleV1.class,
					PayrollCreditPortabilityApiPaymentIssueCompletedTestModuleV1.class,
					PayrollCreditPortabilityApiInvalidConsentTestModuleV1.class,
					PayrollCreditPortabilityApiPortabilityCompletedTestModuleV1.class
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
