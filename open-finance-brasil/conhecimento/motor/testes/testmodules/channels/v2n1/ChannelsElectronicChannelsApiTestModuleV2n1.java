package net.openid.conformance.openbanking_brasil.testmodules.channels.v2n1;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.AbstractNoAuthFunctionalTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.DoNotStopOnFailure;
import net.openid.conformance.openbanking_brasil.testmodules.support.LogOnlyFailure;
import net.openid.conformance.openbanking_brasil.testmodules.support.PrepareToGetProductsNChannelsApi;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.channels.v2n1.GetChannelsElectronicChannelsOASValidatorV2n1;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "channels-electronic-channels_api_structural_test-module_v2n1",
	displayName = "Validate structure of Channels Electronic Channels Api resources",
	summary = """
		- Make an unauthenticated request at the required Endpoint
		- Expect 200 - Validate Response
		""",
	profile = OBBProfile.OBB_PROFIlE_PHASE1_AND_PHASE4
)
public class ChannelsElectronicChannelsApiTestModuleV2n1 extends AbstractNoAuthFunctionalTestModule {

	@Override
	protected void runTests() {
		runInBlock("Validate Channels Electronic Channels response", () -> {
			callAndStopOnFailure(PrepareToGetProductsNChannelsApi.class);
			preCallResource();
			callAndContinueOnFailure(DoNotStopOnFailure.class, Condition.ConditionResult.FAILURE);
			callAndContinueOnFailure(LogOnlyFailure.class, Condition.ConditionResult.FAILURE);
			callAndContinueOnFailure(GetChannelsElectronicChannelsOASValidatorV2n1.class, Condition.ConditionResult.FAILURE);
		});
	}
}
