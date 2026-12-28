package net.openid.conformance.openbanking_brasil.plans.phase2.v2n;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.plans.PlanNames;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.testmodules.v1n1.CreditPortabilityApiAcceptedSettlementTestModuleV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.testmodules.v1n1.CreditPortabilityApiCancelledPortabilityTestModuleV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.testmodules.v1n1.CreditPortabilityApiContractTermTestModuleV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.testmodules.v1n1.CreditPortabilityApiCoreTestModuleV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.testmodules.v1n1.CreditPortabilityApiExpiredConsentTestModuleV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.testmodules.v1n1.CreditPortabilityApiInvalidConsentTestModuleV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.testmodules.v1n1.CreditPortabilityApiInvalidContractTermTestModuleV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.testmodules.v1n1.CreditPortabilityApiInvalidStatusTestModuleV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.testmodules.v1n1.CreditPortabilityApiInvalidTokenTestModuleV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.testmodules.v1n1.CreditPortabilityApiNegativeTestModuleV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.testmodules.v1n1.CreditPortabilityApiPortabilityIdempotencyTestModuleV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.testmodules.v1n1.CreditPortabilityApiPortabilityInvalidPaymentTestModuleV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.testmodules.v1n1.CreditPortabilityApiPortabilityPatchUnhappyTestModuleV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.testmodules.v1n1.CreditPortabilityApiPortabilityPaymentCoreTestModuleV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.testmodules.v1n1.CreditPortabilityApiPortabilityWithWarrantyTestModuleV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.testmodules.v1n1.CreditPortabilityApiRejectedPortabilityTestModuleV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.testmodules.v1n1.CreditPortabilityApiXFapiTestModuleV1n1;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;

import java.util.List;

@PublishTestPlan(
	testPlanName = "credit-portability_test-plan_v1-1",
	profile = OBBProfile.OBB_PROFIlE_CREDIT_PORTABILITY,
	displayName = PlanNames.CREDIT_PORTABILITY_V1_1,
	summary = PlanNames.CREDIT_PORTABILITY_V1_1,
	specFamily = "Open Finance Brasil"
)
public class CreditPortabilityApiTestPlanV1n1 implements TestPlan {
	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new ModuleListEntry(
				List.of(
					CreditPortabilityApiPortabilityPaymentCoreTestModuleV1n1.class,
					CreditPortabilityApiPortabilityWithWarrantyTestModuleV1n1.class,
					CreditPortabilityApiCoreTestModuleV1n1.class,
					CreditPortabilityApiContractTermTestModuleV1n1.class,
					CreditPortabilityApiInvalidStatusTestModuleV1n1.class,
					CreditPortabilityApiInvalidContractTermTestModuleV1n1.class,
					CreditPortabilityApiNegativeTestModuleV1n1.class,
					CreditPortabilityApiAcceptedSettlementTestModuleV1n1.class,
					CreditPortabilityApiRejectedPortabilityTestModuleV1n1.class,
					CreditPortabilityApiCancelledPortabilityTestModuleV1n1.class,
					CreditPortabilityApiXFapiTestModuleV1n1.class,
					CreditPortabilityApiExpiredConsentTestModuleV1n1.class,
					CreditPortabilityApiInvalidTokenTestModuleV1n1.class,
					CreditPortabilityApiInvalidConsentTestModuleV1n1.class,
					CreditPortabilityApiPortabilityIdempotencyTestModuleV1n1.class,
					CreditPortabilityApiPortabilityInvalidPaymentTestModuleV1n1.class,
					CreditPortabilityApiPortabilityPatchUnhappyTestModuleV1n1.class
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
