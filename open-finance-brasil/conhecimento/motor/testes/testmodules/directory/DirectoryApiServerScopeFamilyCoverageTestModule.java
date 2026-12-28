package net.openid.conformance.openbanking_brasil.testmodules.directory;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.EnsureScopesCorrespondToApiFamilyTypes;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;
import net.openid.conformance.variant.VariantParameters;

@PublishTestModule(
	testName = "directory_api_server-scope-family-coverage_test-module",
	displayName = "Directory Registration Server Check - Scope to API Family Coverage - FVP",
	summary = """
		Certify that there is a match between the scopes supported from the server configuration and the API Family Types published

		- Obtain the Authorisation Server from the Directory participants endpoint
		- List all scopes supported from the well-known
		- List all API Family Types published by the Authorisation Server
		- For each scope supported, excluding openid and the mandatory scopes, verify that the corresponding API Family Type is published by the Authorisation Server
		- Validate every scope and report all failures together, each error naming the scope and the missing API family type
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
public class DirectoryApiServerScopeFamilyCoverageTestModule extends AbstractDirectoryApiServerTestModule {

	@Override
	protected String validationBlockTitle() {
		return "Validate Scopes Supported Correspond to the API Family Types Published";
	}

	@Override
	protected Class<? extends Condition> validationCondition() {
		return EnsureScopesCorrespondToApiFamilyTypes.class;
	}
}
