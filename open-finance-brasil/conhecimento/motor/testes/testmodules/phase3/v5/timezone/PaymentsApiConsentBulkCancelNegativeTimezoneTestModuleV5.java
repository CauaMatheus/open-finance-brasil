package net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.timezone;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.AbstractPaymentsApiConsentBulkCancelNegativeTimezoneTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.GetConsentsPaymentsOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.GetPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.GetPaymentsPixOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsPixOASValidatorV5;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "payments_api_consent-bulk-cancel_negative_timezone_test-module_v5",
	displayName = "payments_api_consent-bulk-cancel_negative_timezone_test-module_v5",
	summary = """
		Ensure the bulk-cancel endpoint accepts requests that do not violate the SCHD-only rule or the time window, returns 202, and does cancel four out of five payment.

		Timezone Scenario: This test needs to be executed after 22:00 (UTC-3)

		- Call POST /consents with schedule.daily.startDate as D+1 and schedule.daily.quantity as 5
		- Expects 201 - Validate response
		- Redirect the user to authorize the created consent
		- Call GET /consents/{consentId}
		- Expects 200 - Validate status is "AUTHORISED"
		- Call POST /pix/payments once, sending a batch array (data[]) with 5 items, all referencing the same consentId, each with a distinct endToEndId
		- Expects 201 - Validate response
		- Poll GET /pix/payments/{paymentId} for all 5 payments while status is RCVD/PDNG/ACCP
		- Call GET /consents/{consentId}/pix/payments sending required query parameters startDate and endDate
		- Expects 200 - Validate no item changed to CANC; all 5 remain SCHD
		- Call PATCH /consents/{consentId}/pix/payments (bulk cancel)
		- Expects 202 - no body
		- Poll GET /consents/{consentId}/pix/payments (required query parameters; inclusive startDate/endDate) for up to 5 minutes while the response is 200 and more than one payment status is SCHD
		- Expects 200 - Validate that the payment for D+1 remained as SCHD; all others four payments(D+2…D+5) must be with status = "CANC"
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
public class PaymentsApiConsentBulkCancelNegativeTimezoneTestModuleV5 extends AbstractPaymentsApiConsentBulkCancelNegativeTimezoneTestModule {

	@Override
	protected Class<? extends Condition> getConsentsPaymentsValidator() {
		return GetConsentsPaymentsOASValidatorV5.class;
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
