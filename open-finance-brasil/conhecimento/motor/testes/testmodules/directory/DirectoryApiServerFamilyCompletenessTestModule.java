package net.openid.conformance.openbanking_brasil.testmodules.directory;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.ValidateAuthServerApiFamilyCompleteness;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;
import net.openid.conformance.variant.VariantParameters;

@PublishTestModule(
	testName = "directory_api_server-family-completeness_test-module",
	displayName = "Directory Registration Server Check - API Family Completeness - FVP",
	summary = """
		Certify that the required endpoints of the API family have been registered

		- Obtain the Authorisation Server from the Directory participants endpoint
		- Sweep every ApiResource registered for the Authorisation Server in the directory participants data
		- For each ApiResource with a certification URI, excluding Phase 1 open data families, check that the FamilyComplete flag is not set to False
		- For the accounts API family, do not blanket-skip: if FamilyComplete is False, confirm via the accounts swagger that the only missing endpoint is /accounts/{accountId}/reserved-balances, an optional endpoint for institutions that do not offer reserved balances (caixinhas), and fail if anything else is missing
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
public class DirectoryApiServerFamilyCompletenessTestModule extends AbstractDirectoryApiServerTestModule {

	@Override
	protected String validationBlockTitle() {
		return "Validate Authorisation Server API Family Completeness";
	}

	@Override
	protected Class<? extends Condition> validationCondition() {
		return ValidateAuthServerApiFamilyCompleteness.class;
	}
}
