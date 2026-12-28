package net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.AddAudAsPaymentInitiationUriToRequestObject;
import net.openid.conformance.condition.client.CreatePaymentRequestEntityClaims;
import net.openid.conformance.condition.client.CreatePaymentRetryRequestEntityClaims;
import net.openid.conformance.extensions.scheduling.EnumScheduleGroup;
import net.openid.conformance.extensions.scheduling.ScheduleTestModule;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.abstractModule.AbstractAutomaticPaymentsApiAutomaticPixSchedulingRetry2TestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddAudAsProtectedResourceUrlToRequestObject;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetProtectedResourceUrlToPaymentsEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.SetProtectedResourceUrlToRecurringPaymentRetryEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editConsentBody.EditRecurringPaymentsConsentBodyToRemoveDebtorAccount;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.GenerateRecurringPaymentRetryBody;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetAutomaticPaymentPixRecurringV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetAutomaticPaymentRecurringConsentV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.GetRecurringConsentOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.GetRecurringPaymentPixListOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.GetRecurringPaymentPixOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.PatchRecurringPaymentPixOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.PostRecurringConsentOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.PostRecurringPaymentPixRetryOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.CallPixPaymentsEndpointSequence;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "automatic-payments_api_automatic-pix-scheduling-retry_2-3_test-module_v2-2-1",
	displayName = "automatic-payments_api_automatic-pix-scheduling-retry_2-3_test-module_v2-2-1",
	summary = """
		Ensure the original scheduled payment failed and a new payment retry is scheduled. This test module should be executed between 09h00pm and 11h59pm.

		- Call the GET recurring-consents {recurringConsentId} endpoint, using the stored Consent ID and a client_credentials token.
		- Expect a 200 response - Validate the response, ensure the status is "AUTHORISED", isRetryAccepted is true, no firstPayment information is present.
		- Call the GET recurring-payments endpoint with the recurringConsentId sent as a query parameter.
		- Expect a 200 response - Validate the response, ensure there is one payment, the status is RJCT, and the payment date is set to today. If there is not exactly one payment with status RJCT, interrupt the test.
		- Call the GET recurring-payments {recurringPaymentId} endpoint to fetch the original payment data.
		- Expect a 200 response - Validate the response and extract its fields.
		- Call the POST Token endpoint with the refresh_token grant, using the stored refresh token
		- Call the POST recurring-payments/{originalRecurringPaymentId}/retry endpoint, using client credentials access token. Send a new E2EID, date as D+1, and include the first paymentId in originalRecurringPaymentId.
		- Expect 201 - Validate Response
		- Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
		- Call the GET recurring-payments {recurringPaymentId}
		- Expect 200 - Validate Response and ensure status is SCHD
		- Check if current time is between 9:00 PM and 11:59 PM (BRT). If not, interrupt the test.
		- Schedule the automatic-payments_api_automatic-pix-scheduling-retry_3-3_test-module_v2-2-1 for the same Authorization Server ID to run at D+1 at 9PM (BRT), saving the consentID, paymentID, clientId and refresh_token used
		""",
	profile = OBBProfile.OBB_PROFILE,
	configurationFields = {
		"server.authorisationServerId",
		"server.discoveryUrl",
		"client.client_id",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"resource.consentUrl",
		"resource.loggedUserIdentification",
		"resource.businessEntityIdentification",
		"resource.contractDebtorName",
		"resource.contractDebtorIdentification",
		"resource.creditorAccountIspb",
		"resource.creditorAccountIssuer",
		"resource.creditorAccountNumber",
		"resource.creditorAccountAccountType",
		"resource.creditorName",
		"resource.creditorCpfCnpj",
		"resource.schedulingRetryAcceptedRecurringConsentId",
		"resource.schedulingRetryAcceptedRecurringPaymentId",
		"resource.schedulingRetryAcceptedClientId",
		"resource.schedulingRetryAcceptedRefreshToken"
	}
)
@ScheduleTestModule(targetTestModule = AutomaticPaymentsApiAutomaticPixSchedulingRetry3Of3TestModuleV2n2.class, scheduleGroup = EnumScheduleGroup.AUTOMATIC_PAYMENTS_API_AUTOMATIC_PIX_SCHEDULING_RETRY)
public class AutomaticPaymentsApiAutomaticPixSchedulingRetry2Of3TestModuleV2n2 extends AbstractAutomaticPaymentsApiAutomaticPixSchedulingRetry2TestModule {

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
		return PostRecurringPaymentPixRetryOASValidatorV2n2.class;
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

	@Override
	protected void editConsentBody() {
		callAndStopOnFailure(EditRecurringPaymentsConsentBodyToRemoveDebtorAccount.class);
	}

	@Override
	protected Class<? extends Condition> patchPaymentValidator() {
		return PatchRecurringPaymentPixOASValidatorV2n2.class;
	}

	@Override
	protected ConditionSequence getPixPaymentSequence() {
		return new CallPixPaymentsEndpointSequence()
			.replace(CreatePaymentRequestEntityClaims.class, condition(CreatePaymentRetryRequestEntityClaims.class))
			.replace(SetProtectedResourceUrlToPaymentsEndpoint.class, condition(SetProtectedResourceUrlToRecurringPaymentRetryEndpoint.class))
			.replace(AddAudAsPaymentInitiationUriToRequestObject.class, condition(AddAudAsProtectedResourceUrlToRequestObject.class));
	}

	@Override
	protected void configurePayment() {
		super.configurePayment();
		callAndStopOnFailure(GenerateRecurringPaymentRetryBody.class);
	}

	@Override
	protected void startPixPaymentsBlock() {
		eventLog.startBlock(currentClientString() + "Call pix/recurring-payments/{originalRecurringPaymentId}/retry endpoint");
	}
}
