package net.openid.conformance.openbanking_brasil.testmodules.phase3.v5;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.AbstractPaymentsApiRecurringPaymentsUnhappyDateAdjustmentTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.GetPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.GetPaymentsPixOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsPixOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.AddAdditionalInformationToSchedule;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.RemoveIbgeTownCodeFromPaymentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.AddRecurrentScheduledPurposeToConsentRequest;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "payments_api_recurring-payments-unhappy-date-adjustment_test-module_v5",
	displayName = "payments_api_recurring-payments-unhappy-date-adjustment_test-module_v5",
	summary = """
		Ensure that consent for monthly recurring payments can be carried out and that the payment is not successfully scheduled when its due date is the 31st, and the dates are not adjusted accordingly

		- Call the POST Consents endpoints with the schedule.monthly.dayOfMonth field set as 31, schedule.monthly.startDate field set as D+1, and schedule.monthly.quantity as 5
		- Expects 201 - Validate response
		- Redirects the user to authorize the created consent
		- Call GET Consent
		- Expects 200 - Validate if status is "AUTHORISED" and validate response
		- Calls the POST Payments Endpoint with the 5 Payments, using the appropriate endToEndId for each of them, ensuring the day for the first payment is the next day 31 and not the startDate. When dealing with months that do not have a 31st, send the date as the previous day.
		- Expects 422 - PAGAMENTO_DIVERGENTE_CONSENTIMENTO
		- Call GET Consent
		- Expects 200 - Validate if status is "CONSUMED" and validate response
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
public class PaymentsApiRecurringPaymentsUnhappyDateAdjustmentTestModuleV5 extends AbstractPaymentsApiRecurringPaymentsUnhappyDateAdjustmentTestModule {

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
