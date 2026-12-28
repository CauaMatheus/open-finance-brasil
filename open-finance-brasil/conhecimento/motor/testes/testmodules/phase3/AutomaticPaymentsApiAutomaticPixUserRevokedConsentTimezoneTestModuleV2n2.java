package net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.abstractModule.AbstractAutomaticPaymentsApiAutomaticPixReceiverRevokedConsentTimezoneTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.CreatePatchRecurringPaymentsConsentsForRevocationRevogadoUsuarioRequestBody;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensureCancelledByDocumentMatchesConsent.AbstractEnsureCancelledByDocumentMatchesConsent;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensureCancelledByDocumentMatchesConsent.EnsureCancelledByDocumentMatchesConsentLoggedUserIdentification;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetAutomaticPaymentPixRecurringV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetAutomaticPaymentRecurringConsentV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.GetRecurringConsentOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.GetRecurringPaymentPixOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.PostRecurringConsentOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.PostRecurringPaymentPixOASValidatorV2n2;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "automatic-payments_api_automatic-pix-user-revoked-consent-timezone_test-module_v2-2-1",
	displayName = "automatic-payments_api_automatic-pix-user-revoked-consent-timezone_test-module_v2-2-1",
	summary = """
		Ensure that when a user request a consent revocation between 22:00 and 23:59, payments scheduled from 00:00 of D+2 are being canceled. This test must be executed between 22:00 and 23:59.

		- Call the POST recurring-consents endpoint with AUTOMATIC PAYMENTS fields, sending referenceStartDate as D+1, interval as MENSAL, fixedAmount of 0.50 BRL and no firstPayment information.
		- Expect 201 - Validate Response and ensure status is AWAITING_AUTHORISATION. Extract recurringConsentId.
		- Redirect the user to authorize the consent.
		- Call the GET recurring-consents endpoint using the recurringConsentId.
		- Expect 200 - Validate Response and ensure status is AUTHORISED.
		- Call the POST recurring-payments endpoint with body containing recurringConsentId, paymentReference equal to "R/D+1/P1M", amount 0.50 BRL, and localInstrument AUTO, to create a recurring payment scheduled for D+3.
		- Expect 201 - Validate Response.
		- Call the PATCH recurring-consents/{recurringConsentId} endpoint using the recurringConsentId, with the body containing the operation to revoke the consent, revokedBy as INICIADORA, revokedFrom as INICIADORA and reason REVOGADO_USUARIO.
		- Expect 200 - Validate Response and ensure the consent status is updated to REVOKED.
		- Call the GET recurring-payments/{recurringPaymentId} endpoint
		- Expect 200 - Validate Response and ensure the payment is in status CANC and that the field cancellation.reason is equal to CANCELADO_AGENDAMENTO, cancellation.cancelledFrom INICIADORA, cancellation.cancelledBy.document.identification as data.loggedUser.document.identification from the consent created.
		- Validate if the current time is set between 10pm UTC-3 and 11:59pm UTC-3 - Return failure if not as defined on the test summary
		""",
	profile = OBBProfile.OBB_PROFILE,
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
public class AutomaticPaymentsApiAutomaticPixUserRevokedConsentTimezoneTestModuleV2n2 extends AbstractAutomaticPaymentsApiAutomaticPixReceiverRevokedConsentTimezoneTestModule {

	@Override
	protected Class<? extends AbstractCondition> createPatchRequestCondition() {
		return CreatePatchRecurringPaymentsConsentsForRevocationRevogadoUsuarioRequestBody.class;
	}

	@Override
	protected AbstractEnsureCancelledByDocumentMatchesConsent ensureCancelledByDocumentMatchesConsentCondition() {
		return new EnsureCancelledByDocumentMatchesConsentLoggedUserIdentification();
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
	protected boolean isNewerVersion() {
		return true;
	}

	@Override
	protected ConditionSequence getConsentAndResourceEndpointSequence() {
		return sequenceOf(condition(GetAutomaticPaymentRecurringConsentV2Endpoint.class), condition(GetAutomaticPaymentPixRecurringV2Endpoint.class));
	}
}
