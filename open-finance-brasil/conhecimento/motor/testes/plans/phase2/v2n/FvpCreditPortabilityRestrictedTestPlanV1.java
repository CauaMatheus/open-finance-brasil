package net.openid.conformance.openbanking_brasil.plans.phase2.v2n;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.plans.PlanNames;
import net.openid.conformance.openbanking_brasil.plans.yacs.RunMetadataConfigurationFields;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.fvp.restricted.v1n1.CreditPortabilityApiAcceptedSettlement1Of3TestModuleV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.fvp.restricted.v1n1.CreditPortabilityApiAcceptedSettlement2Of3TestModuleV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.fvp.restricted.v1n1.CreditPortabilityApiAcceptedSettlement3Of3TestModuleV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.fvp.restricted.v1n1.CreditPortabilityWithWarrantyApiAcceptedSettlement1Of3TestModuleV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.fvp.restricted.v1n1.CreditPortabilityWithWarrantyApiAcceptedSettlement2Of3TestModuleV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.fvp.restricted.v1n1.CreditPortabilityWithWarrantyApiAcceptedSettlement3Of3TestModuleV1n1;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;

import java.util.List;

@PublishTestPlan(
	testPlanName = "fvp-credit-portability_restricted_test-plan-v1-1",
	profile = OBBProfile.OBB_PROFILE_PROD_RESTRICTED_FVP,
	displayName = PlanNames.FVP_CREDIT_PORTABILITY_SCHEDULING_V1_1,
	summary = PlanNames.FVP_CREDIT_PORTABILITY_SCHEDULING_V1_1,
	specFamily = "Open Finance Brasil",
	configurationFields = {
		RunMetadataConfigurationFields.TYPE,
		RunMetadataConfigurationFields.CYCLE,
		RunMetadataConfigurationFields.SD_TICKET
	}
)
public class FvpCreditPortabilityRestrictedTestPlanV1 implements TestPlan {
	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new ModuleListEntry(
				List.of(
					CreditPortabilityApiAcceptedSettlement1Of3TestModuleV1n1.class,
					CreditPortabilityApiAcceptedSettlement2Of3TestModuleV1n1.class,
					CreditPortabilityApiAcceptedSettlement3Of3TestModuleV1n1.class,
					CreditPortabilityWithWarrantyApiAcceptedSettlement1Of3TestModuleV1n1.class,
					CreditPortabilityWithWarrantyApiAcceptedSettlement2Of3TestModuleV1n1.class,
					CreditPortabilityWithWarrantyApiAcceptedSettlement3Of3TestModuleV1n1.class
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
