package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.loans.testmodules.v2n7;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.loans.testmodules.AbstractLoansApiTest;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.validateVersionHeader.AbstractValidateVersionHeader;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.validateVersionHeader.ValidateVersionHeader2d7d0;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.loans.v2n7.GetLoansIdentificationV2n7OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.loans.v2n7.GetLoansListV2n7OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.loans.v2n7.GetLoansPaymentsV2n7OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.loans.v2n7.GetLoansScheduledInstalmentsV2n7OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.loans.v2n7.GetLoansWarrantiesV2n7OASValidator;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "loans_api_core_test-module_v2-7",
	displayName = "Validate structure of all loans API resources - V2",
	summary = """
		Validates the structure of all loans API resources - V2

		- Creates a consent with all the permissions needed to access the Credit Operations API  - V2 ("LOANS_READ", "LOANS_WARRANTIES_READ", "LOANS_SCHEDULED_INSTALMENTS_READ", "LOANS_PAYMENTS_READ", "FINANCINGS_READ", "FINANCINGS_WARRANTIES_READ", "FINANCINGS_SCHEDULED_INSTALMENTS_READ", "FINANCINGS_PAYMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_WARRANTIES_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_SCHEDULED_INSTALMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_PAYMENTS_READ", "INVOICE_FINANCINGS_READ", "INVOICE_FINANCINGS_WARRANTIES_READ", "INVOICE_FINANCINGS_SCHEDULED_INSTALMENTS_READ", "INVOICE_FINANCINGS_PAYMENTS_READ", "RESOURCES_READ")
		- Expects 201 - Expects Success on Redirect - Validates all of the fields sent on the consents API
		- Calls GET Loans Contracts API - V2
		- Expects 200 and validate the presence of the x-v header with version 2.7.0 - Fetches one of the IDs returned
		- Calls GET Loans Contracts/{contractId} API - V2
		- Expects 200 and validate the presence of the x-v header with version 2.7.0
		- Calls GET Loans Warranties API - V2
		- Expects 200 and validate the presence of the x-v header with version 2.7.0
		- Calls GET Loans Payments API V2
		- Expects 200 and validate the presence of the x-v header with version 2.7.0
		- Calls GET Loans Contracts Scheduled Instalments API - V2
		- Expects 200 and validate the presence of the x-v header with version 2.7.0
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
@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"client.org_jwks", "resource.consentUrl"
})
public class LoansApiTestModuleV2n7 extends AbstractLoansApiTest {

	@Override
	protected Class<? extends Condition> apiResourceContractListResponseValidator() {
		return GetLoansListV2n7OASValidator.class;
	}

	@Override
	protected Class<? extends Condition> apiResourceContractResponseValidator() {
		return GetLoansIdentificationV2n7OASValidator.class;
	}

	@Override
	protected Class<? extends Condition> apiResourceContractGuaranteesResponseValidator() {
		return GetLoansWarrantiesV2n7OASValidator.class;
	}

	@Override
	protected Class<? extends Condition> apiResourceContractPaymentsResponseValidator() {
		return GetLoansPaymentsV2n7OASValidator.class;
	}

	@Override
	protected Class<? extends Condition> apiResourceContractInstallmentsResponseValidator() {
		return GetLoansScheduledInstalmentsV2n7OASValidator.class;
	}

	@Override
	protected boolean isNewerVersion() {
		return true;
	}

	@Override
	protected AbstractValidateVersionHeader validateVersionHeaderCondition() {
		return new ValidateVersionHeader2d7d0();
	}
}
