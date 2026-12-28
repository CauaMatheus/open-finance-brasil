package net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.abstractModule.AbstractAutomaticPaymentsApiAutomaticPixRetry422ValidationTestModuleV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetAutomaticPaymentPixRecurringV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetAutomaticPaymentRecurringConsentV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.GetRecurringConsentOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.GetRecurringPaymentPixListOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.GetRecurringPaymentPixOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.PostRecurringConsentOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.PostRecurringPaymentPixRetryOASValidatorV2n2;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "automatic-payments_api_automatic-pix-retry-422-validation_test-module_v2-2-1",
	displayName = "automatic-payments_api_automatic-pix-retry-422-validation_test-module_v2-2-1",
	summary = """
		This test will validate if the retry endpoint correctly returns HTTP 422 errors when required fields are not provided or are sent in invalid format.

		Ensure a pre-created and approved consent is configured in the field "Extraday Consent ID - 422 validation", with isRetryAccepted set to true and without firstPayment.

		Ensure this consent has at least one rejected payment, and the rejectionReason must indicate the need for a new endToEndId

		- Call the GET /recurring-consents/{recurringConsentId} endpoint, using the configured consent ID and a client_credentials token
		- Expect 200 - Validate the response, ensure status is "AUTHORISED", isRetryAccepted is true, and firstPayment is not present
		- Call the GET /pix/recurring-payments endpoint with the recurringConsentId in the header
		- Expect 200 - Validate the response, ensure at least one payment is RJCT, the date is before today, and rejectionReason requires a new endToEndId
		- Call the POST /pix/recurring-payments/{originalRecurringPaymentId}/retry endpoint, omitting endToEndId
		- Expect 422 - Validate response, ensure errors.code is PARAMETRO_NAO_INFORMADO
		- Call the POST /pix/recurring-payments/{originalRecurringPaymentId}/retry endpoint, sending a valid endToEndId and an invalid date (e.g. "31/12/25")
		- Expect 422 - Validate response, ensure errors.code is PARAMETRO_INVALIDO
		- Call the POST /pix/recurring-payments/{originalRecurringPaymentId}/retry endpoint send a new endToEndId that matches the expected pattern but encodes a date as D-1, while setting the date field in the payload to D-1
		- Expect 422 - Validate that errors.code is DETALHE_TENTATIVA_INVALIDO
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
		"resource.extraday422ValidationConsentId"
	}
)
public class AutomaticPaymentsApiAutomaticPixRetry422ValidationTestModuleV2n2 extends AbstractAutomaticPaymentsApiAutomaticPixRetry422ValidationTestModuleV2n2 {

	@Override
	protected Class<? extends Condition> getPaymentsByConsentIdValidator() {
		return GetRecurringPaymentPixListOASValidatorV2n2.class;
	}

	@Override
	protected ConditionSequence getConsentAndResourceEndpointSequence() {
		return sequenceOf(condition(GetAutomaticPaymentRecurringConsentV2Endpoint.class), condition(GetAutomaticPaymentPixRecurringV2Endpoint.class));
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
}
