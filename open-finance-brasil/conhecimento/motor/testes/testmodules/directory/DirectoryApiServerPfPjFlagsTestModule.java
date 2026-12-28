package net.openid.conformance.openbanking_brasil.testmodules.directory;

import com.google.common.base.Strings;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.ciba.GetDeclaredProductTypesFromDirectory;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.EnsureAccountFlagsMatchRegisteredCustomerDataFamilies;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetRegisteredCustomerDataFamilies;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;
import net.openid.conformance.variant.VariantParameters;

@PublishTestModule(
	testName = "directory_api_server-pf-pj-flags_test-module",
	displayName = "Directory Registration Server Check - PF and PJ Account Flags - FVP",
	summary = """
		Certify that the PF and PJ account flags declared in the Directory are coherent with the customer data the Authorisation Server offers

		- Obtain the Authorisation Server from the Directory participants endpoint
		- Read the Suporta Contas PF and Suporta Contas PJ flags from the Authorisation Server Flags object
		- Skip this test when the Authorisation Server registers neither customers-personal nor customers-business
		- Fail when customers-business is registered and Suporta Contas PJ is not declared
		- Fail when customers-personal is registered and Suporta Contas PF is not declared
		- Fail when only customers-personal is registered and Suporta Contas PJ is declared
		- Fail when only customers-business is registered and Suporta Contas PF is declared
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
public class DirectoryApiServerPfPjFlagsTestModule extends AbstractDirectoryApiServerTestModule {

	@Override
	protected void runSetup() {
		super.runSetup();
		runInBlock("Read the PF and PJ Account Flags", () ->
			callAndStopOnFailure(GetDeclaredProductTypesFromDirectory.class));
		runInBlock("Extract the Customer Data Families Registered", () ->
			callAndStopOnFailure(GetRegisteredCustomerDataFamilies.class));

		if (Strings.isNullOrEmpty(env.getString(GetRegisteredCustomerDataFamilies.ENV_KEY))) {
			fireTestSkipped("The Authorisation Server registers neither customers-personal nor customers-business, "
				+ "so there is no customer data to check the PF and PJ account flags against");
		}
	}

	@Override
	protected String validationBlockTitle() {
		return "Validate the PF and PJ Account Flags Match the Customer Data Families Registered";
	}

	@Override
	protected Class<? extends Condition> validationCondition() {
		return EnsureAccountFlagsMatchRegisteredCustomerDataFamilies.class;
	}
}
