package net.openid.conformance.openbanking_brasil.testmodules.phase3.v5;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.AbstractPaymentsApiRecurringPaymentsWrongCustomQuantityTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.SetPaymentsDataToBeJsonArray;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.AbstractSchedulePayment;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.AddAdditionalInformationToSchedule;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.AddRecurrentScheduledPurposeToConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.schedulePayment.CustomSchedulePaymentsWithTooLittleDatesV5;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "payments_api_recurring-payments-wrong-custom-quantity_test-module_v5",
	displayName = "payments_api_recurring-payments-wrong-custom-quantity_test-module_v5",
	summary = """
		Ensure that consent for custom recurring payments can't be carried out is the number of payments is lower than permitted

		- Call the POST Consents endpoints with 1 item at schedule.custom.dates field set as D+1
		- Expects 422 - PARAMETRO_INVALIDO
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
public class PaymentsApiRecurringPaymentsWrongCustomQuantityTestModuleV5 extends AbstractPaymentsApiRecurringPaymentsWrongCustomQuantityTestModule {

	@Override
	protected AbstractSchedulePayment schedulingCondition() {
		return new CustomSchedulePaymentsWithTooLittleDatesV5();
	}

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		callAndStopOnFailure(SetPaymentsDataToBeJsonArray.class);
		super.onConfigure(config, baseUrl);
		callAndStopOnFailure(AddAdditionalInformationToSchedule.class);
		callAndStopOnFailure(AddRecurrentScheduledPurposeToConsentRequest.class);
	}

	@Override
	protected Class<? extends Condition> paymentConsentErrorValidator() {
		return PostPaymentsConsentOASValidatorV5.class;
	}
}
