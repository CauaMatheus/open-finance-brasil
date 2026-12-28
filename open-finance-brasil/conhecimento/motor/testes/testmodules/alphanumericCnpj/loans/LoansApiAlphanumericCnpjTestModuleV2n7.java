package net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.loans;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.AbstractCreditOperationsAlphanumericCnpjTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.loans.PrepareUrlForFetchingLoanContractResource;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.loans.PrepareUrlForLoansRoot;
import net.openid.conformance.openbanking_brasil.testmodules.support.ExtractAllSpecifiedApiIds;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetLoansV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.loans.v2n7.GetLoansIdentificationV2n7OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.loans.v2n7.GetLoansListV2n7OASValidator;
import net.openid.conformance.testmodule.OIDFJSON;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

import java.util.List;

@PublishTestModule(
	testName = "loans_api_alphanumeric_cnpj_test-module_v2-7",
	displayName = "loans_api_alphanumeric_cnpj_test-module_v2-7",
	summary = """
		Using a Software Statement from Open Finance Brasil - CNPJ Test org, register a new client on the target authorization server and perform an authorization flow. Note that this test overrides the 'alias' value in the configuration, so you may see your test being interrupted if other users are testing.

		**Prerequisites:** The consignor must also have an alphanumeric CNPJ.

		- Perform a DCR on the provided authorization server
		- Expect a successful registration granting the requested scopes
		- Create a consent with all credit operations permissions
		- Call GET /loans/contracts
		- Expect status 200
		- Save the listed contractId values
		- Call GET /loans/contracts/{contractId} with saved IDs
		- Expect status 200
		- Validate response: at least one query must return cnpjConsignor with an alphanumeric CNPJ (returned only for CREDITO_PESSOAL_COM_CONSIGNACAO contracts)
		- Delete the registered client
		""",
	profile = OBBProfile.OBB_PROFIlE_PHASE2_VERSION2,
	configurationFields = {
		"server.discoveryUrl"
	}
)
@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"client.org_jwks",
	"resource.brazilPixPayment",
	"directory.client_id"
})
public class LoansApiAlphanumericCnpjTestModuleV2n7 extends AbstractCreditOperationsAlphanumericCnpjTestModule {

	@Override
	protected void runTests() {
		resolveResourceUrlFromRegisteredEndpoint(GetLoansV2Endpoint.class);
		runInBlock("Validate GET /loans/contracts response", () ->
			callResourceEndpointAndValidateCnpj(
				PrepareUrlForLoansRoot.class,
				GetLoansListV2n7OASValidator.class,
				List.of()
			)
		);

		env.putString("apiIdName", "contractId");
		callAndStopOnFailure(ExtractAllSpecifiedApiIds.class);

		JsonArray contractIds = env.getObject("extracted_api_ids").getAsJsonArray("extractedApiIds");

		for (JsonElement contractIdElement : contractIds) {
			String contractId = OIDFJSON.getString(contractIdElement);
			env.putString("contractId", contractId);

			runInBlock("Validate GET /loans/contracts/" + contractId + " response", () ->
				callResourceEndpointAndValidateCnpj(
					PrepareUrlForFetchingLoanContractResource.class,
					GetLoansIdentificationV2n7OASValidator.class,
					List.of(),
					List.of("$.data.cnpjConsignor")
				)
			);
		}

		runInBlock("Ensure at least one contract returned an alphanumeric cnpjConsignor", () ->
			ensureAtLeastOneAlphanumericCnpjFound("$.data.cnpjConsignor")
		);
	}

}
