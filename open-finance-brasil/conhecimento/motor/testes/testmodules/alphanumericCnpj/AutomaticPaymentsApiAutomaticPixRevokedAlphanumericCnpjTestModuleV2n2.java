package net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.automaticPayments;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.AddFAPIInteractionIdToResourceEndpointRequest;
import net.openid.conformance.condition.client.CallProtectedResource;
import net.openid.conformance.condition.client.CreateRandomFAPIInteractionId;
import net.openid.conformance.condition.client.EnsureMatchingFAPIInteractionId;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddJWTAcceptHeader;
import net.openid.conformance.openbanking_brasil.testmodules.support.ClearContentTypeHeaderForResourceEndpointRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.ClearRequestObjectFromEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetResourceMethodToGet;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentStatus.EnsureSettledPaymentDebtorAndCreditorIspbAreDifferent;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.CallPatchAutomaticPaymentsConsentsEndpointSequence;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.CreatePatchRecurringPaymentsConsentsForRejectionRequestBody;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.CreatePatchRecurringPaymentsConsentsForRevocationWithoutRiskSignalsRequestBody;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.SetProtectedResourceUrlToRecurringPaymentEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createRecurringConfigurationObject.AbstractCreateRecurringConfigurationObject;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createRecurringConfigurationObject.automatic.CreateAutomaticRecurringConfigurationObjectSemanal;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.paymentReference.AbstractSetPaymentReference;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.paymentReference.v2n2.SetPaymentReferenceForSemanalPaymentV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensureThereArePayments.AbstractEnsureThereArePayments;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensureThereArePayments.EnsureThereIsOneAcscAndOneCancPayment;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.webhook.ExtractRecurringPaymentId;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetAutomaticPaymentPixRecurringV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetAutomaticPaymentRecurringConsentV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas200;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.GetRecurringConsentOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.GetRecurringPaymentPixListOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.GetRecurringPaymentPixOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.PatchRecurringConsentOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.PostRecurringConsentOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.PostRecurringPaymentPixOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureCancellationReason.EnsureCancellationReasonWasCanceladoAgendamento;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentStatus.EnsurePaymentStatusWasAcsc;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentStatus.EnsurePaymentStatusWasCanc;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "automatic-payments_api_automatic-pix-revoked_alphanumeric_cnpj_test-module_v2-2-1",
	displayName = "automatic-payments_api_automatic-pix-revoked_alphanumeric_cnpj_test-module_v2-2-1",
	summary = """
		Ensure that a scheduled payment is rejected when the consent is revoked. Must use CNPJ containing both letters and numbers (e.g. PH.N4M.W03/0001-03). The payment initiator (cnpjInitiator) is the registered numeric CNPJ 44471172000119.

		The creditor must have a CNPJ containing both letters and numbers.

		This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

		- Call POST recurring-consents with automatic Pix fields, referenceStartDate as D+1, interval SEMANAL, fixed value 0.50 BRL, firstPayment 1 BRL at D+0, sending businessEntity.document.identification and creditors/cpfCnpj containing letters and numbers
		- Expect 201 - Validate response, ensure status is AWAITING_AUTHORISATION
		- Redirect user to authorize the consent
		- Call GET recurring-consents - Expect 200, validate status is AUTHORISED, ensure businessEntity.document.identification and creditors/cpfCnpj contain letters and numbers
		- Call POST recurring-payments with firstPayment info - Expect 201
		- Poll GET recurring-payments {recurringPaymentId} while status is RCVD, ACCP or ACPD
		- Call GET recurring-payments - Expect 200, status ACSC, verify document.identification contains letters and numbers
		- Call POST recurring-payments for D+2, value 0.50 BRL, sending document.identification containing letters and numbers
		- Poll GET recurring-payments while status is RCVD, ACPD or ACCP
		- Call GET recurring-payments - Expect 200, status SCHD, verify document.identification contains letters and numbers
		- Call PATCH recurring-consents - verify businessEntity.document.identification contains letters and numbers - Expect 200
		- Call GET recurring-payments for first payment - Expect 200, status ACSC, verify document.identification contains letters and numbers
		- Call GET recurring-payments for the second payment - Expect 200, status CANC with cancellation.reason CANCELADO_AGENDAMENTO, verify document.identification contains letters and numbers
		""",
	profile = OBBProfile.OBB_PROFIlE_PHASE3,
	configurationFields = {
		"server.discoveryUrl",
		"client.client_id",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"resource.consentUrl",
		"resource.loggedUserIdentification",
		"resource.businessEntityIdentification",
		"resource.debtorAccountIspb",
		"resource.debtorAccountIssuer",
		"resource.debtorAccountNumber",
		"resource.debtorAccountType",
		"resource.contractDebtorName",
		"resource.contractDebtorIdentification",
		"resource.creditorAccountIspb",
		"resource.creditorAccountIssuer",
		"resource.creditorAccountNumber",
		"resource.creditorAccountAccountType",
		"resource.creditorName",
		"resource.creditorCpfCnpj"
	}
)
@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"resource.brazilPixPayment",
	"resource.brazilCpf",
	"resource.brazilCnpj",
	"resource.brazilOrganizationId",
	"consent.productType"
})
public class AutomaticPaymentsApiAutomaticPixRevokedAlphanumericCnpjTestModuleV2n2 extends AbstractAlphanumericCnpjAutomaticPixCorePathTestModule {

