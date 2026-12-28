package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.fvp.open.v1n1;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.EnsurePortabilityEligibleIsTrue;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.abstracts.AbstractCreditPortabilityCorePathTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.PreparePortabilityRequestWithDiffCompanyCnpjV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.PreparePortabilityRequestWithDifferentInstalmentPeriodicityV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.PreparePortabilityRequestWithGreaterContractAmountV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.PreparePortabilityRequestWithLongerTermV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas422;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.ensureErrorResponse.EnsureErrorResponseCodeFieldWasCampoInconsistente;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.ensureErrorResponse.EnsureErrorResponseCodeFieldWasNaoInformado;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.ensureErrorResponse.EnsureErrorResponseCodeFieldWasPeriodicidadeInvalida;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.ensureErrorResponse.EnsureErrorResponseCodeFieldWasPrazoAcimaLimite;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.GetCreditPortabilityAccountDataOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.GetCreditPortabilityEligibilityOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.GetCreditPortabilityIdentificationOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.PatchCreditPortabilityIdentificationOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.PostCreditPortabilitiesOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.PostCreditPortabilityIdentificationPaymentOASValidatorV1n1;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "fvp-credit-portability_api_invalid-contract-terms_test-module_v1-1",
	displayName = "fvp-credit-portability_api_invalid-contract-terms_test-module_v1-1",
	summary = """
		Ensure that a portability request is rejected when the proposed contract data is inconsistent with the original contract, such as an inconsistent creditor companyCnpj, an invalid instalment periodicity, a proposed term greater than the original, or a proposed contract amount greater than the original outstanding balance. This test requires the user to have at least one CREDITO_PESSOAL_SEM_CONSIGNACAO contract with portability-eligibility status as DISPONIVEL and isEligible as 'TRUE'.

		- Call the POST /consents endpoint with 'Credit Operations' permission group(s)
		- Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
		- Redirect the user to authorize consent
		- Call the GET /consents/{consentId} endpoint
		- Expect 200 - Validate Response and ensure status is AUTHORISED
		- Call the GET Loans Contracts endpoint
		- Expect 200 - Validate the response and retrieve all contractIds with productSubType as CREDITO_PESSOAL_SEM_CONSIGNACAO and companyCnpj [1]
		- Call GET Loans - /contracts/{contractId}/warranties for each contractId, saving the contracts that do not have a warranty.
		- Expect 200 - Validate the response
		- Call GET /credit-operations/{contractId}/portability-eligibility for each contractId until one is found with status “DISPONIVEL” and isEligible as 'TRUE'.
		- Call the GET Loans Contracts/{contractId} endpoint
		- Expect 200 - Validate the response, ensure interestRates contains at least one entry with taxType=NOMINAL and taxPeriodicity=AA and at least one entry with taxType=EFETIVA and taxPeriodicity=AA, and retrieve instalmentPeriodicity [2]
		- Call the GET Loans Contracts/{contractId}/scheduled-instalments endpoint
		- Expect 200 - Validate the response and retrieve dueInstalments [3]
		- Call the GET Loans Contracts/{contractId}/payments endpoint
		- Expect 200 - Validate the response and retrieve contractOutstandingBalance [4]

		**1 - Validate the 'CAMPO_INCONSISTENTE' scenario**

		- Call the POST /portabilities endpoint, sending the following values:
		  - data.institution.creditor.companyCnpj ≠ different from original companyCnpj [1]
		  - instalmentPeriodicity = original instalmentPeriodicity [2]
		  - proposedContract.totalNumberOfInstalments = original dueInstalments [3]
		  - contractAmount = original contractOutstandingBalance [4]
		- Expect 422 - Validate the response and expect error code as 'CAMPO_INCONSISTENTE'

		**2 - Validate the 'PERIODICIDADE_INVALIDA' scenario**

		- Call the POST /portabilities endpoint, sending the following values:
		  - data.institution.creditor.companyCnpj = original companyCnpj [1]
		  - instalmentPeriodicity ≠ different from original instalmentPeriodicity [2]
		  - proposedContract.totalNumberOfInstalments = original dueInstalments [3]
		  - contractAmount = original contractOutstandingBalance [4]
		- Expect 422 - Validate the response and expect error code as 'PERIODICIDADE_INVALIDA'

		**3 - Validate the 'PRAZO_ACIMA_LIMITE' scenario**

		- Call the POST /portabilities endpoint, sending the following values:
		  - data.institution.creditor.companyCnpj = original companyCnpj [1]
		  - instalmentPeriodicity = original instalmentPeriodicity [2]
		  - proposedContract.totalNumberOfInstalments > greater than original dueInstalments [3]
		  - contractAmount = original contractOutstandingBalance [4]
		- Expect 422 - Validate the response and expect error code as 'PRAZO_ACIMA_LIMITE'

		**4 - Validate the 'NAO_INFORMADO' scenario**

		- Call the POST /portabilities endpoint, sending the following values:
		  - data.institution.creditor.companyCnpj = original companyCnpj [1]
		  - instalmentPeriodicity = original instalmentPeriodicity [2]
		  - proposedContract.totalNumberOfInstalments = original dueInstalments [3]
		  - contractAmount > greater than original contractOutstandingBalance [4]
		- Expect 422 - Validate the response and expect error code as 'NAO_INFORMADO'
		""",
	profile = OBBProfile.OBB_PROFILE,
	configurationFields = {
		"server.discoveryUrl",
		"server.authorisationServerId",
		"client.client_id",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"directory.discoveryUrl",
		"resource.brazilCpf"
	}
)
public class FvpCreditPortabilityApiInvalidContractTermTestModuleV1n1 extends AbstractCreditPortabilityCorePathTestModule {

