package net.openid.conformance.openbanking_brasil.testmodules.phase3.v5;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.AbstractPaymentsApiRecurringPaymentsLowerQuantityTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.GetPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.GetPaymentsPixOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsPixOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.AbstractSchedulePayment;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.AddAdditionalInformationToSchedule;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.RemoveIbgeTownCodeFromPaymentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.AddRecurrentScheduledPurposeToConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.schedulePayment.CustomSchedulePaymentsWithStandardPayloadV5;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "payments_api_recurring-payments-lower-quantity_test-module_v5",
	displayName = "Ensure that consent for recurring payments can be carried out and that the payment is not successfully scheduled when its the quantity of payments sent is below what is on the consent",
	summary = """
		Ensure that consent for recurring payments can be carried out and that the payment is not successfully scheduled when its the quantity of payments sent is below what is on the consent

		- Call the POST Consents endpoints with the schedule.custom.dates field set as D+1, D+7, D+32, D+129 and D+500
		- Expects 201 - Validate response
		- Redirects the user to authorize the created consent
		- Call GET Consent
		- Expects 200 - Validate if status is “AUTHORISED” and validate response
		- Calls the POST Payments Endpoint with only 4 Payments, using the appropriate endtoendID for each of them, ensuring the day for the first payment is the next day 01 and not the startDate, and skipping the last one
		- Expects 422 - PAGAMENTO_DIVERGENTE_CONSENTIMENTO
		- Call GET Consent
		- Expects 200 - Validate if status is “CONSUMED” and validate response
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
		"resource.paymentAmount"
	}
)

public class PaymentsApiRecurringPaymentsLowerQuantityTestModuleV5 extends AbstractPaymentsApiRecurringPaymentsLowerQuantityTestModule {

	@Override
	protected AbstractSchedulePayment schedulingCondition() {
		return new CustomSchedulePaymentsWithStandardPayloadV5();
	}

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		super.onConfigure(config, baseUrl);
		callAndStopOnFailure(RemoveIbgeTownCodeFromPaymentRequest.class);
		callAndStopOnFailure(AddAdditionalInformationToSchedule.class);
		callAndStopOnFailure(AddRecurrentScheduledPurposeToConsentRequest.class);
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
	protected Class<? extends Condition> getPaymentValidator() {
		return GetPaymentsPixOASValidatorV5.class;
	}

}
