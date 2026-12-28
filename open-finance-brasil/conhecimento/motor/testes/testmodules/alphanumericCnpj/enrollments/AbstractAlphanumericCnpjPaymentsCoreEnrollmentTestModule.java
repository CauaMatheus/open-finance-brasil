package net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.enrollments;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.abstractModule.AbstractEnrollmentsApiPaymentsCoreTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.EnsureCnpjIsAlphanumeric;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetCreditorCnpjToAlphanumeric;

public abstract class AbstractAlphanumericCnpjPaymentsCoreEnrollmentTestModule extends AbstractEnrollmentsApiPaymentsCoreTestModule {

	@Override
	protected void configureClient() {
		super.configureClient();
		callAndStopOnFailure(SetCreditorCnpjToAlphanumeric.class);
	}

	// On the POST consent response, verify the businessEntity and creditor CNPJs are alphanumeric. The full payment
	// consent (which carries data.creditor) is held in consent_endpoint_response_full, so map it onto
	// resource_endpoint_response_full for the path-based assertion.
	@Override
	protected void validatePostConsentResponse() {
		super.validatePostConsentResponse();
		env.mapKey("resource_endpoint_response_full", "consent_endpoint_response_full");
		callAndContinueOnFailure(validateCnpjAtPath("$.data.businessEntity.document.identification"), Condition.ConditionResult.FAILURE);
		callAndContinueOnFailure(validateCnpjAtPath("$.data.creditor.cpfCnpj"), Condition.ConditionResult.FAILURE);
		env.unmapKey("resource_endpoint_response_full");
	}

	// Side effect: sets cnpj_path in env before returning the condition class.
	// Must be called as a direct argument to call/callAndContinueOnFailure, not stored and invoked later.
	protected Class<? extends Condition> validateCnpjAtPath(String cnpjPath) {
		env.putString("cnpj_path", cnpjPath);
		return EnsureCnpjIsAlphanumeric.class;
	}
}