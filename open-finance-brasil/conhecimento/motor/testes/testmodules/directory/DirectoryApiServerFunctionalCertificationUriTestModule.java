package net.openid.conformance.openbanking_brasil.testmodules.directory;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.ValidateAuthServerApiResourceCertificationUris;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;
import net.openid.conformance.variant.VariantParameters;

@PublishTestModule(
	testName = "directory_api_server-functional-certification-uri_test-module",
	displayName = "Directory Registration Server Check - Functional Certification URI - FVP",
	summary = """
		Certify that the Functional Certification has been correctly registered in the Functional APIs

		- Obtain the Authorisation Server from the Directory participants endpoint
		- Sweep every ApiResource registered for the Authorisation Server in the directory participants data
		- For each ApiResource with a certification URI, excluding Phase 1 open data families, validate that the URI matches the functional submissions structure for that family and the major version declared, in accordance with the certification start date
		- URI structure: (https://github.com/OpenBanking-Brasil/conformance/)(blob|raw)(/main/submissions/functional/)(`<api>`/)(`<major>`.\\d.\\d)(.\\*)(`<month>`)-(`<year>`)((.zip)|(.json))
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
public class DirectoryApiServerFunctionalCertificationUriTestModule extends AbstractDirectoryApiServerTestModule {

	@Override
	protected String validationBlockTitle() {
		return "Validate Authorisation Server Functional Certification URIs";
	}

	@Override
	protected Class<? extends Condition> validationCondition() {
		return ValidateAuthServerApiResourceCertificationUris.class;
	}
}