	private String requestType () {
		return env.getString(PORTABILITY_REQUEST_TYPE_KEY);
	}
	private static final String PORTABILITY_REQUEST_TYPE_KEY = "portability_request_type";

	@Override
	protected Class<? extends Condition> getExpectedPostPortabilityResponseCode() {
		return EnsureResourceResponseCodeWas422.class;
	}

	@Override
	protected Class<? extends Condition> getPortabilityRequestPreparer() {
		return switch (requestType()) {
			case "different_company_cnpj" -> PreparePortabilityRequestWithDiffCompanyCnpjV1n1.class;
			case "different_periodicity" -> PreparePortabilityRequestWithDifferentInstalmentPeriodicityV1n1.class;
			case "longer_term" -> PreparePortabilityRequestWithLongerTermV1n1.class;
			default -> PreparePortabilityRequestWithGreaterContractAmountV1n1.class;
		};
	}


	@Override
	protected String getPortabilityRequestTitle() {
		return switch (requestType()) {
			case "different_company_cnpj" ->
				"Call the POST /portabilities endpoint with companyCnpj different than the original companyCnpj";
			case "longer_term" ->
				"Call the POST /portabilities endpoint with totalNumberOfInstalments greater than the original contract dueInstalments";
			case "different_periodicity" ->
				"Call the POST /portabilities endpoint sending instalmentPeriodicity different than the original instalmentPeriodicity";
			default ->
				"Call the POST /portabilities endpoint with contractAmount greater than the original contractOutstandingBalance";
		};
	}

	@Override
	protected boolean shouldExtractPortabilityId() {
		return false;
	}

	@Override
	protected void validatePortabilityResponseParticularSteps() {
		switch (requestType()) {
			case "different_company_cnpj" ->
				validateErrorResponseCode(EnsureErrorResponseCodeFieldWasCampoInconsistente.class);
			case "longer_term" ->
				validateErrorResponseCode(EnsureErrorResponseCodeFieldWasPrazoAcimaLimite.class);
			case "different_periodicity" ->
				validateErrorResponseCode(EnsureErrorResponseCodeFieldWasPeriodicidadeInvalida.class);
			case "different_contract_amount" ->
				validateErrorResponseCode(EnsureErrorResponseCodeFieldWasNaoInformado.class);
		}
	}

	@Override
	protected void requestProtectedResource() {
		env.putString(PORTABILITY_REQUEST_TYPE_KEY, "different_company_cnpj");
		super.requestProtectedResource();
		env.putString(PORTABILITY_REQUEST_TYPE_KEY, "different_periodicity");
		performPortabilityRequestFlow(getPortabilityRequestTitle(), shouldExtractPortabilityId());
		env.putString(PORTABILITY_REQUEST_TYPE_KEY, "longer_term");
		performPortabilityRequestFlow(getPortabilityRequestTitle(), shouldExtractPortabilityId());
		env.putString(PORTABILITY_REQUEST_TYPE_KEY, "different_contract_amount");
		performPortabilityRequestFlow(getPortabilityRequestTitle(), shouldExtractPortabilityId());
	}

	@Override
	protected boolean enablePaymentFlowAndExtractContractOutstandingBalance() {
		return true;
	}

	@Override
	protected void handleNoEligibleContractFoundEvent() {
		callAndContinueOnFailure(EnsurePortabilityEligibleIsTrue.class, Condition.ConditionResult.FAILURE);
		fireTestFinished();
	}

	@Override
	protected void handleNoSupportedPeriodicityContractFoundEvent() {
		handleNoEligibleContractFoundEvent();
	}

	@Override
	protected boolean enableFvpCompanyDataInPortabilityRequest() {
		return true;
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

	@Override
	protected Class<? extends OpenApiValidator> setGetCreditPortabilityIdentificationDataOASValidator() {
		return GetCreditPortabilityIdentificationOASValidatorV1n1.class;
	}

	@Override
	protected boolean requiresWarrantyCheck() {
		return true;
	}

	@Override
	protected boolean requiresInterestRatesCheck() {
		return true;
	}
}
