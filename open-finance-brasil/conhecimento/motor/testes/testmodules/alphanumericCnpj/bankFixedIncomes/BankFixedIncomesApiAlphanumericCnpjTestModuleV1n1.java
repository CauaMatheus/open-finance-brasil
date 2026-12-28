package net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.bankFixedIncomes;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.AbstractInvestmentsAlphanumericCnpjTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.ExtractAllSpecifiedApiIds;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetInvestmentsV1FromAuthServer;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.bankFixedIncomes.v1n1.GetBankFixedIncomesIdentificationOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.bankFixedIncomes.v1n1.GetBankFixedIncomesListOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.phase4.prepareUrlForFetchingInvestmentsConditions.PrepareUrlForFetchingInvestment;
import net.openid.conformance.openbanking_brasil.testmodules.support.phase4.prepareUrlForFetchingInvestmentsConditions.PrepareUrlForFetchingInvestmentsRoot;
import net.openid.conformance.openbanking_brasil.testmodules.support.phase4.setInvestmentApi.SetInvestmentApiToBankFixedIncomes;
import net.openid.conformance.testmodule.OIDFJSON;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

import java.util.List;

@PublishTestModule(
	testName = "bank-fixed-incomes_api_alphanumeric_cnpj_test-module_v1-1",
	displayName = "bank-fixed-incomes_api_alphanumeric_cnpj_test-module_v1-1",
	summary = """
		Using a Software Statement from Open Finance Brasil - CNPJ Test org, register a new client on the target authorization server and perform an authorization flow. Note that this test overrides the 'alias' value in the configuration, so you may see your test being interrupted if other users are testing.

		**Prerequisites:** The issuer institution must also have an alphanumeric CNPJ.

		- Perform a DCR on the provided authorization server
		- Expect a successful registration granting the requested scopes
		- Create a consent with all investment permissions
		- Call GET /bank-fixed-incomes/investments
		- Expect status 200
		- Validate response
		- Save the investmentId values
		- Call GET /bank-fixed-incomes/investments/{investmentId} with saved IDs
		- Expect status 200
		- Validate response - at least one record must return issuerInstitutionCnpjNumber with an alphanumeric CNPJ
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
public class BankFixedIncomesApiAlphanumericCnpjTestModuleV1n1 extends AbstractInvestmentsAlphanumericCnpjTestModule {

	@Override
	protected void runTests() {
		callAndStopOnFailure(SetInvestmentApiToBankFixedIncomes.class);
		resolveResourceUrlFromRegisteredEndpoint(GetInvestmentsV1FromAuthServer.class);
		runInBlock("Validate GET /bank-fixed-incomes/investments response", () ->
			callResourceEndpointAndValidateCnpj(
				PrepareUrlForFetchingInvestmentsRoot.class,
				GetBankFixedIncomesListOASValidatorV1n1.class,
				List.of()
			)
		);

		env.putString("apiIdName", "investmentId");
		callAndStopOnFailure(ExtractAllSpecifiedApiIds.class);

		JsonArray investmentIds = env.getObject("extracted_api_ids").getAsJsonArray("extractedApiIds");

		for (JsonElement investmentIdElement : investmentIds) {
			String investmentId = OIDFJSON.getString(investmentIdElement);
			env.putString("investmentId", investmentId);

			runInBlock("Validate GET /bank-fixed-incomes/investments/" + investmentId + " response", () ->
				callResourceEndpointAndValidateCnpj(
					PrepareUrlForFetchingInvestment.class,
					GetBankFixedIncomesIdentificationOASValidatorV1n1.class,
					List.of(),
					List.of("$.data.issuerInstitutionCnpjNumber")
				)
			);
		}

		runInBlock("Ensure at least one investment returned an alphanumeric issuerInstitutionCnpjNumber", () ->
			ensureAtLeastOneAlphanumericCnpjFound("$.data.issuerInstitutionCnpjNumber")
		);
	}

}