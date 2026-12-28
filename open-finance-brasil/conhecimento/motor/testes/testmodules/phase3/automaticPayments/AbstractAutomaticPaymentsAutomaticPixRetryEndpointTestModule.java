package net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.client.CreatePaymentRequestEntityClaims;
import net.openid.conformance.condition.client.CreatePaymentRetryRequestEntityClaims;
import net.openid.conformance.openbanking_brasil.testmodules.support.PrepareToPostConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetProtectedResourceUrlToPaymentsEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ExtractOriginalPaymentDataFromListResponse;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.SetProtectedResourceUrlToRecurringPaymentRetryEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.GenerateRecurringPaymentRetryBody;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.CallPixPaymentsEndpointSequence;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddAudAsProtectedResourceUrlToRequestObject;
import net.openid.conformance.condition.client.AddAudAsPaymentInitiationUriToRequestObject;
import net.openid.conformance.sequence.ConditionSequence;

public abstract class AbstractAutomaticPaymentsAutomaticPixRetryEndpointTestModule extends AbstractAutomaticPaymentsAutomaticPixRetryPathTestModule {
	/**
	 * This class should be extended by automatic pix tests that follow the steps bellow:
	 *     - Call the GET recurring-consents {recurringConsentId} endpoint, using the {value} specified in the Config and a client_credentials token.
	 *     - Expect a 200 response - Validate the response, ensure the status is "Authorised", isRetryAccepted is {value}, no firstPayment information is present.
	 *     - Call the GET recurring-payments endpoint with the recurringConsentId sent as a query parameter.
	 *     - Expect a 200 response - Validate the response, ensure there is {value} payment(s), the status is "RJCT", and the payment date is set to {value}.
	 *     - Call the POST recurring-payments/{originalRecurringPaymentId}/retry endpoint, using client credentials access token. Send a new E2EID, date as D+1, and include the first paymentId in originalRecurringPaymentId.
	 *     - Expect 422 {value} or 201 - Validate Response
	 *     If a 201 is returned:
	 *     - Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, ACCP
	 *     - Call the GET recurring-payments {recurringPaymentId}
	 *     - Expect 200 - Validate Response and ensure status is {value}, ensure that rejectionReason.code is {value}
	 * In order to properly fetch the previously created recurring-consent and create the new recurring-payment, the user will need to provide the following fields:
	 *     - resource.recurringConsentId
	 *     - resource.refreshToken
	 */

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		callAndStopOnFailure(PrepareToPostConsentRequest.class);
		callAndStopOnFailure(getSetConfigurationFieldsForRetryTestCondition().getClass());
	}

	@Override
	protected void performAuthorizationFlow(){
		createClientCredentialsToken();
		getAndValidateRecurringConsent();
		getAndValidateRecurringPaymentsList();
		postAndValidateRecurringPaymentRetry();
		onPostAuthorizationFlowComplete();
	}

	protected void postAndValidateRecurringPaymentRetry() {
		useClientCredentialsAccessToken();
		configurePayment();
		requestProtectedResource();
	}

	@Override
	protected void configurePayment() {
		super.configurePayment();
		generateRecurringPaymentRetryBody();
	}

	protected void generateRecurringPaymentRetryBody() {
		callAndStopOnFailure(GenerateRecurringPaymentRetryBody.class);
	}

	@Override
	protected void getAndValidateRecurringPaymentsList() {
		super.getAndValidateRecurringPaymentsList();
		callAndStopOnFailure(ExtractOriginalPaymentDataFromListResponse.class);
	}

	@Override
	protected ConditionSequence getPixPaymentSequence() {
		return new CallPixPaymentsEndpointSequence().replace(
			CreatePaymentRequestEntityClaims.class,
			condition(CreatePaymentRetryRequestEntityClaims.class)
		).replace(
			SetProtectedResourceUrlToPaymentsEndpoint.class,
			condition(SetProtectedResourceUrlToRecurringPaymentRetryEndpoint.class)
		).replace(
			AddAudAsPaymentInitiationUriToRequestObject.class,
			condition(AddAudAsProtectedResourceUrlToRequestObject.class)
		);
	}

	@Override
	protected void startPixPaymentsBlock() {
		eventLog.startBlock(currentClientString() + "Call pix/recurring-payments/{originalRecurringPaymentId}/retry endpoint");
	}
}
