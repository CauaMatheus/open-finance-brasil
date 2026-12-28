package net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.CallTokenEndpointAndReturnFullResponse;
import net.openid.conformance.condition.client.CheckForAccessTokenValue;
import net.openid.conformance.condition.client.CheckIfTokenEndpointResponseError;
import net.openid.conformance.condition.client.CheckTokenEndpointHttpStatus200;
import net.openid.conformance.condition.client.CreateEmptyResourceEndpointRequestHeaders;
import net.openid.conformance.condition.client.CreateTokenEndpointRequestForClientCredentialsGrant;
import net.openid.conformance.condition.client.ExtractAccessTokenFromTokenResponse;
import net.openid.conformance.condition.client.SetPaymentsScopeOnTokenEndpointRequest;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.fvp.v2n3.AbstractEnrollmentsApiAutomaticPaymentsLimitsAfterEditionTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.CleanBrazilIds;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ExtractRefreshTokenFromConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.SetRecurringPaymentsScopeOnTokenEndpointRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createRecurringConfigurationObject.AbstractCreateRecurringConfigurationObject;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createRecurringConfigurationObject.automatic.CreateAutomaticRecurringConfigurationObjectSemanalFixedAtTransactionLimitAmount;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.setAutomaticPaymentAmount.AbstractSetAutomaticPaymentAmount;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.setAutomaticPaymentAmount.SetAutomaticPaymentAmountToTransactionLimit;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.EnsureTransactionLimitWasExactlyThree;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.FAPIBrazilAddEnrollmentIdToClientScope;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.RestoreEnrollmentLimitsAfterEditionScheduleHandoff;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.SetRpIdFromMtlsCertificate;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.SetAuthorisationFlowIntentToFido;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.SetPaymentsDataToBeJsonArray;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsNrj.SetConsentIdInPaymentsRequestBody;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentStatus.EnsurePaymentStatusWasAcsc;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentStatus.EnsureSettledPaymentDebtorAndCreditorIspbAreDifferent;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.paymentCheckPollStatus.CheckPaymentPollStatusAcscV2;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.ExtractSoftwareOriginUriFromDirectorySSASteps;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "enrollments_api_automatic-payments_enrollment-limits-after-edition_2-2_test-module_v2-3",
	displayName = "enrollments_api_automatic-payments_enrollment-limits-after-edition_2-2_test-module_v2-3",
	summary = """
		Ensure that an Automatic Pix first payment settles after the enrollment transaction limit has been raised to exactly BRL 3.00 and a new consent has been created. Raising that limit is done by the tester in the bank application between the two runs.

		This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

		- Call the GET enrollments endpoint using the stored enrollment ID and a client_credentials token with the recurring-payments scope
		- Expect a 200 response - Validate the response, check the status is AUTHORISED, and check transactionLimit is 3.00, failing with the value read and the value expected when it is not
		- Call the POST /recurring-consents endpoint with the automatic object of recurringConfiguration, sending interval as SEMANAL, isRetryAccepted as false and referenceStartDate as D+1, with automatic.fixedAmount and firstPayment.amount as BRL 3.00, the raised enrollment transaction limit, and firstPayment.date as D+0
		- Expect a 201 response
		- Call the POST enrollments fido-sign-options endpoint for the enrollment, sending the recurringConsentId created above
		- Expect a 201 response - Validate the response and extract the challenge
		- Call the POST Token endpoint with the refresh_token grant, using the refresh_token stored by the head test; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
		- Call the POST recurring-consents authorise endpoint, signing the challenge with the credential registered during the enrollment journey of the head test
		- Expect a 204 response
		- Call the GET recurring-consents endpoint with the consent ID
		- Expect a 200 response - Check the status is AUTHORISED
		- Call the POST /recurring-payments endpoint for the firstPayment, sending payment.amount as BRL 3.00, data.date as D+0, paymentReference as zero, localInstrument as MANU, authorisationFlow as FIDO_FLOW and the recurringConsentId of the consent created above
		- Expect a 201 response
		- Poll the GET pix recurring-payments endpoint with the payment ID while the status is PDNG for up to 30 minutes, and while the status is RCVD, ACCP or ACPD for up to 5 minutes, every 30 seconds - Refresh Token to be called each 3 minutes
		- Expect a 200 response with status ACSC
		- Call the PATCH recurring-consents endpoint with the consent ID, for consent revocation
		- Expect a 200 response
		- Call the PATCH enrollments endpoint with the enrollment ID, for enrollment revocation, on every outcome, including a failed run
		- Expect a 204 response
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
		"resource.creditorAccountAccountType",
		"enrollment_id"
	}
)
public class EnrollmentsApiAutomaticPaymentsLimitsAfterEdition22TestModuleV2n3 extends AbstractEnrollmentsApiAutomaticPaymentsLimitsAfterEditionTestModuleV2n3 {

	private static final String ENROLLMENTS_TOKEN = "enrollments_token";
	private static final String ACCESS_TOKEN = "access_token";

	private int pollIteration = 0;

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		callAndStopOnFailure(CleanBrazilIds.class, Condition.ConditionResult.FAILURE);
		callAndStopOnFailure(SetPaymentsDataToBeJsonArray.class);
		callAndStopOnFailure(SetAuthorisationFlowIntentToFido.class);
	}

	@Override
	protected void performAuthorizationFlow() {
		callAndStopOnFailure(RestoreEnrollmentLimitsAfterEditionScheduleHandoff.class);
		call(new ExtractSoftwareOriginUriFromDirectorySSASteps());
		callAndStopOnFailure(ExtractRefreshTokenFromConfig.class);
		callAndStopOnFailure(SetRpIdFromMtlsCertificate.class);
		callAndStopOnFailure(FAPIBrazilAddEnrollmentIdToClientScope.class);
		createNewClientCredentialsToken();
		useClientCredentialsAccessToken();
		getEnrollmentsAfterFidoRegistration();
		makeRefreshTokenCall();
		env.putObject(ENROLLMENTS_TOKEN, env.getObject(ACCESS_TOKEN));
		onPostAuthorizationFlowComplete();
	}

	@Override
	protected void setScopeForClientCredentialsToken() {
		callAndStopOnFailure(SetRecurringPaymentsScopeOnTokenEndpointRequest.class);
	}

	@Override
	protected void getEnrollmentsAfterFidoRegistration() {
		callAndStopOnFailure(CreateEmptyResourceEndpointRequestHeaders.class);
		super.getEnrollmentsAfterFidoRegistration();
	}

	@Override
	protected Class<? extends Condition> expectedTransactionLimitValidator() {
		return EnsureTransactionLimitWasExactlyThree.class;
	}

	@Override
	protected void validateExpectedTransactionLimit() {
		callAndStopOnFailure(expectedTransactionLimitValidator(), Condition.ConditionResult.FAILURE);
	}

	@Override
	protected AbstractCreateRecurringConfigurationObject consentBodyCondition() {
		return new CreateAutomaticRecurringConfigurationObjectSemanalFixedAtTransactionLimitAmount();
	}

	@Override
	protected AbstractSetAutomaticPaymentAmount setAutomaticPaymentAmount() {
		return new SetAutomaticPaymentAmountToTransactionLimit();
	}

	@Override
	protected void postAndValidateConsentAuthorise() {
		userAuthorisationCodeAccessToken();
		env.putObject(ACCESS_TOKEN, env.getObject(ENROLLMENTS_TOKEN));
		super.postAndValidateConsentAuthorise();
	}

	@Override
	protected void postAndValidatePayment() {
		userAuthorisationCodeAccessToken();
		runInBlock(currentClientString() + "Call recurring-payments endpoint - Expects 201", () -> {
			callAndStopOnFailure(SetConsentIdInPaymentsRequestBody.class);
			call(getPixPaymentSequence());
		});
		pollAndValidatePaymentOutcome();
	}

	@Override
	protected int pollAttempts() {
		return 70;
	}

	@Override
	protected String pollBlockLabel() {
		return "Get recurring payments endpoint - Expects 200 with ACSC status";
	}

	@Override
	protected void resetPollState() {
		pollIteration = 0;
	}

	@Override
	protected ConditionSequence getRepeatSequence() {
		pollIteration++;
		if (pollIteration % 6 == 0) {
			makeRefreshTokenCall();
		}
		return super.getRepeatSequence();
	}

	@Override
	protected void validateFinalState() {
		callAndContinueOnFailure(EnsurePaymentStatusWasAcsc.class, Condition.ConditionResult.FAILURE);
		callAndContinueOnFailure(EnsureSettledPaymentDebtorAndCreditorIspbAreDifferent.class, Condition.ConditionResult.FAILURE);
	}

	@Override
	protected Class<? extends Condition> getPaymentPollStatusCondition() {
		return CheckPaymentPollStatusAcscV2.class;
	}

	@Override
	protected void cleanupEnrollment() {
		runInBlock("Create new client_credentials token for enrollment revocation", () -> {
			callAndStopOnFailure(CreateTokenEndpointRequestForClientCredentialsGrant.class);
			callAndStopOnFailure(SetPaymentsScopeOnTokenEndpointRequest.class);
			mapClientAuthKeys("token_endpoint_request_form_parameters", "token_endpoint_request_headers");
			call(sequence(addTokenEndpointClientAuthentication));
			unmapClientAuthKeys();
			callAndStopOnFailure(CallTokenEndpointAndReturnFullResponse.class);
			callAndStopOnFailure(CheckTokenEndpointHttpStatus200.class);
			callAndStopOnFailure(CheckIfTokenEndpointResponseError.class);
			callAndStopOnFailure(CheckForAccessTokenValue.class);
			callAndStopOnFailure(ExtractAccessTokenFromTokenResponse.class);
		});
		env.putObject(ENROLLMENTS_TOKEN, env.getObject(ACCESS_TOKEN));
		super.cleanupEnrollment();
	}
}
