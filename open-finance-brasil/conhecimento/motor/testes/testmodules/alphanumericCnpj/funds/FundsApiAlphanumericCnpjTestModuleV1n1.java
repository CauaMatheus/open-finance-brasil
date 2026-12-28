package net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.funds;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.AbstractInvestmentsAlphanumericCnpjTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.ExtractAllSpecifiedApiIds;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetInvestmentsV1FromAuthServer;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.funds.v1n1.GetFundsIdentificationV1n1OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.funds.v1n1.GetFundsListV1n1OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.phase4.prepareUrlForFetchingInvestmentsConditions.PrepareUrlForFetchingInvestment;
import net.openid.conformance.openbanking_brasil.testmodules.support.phase4.prepareUrlForFetchingInvestmentsConditions.PrepareUrlForFetchingInvestmentsRoot;
import net.openid.conformance.openbanking_brasil.testmodules.support.phase4.setInvestmentApi.SetInvestmentApiToFunds;
import net.openid.conformance.testmodule.OIDFJSON;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

import java.util.List;

@PublishTestModule(
	testName = "funds_api_alphanumeric_cnpj_test-module_v1-1",
	displayName = "funds_api_alphanumeric_cnpj_test-module_v1-1",
	summary = """
		Using a Software Statement from Open Finance Brasil - CNPJ Test org, register a new client on the target authorization server and perform an authorization flow. Note that this test overrides the 'alias' value in the configuration, so you may see your test being interrupted if other users are testing.

		**Prerequisites:** The investment fund must have an alphanumeric CNPJ.

		- Perform a DCR on the provided authorization server
		- Expect a successful registration granting the requested scopes
		- Create a consent with all investment permissions
		- Call GET /funds/investments
		- Expect status 200
		- Validate response
		- Save the investmentId values
		- Call GET /funds/investments/{investmentId} with saved IDs
		- Expect status 200
		- Validate response - at least one record must return cnpjNumber with an alphanumeric CNPJ
		- Delete the registered client
		""",
	profile = OBBProfile.OBB_PROFIlE_PHASE4B,
	configurationFields = {
		"server.discoveryUrl"
	}
)
@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"client.org_jwks",
	"resource.brazilPixPayment",
	"directory.client_id"
})
public class FundsApiAlphanumericCnpjTestModuleV1n1 extends AbstractInvestmentsAlphanumericCnpjTestModule {

	@Override
	protected void runTests() {
		callAndStopOnFailure(SetInvestmentApiToFunds.class);
		resolveResourceUrlFromRegisteredEndpoint(GetInvestmentsV1FromAuthServer.class);
		runInBlock("Validate GET /funds/investments response", () ->
			callResourceEndpointAndValidateCnpj(
				PrepareUrlForFetchingInvestmentsRoot.class,
				GetFundsListV1n1OASValidator.class,
				List.of()
			)
		);

		env.putString("apiIdName", "investmentId");
		callAndStopOnFailure(ExtractAllSpecifiedApiIds.class);

		JsonArray investmentIds = env.getObject("extracted_api_ids").getAsJsonArray("extractedApiIds");

		for (JsonElement investmentIdElement : investmentIds) {
			String investmentId = OIDFJSON.getString(investmentIdElement);
			env.putString("investmentId", investmentId);

			runInBlock("Validate GET /funds/investments/" + investmentId + " response", () ->
				callResourceEndpointAndValidateCnpj(
					PrepareUrlForFetchingInvestment.class,
					GetFundsIdentificationV1n1OASValidator.class,
					List.of(),
					List.of("$.data.cnpjNumber")
				)
			);
		}

		runInBlock("Ensure at least one investment returned an alphanumeric cnpjNumber", () ->
			ensureAtLeastOneAlphanumericCnpjFound("$.data.cnpjNumber")
		);
	}

}