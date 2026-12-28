package net.openid.conformance.openbanking_brasil.testmodules.enrollments.fvp.v2n3;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.RememberOriginalScopes;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.abstractModule.AbstractEnrollmentsApiAutomaticPaymentsAuthorisedTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.CleanBrazilIds;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.SetPaymentsAndRecurringPaymentsScopeOnTokenEndpointRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.SetRecurringPaymentsScopeOnTokenEndpointRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.EnsureEnrollmentDoesNotContainExpirationDateTime;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetAutomaticPaymentPixRecurringV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetAutomaticPaymentRecurringConsentV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetEnrollmentsV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.createRequestBody.CreateEnrollmentsRequestBodyWithoutDebtorAccount;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.prepareTo.PrepareToPostEnrollments;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.SetAuthorisationFlowIntentToFido;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.SetPaymentsDataToBeJsonArray;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.SignEnrollmentsRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.createRequestBody.CreateFidoAuthorizeRequestBodyToRequestEntityClaims;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.createRequestBody.CreateRiskSignalsRequestBodyToRequestEntityClaims;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.editRequestBody.EditConsentsAuthoriseRequestBodyToRemoveRiskSignalsFields;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.editRequestBody.editRequestBodyToAddClientExtensionResults.EditRiskSignalsRequestBodyToRemoveFields;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.prepareTo.PrepareToPostConsentsAuthorize;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.prepareTo.PrepareToPostRecurringConsentsAuthorize;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.prepareTo.PrepareToPostRiskSignals;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.PostEnrollmentsResourceSteps;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.RenewClientCredentialsAccessTokenSteps;
import net.openid.conformance.openbanking_brasil.testmodules.support.yacs.AddContractDebtorProdValuesToConfig;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "fvp-enrollments_automatic-payments_authorised-executed-scheduled-successfully_v2-3",
	displayName = "fvp-enrollments_automatic-payments_authorised-executed-scheduled-successfully_v2-3",
	summary = """
		Ensure that after a successful device enrollment flow, the adhesion payment and the recurring weekly payments for automatic Pix can be successfully authorized and executed.

		This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

		- GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
		- Execute a full enrollment journey sending the origin extracted above and not sending the following optional riskSignals isRootedDevice, screenBrightness, elapsedTimeSinceBoot, extract the enrollment ID, and store the refresh_token generated ensuring it has the nrp-consents, recurring-payments scope and permissions as ["RECURRING_PAYMENTS_INITIATE"]
		- Call the GET enrollments endpoint
		- Expect a 200 response - Validate the response and check if the status is "AUTHORISED", and that the expirationDateTime is not sent back
		- Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as D+1, interval as SEMANAL, a fixed Amount of 0.50 BRL, and sending firstPayment information with amount as 1 BRL, date as D+0
		- Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
		- Call the POST sign-options endpoint with the recurringConsentId created
		- Expect 201 - Validate response and extract challenge
		- Call the POST Token endpoint with the refresh_token grant, ensuring a token with the nrp-consents, recurring-payments scope was issued
		- Call POST recurring-consent authorize with valid payload, signing the challenge with the compliant private key, and not sending the following optional riskSignals isRootedDevice, screenBrightness, elapsedTimeSinceBoot
		- Expect 204
		- Call the GET recurring-consents endpoint
		- Expect 200 - Validate Response and ensure status is AUTHORISED
		- Call the POST recurring-payments endpoint with the information defined firstPayment payload
		- Expect 201 - Validate Response
		- Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, ACCP or ACPD
		- Call the GET recurring-payments {recurringPaymentId}
		- Expect 200 - Validate Response and ensure status is ACSC
		- Call the POST Token endpoint with the client_credentials grant to renew the token used by GET recurring-payments
		- Call the POST recurring-payments endpoint with a payment for D+2, and amount as 0.5 BRL
		- Expect 201 - Validate Response
		- Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
		- Call the GET recurring-payments {recurringPaymentId}
		- Expect 200 - Validate Response and ensure status is SCHD
		- Call the POST Token endpoint with the client_credentials grant to renew the token used by PATCH recurring-consents
		- Call the PATCH recurring-consents {recurringConsentId} to revoke it
		- Expect 200
		- Call the POST Token endpoint with the client_credentials grant to renew the token used by PATCH Enrollments
		- Call the PATCH Enrollments {EnrollmentID}
		- Expect 204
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
@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"resource.enrollmentsUrl",
	"resource.consentUrl",
	"resource.resourceUrl",
	"resource.contractDebtorName",
	"resource.contractDebtorIdentification",
})
public class FvpEnrollmentsApiAutomaticPaymentsAuthorisedTestModuleV2n3 extends AbstractEnrollmentsApiAutomaticPaymentsAuthorisedTestModuleV2n3 {

	@Override
	protected void configureClient() {
		super.configureClient();
		callAndStopOnFailure(AddContractDebtorProdValuesToConfig.class);
	}

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		callAndStopOnFailure(CleanBrazilIds.class, Condition.ConditionResult.FAILURE);
		callAndStopOnFailure(SetPaymentsDataToBeJsonArray.class);
		callAndStopOnFailure(SetAuthorisationFlowIntentToFido.class);
		callAndStopOnFailure(CreateEnrollmentsRequestBodyWithoutDebtorAccount.class);
		callAndStopOnFailure(PrepareToPostEnrollments.class);
	}

	@Override
	protected ConditionSequence getConsentAndResourceEndpointSequence() {
		return sequenceOf(condition(GetAutomaticPaymentRecurringConsentV2Endpoint.class), condition(GetAutomaticPaymentPixRecurringV2Endpoint.class), condition(GetEnrollmentsV2Endpoint.class));
	}

	@Override
	protected void getEnrollmentsAfterFidoRegistration() {
		super.getEnrollmentsAfterFidoRegistration();
		callAndContinueOnFailure(EnsureEnrollmentDoesNotContainExpirationDateTime.class, Condition.ConditionResult.FAILURE);
		callAndContinueOnFailure(RememberOriginalScopes.class, Condition.ConditionResult.FAILURE);
	}

	@Override
	protected PostEnrollmentsResourceSteps createPostRiskSignalsSteps() {
		PostEnrollmentsResourceSteps steps = new PostEnrollmentsResourceSteps(
			new PrepareToPostRiskSignals(),
			CreateRiskSignalsRequestBodyToRequestEntityClaims.class,
			true
		);
		steps.insertBefore(SignEnrollmentsRequest.class, condition(EditRiskSignalsRequestBodyToRemoveFields.class));
		return steps;
	}

	@Override
	protected ConditionSequence createConsentsAuthoriseSteps() {
		PostEnrollmentsResourceSteps steps = new PostEnrollmentsResourceSteps(
			new PrepareToPostConsentsAuthorize(),
			CreateFidoAuthorizeRequestBodyToRequestEntityClaims.class,
			true
		);
		steps.replace(PrepareToPostConsentsAuthorize.class, condition(PrepareToPostRecurringConsentsAuthorize.class));
		steps.insertBefore(SignEnrollmentsRequest.class, condition(EditConsentsAuthoriseRequestBodyToRemoveRiskSignalsFields.class));
		return steps;
	}

	@Override
	public void cleanup() {
		runIndependentCleanupSteps(this::renewRecurringConsentCleanupToken, this::cleanupRecurringConsent,
			this::renewEnrollmentCleanupToken, this::cleanupEnrollment);
	}

	protected void renewRecurringConsentCleanupToken() {
		if (env.getString("consent_id") == null) {
			return;
		}
		call(new RenewClientCredentialsAccessTokenSteps(addTokenEndpointClientAuthentication,
			SetRecurringPaymentsScopeOnTokenEndpointRequest.class, "old_access_token"));
	}

	protected void renewEnrollmentCleanupToken() {
		if (env.getString("enrollment_id") == null) {
			return;
		}
		call(new RenewClientCredentialsAccessTokenSteps(addTokenEndpointClientAuthentication,
			SetPaymentsAndRecurringPaymentsScopeOnTokenEndpointRequest.class, "enrollments_token"));
	}

	@Override
	protected void executeFurtherSteps() {
		call(new RenewClientCredentialsAccessTokenSteps(addTokenEndpointClientAuthentication,
			SetRecurringPaymentsScopeOnTokenEndpointRequest.class, "old_access_token"));
		super.executeFurtherSteps();
	}

}
