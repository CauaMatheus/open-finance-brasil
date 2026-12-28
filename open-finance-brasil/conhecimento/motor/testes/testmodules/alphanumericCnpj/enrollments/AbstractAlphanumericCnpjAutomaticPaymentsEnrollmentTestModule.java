package net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.enrollments;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.abstractModule.AbstractEnrollmentsApiAutomaticPaymentsAuthorisedTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.EnsureCnpjIsAlphanumeric;

public abstract class AbstractAlphanumericCnpjAutomaticPaymentsEnrollmentTestModule extends AbstractEnrollmentsApiAutomaticPaymentsAuthorisedTestModuleV2n3 {

	// After each recurring payment settles, verify the alphanumeric CNPJ on the payment document — for both the first
	// (ACSC) and second (SCHD) payments, since validateFinalState runs for both.
	@Override
	protected void validateFinalState() {
		super.validateFinalState();
		callAndContinueOnFailure(validateCnpjAtPath("$.data.document.identification"), Condition.ConditionResult.FAILURE);
	}

	// On the authorised recurring consent, verify the businessEntity and creditor CNPJs are alphanumeric (the consent
	// body is held in consent_endpoint_response_full; map it onto resource_endpoint_response_full for the assertion).
	@Override
	protected void validateGetConsentResponse() {
		super.validateGetConsentResponse();
		env.mapKey("resource_endpoint_response_full", "consent_endpoint_response_full");
		callAndContinueOnFailure(validateCnpjAtPath("$.data.businessEntity.document.identification"), Condition.ConditionResult.FAILURE);
		callAndContinueOnFailure(validateCnpjAtPath("$.data.creditors[*].cpfCnpj"), Condition.ConditionResult.FAILURE);
		env.unmapKey("resource_endpoint_response_full");
	}

	// Side effect: sets cnpj_path in env before returning the condition class.
	// Must be called as a direct argument to call/callAndContinueOnFailure, not stored and invoked later.
	protected Class<? extends Condition> validateCnpjAtPath(String cnpjPath) {
		env.putString("cnpj_path", cnpjPath);
		return EnsureCnpjIsAlphanumeric.class;
	}
}