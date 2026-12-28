package net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.openData;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.AbstractNoAuthAlphanumericCnpjTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetBusinessInvoiceFinancingsEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetPersonalInvoiceFinancingsEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.productsNServices.invoiceFinancings.v1n1.GetProductsNServicesBusinessInvoiceFinancingsOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.productsNServices.invoiceFinancings.v1n1.GetProductsNServicesPersonalInvoiceFinancingsOASValidatorV1n1;
import net.openid.conformance.testmodule.PublishTestModule;

import java.util.List;

@PublishTestModule(
	testName = "opendata-invoice-financings_api_alphanumeric_cnpj_test-module_v1-1",
	displayName = "opendata-invoice-financings_api_alphanumeric_cnpj_test-module_v1-1",
	summary =
			"""
		- Call GET /personal-invoice-financings without authentication
		- Expect status 200
		- Validate response — cnpjNumber field must return an alphanumeric CNPJ
		- Call GET /business-invoice-financings without authentication
		- Expect status 200
		- Validate response — cnpjNumber field must return an alphanumeric CNPJ
		""",
	profile = OBBProfile.OBB_PROFILE_ALPHANUMERIC_CNPJ

)
public class OpenDataInvoiceFinancingsAlphanumericTestModuleV1n1 extends AbstractNoAuthAlphanumericCnpjTestModule {
	@Override
	protected void runTests() {
		runInBlock("Validate ProductsNServices Personal Invoice Financings response", () -> callResourceEndpointAndValidateCnpj(GetPersonalInvoiceFinancingsEndpoint.class, GetProductsNServicesPersonalInvoiceFinancingsOASValidatorV1n1.class, List.of("$.data[0].participant.cnpjNumber")));
		runInBlock("Validate ProductsNServices Business Invoice Financings response", () -> callResourceEndpointAndValidateCnpj(GetBusinessInvoiceFinancingsEndpoint.class, GetProductsNServicesBusinessInvoiceFinancingsOASValidatorV1n1.class, List.of("$.data[0].participant.cnpjNumber")));
	}
}
