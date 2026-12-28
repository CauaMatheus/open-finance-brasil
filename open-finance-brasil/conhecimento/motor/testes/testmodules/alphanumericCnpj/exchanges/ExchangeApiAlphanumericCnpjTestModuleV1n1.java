package net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.exchanges;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.AbstractAlphanumericCnpjTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.ExtractAllSpecifiedApiIds;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetExchangesV1Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.exchanges.v1n1.GetExchangesOperationIdentificationV1n1OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.exchanges.v1n1.GetExchangesOperationsListV1n1OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.phase4.PrepareUrlForExchangesRoot;
import net.openid.conformance.openbanking_brasil.testmodules.support.phase4.PrepareUrlForFetchingOperation;
import net.openid.conformance.testmodule.OIDFJSON;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

import java.util.List;

@PublishTestModule(
	testName = "exchange_api_alphanumeric_cnpj_test-module_v1-1",
	displayName = "exchange_api_alphanumeric_cnpj_test-module_v1-1",
	summary = """
		Using a Software Statement from Open Finance Brasil - CNPJ Test org, register a new client on the target authorization server and perform an authorization flow. Note that this test overrides the 'alias' value in the configuration, so you may see your test being interrupted if other users are testing.

		**Prerequisites:** The institution authorized to operate in the foreign exchange market must have an alphanumeric CNPJ. The intermediary institution authorized to operate in the foreign exchange market must have an alphanumeric CNPJ.

		- Perform a DCR on the provided authorization server
		- Expect a successful registration granting the requested scopes
		- Create a consent with all exchange permissions
		- Call GET /operations
		- Expect status 200
		- Validate response
		- Save the operationId values
		- Call GET /operations/{operationId} with saved IDs
		- Expect status 200
		- Validate response - at least one record must return authorizedInstitutionCnpjNumber and intermediaryInstitutionCnpjNumber with alphanumeric CNPJs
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
public class ExchangeApiAlphanumericCnpjTestModuleV1n1 extends AbstractAlphanumericCnpjTestModule {

	@Override
	protected String getModuleScope() {
		return "openid consents exchanges resources";
	}

	@Override
	protected void performAuthorizationFlow() {
		performConsentCreationAndRedirect("Create consent with all exchange permissions", () ->
			env.putString("consent_permissions", "EXCHANGES_READ RESOURCES_READ")
		);
	}

	@Override
	protected void runTests() {
		resolveResourceUrlFromRegisteredEndpoint(GetExchangesV1Endpoint.class);
		runInBlock("Validate GET /exchanges/operations response", () ->
			callResourceEndpointAndValidateCnpj(
				PrepareUrlForExchangesRoot.class,
				GetExchangesOperationsListV1n1OASValidator.class,
				List.of()
			)
		);

		env.putString("apiIdName", "operationId");
		callAndStopOnFailure(ExtractAllSpecifiedApiIds.class);

		JsonArray operationIds = env.getObject("extracted_api_ids").getAsJsonArray("extractedApiIds");

		for (JsonElement operationIdElement : operationIds) {
			String operationId = OIDFJSON.getString(operationIdElement);
			env.putString("operationId", operationId);

			runInBlock("Validate GET /exchanges/operations/" + operationId + " response", () ->
				callResourceEndpointAndValidateCnpj(
					PrepareUrlForFetchingOperation.class,
					GetExchangesOperationIdentificationV1n1OASValidator.class,
					List.of(),
					List.of(
						"$.data.authorizedInstitutionCnpjNumber",
						"$.data.intermediaryInstitutionCnpjNumber"
					)
				)
			);
		}

		runInBlock("Ensure at least one operation returned alphanumeric institution CNPJs", () -> {
			ensureAtLeastOneAlphanumericCnpjFound("$.data.authorizedInstitutionCnpjNumber");
			ensureAtLeastOneAlphanumericCnpjFound("$.data.intermediaryInstitutionCnpjNumber");
		});
	}

}