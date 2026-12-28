package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.discounted.testmodules.v2n3;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.discounted.testmodules.AbstractCreditOperationsDiscountedApiWrongPermissionsTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.invoiceFinancings.v2n3.GetInvoiceFinancingsIdentificationV2n3OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.invoiceFinancings.v2n3.GetInvoiceFinancingsListV2n3OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.invoiceFinancings.v2n3.GetInvoiceFinancingsPaymentsV2n3OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.invoiceFinancings.v2n3.GetInvoiceFinancingsScheduledInstalmentsV2n3OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.invoiceFinancings.v2n3.GetInvoiceFinancingsWarrantiesV2n3OASValidator;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "invoice-financings_api_wrong-permissions_test-module_v2-3",
	displayName = "Ensures API resource cannot be called with wrong permissions",
	summary = """
		Ensures API resource cannot be called with wrong permissions - there will be two browser interactions with this test

		- Creates a consent with all the permissions needed to access the Credit Operations API  ("LOANS_READ", "LOANS_WARRANTIES_READ", "LOANS_SCHEDULED_INSTALMENTS_READ", "LOANS_PAYMENTS_READ", "FINANCINGS_READ", "FINANCINGS_WARRANTIES_READ", "FINANCINGS_SCHEDULED_INSTALMENTS_READ", "FINANCINGS_PAYMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_WARRANTIES_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_SCHEDULED_INSTALMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_PAYMENTS_READ", "INVOICE_FINANCINGS_READ", "INVOICE_FINANCINGS_WARRANTIES_READ", "INVOICE_FINANCINGS_SCHEDULED_INSTALMENTS_READ", "INVOICE_FINANCINGS_PAYMENTS_READ", "RESOURCES_READ")
		- Expects 201 - Expects Success on Redirect - Validates all of the fields sent on the consents API
		- Calls GET Discounted Credit Rights  Contracts API V2
		- Expects 200 - Fetches one of the IDs returned
		- Calls GET Discounted Credit Rights  Contracts API with ID V2
		- Expects 200
		- Calls GET Discounted Credit Rights  Warranties API V2
		- Expects 200
		- Calls GET Discounted Credit Rights  Payments API V2
		- Expects 200
		- Calls GET Discounted Credit Rights  Contracts Instalments API V2
		- Expects 200
		- Creates a consent with all the permissions needed to access the Customer Personal and Customer Business API ("CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ", "CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ", "CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ", "CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ", "RESOURCES_READ")
		- Expects 201 - Expects Success on Redirect - Validates all of the fields sent on the consents API
		- Calls GET Discounted Credit Rights  Contracts API V2
		- Expects 403
		- Calls GET Discounted Credit Rights  Contracts API with ID V2
		- Expects 403
		- Calls GET Discounted Credit Rights  Warranties API V2
		- Expects 403
		- Calls GET Discounted Credit Rights  Payments API V2
		- Expects 403
		- Calls GET Discounted Credit Rights  Contracts Instalments API V2
		- Expects 403
		""",
	profile = OBBProfile.OBB_PROFILE,
	configurationFields = {
		"server.discoveryUrl",
		"client.client_id",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"directory.discoveryUrl",
		"resource.brazilCpf"
	}
)
public class CreditOperationsDiscountedApiWrongPermissionsTestModuleV2n3 extends AbstractCreditOperationsDiscountedApiWrongPermissionsTestModule {

	@Override
	protected Class<? extends Condition> apiResourceContractListResponseValidator() {
		return GetInvoiceFinancingsListV2n3OASValidator.class;
	}

	@Override
	protected Class<? extends Condition> apiResourceContractResponseValidator() {
		return GetInvoiceFinancingsIdentificationV2n3OASValidator.class;
	}

	@Override
	protected Class<? extends Condition> apiResourceContractGuaranteesResponseValidator() {
		return GetInvoiceFinancingsWarrantiesV2n3OASValidator.class;
	}

	@Override
	protected Class<? extends Condition> apiResourceContractPaymentsResponseValidator() {
		return GetInvoiceFinancingsPaymentsV2n3OASValidator.class;
	}

	@Override
	protected Class<? extends Condition> apiResourceContractInstallmentsResponseValidator() {
		return GetInvoiceFinancingsScheduledInstalmentsV2n3OASValidator.class;
	}

}
