package net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.automaticPayments;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.abstractModule.AbstractAutomaticPaymentsApiMultipleConsentsCoreTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.EnsureCnpjIsAlphanumeric;

public abstract class AbstractAlphanumericCnpjAutomaticPaymentsMultipleConsentsTestModule extends AbstractAutomaticPaymentsApiMultipleConsentsCoreTestModule {

	// On the consent (checked at PARTIALLY_ACCEPTED), verify the businessEntity and creditor CNPJs are alphanumeric
	// (the consent body is held in consent_endpoint_response_full; map it onto resource_endpoint_response_full).
	@Override
	protected void validateGetConsentResponse() {
		super.validateGetConsentResponse();
		env.mapKey("resource_endpoint_response_full", "consent_endpoint_response_full");
		callAndContinueOnFailure(validateCnpjAtPath("$.data.businessEntity.document.identification"), Condition.ConditionResult.FAILURE);
		callAndContinueOnFailure(validateCnpjAtPath("$.data.creditors[*].cpfCnpj"), Condition.ConditionResult.FAILURE);
		env.unmapKey("resource_endpoint_response_full");
	}

	// After the payment settles, verify the alphanumeric CNPJ on the payment document.
	@Override
	protected void validateFinalState() {
		super.validateFinalState();
		callAndContinueOnFailure(validateCnpjAtPath("$.data.document.identification"), Condition.ConditionResult.FAILURE);
	}

	// Side effect: sets cnpj_path in env before returning the condition class.
	// Must be called as a direct argument to call/callAndContinueOnFailure, not stored and invoked later.
	protected Class<? extends Condition> validateCnpjAtPath(String cnpjPath) {
		env.putString("cnpj_path", cnpjPath);
		return EnsureCnpjIsAlphanumeric.class;
	}
}