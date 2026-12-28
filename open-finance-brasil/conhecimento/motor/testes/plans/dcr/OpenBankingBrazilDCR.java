package net.openid.conformance.openbanking_brasil.plans.dcr;


import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.plans.PlanNames;
import net.openid.conformance.openbanking_brasil.testmodules.dcr.DCRWithAllScopesNoUnregistrationTestModule;
import net.openid.conformance.plan.PublishTestPlan;
import net.openid.conformance.plan.TestPlan;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;

import java.util.List;

@PublishTestPlan(
	testPlanName = "dcr-no-delete_test-plan",
	profile = OBBProfile.OBB_PROFILE_DCR,
	displayName = PlanNames.OBB_DCR,
	summary = "Tests for client registration via Dynamic Client Registration without unregistering the client after the test. " +
		"These tests are designed to help users execute the Conformance Suite locally against different Authorization Servers. " +
		"So, they can do a DCR using the C.S. and then do functional tests with the client_id created.",
	specFamily = "Open Finance Brasil"
)
public class OpenBankingBrazilDCR implements TestPlan {
	@Override
	public List<ModuleListEntry> testModulesWithVariants() {
		return List.of(
			new ModuleListEntry(
				List.of(
					DCRWithAllScopesNoUnregistrationTestModule.class
				),
				List.of(
					new Variant(FAPI1FinalOPProfile.class, "openbanking_brazil"),
					new Variant(FAPIResponseMode.class, FAPIResponseMode.PLAIN_RESPONSE.toString()),
					new TestPlan.Variant(ClientAuthType.class, ClientAuthType.PRIVATE_KEY_JWT.toString()),
					new TestPlan.Variant(FAPIAuthRequestMethod.class, FAPIAuthRequestMethod.PUSHED.toString())
				)
			)
		);
	}
}
