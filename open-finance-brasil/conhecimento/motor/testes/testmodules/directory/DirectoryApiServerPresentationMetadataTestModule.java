package net.openid.conformance.openbanking_brasil.testmodules.directory;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.ValidateAuthServerLogo;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;
import net.openid.conformance.variant.VariantParameters;

@PublishTestModule(
	testName = "directory_api_server-presentation-metadata_test-module",
	displayName = "Directory Registration Server Check - Presentation Metadata - FVP",
	summary = """
		Certify that the Server has been registered with valid metadata

		- Obtain the Authorisation Server from the Directory participants endpoint
		- Call the registered CustomerFriendlyLogoUri
		- Validate the logo in accordance with the UX Guidelines
		""",
	profile = OBBProfile.OBB_PROFIlE_PHASE1_AND_PHASE4,
	configurationFields = {
		"server.authorisationServerId",
		"resource.brazilOrganizationId"
	}
)
@VariantParameters({
	FAPI1FinalOPProfile.class,
	FAPIResponseMode.class,
	ClientAuthType.class,
	FAPIAuthRequestMethod.class
})
public class DirectoryApiServerPresentationMetadataTestModule extends AbstractDirectoryApiServerTestModule {

	@Override
	protected String validationBlockTitle() {
		return "Validate Authorisation Server Presentation Metadata";
	}

	@Override
	protected Class<? extends Condition> validationCondition() {
		return ValidateAuthServerLogo.class;
	}
}
