package net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.automaticPayments;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.abstractModule.AbstractAutomaticPaymentsApiSweepingAccountsCoreTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.EnsureCnpjIsAlphanumeric;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.EnsureSweepingCreditorCnpjMatchesBusinessEntity;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editConsentBody.EditRecurringPaymentsConsentBodyToAddSweepingCreditor;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.EditRecurringPaymentBodyToSetSweepingCreditorAccount;

public abstract class AbstractAlphanumericCnpjAutomaticPaymentsSweepingTestModule extends AbstractAutomaticPaymentsApiSweepingAccountsCoreTestModule {

	@Override
	protected void setupResourceEndpoint() {
		// Business rule (Pix Automático - Transferências Inteligentes): the recipient must be of the same ownership as
		// the payer, so the sweeping creditor CNPJ must equal the payer's business entity CNPJ. Validate before building.
		callAndStopOnFailure(EnsureSweepingCreditorCnpjMatchesBusinessEntity.class);
		super.setupResourceEndpoint();
		// Replace the consent creditor with the sweeping-dedicated (same ownership) creditor, after the consent body
		// has been built and copied to the resource.
		callAndStopOnFailure(EditRecurringPaymentsConsentBodyToAddSweepingCreditor.class);
	}

	@Override
	protected void startPixPaymentsBlock() {
		super.startPixPaymentsBlock();
		// Set the recurring payment's creditorAccount to the sweeping-dedicated (me-to-me) account.
		callAndStopOnFailure(EditRecurringPaymentBodyToSetSweepingCreditorAccount.class);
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

	// After each sweeping payment settles, verify the alphanumeric CNPJ on the payment document —
	// validateFinalState runs for both payments.
	@Override
	protected void validateFinalState() {
		super.validateFinalState();
		callAndContinueOnFailure(validateCnpjAtPath("$.data.document.identification"), Condition.ConditionResult.FAILURE);
	}

	// On the final payments-by-consent list (both payments retrieved together), verify each payment's
	// document.identification is alphanumeric.
	@Override
	protected void fetchPaymentsEndpoint() {
		super.fetchPaymentsEndpoint();
		callAndContinueOnFailure(validateCnpjAtPath("$.data[*].document.identification"), Condition.ConditionResult.FAILURE);
	}

	// Side effect: sets cnpj_path in env before returning the condition class.
	// Must be called as a direct argument to call/callAndContinueOnFailure, not stored and invoked later.
	protected Class<? extends Condition> validateCnpjAtPath(String cnpjPath) {
		env.putString("cnpj_path", cnpjPath);
		return EnsureCnpjIsAlphanumeric.class;
	}
}