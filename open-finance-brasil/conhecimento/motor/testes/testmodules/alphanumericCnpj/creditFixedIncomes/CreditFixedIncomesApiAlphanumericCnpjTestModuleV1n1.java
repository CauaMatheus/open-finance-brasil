package net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.creditFixedIncomes;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.AbstractInvestmentsAlphanumericCnpjTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.CountAlphanumericDebtorCnpjForCriCraProducts;
import net.openid.conformance.openbanking_brasil.testmodules.support.EnsureCriCraDebtorCnpjIsAlphanumeric;
import net.openid.conformance.openbanking_brasil.testmodules.support.ExtractAllSpecifiedApiIds;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetInvestmentsV1FromAuthServer;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditFixedIncomes.v1n1.GetCreditFixedIncomesIdentificationV1n1OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditFixedIncomes.v1n1.GetCreditFixedIncomesListV1n1OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.phase4.prepareUrlForFetchingInvestmentsConditions.PrepareUrlForFetchingInvestment;
import net.openid.conformance.openbanking_brasil.testmodules.support.phase4.prepareUrlForFetchingInvestmentsConditions.PrepareUrlForFetchingInvestmentsRoot;
import net.openid.conformance.openbanking_brasil.testmodules.support.phase4.setInvestmentApi.SetInvestmentApiToCreditFixedIncomes;
import net.openid.conformance.testmodule.OIDFJSON;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

import java.util.List;

@PublishTestModule(
	testName = "credit-fixed-incomes_api_alphanumeric_cnpj_test-module_v1-1",
	displayName = "credit-fixed-incomes_api_alphanumeric_cnpj_test-module_v1-1",
	summary = """
		Using a Software Statement from Open Finance Brasil - CNPJ Test org, register a new client on the target authorization server and perform an authorization flow. Note that this test overrides the 'alias' value in the configuration, so you may see your test being interrupted if other users are testing.

		**Prerequisites:** The debtor must also have an alphanumeric CNPJ (required for CRI and CRA products).

		- Perform a DCR on the provided authorization server
		- Expect a successful registration granting the requested scopes
		- Create a consent with all investment permissions
		- Call GET /credit-fixed-incomes/investments
		- Expect status 200
		- Validate response
		- Save the investmentId values
		- Call GET /credit-fixed-incomes/investments/{investmentId} with saved IDs
		- Expect status 200
		- Validate response - at least one record must return issuerInstitutionCnpjNumber with an alphanumeric CNPJ; for CRI and CRA products, debtorCnpjNumber must also return an alphanumeric CNPJ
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
public class CreditFixedIncomesApiAlphanumericCnpjTestModuleV1n1 extends AbstractInvestmentsAlphanumericCnpjTestModule {

	@Override
	protected void runTests() {
		callAndStopOnFailure(SetInvestmentApiToCreditFixedIncomes.class);
		resolveResourceUrlFromRegisteredEndpoint(GetInvestmentsV1FromAuthServer.class);
		runInBlock("Validate GET /credit-fixed-incomes/investments response", () ->
			callResourceEndpointAndValidateCnpj(
				PrepareUrlForFetchingInvestmentsRoot.class,
				GetCreditFixedIncomesListV1n1OASValidator.class,
				List.of()
			)
		);

		env.putString("apiIdName", "investmentId");
		callAndStopOnFailure(ExtractAllSpecifiedApiIds.class);

		JsonArray investmentIds = env.getObject("extracted_api_ids").getAsJsonArray("extractedApiIds");

		for (JsonElement investmentIdElement : investmentIds) {
			String investmentId = OIDFJSON.getString(investmentIdElement);
			env.putString("investmentId", investmentId);

			runInBlock("Validate GET /credit-fixed-incomes/investments/" + investmentId + " response", () -> {
				callResourceEndpointAndValidateCnpj(
					PrepareUrlForFetchingInvestment.class,
					GetCreditFixedIncomesIdentificationV1n1OASValidator.class,
					List.of(),
					List.of("$.data.issuerInstitutionCnpjNumber")
				);
				callAndContinueOnFailure(CountAlphanumericDebtorCnpjForCriCraProducts.class, Condition.ConditionResult.FAILURE);
			});
		}

		runInBlock("Ensure at least one investment returned an alphanumeric issuerInstitutionCnpjNumber", () ->
			ensureAtLeastOneAlphanumericCnpjFound("$.data.issuerInstitutionCnpjNumber")
		);

		runInBlock("Ensure a CRI/CRA product returned an alphanumeric debtorCnpjNumber", () ->
			callAndContinueOnFailure(EnsureCriCraDebtorCnpjIsAlphanumeric.class, Condition.ConditionResult.FAILURE)
		);
	}

}