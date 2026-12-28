package net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensureIsRetryAccepted.AbstractEnsureIsRetryAccepted;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensureIsRetryAccepted.EnsureIsRetryAcceptedFalse;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensurePaymentListDates.AbstractEnsurePaymentListDates;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensurePaymentListDates.EnsureOnePaymentForBeforeToday;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensureThereArePayments.AbstractEnsureThereArePayments;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensureThereArePayments.EnsureThereIsOneAcscPayment;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.GetRecurringConsentOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.GetRecurringPaymentPixListOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.PostRecurringConsentOASValidatorV2n2;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "automatic-payments_api_automatic-pix-scheduling_2-2_test-module_v2-2-1",
	displayName = "automatic-payments_api_automatic-pix-scheduling_2-2_test-module_v2-2-1",
	summary = """
		Ensure the scheduled recurring-payment was executed, verifying its status is ACSC. No retry is performed in this test.

		- Call the GET recurring-consents {recurringConsentId} endpoint, using the stored Consent ID and a client_credentials token.
		- Expect a 200 response - Validate the response, ensure the status is "AUTHORISED", isRetryAccepted is FALSE, no firstPayment information is present.
		- Call the GET recurring-payments endpoint with the recurringConsentId sent as a query parameter.
		- Expect a 200 response - Validate the response, ensure there is one payment, the status is ACSC, and the payment date is set to before today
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
		"resource.consentUrl"
	}
)
public class AutomaticPaymentsApiAutomaticPixVerification22TestModuleV2n2 extends AbstractAutomaticPaymentsApiAutomaticPixVerificationTestModule {

	@Override
	protected AbstractEnsureThereArePayments getEnsureThereArePaymentsCondition() {
		return new EnsureThereIsOneAcscPayment();
	}

	@Override
	protected AbstractEnsurePaymentListDates getEnsurePaymentListDatesCondition() {
		return new EnsureOnePaymentForBeforeToday();
	}

	@Override
	protected AbstractEnsureIsRetryAccepted getEnsureIsRetryAcceptedCondition() {
		return new EnsureIsRetryAcceptedFalse();
	}

	@Override
	protected Class<? extends Condition> getPaymentsByConsentIdValidator() {
		return GetRecurringPaymentPixListOASValidatorV2n2.class;
	}

	@Override
	protected Class<? extends Condition> postPaymentConsentValidator() {
		return PostRecurringConsentOASValidatorV2n2.class;
	}

	@Override
	protected Class<? extends Condition> getPaymentConsentValidator() {
		return GetRecurringConsentOASValidatorV2n2.class;
	}
}
