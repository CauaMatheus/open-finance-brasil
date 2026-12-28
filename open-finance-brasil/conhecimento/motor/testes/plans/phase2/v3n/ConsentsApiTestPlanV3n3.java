package net.openid.conformance.openbanking_brasil.plans.phase2.v3n;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.plans.PlanNames;
import net.openid.conformance.openbanking_brasil.testmodules.v2.consents.simplifiedConsents.v3n3.ConsentApiExtensionConsentRejectedTestModuleV3n3;
import net.openid.conformance.openbanking_brasil.testmodules.v2.consents.simplifiedConsents.v3n3.ConsentApiExtensionInvalidLoggedUserTestModuleV3n3;
import net.openid.conformance.openbanking_brasil.testmodules.v2.consents.simplifiedConsents.v3n3.ConsentApiExtensionInvalidStatusTestModuleV3n3;
import net.openid.conformance.openbanking_brasil.testmodules.v2.consents.simplifiedConsents.v3n3.ConsentApiExtensionMultipleCondTestModuleV3n3;
import net.openid.conformance.openbanking_brasil.testmodules.v2.consents.simplifiedConsents.v3n3.ConsentApiExtensionMultipleTestModuleV3n3;
import net.openid.conformance.openbanking_brasil.testmodules.v2.consents.simplifiedConsents.v3n3.ConsentApiExtensionNegativeTestModuleV3n3;
import net.openid.conformance.openbanking_brasil.testmodules.v2.consents.simplifiedConsents.v3n3.ConsentApiExtensionNoHeaderV3n3;
import net.openid.conformance.openbanking_brasil.testmodules.v2.consents.simplifiedConsents.v3n3.ConsentApiExtensionPastExpirationDateTestModuleV3n3;
import net.openid.conformance.openbanking_brasil.testmodules.v2.consents.simplifiedConsents.v3n3.ConsentApiExtensionTestModuleV3n3;
import net.openid.conformance.openbanking_brasil.testmodules.v3.PreFlightCheckV3Module;
import net.openid.conformance.openbanking_brasil.testmodules.v3n.v3n3.ConsentApiBadConsentsTestModuleV3n3;
import net.openid.conformance.openbanking_brasil.testmodules.v3n.v3n3.ConsentApiNegativeTestsV3n3;
import net.openid.conformance.openbanking_brasil.testmodules.v3n.v3n3.ConsentApiTestModuleV3n3;
import net.openid.conformance.openbanking_brasil.testmodules.v3n.v3n3.ConsentsApiConsentExpiredTestModuleV3n3;
import net.openid.conformance.openbanking_brasil.testmodules.v3n.v3n3.ConsentsApiCrossClientTestModuleV3n3;
import net.openid.conformance.openbanking_brasil.testmodules.v3n.v3n3.ConsentsApiDeleteTestModuleV3n3;
import net.openid.conformance.openbanking_brasil.testmodules.v3n.v3n3.ConsentsApiOperationalLimitsTestModuleV3n3;
import net.openid.conformance.openbanking_brasil.testmodules.v3n.v3n3.ConsentsApiPermissionGroupsTestModuleV3n3;
import net.openid.conformance.openbanking_brasil.testmodules.v3n.v3n3.ConsentsApiRevokedAspspTestModuleV3n3;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;

import java.util.List;

@PublishTestPlan(
	testPlanName = "consents_test-plan_v3-3-1",
	profile = OBBProfile.OBB_PROFIlE_PHASE2_VERSION3,
	displayName = PlanNames.CONSENTS_API_NAME_V3_3,
	summary = PlanNames.CONSENTS_API_NAME_V3_3,
	specFamily = "Open Finance Brasil"
)

public class ConsentsApiTestPlanV3n3 implements TestPlan{

	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new ModuleListEntry(
				List.of(
					PreFlightCheckV3Module.class,
					ConsentApiTestModuleV3n3.class,
					ConsentsApiCrossClientTestModuleV3n3.class,
					ConsentsApiDeleteTestModuleV3n3.class,
					ConsentsApiRevokedAspspTestModuleV3n3.class,
					ConsentApiExtensionConsentRejectedTestModuleV3n3.class,
					ConsentApiExtensionInvalidLoggedUserTestModuleV3n3.class,
					ConsentApiExtensionInvalidStatusTestModuleV3n3.class,
					ConsentApiExtensionMultipleCondTestModuleV3n3.class,
					ConsentApiExtensionNoHeaderV3n3.class,
					ConsentApiExtensionPastExpirationDateTestModuleV3n3.class,
					ConsentApiExtensionTestModuleV3n3.class,
					ConsentApiExtensionMultipleTestModuleV3n3.class,
					ConsentApiExtensionNegativeTestModuleV3n3.class,
					ConsentApiNegativeTestsV3n3.class,
					ConsentsApiPermissionGroupsTestModuleV3n3.class,
					ConsentsApiOperationalLimitsTestModuleV3n3.class,
					ConsentsApiConsentExpiredTestModuleV3n3.class,
					ConsentApiBadConsentsTestModuleV3n3.class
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









