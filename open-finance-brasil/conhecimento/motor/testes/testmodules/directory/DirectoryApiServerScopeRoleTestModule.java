package net.openid.conformance.openbanking_brasil.testmodules.directory;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.EnsureScopesCorrespondToTheOrganisationRoles;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;
import net.openid.conformance.variant.VariantParameters;

@PublishTestModule(
	testName = "directory_api_server-scope-role_test-module",
	displayName = "Directory Registration Server Check - Scope to Domain ROLE - FVP",
	summary = """
		Certify that the correct Domain ROLEs are created, according to the scopes supported

		- List all scopes supported from the well-known
		- Look for the corresponding Domain ROLEs into the Directory
		- For each scope supported, verify that the organisation holds the required Domain ROLE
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
public class DirectoryApiServerScopeRoleTestModule extends AbstractDirectoryApiServerTestModule {

	@Override
	protected void runSetup() {
	}

	@Override
	protected String validationBlockTitle() {
		return "Validate Domain ROLEs are According to the Scopes Supported";
	}

	@Override
	protected Class<? extends Condition> validationCondition() {
		return EnsureScopesCorrespondToTheOrganisationRoles.class;
	}
}
