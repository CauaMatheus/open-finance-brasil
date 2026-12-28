package net.openid.conformance.openbanking_brasil.testmodules.directory;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.EnsureApiFamilyTypesCorrespondToScopes;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;
import net.openid.conformance.variant.VariantParameters;

@PublishTestModule(
	testName = "directory_api_server-family-scope-coverage_test-module",
	displayName = "Directory Registration Server Check - API Family to Scope Coverage - FVP",
	summary = """
		Certify that there is a match between the scopes supported from the server configuration and the API Family Types published

		- Obtain the Authorisation Server from the Directory participants endpoint
		- List all API Family Types published by the Authorisation Server
		- List all scopes supported from the well-known
		- For each API Family Type published, verify that the corresponding scope is supported in the well-known
		- Validate every family and report all failures together, each error naming the family and the missing scope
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
public class DirectoryApiServerFamilyScopeCoverageTestModule extends AbstractDirectoryApiServerTestModule {

	@Override
	protected String validationBlockTitle() {
		return "Validate API Family Types Published Correspond to the Scopes Supported";
	}

	@Override
	protected Class<? extends Condition> validationCondition() {
		return EnsureApiFamilyTypesCorrespondToScopes.class;
	}
}
