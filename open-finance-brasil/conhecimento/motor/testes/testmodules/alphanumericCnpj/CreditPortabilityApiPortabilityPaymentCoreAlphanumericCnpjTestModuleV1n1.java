package net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.creditPortability;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.PrepareAlphanumericCnpjPortabilityRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.GetCreditPortabilityAccountDataOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.GetCreditPortabilityEligibilityOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.GetCreditPortabilityIdentificationOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.PatchCreditPortabilityIdentificationOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.PostCreditPortabilitiesOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.PostCreditPortabilityIdentificationPaymentOASValidatorV1n1;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "credit-portability_api_portability-payment_core_alphanumeric_cnpj_test-module_v1-1",
	displayName = "credit-portability_api_portability-payment_core_alphanumeric_cnpj_test-module_v1-1",
	summary = """
		Using a Software Statement from Open Finance Brasil - CNPJ Test org, register a new client on the target authorization server and perform an authorization flow. Note that this test overrides the 'alias' value in the configuration, so you may see your test being interrupted if other users are testing.

		Ensure that the portability request is successfully created by the proposing institution using an alphanumeric CNPJ (containing letters and numbers).

		The proposing institution's companyCnpj (an alphanumeric CNPJ) is sent by the test itself and does not require any configuration. Requires the user to hold at least one contract of type CREDITO_PESSOAL_CLEAN with isEligible = TRUE and status = DISPONIVEL.

		- Perform a DCR on the provided authorization server
		- Expect a successful registration which should also grant all Credit Operations scopes
		- Call POST /consents with the Credit Operations permission group(s)
		- Expect 201 - Validate response and ensure status is AWAITING_AUTHORISATION
		- Redirect the user to authorize the consent
		- Call GET /consents/{consentId} - Expect 200, validate response and ensure status is AUTHORISED
		- Call GET Loans Contracts - Expect 200, retrieve all contractIds where productSubType is CREDITO_PESSOAL_SEM_CONSIGNACAO and companyCnpj [1]
		- Call GET /credit-operations/{contractId}/portability-eligibility for each contractId until finding one with status DISPONIVEL and isEligible TRUE - Expect 200
		- Call GET Loans Contracts/{contractId} - Expect 200, retrieve instalmentPeriodicity [2]
		- Call GET Loans Contracts/{contractId}/scheduled-instalments - Expect 200, retrieve dueInstalments [3]
		- Call GET Loans Contracts/{contractId}/payments - Expect 200, retrieve contractOutstandingBalance [4]
		- Call POST /portabilities with data.institution.creditor.companyCnpj = companyCnpj [1], instalmentPeriodicity = instalmentPeriodicity [2], contractAmount = contractOutstandingBalance [4], proposedContract.totalNumberOfInstalments = dueInstalments [3], institution.proposing.companyCnpj = a fixed alphanumeric CNPJ sent by the test
		- Expect 202 - Validate response per spec (portabilityId and creationDateTime)
		- Call GET /portabilities/{portabilityId} - Expect 200, validate response and ensure the proponent companyCnpj is in CNPJ format containing letters and numbers
		- Delete the registered client
		""",
	profile = OBBProfile.OBB_PROFIlE_CREDIT_PORTABILITY,
	configurationFields = {
		"server.authorisationServerId",
		"server.discoveryUrl",
		"resource.consentUrl",
		"resource.brazilCpf"
	}
)
@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"client.org_jwks",
	"resource.brazilPixPayment",
	"resource.brazilCnpj",
	"resource.brazilOrganizationId",
	"directory.client_id"
})
public class CreditPortabilityApiPortabilityPaymentCoreAlphanumericCnpjTestModuleV1n1 extends AbstractCreditPortabilityApiPortabilityPaymentCoreAlphanumericCnpjTestModule {

	@Override
	protected Class<? extends Condition> getPortabilityRequestPreparer() {
		return PrepareAlphanumericCnpjPortabilityRequest.class;
	}

	@Override
	protected Class<? extends OpenApiValidator> setGetCreditPortabilityEligibilityOASValidator() {
		return GetCreditPortabilityEligibilityOASValidatorV1n1.class;
	}

	@Override
	protected Class<? extends OpenApiValidator> setPostCreditPortabilityPortabilitiesOASValidator() {
		return PostCreditPortabilitiesOASValidatorV1n1.class;
	}

	@Override
	protected Class<? extends OpenApiValidator> setGetCreditPortabilityIdentificationDataOASValidator() {
		return GetCreditPortabilityIdentificationOASValidatorV1n1.class;
	}

	@Override
	protected Class<? extends OpenApiValidator> setGetCreditPortabilityAccountDataOASValidator() {
		return GetCreditPortabilityAccountDataOASValidatorV1n1.class;
	}

	@Override
	protected Class<? extends OpenApiValidator> setPostCreditPortabilityIdentificationPaymentOASValidator() {
		return PostCreditPortabilityIdentificationPaymentOASValidatorV1n1.class;
	}

	@Override
	protected Class<? extends OpenApiValidator> setPatchCreditPortabilityIdentificationOASValidator() {
		return PatchCreditPortabilityIdentificationOASValidatorV1n1.class;
	}
}
