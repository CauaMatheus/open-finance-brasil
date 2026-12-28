package net.openid.conformance.openbanking_brasil.testmodules.directory;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.EnsureMandatoryScopesArePresent;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetOrganisationDomainRolesFromDirectory;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;
import net.openid.conformance.variant.VariantParameters;

@PublishTestModule(
	testName = "directory_api_server-mandatory-scopes_test-module",
	displayName = "Directory Registration Server Check - Mandatory Scopes - FVP",
	summary = """
		Certify that an organisation with the DADOS role declares the mandatory scopes

		- Obtain the organisation Domain ROLEs from the Directory
		- List all scopes supported from the well-known
		- If the organisation holds the DADOS role, verify that all mandatory scopes are present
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
public class DirectoryApiServerMandatoryScopesTestModule extends AbstractDirectoryApiServerTestModule {

	@Override
	protected void runSetup() {
		runInBlock("Extracted Organisation Domain ROLEs", () ->
			callAndStopOnFailure(GetOrganisationDomainRolesFromDirectory.class));
	}

	@Override
	protected String validationBlockTitle() {
		return "Validate Mandatory Scopes Are Declared in the Well-Known";
	}

	@Override
	protected Class<? extends Condition> validationCondition() {
		return EnsureMandatoryScopesArePresent.class;
	}
}
