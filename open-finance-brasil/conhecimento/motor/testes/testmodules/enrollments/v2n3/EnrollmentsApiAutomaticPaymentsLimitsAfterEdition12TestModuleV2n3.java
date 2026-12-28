package net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.extensions.scheduling.EnumScheduleGroup;
import net.openid.conformance.extensions.scheduling.ScheduleTestModule;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.fvp.v2n3.AbstractEnrollmentsApiAutomaticPaymentsLimitsAfterEditionTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensureErrorResponseCode.EnsureErrorResponseCodeFieldWasLimiteValorTransacaoConsentimentoExcedido;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.rejectionReason.EnsureRecurringPaymentRejectionReasonCodeWasLimiteValorTransacaoConsentimentoExcedido;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.EnsureTransactionLimitWasExactlyTwo;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.GenerateFidoClientData;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas204;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas422;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureErrorResponse.AbstractEnsureErrorResponseCodeFieldWas;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentStatus.EnsurePaymentStatusWasRjct;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.PrepareToPatchConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.CreatePatchRecurringPaymentsConsentsForRejectionRequestBody;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.CreatePatchRecurringPaymentsConsentsForRevocationWithoutRiskSignalsRequestBody;
import net.openid.conformance.openbanking_brasil.testmodules.support.schedules.Schedule1Day7PMBRL;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.CallPatchAutomaticPaymentsConsentsEndpointSequence;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "enrollments_api_automatic-payments_enrollment-limits-after-edition_1-2_test-module_v2-3",
	displayName = "enrollments_api_automatic-payments_enrollment-limits-after-edition_1-2_test-module_v2-3",
	summary = """
		Ensure that an Automatic Pix first payment above the enrollment transaction limit is refused, and hand the run over to the follow-up test. This test requires action from the tester: the enrollment has to be authorised with a transactionLimit of exactly BRL 2.00. After the test finishes, the tester needs to raise that transactionLimit to exactly BRL 3.00 in the bank application. This test module must be started before 7PM BRT.

		- GET an SSA from the directory, ensure the field software_origin_uris, and extract the first uri from the array
		- Execute a full enrollment journey sending the origin extracted above, with a transaction limit of BRL 2.00 defined by the tester during the authorisation of the enrollment, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
		- Call the GET enrollments endpoint with the enrollment ID
		- Expect a 200 response - Validate the response, check the status is AUTHORISED, and check transactionLimit is 2.00, failing with the value read and the value expected when it is not
		- Call the POST /recurring-consents endpoint with the automatic object of recurringConfiguration, sending interval as SEMANAL, isRetryAccepted as false and referenceStartDate as D+1, with automatic.fixedAmount and firstPayment.amount as BRL 3.00, the enrollment transaction limit plus 1.00, and firstPayment.date as D+0
		- Expect a 201 response
		- Call the POST enrollments fido-sign-options endpoint, sending the recurringConsentId created above
		- Expect a 201 response - Validate the response and extract the challenge
		- Call the POST Token endpoint with the refresh_token grant; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
		- Call the POST recurring-consents authorise endpoint, signing the challenge with the credential registered during the enrollment journey
		- Expect a 204 response
		- Call the GET recurring-consents endpoint with the consent ID
		- Expect a 200 response - Check the status is AUTHORISED
		- Call the POST /recurring-payments endpoint for the firstPayment, sending payment.amount as BRL 3.00, data.date as D+0, paymentReference as zero, localInstrument as MANU, authorisationFlow as FIDO_FLOW and the recurringConsentId of the consent created above
		- Expect a 201 or a 422 response - When 422, validate that errors carries the code LIMITE_VALOR_TRANSACAO_CONSENTIMENTO_EXCEDIDO
		- When 201, call the POST Token endpoint with the refresh_token grant, then Poll the GET pix recurring-payments endpoint with the payment ID while the status is RCVD, ACCP, ACPD or PDNG for up to 5 minutes, every 30 seconds
		- Expect a 200 response with status RJCT and rejectionReason.code as LIMITE_VALOR_TRANSACAO_CONSENTIMENTO_EXCEDIDO
		- Call the POST Token endpoint with the refresh_token grant again, then call the PATCH recurring-consents endpoint with the consent ID, for consent revocation
		- Expect a 200 response
		- Do not revoke the enrollment
		- Schedule enrollments_api_automatic-payments_enrollment-limits-after-edition_2-2_test-module_v2-3 for this Auth Server ID, for D+1 at 7PM BRT, storing the enrollment ID, the client ID, the refresh_token and the credential registered during the enrollment journey
		""",
	profile = OBBProfile.OBB_PROFILE,
	configurationFields = {
		"server.authorisationServerId",
		"client.client_id",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"resource.enrollmentsUrl",
		"resource.consentUrl",
		"resource.loggedUserIdentification",
		"resource.businessEntityIdentification",
		"resource.creditorCpfCnpj",
		"resource.contractDebtorName",
		"resource.contractDebtorIdentification",
		"resource.creditorName",
		"resource.creditorAccountIspb",
		"resource.creditorAccountIssuer",
		"resource.creditorAccountNumber",
		"resource.creditorAccountAccountType"
	}
)
@ScheduleTestModule(
	targetTestModule = EnrollmentsApiAutomaticPaymentsLimitsAfterEdition22TestModuleV2n3.class,
	scheduleGroup = EnumScheduleGroup.ENROLLMENTS_API_AUTOMATIC_PIX_LIMITS_AFTER_EDITION,
	waitTimeMs = 30000,
	maxAttempts = 80
)
public class EnrollmentsApiAutomaticPaymentsLimitsAfterEdition12TestModuleV2n3 extends AbstractEnrollmentsApiAutomaticPaymentsLimitsAfterEditionTestModuleV2n3 {

