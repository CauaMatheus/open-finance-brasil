package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.abstracts;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.PreparePortabilityRequestWithDiffCompanyCnpj;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.PreparePortabilityRequestWithDifferentInstalmentPeriodicity;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.PreparePortabilityRequestWithGreaterContractAmount;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.PreparePortabilityRequestWithLongerTerm;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.payroll.preparePortabilityRequest.PreparePayrollPortabilityRequestWithProposingCompanyCnpj;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas422;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.ensureErrorResponse.EnsureErrorResponseCodeFieldWasCampoInconsistente;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.ensureErrorResponse.EnsureErrorResponseCodeFieldWasPeriodicidadeInvalida;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.ensureErrorResponse.EnsureErrorResponseCodeFieldWasPrazoAcimaLimite;

public abstract class AbstractApiInvalidContractTermTestModule extends AbstractCreditPortabilityCorePathTestModule {

	private static final String PORTABILITY_REQUEST_TYPE_KEY = "portability_request_type";
	protected abstract Class<? extends Condition> getLastErrorResponseValidator();

	@Override
	protected Class<? extends Condition> getExpectedPostPortabilityResponseCode() {
		return EnsureResourceResponseCodeWas422.class;
	}

	protected String requestType () {
		return env.getString(PORTABILITY_REQUEST_TYPE_KEY);
	}

	@Override
	protected boolean shouldExtractPortabilityId() {
		return false;
	}

	@Override
	protected boolean enablePaymentFlowAndExtractContractOutstandingBalance() {
		return true;
	}

	@Override
	protected Class<? extends Condition> getPortabilityRequestPreparer() {
		return switch (requestType()) {
			case "different_company_cnpj" -> getDiffCompanyCnpjPreparer();
			case "proposing_company_cnpj" -> PreparePayrollPortabilityRequestWithProposingCompanyCnpj.class;
			case "different_periodicity" -> getDifferentInstalmentPeriodicityPreparer();
			case "longer_term" -> getLongerTermPreparer();
			default -> getGreaterContractAmountPreparer();
		};
	}

	protected Class<? extends Condition> getDiffCompanyCnpjPreparer() {
		return PreparePortabilityRequestWithDiffCompanyCnpj.class;
	}

	protected Class<? extends Condition> getDifferentInstalmentPeriodicityPreparer() {
		return PreparePortabilityRequestWithDifferentInstalmentPeriodicity.class;
	}

	protected Class<? extends Condition> getLongerTermPreparer() {
		return PreparePortabilityRequestWithLongerTerm.class;
	}

	protected Class<? extends Condition> getGreaterContractAmountPreparer() {
		return PreparePortabilityRequestWithGreaterContractAmount.class;
	}

	@Override
	protected String getPortabilityRequestTitle() {
		return switch (requestType()) {
			case "different_company_cnpj" ->
				"Call the POST /portabilities endpoint with companyCnpj different than the original companyCnpj";
			case "proposing_company_cnpj" ->
				"Call the POST /portabilities endpoint with the proposing companyCnpj instead of the creditor";
			case "longer_term" ->
				"Call the POST /portabilities endpoint with totalNumberOfInstalments greater than the original contract dueInstalments";
			case "different_periodicity" ->
				"Call the POST /portabilities endpoint sending instalmentPeriodicity different than the original instalmentPeriodicity";
			default ->
				"Call the POST /portabilities endpoint with contractAmount greater than the original contractOutstandingBalance";
		};
	}

	@Override
	protected void validatePortabilityResponseParticularSteps() {
		switch (requestType()) {
			case "different_company_cnpj", "proposing_company_cnpj" ->
				validateErrorResponseCode(EnsureErrorResponseCodeFieldWasCampoInconsistente.class);
			case "longer_term" ->
				validateErrorResponseCode(EnsureErrorResponseCodeFieldWasPrazoAcimaLimite.class);
			case "different_periodicity" ->
				validateErrorResponseCode(EnsureErrorResponseCodeFieldWasPeriodicidadeInvalida.class);
			case "different_contract_amount" ->
				validateErrorResponseCode(getLastErrorResponseValidator());
		}
	}

	@Override
	protected void requestProtectedResource() {
		env.putString(PORTABILITY_REQUEST_TYPE_KEY, "different_company_cnpj");
		super.requestProtectedResource();
		if (isPayrollCreditPortability()) {
			env.putString(PORTABILITY_REQUEST_TYPE_KEY, "proposing_company_cnpj");
			performPortabilityRequestFlow(getPortabilityRequestTitle(), shouldExtractPortabilityId());
			env.putString("proposingCompanyCnpj", "98765432109876");
		}
		env.putString(PORTABILITY_REQUEST_TYPE_KEY, "different_periodicity");
		performPortabilityRequestFlow(getPortabilityRequestTitle(), shouldExtractPortabilityId());
		env.putString(PORTABILITY_REQUEST_TYPE_KEY, "longer_term");
		performPortabilityRequestFlow(getPortabilityRequestTitle(), shouldExtractPortabilityId());
		env.putString(PORTABILITY_REQUEST_TYPE_KEY, "different_contract_amount");
		performPortabilityRequestFlow(getPortabilityRequestTitle(), shouldExtractPortabilityId());
	}
}
