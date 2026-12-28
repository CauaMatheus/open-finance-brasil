package net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.openData;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.AbstractNoAuthAlphanumericCnpjTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetChannelsBankingAgentsEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetChannelsBranchesEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetChannelsElectronicChannelsEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetChannelsPhoneChannelsEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetChannelsSharedAutomatedTellerMachinesEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.channels.v2n1.GetChannelsBankingAgentsOASValidatorV2n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.channels.v2n1.GetChannelsBranchesOASValidatorV2n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.channels.v2n1.GetChannelsElectronicChannelsOASValidatorV2n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.channels.v2n1.GetChannelsPhoneChannelsOASValidatorV2n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.channels.v2n1.GetChannelsSharedAutomatedTellerMachinesOASValidatorV2n1;
import net.openid.conformance.testmodule.PublishTestModule;

import java.util.List;

@PublishTestModule(
	testName = "opendata-channels_api_alphanumeric_cnpj_test-module_v2-1",
	displayName = "opendata-channels_api_alphanumeric_cnpj_test-module_v2-1",
	summary =
			"""
		- Call GET /banking-agents without authentication
		- Expect status 200
		- Validate response — participant/cnpjNumber, bankingAgent/cnpjNumber, and contractor/cnpjNumber fields must return alphanumeric CNPJs
		- Call GET /branches without authentication
		- Expect status 200
		- Validate response — cnpjNumber field must return an alphanumeric CNPJ
		- Call GET /electronic-channels without authentication
		- Expect status 200
		- Validate response — cnpjNumber field must return an alphanumeric CNPJ
		- Call GET /phone-channels without authentication
		- Expect status 200
		- Validate response — cnpjNumber field must return an alphanumeric CNPJ
		- Call GET /shared-automated-teller-machines without authentication
		- Expect status 200
		- Validate response — cnpjNumber field must return an alphanumeric CNPJ
		""",
	profile = OBBProfile.OBB_PROFILE_ALPHANUMERIC_CNPJ

)
public class OpenDataChannelsAlphanumericTestModuleV2n1 extends AbstractNoAuthAlphanumericCnpjTestModule {
	@Override
	protected void runTests() {
		runInBlock("Validate Channels Banking Agents response", () -> callResourceEndpointAndValidateCnpj(
			GetChannelsBankingAgentsEndpoint.class,
			GetChannelsBankingAgentsOASValidatorV2n1.class,
			List.of(
				"$.data[0].participant.cnpjNumber",
				"$.data[0].bankingAgents[*].identification.cnpjNumber",
				"$.data[0].bankingAgents[*].contractors[*].cnpjNumber"
			)
		));
		runInBlock("Validate Channels Branches response", () -> callResourceEndpointAndValidateCnpj(GetChannelsBranchesEndpoint.class, GetChannelsBranchesOASValidatorV2n1.class, List.of("$.data[0].participant.cnpjNumber")));
		runInBlock("Validate Channels Electronic Channels response", () -> callResourceEndpointAndValidateCnpj(GetChannelsElectronicChannelsEndpoint.class, GetChannelsElectronicChannelsOASValidatorV2n1.class, List.of("$.data[0].participant.cnpjNumber")));
		runInBlock("Validate Channels Phone Channels response", () -> callResourceEndpointAndValidateCnpj(GetChannelsPhoneChannelsEndpoint.class, GetChannelsPhoneChannelsOASValidatorV2n1.class, List.of("$.data[0].participant.cnpjNumber")));
		runInBlock("Validate Channels Shared Automated Teller Machines response", () -> callResourceEndpointAndValidateCnpj(GetChannelsSharedAutomatedTellerMachinesEndpoint.class, GetChannelsSharedAutomatedTellerMachinesOASValidatorV2n1.class, List.of("$.data[0].participant.cnpjNumber")));
	}
}
