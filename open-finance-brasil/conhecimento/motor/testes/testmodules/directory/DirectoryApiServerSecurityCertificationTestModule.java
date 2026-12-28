package net.openid.conformance.openbanking_brasil.testmodules.directory;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.ValidateAuthServerCertifications;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;
import net.openid.conformance.variant.VariantParameters;

@PublishTestModule(
	testName = "directory_api_server-security-certification_test-module",
	displayName = "Directory Registration Server Check - Security Certification - FVP",
	summary = """
		Certify that the Security Certification has been correctly added into the Authorisation Server

		- Obtain the Authorisation Server from the Directory participants endpoint
		- Obtain all valid Security Certifications published for the tested Authorisation Server
		- Expect at least one active Security Certification within the validity window
		- Validate that the required security certification BR-OF Adv. OP w/ Private Key, PAR (FAPI-BR v2) is present among the active certifications
		- Validate that the Certification URI value has the structure (https://openid.net/(.\\*)/uploads/)(`<year>`)/(`<month>`)(.\\*).zip in accordance with the certification start date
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
public class DirectoryApiServerSecurityCertificationTestModule extends AbstractDirectoryApiServerTestModule {

	@Override
	protected String validationBlockTitle() {
		return "Validate Authorisation Server Security Certification";
	}

	@Override
	protected Class<? extends Condition> validationCondition() {
		return ValidateAuthServerCertifications.class;
	}
}
