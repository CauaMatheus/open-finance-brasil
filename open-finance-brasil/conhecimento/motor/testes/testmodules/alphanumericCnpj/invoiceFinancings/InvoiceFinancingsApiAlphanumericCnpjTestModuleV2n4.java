package net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.invoiceFinancings;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.AbstractCreditOperationsAlphanumericCnpjTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.discounted.PrepareUrlForDiscountedRoot;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetInvoiceFinancingsV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.invoiceFinancings.v2n4.GetInvoiceFinancingsListV2n4OASValidator;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

import java.util.List;

@PublishTestModule(
	testName = "invoice-financings_api_alphanumeric_cnpj_test-module_v2-4",
	displayName = "invoice-financings_api_alphanumeric_cnpj_test-module_v2-4",
	summary = """
		Using a Software Statement from Open Finance Brasil - CNPJ Test org, register a new client on the target authorization server and perform an authorization flow. Note that this test overrides the 'alias' value in the configuration, so you may see your test being interrupted if other users are testing.

		**Prerequisites:** the institution responsible for the registration must have an alphanumeric CNPJ containing both letters and numbers.

		- Performs a DCR on the provided authorization server
		- Expects a successful registration granting the requested scopes
		- Create a consent with all credit operations permissions
		- Call GET /invoice-financings/contracts
		- Expect status 200
		- Validate response — at least one record must return companyCnpj with an alphanumeric CNPJ
		- Delete the registered client
		""",
	profile = OBBProfile.OBB_PROFILE_ALPHANUMERIC_CNPJ,
	configurationFields = {
		"server.discoveryUrl"
	}
)
@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"client.org_jwks",
	"resource.brazilPixPayment",
	"directory.client_id"
})
public class InvoiceFinancingsApiAlphanumericCnpjTestModuleV2n4 extends AbstractCreditOperationsAlphanumericCnpjTestModule {

	@Override
	protected void runTests() {
		resolveResourceUrlFromRegisteredEndpoint(GetInvoiceFinancingsV2Endpoint.class);
		runInBlock("Validate GET /invoice-financings/contracts response", () ->
			callResourceEndpointAndValidateCnpj(
				PrepareUrlForDiscountedRoot.class,
				GetInvoiceFinancingsListV2n4OASValidator.class,
				List.of("$.data[*].companyCnpj")
			)
		);
	}

}