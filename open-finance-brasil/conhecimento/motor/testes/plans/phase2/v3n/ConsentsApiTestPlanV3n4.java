package net.openid.conformance.openbanking_brasil.plans.phase2.v3n;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.plans.PlanNames;
import net.openid.conformance.openbanking_brasil.testmodules.v3.PreFlightCheckV3Module;
import net.openid.conformance.openbanking_brasil.testmodules.v3n.v3n4.ConsentApiBadConsentsTestModuleV3n4;
import net.openid.conformance.openbanking_brasil.testmodules.v3n.v3n4.ConsentApiExtensionConsentRejectedTestModuleV3n4;
import net.openid.conformance.openbanking_brasil.testmodules.v3n.v3n4.ConsentApiExtensionInvalidLoggedUserTestModuleV3n4;
import net.openid.conformance.openbanking_brasil.testmodules.v3n.v3n4.ConsentApiExtensionInvalidStatusTestModuleV3n4;
import net.openid.conformance.openbanking_brasil.testmodules.v3n.v3n4.ConsentApiExtensionMultipleCondTestModuleV3n4;
import net.openid.conformance.openbanking_brasil.testmodules.v3n.v3n4.ConsentApiExtensionMultipleTestModuleV3n4;
import net.openid.conformance.openbanking_brasil.testmodules.v3n.v3n4.ConsentApiExtensionNegativeTestModuleV3n4;
import net.openid.conformance.openbanking_brasil.testmodules.v3n.v3n4.ConsentApiExtensionNoHeaderV3n4;
import net.openid.conformance.openbanking_brasil.testmodules.v3n.v3n4.ConsentApiExtensionPastExpirationDateTestModuleV3n4;
import net.openid.conformance.openbanking_brasil.testmodules.v3n.v3n4.ConsentApiExtensionTestModuleV3n4;
import net.openid.conformance.openbanking_brasil.testmodules.v3n.v3n4.ConsentApiNegativeTestsV3n4;
import net.openid.conformance.openbanking_brasil.testmodules.v3n.v3n4.ConsentApiTestModuleV3n4;
import net.openid.conformance.openbanking_brasil.testmodules.v3n.v3n4.ConsentsApiConsentExpiredTestModuleV3n4;
import net.openid.conformance.openbanking_brasil.testmodules.v3n.v3n4.ConsentsApiCrossClientTestModuleV3n4;
import net.openid.conformance.openbanking_brasil.testmodules.v3n.v3n4.ConsentsApiDeleteTestModuleV3n4;
import net.openid.conformance.openbanking_brasil.testmodules.v3n.v3n4.ConsentsApiOperationalLimitsTestModuleV3n4;
import net.openid.conformance.openbanking_brasil.testmodules.v3n.v3n4.ConsentsApiOptimisedJourneyNotOfferedTestModuleV3n4;
import net.openid.conformance.openbanking_brasil.testmodules.v3n.v3n4.ConsentsApiPermissionGroupsTestModuleV3n4;
import net.openid.conformance.openbanking_brasil.testmodules.v3n.v3n4.ConsentsApiRevokedAspspTestModuleV3n4;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;

import java.util.List;

@PublishTestPlan(
	testPlanName = "consents_test-plan_v3-4-0",
	profile = OBBProfile.OBB_PROFIlE_PHASE2_VERSION3,
	displayName = PlanNames.CONSENTS_API_NAME_V3_4,
	summary = PlanNames.CONSENTS_API_NAME_V3_4,
	specFamily = "Open Finance Brasil"
)

public class ConsentsApiTestPlanV3n4 implements TestPlan{



	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new ModuleListEntry(
				List.of(
					PreFlightCheckV3Module.class,
					ConsentApiTestModuleV3n4.class,
					ConsentsApiCrossClientTestModuleV3n4.class,
					ConsentsApiDeleteTestModuleV3n4.class,
					ConsentsApiRevokedAspspTestModuleV3n4.class,
					ConsentApiExtensionConsentRejectedTestModuleV3n4.class,
					ConsentApiExtensionInvalidLoggedUserTestModuleV3n4.class,
					ConsentApiExtensionInvalidStatusTestModuleV3n4.class,
					ConsentApiExtensionMultipleCondTestModuleV3n4.class,
					ConsentApiExtensionNoHeaderV3n4.class,
					ConsentApiExtensionPastExpirationDateTestModuleV3n4.class,
					ConsentApiExtensionTestModuleV3n4.class,
					ConsentApiExtensionMultipleTestModuleV3n4.class,
					ConsentApiExtensionNegativeTestModuleV3n4.class,
					ConsentApiNegativeTestsV3n4.class,
					ConsentsApiPermissionGroupsTestModuleV3n4.class,
					ConsentsApiOperationalLimitsTestModuleV3n4.class,
					ConsentsApiConsentExpiredTestModuleV3n4.class,
					ConsentApiBadConsentsTestModuleV3n4.class,
					ConsentsApiOptimisedJourneyNotOfferedTestModuleV3n4.class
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









