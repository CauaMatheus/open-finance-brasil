package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.loans.testmodules.v2n7;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.loans.testmodules.AbstractLoansApiCreditPortabilityTest;
import net.openid.conformance.openbanking_brasil.testmodules.support.CreditOperationsContractSelectorCreditoPessoalSemConsignacao;
import net.openid.conformance.openbanking_brasil.testmodules.support.CreditOperationsContractSelectorTaxTypeEfetiva;
import net.openid.conformance.openbanking_brasil.testmodules.support.CreditOperationsContractSelectorTaxTypeNominal;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.loans.v2n7.GetLoansIdentificationV2n7OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.loans.v2n7.GetLoansListV2n7OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.loans.v2n7.GetLoansPaymentsV2n7OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.loans.v2n7.GetLoansScheduledInstalmentsV2n7OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.loans.v2n7.GetLoansWarrantiesV2n7OASValidator;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "loans_api_credit-portability_test-module_v2-7",
	displayName = "Ensures compatibility with the credit portability API requirements",
	summary = """
		Ensures data sharing needed for credit portability is correctly implemented.

		- Requires at least one contract with productSubType set as CREDITO_PESSOAL_SEM_CONSIGNACAO
		- Creates a consent with all the permissions needed to access the Credit Operations API ("LOANS_READ", "LOANS_WARRANTIES_READ", "LOANS_SCHEDULED_INSTALMENTS_READ", "LOANS_PAYMENTS_READ", "FINANCINGS_READ", "FINANCINGS_WARRANTIES_READ", "FINANCINGS_SCHEDULED_INSTALMENTS_READ", "FINANCINGS_PAYMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_WARRANTIES_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_SCHEDULED_INSTALMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_PAYMENTS_READ", "INVOICE_FINANCINGS_READ", "INVOICE_FINANCINGS_WARRANTIES_READ", "INVOICE_FINANCINGS_SCHEDULED_INSTALMENTS_READ", "INVOICE_FINANCINGS_PAYMENTS_READ", "RESOURCES_READ")
		- Expects 201 - Expects success on redirect - Validates all fields sent on the consent API
		- Calls GET Loans Contracts API - V2
		- Expects 200 - Validates the response - Ensures at least one contract has productSubType set as CREDITO_PESSOAL_SEM_CONSIGNACAO and stores the contractId
		- Calls GET Loans Contracts/{contractId} API - V2 with the stored contractId
		- Expects 200 - Validates the response, expects that all the CREDITO_PESSOAL_SEM_CONSIGNACAO required fields are present, and that interestRates contains at least one entry with taxType=NOMINAL and taxPeriodicity=AA and at least one entry with taxType=EFETIVA and taxPeriodicity=AA.
		- Calls GET Loans Payments API - V2 with the stored contractId
		- Expects 200 - Validates the response, expects that all the CREDITO_PESSOAL_SEM_CONSIGNACAO required fields are present.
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
		"resource.brazilCpf",
		"conditionalResources.brazilCpfCreditPortability"
	}
)
@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"client.org_jwks", "resource.consentUrl"
})
public class LoansApiCreditPortabilityTestModuleV2n7 extends AbstractLoansApiCreditPortabilityTest {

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
	protected void assertContractData() {
		callAndStopOnFailure(CreditOperationsContractSelectorCreditoPessoalSemConsignacao.class);
	}

	@Override
	protected void assertContractIdentificationData() {
		callAndStopOnFailure(CreditOperationsContractSelectorTaxTypeNominal.class);
		callAndStopOnFailure(CreditOperationsContractSelectorTaxTypeEfetiva.class);
	}
}
