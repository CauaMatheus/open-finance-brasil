package net.openid.conformance.openbanking_brasil.testmodules.phase3.v5;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.AbstractPaymentsApiPixSchedulingPatchUnhappyTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.GetPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.GetPaymentsPixOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PatchPaymentsPixOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsPixOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.SetPaymentsDataToBeJsonArray;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.AddAdditionalInformationToSchedule;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.RemoveIbgeTownCodeFromPaymentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.AddImmediatePurposeToConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.AddSingleScheduledPurposeToConsentRequest;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "payments_api_pixscheduling-patch-unhappy_test-module_v5",
	displayName = "Payments API test for different scenarios where a PATCH is called for a scheduled pix that result in failure",
	summary = """
		This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

		1. 1. PATCH Payments unhappy path test that will revoke a scheduled payment with invalid request_body
		- Create consent with request payload with the schedule.single.date field set as D+1
		- Call the POST Consents endpoints
		- Expects 201 - Validate response
		- Redirects the user to authorize the created consent
		- Call GET Consent
		- Expects 200 - Validate if status is "AUTHORISED" and validate response
		- Call the POST Payments Endpoint
		- Expects 201 - Validate Response
		- Poll the Get Payments endpoint with the PaymentID Created while payment status is RCVD or ACCP
		- Expect Payment Scheduled to be reached (SCHD) - Validate Response
		- Call the PATCH Payments Endpoint - cancelledBy must have the same document as the loggedUser however the field rel will be set to "XXX"
		- Expect 422 with error set as PAGAMENTO_NAO_PERMITE_CANCELAMENTO
		2. 2. Ensure error when PATCH payments endpoint is called in a state different from SCHD/PDNG/PATC
		- Calls POST Consents Endpoint with valid payload, using DICT as the localInstrument
		- Expects 201
		- Redirects the user to authorize the created consent
		- Call GET Consent
		- Expects 200 - Validate if status is "AUTHORISED"
		- Calls the POST Payments Endpoint
		- Expects 201
		- Calls the PATCH Payments Endpoint
		- Expects 422 - PAGAMENTO_NAO_PERMITE_CANCELAMENTO
		- Poll the Get Payments endpoint with the PaymentID Created while payment status is RCVD, ACCP or ACPD
		- Expects Definitive state (ACSC) - Validate Response
		""",
	profile = OBBProfile.OBB_PROFILE,
	configurationFields = {
		"server.discoveryUrl",
		"client.client_id",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"resource.consentUrl"
	}
)

public class PaymentsApiPixSchedulingPatchUnhappyV5 extends AbstractPaymentsApiPixSchedulingPatchUnhappyTestModule {

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		callAndStopOnFailure(SetPaymentsDataToBeJsonArray.class);
		super.onConfigure(config, baseUrl);
	}

	@Override
	protected void configureDictInfo() {
		super.configureDictInfo();
		callAndStopOnFailure(RemoveIbgeTownCodeFromPaymentRequest.class);
		if (secondTest) {
			callAndStopOnFailure(AddImmediatePurposeToConsentRequest.class);
		} else {
			callAndStopOnFailure(AddAdditionalInformationToSchedule.class);
			callAndStopOnFailure(AddSingleScheduledPurposeToConsentRequest.class);
		}
	}

	@Override
	protected Class<? extends Condition> postPaymentConsentValidator() {
		return PostPaymentsConsentOASValidatorV5.class;
	}

	@Override
	protected Class<? extends Condition> postPaymentValidator() {
		return PostPaymentsPixOASValidatorV5.class;
	}

	@Override
	protected Class<? extends Condition> getPaymentConsentValidator() {
		return GetPaymentsConsentOASValidatorV5.class;
	}

	@Override
	protected Class<? extends Condition> getPaymentValidator() { return GetPaymentsPixOASValidatorV5.class; }

	@Override
	protected Class<? extends Condition> patchPaymentErrorValidator() {
		return PatchPaymentsPixOASValidatorV5.class;
	}

	@Override
	protected Class<? extends Condition> patchPaymentConsentValidator() { return PatchPaymentsPixOASValidatorV5.class; }

	@Override
	protected void configureSecondTest() {
		super.configureSecondTest();
		// Add V5 specific fields for the second test (non-scheduled payment)
		callAndStopOnFailure(AddImmediatePurposeToConsentRequest.class);
		callAndStopOnFailure(RemoveIbgeTownCodeFromPaymentRequest.class);
	}
}