	@Override
	protected void performFinalCleanup() {
		super.performFinalCleanup();
		callAndContinueOnFailure(Schedule1Day7PMBRL.class, Condition.ConditionResult.FAILURE);
	}

	@Override
	protected Class<? extends Condition> expectedTransactionLimitValidator() {
		return EnsureTransactionLimitWasExactlyTwo.class;
	}

	@Override
	protected void postAndValidateConsentAuthorise() {
		runInBlock("Post recurring-consents authorise - Expects 204", () -> {
			env.putBoolean("is_client_data_registration", false);
			callAndStopOnFailure(GenerateFidoClientData.class);
			makeRefreshTokenCall();
			call(createConsentsAuthoriseSteps());
			callAndContinueOnFailure(EnsureResourceResponseCodeWas204.class, Condition.ConditionResult.FAILURE);
		});
	}

	@Override
	protected void perform422ResponseActions() {
		runInBlock("Validating 422 response", () -> {
			callAndContinueOnFailure(EnsureResourceResponseCodeWas422.class, Condition.ConditionResult.FAILURE);
			env.mapKey(AbstractEnsureErrorResponseCodeFieldWas.RESPONSE_ENV_KEY, "resource_endpoint_response_full");
			callAndContinueOnFailure(EnsureErrorResponseCodeFieldWasLimiteValorTransacaoConsentimentoExcedido.class, Condition.ConditionResult.FAILURE);
			env.unmapKey(AbstractEnsureErrorResponseCodeFieldWas.RESPONSE_ENV_KEY);
		});
	}

	@Override
	protected void performNon422ResponseActions() {
		pollAndValidatePaymentOutcome();
	}

	@Override
	protected int pollAttempts() {
		return 10;
	}

	@Override
	protected String pollBlockLabel() {
		return "Get recurring payments endpoint - Expects 200 with RJCT status for LIMITE_VALOR_TRANSACAO_CONSENTIMENTO_EXCEDIDO";
	}

	@Override
	protected void validateFinalState() {
		callAndContinueOnFailure(EnsurePaymentStatusWasRjct.class, Condition.ConditionResult.FAILURE);
		callAndContinueOnFailure(EnsureRecurringPaymentRejectionReasonCodeWasLimiteValorTransacaoConsentimentoExcedido.class, Condition.ConditionResult.FAILURE);
	}

	@Override
	public void cleanup() {
		cleanupRecurringConsentWithRefreshToken();
	}

	protected void cleanupRecurringConsentWithRefreshToken() {
		if (env.getString("consent_id") != null) {
			runInBlock("Patch recurring consent - Revoking, using a freshly renewed token", () -> {
				env.putBoolean("expects_self_link", false);
				makeRefreshTokenCall();
				String consentUrl = env.getString("config", "resource.consentUrl");
				String consentId = env.getString("consent_id");
				env.putString("consent_url", String.format("%s/%s", consentUrl, consentId));
				env.putString("http_method", "PATCH");
				call(new CallPatchAutomaticPaymentsConsentsEndpointSequence()
					.skip(PrepareToPatchConsentRequest.class, "URL already set for recurring consent")
					.replace(CreatePatchRecurringPaymentsConsentsForRejectionRequestBody.class,
						condition(CreatePatchRecurringPaymentsConsentsForRevocationWithoutRiskSignalsRequestBody.class)));
			});
		}
	}
}