	@Override
	protected AbstractCreateRecurringConfigurationObject consentBodyCondition() {
		return new CreateAutomaticRecurringConfigurationObjectSemanal();
	}

	@Override
	protected AbstractSetPaymentReference setPaymentReferenceForSecondPayment() {
		return new SetPaymentReferenceForSemanalPaymentV2n2();
	}

	@Override
	protected void patchSecondPayment() {
		useClientCredentialsAccessToken();
		runInBlock("Call PATCH recurring-consent endpoint", () -> {
			call(new CallPatchAutomaticPaymentsConsentsEndpointSequence()
				.replace(CreatePatchRecurringPaymentsConsentsForRejectionRequestBody.class,
					condition(CreatePatchRecurringPaymentsConsentsForRevocationWithoutRiskSignalsRequestBody.class)));
			callAndContinueOnFailure(patchConsentValidator(), Condition.ConditionResult.FAILURE);
			env.mapKey("resource_endpoint_response_full", "consent_endpoint_response_full");
			callAndContinueOnFailure(validateCnpjAtPath("$.data.businessEntity.document.identification"), Condition.ConditionResult.FAILURE);
			env.unmapKey("resource_endpoint_response_full");
		});
	}

	@Override
	protected void stepsAfterFirstPayment() {
		callAndStopOnFailure(ExtractRecurringPaymentId.class);
		env.putString("first_payment_id", env.getString("payment_id"));
		super.stepsAfterFirstPayment();
	}

	@Override
	protected void postAndValidateSecondPayment() {
		super.postAndValidateSecondPayment();
		callAndStopOnFailure(ExtractRecurringPaymentId.class);
		env.putString("second_payment_id", env.getString("payment_id"));
	}

	@Override
	protected void getAndValidateRecurringPaymentsEndpoint() {
		runInBlock("Call GET recurring-payments/{recurringPaymentId} endpoint to check first payment", () -> {
			env.putString("payment_id", env.getString("first_payment_id"));
			getAndValidateRecurringPayment();
			callAndContinueOnFailure(EnsurePaymentStatusWasAcsc.class, Condition.ConditionResult.FAILURE);
			callAndContinueOnFailure(EnsureSettledPaymentDebtorAndCreditorIspbAreDifferent.class, Condition.ConditionResult.FAILURE);
		});
		runInBlock("Call GET recurring-payments endpoint to check second payment", () -> {
			env.putString("payment_id", env.getString("second_payment_id"));
			getAndValidateRecurringPayment();
			callAndContinueOnFailure(EnsurePaymentStatusWasCanc.class, Condition.ConditionResult.FAILURE);
			callAndStopOnFailure(EnsureCancellationReasonWasCanceladoAgendamento.class);
		});
	}

	protected void getAndValidateRecurringPayment() {
		callAndStopOnFailure(ClearRequestObjectFromEnvironment.class);
		callAndStopOnFailure(SetProtectedResourceUrlToRecurringPaymentEndpoint.class);
		callAndStopOnFailure(SetResourceMethodToGet.class);
		callAndStopOnFailure(ClearContentTypeHeaderForResourceEndpointRequest.class);
		callAndStopOnFailure(CreateRandomFAPIInteractionId.class);
		callAndStopOnFailure(AddFAPIInteractionIdToResourceEndpointRequest.class, "FAPI1-BASE-6.2.2-5");
		callAndStopOnFailure(AddJWTAcceptHeader.class);
		callAndStopOnFailure(CallProtectedResource.class);
		callAndStopOnFailure(EnsureResourceResponseCodeWas200.class);
		callAndContinueOnFailure(EnsureMatchingFAPIInteractionId.class, Condition.ConditionResult.FAILURE, "FAPI1-BASE-6.2.1-11");
		callAndContinueOnFailure(getPaymentValidator(), Condition.ConditionResult.FAILURE);
		callAndContinueOnFailure(validateCnpjAtPath("$.data.document.identification"), Condition.ConditionResult.FAILURE);
		validateVersionHeader();
	}

	@Override
	protected AbstractEnsureThereArePayments getEnsureThereArePaymentsCondition() {
		return new EnsureThereIsOneAcscAndOneCancPayment();
	}

	@Override
	protected Class<? extends Condition> patchPaymentValidator() {
		return null;
	}

	protected Class<? extends Condition> patchConsentValidator() {
		return PatchRecurringConsentOASValidatorV2n2.class;
	}

	@Override
	protected Class<? extends Condition> getPaymentsByConsentIdValidator() {
		return GetRecurringPaymentPixListOASValidatorV2n2.class;
	}

	@Override
	protected Class<? extends Condition> postPaymentConsentValidator() {
		return PostRecurringConsentOASValidatorV2n2.class;
	}

	@Override
	protected Class<? extends Condition> postPaymentValidator() {
		return PostRecurringPaymentPixOASValidatorV2n2.class;
	}

	@Override
	protected Class<? extends Condition> getPaymentConsentValidator() {
		return GetRecurringConsentOASValidatorV2n2.class;
	}

	@Override
	protected Class<? extends Condition> getPaymentValidator() {
		return GetRecurringPaymentPixOASValidatorV2n2.class;
	}

	@Override
	protected ConditionSequence getConsentAndResourceEndpointSequence() {
		return sequenceOf(condition(GetAutomaticPaymentRecurringConsentV2Endpoint.class), condition(GetAutomaticPaymentPixRecurringV2Endpoint.class));
	}

	@Override
	protected boolean isNewerVersion() {
		return true;
	}
}