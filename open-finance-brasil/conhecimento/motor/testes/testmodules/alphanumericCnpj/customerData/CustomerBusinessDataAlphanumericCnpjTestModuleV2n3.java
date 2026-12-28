package net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.customerData;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.AbstractAlphanumericCnpjTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.customerAPI.PrepareToGetBusinessFinancialRelationships;
import net.openid.conformance.openbanking_brasil.testmodules.customerAPI.PrepareToGetBusinessIdentifications;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetBusinessIdentificationsV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.customerRegistrationData.v2.BusinessIdentificationResponseOASValidatorV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.customerRegistrationData.v2.BusinessRelationsResponseOASValidatorV2n3;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

import java.util.List;

@PublishTestModule(
	testName = "customer-business_api_alphanumeric_cnpj_test-module_v2-3",
	displayName = "customer-business_api_alphanumeric_cnpj_test-module_v2-3",
	summary = """
		Using a Software Statement from Open Finance Brasil - CNPJ Test org, register a new client on the target authorization server and perform an authorization flow. Note that this test overrides the 'alias' value in the configuration, so you may see your test being interrupted if other users are testing.

		**Prerequisites:** PJ client with an alphanumeric CNPJ containing both letters and numbers. Must list at least one involved party (partner and/or administrator) with an alphanumeric CNPJ. Must list at least one representative with an alphanumeric CNPJ.

		- Perform a DCR on the provided authorization server
		- Expect a successful registration granting the requested scopes
		- Create a consent with business permissions (CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ, CUSTOMERS_BUSINESS_ADITTIONALINFO_READ, RESOURCES_READ)
		- Expect status 201
		- Call GET /business/identifications
		- Expect status 200
		- Validate response: cnpjNumber must return an alphanumeric CNPJ, and parties/documentNumber must return an alphanumeric CNPJ when the involved party documentType is CNPJ
		- Call GET /business/financial-relations
		- Expect status 200
		- Validate response: procurators/cnpjCpfNumber field must return an alphanumeric CNPJ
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
public class CustomerBusinessDataAlphanumericCnpjTestModuleV2n3 extends AbstractAlphanumericCnpjTestModule {

	@Override
	protected String getModuleScope() {
		return "openid consents customers resources";
	}

	@Override
	protected void performAuthorizationFlow() {
		performConsentCreationAndRedirect("Create consent with business permissions", () ->
			env.putString("consent_permissions", "CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ CUSTOMERS_BUSINESS_ADITTIONALINFO_READ RESOURCES_READ")
		);
	}

	@Override
	protected void runTests() {
		resolveResourceUrlFromRegisteredEndpoint(GetBusinessIdentificationsV2Endpoint.class);
		runInBlock("Validate GET /business/identifications response", () -> {
			callResourceEndpointAndValidateCnpj(
				PrepareToGetBusinessIdentifications.class,
				BusinessIdentificationResponseOASValidatorV2n3.class,
				List.of(
					"$.data[0].cnpjNumber"
				),
				List.of("$.data[*].parties[?(@.documentType == 'CNPJ')].documentNumber")
			);
			ensureAtLeastOneAlphanumericCnpjFound("$.data[*].parties[?(@.documentType == 'CNPJ')].documentNumber");
		});

		runInBlock("Validate GET /business/financial-relations response", () -> {
			callResourceEndpointAndValidateCnpj(
				PrepareToGetBusinessFinancialRelationships.class,
				BusinessRelationsResponseOASValidatorV2n3.class,
				List.of(),
				List.of("$.data.procurators[*].cnpjCpfNumber")
			);
			ensureAtLeastOneAlphanumericCnpjFound("$.data.procurators[*].cnpjCpfNumber");
		});
	}

}