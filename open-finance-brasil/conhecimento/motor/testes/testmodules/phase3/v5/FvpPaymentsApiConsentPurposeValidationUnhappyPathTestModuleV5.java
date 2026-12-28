package net.openid.conformance.openbanking_brasil.testmodules.phase3.v5;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.AbstractFvpPaymentsApiConsentPurposeValidationUnhappyPathTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.AbstractGetXFromAuthServer;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetPaymentConsentsV5Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsConsentOASValidatorV5;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "fvp-payments_api_consent-purpose-validation-unhappy-path-invalid-combination_test-module_v5",
	displayName = "Ensure that a payment consent is not created when the provided payment purpose is incompatible with the payment date or schedule",
	summary = """
		Ensure that a payment consent is not created when the provided payment purpose is incompatible with the payment date or schedule

		- Create a client by performing a DCR against the provided server - Expect Success
		- Call POST Consent with data/payment/purpose as IMMEDIATE and data/payment/schedule/single as D+2
		- Expect 422 - PROPOSITO_INVALIDO - validate error message
		- Call POST Consent with data/payment/purpose as SINGLE_SCHEDULED and data/payment/date as D
		- Expect 422 - PROPOSITO_INVALIDO - validate error message
		- Call POST Consent with data/payment/purpose as RECURRENT_SCHEDULED and data/payment/date as D
		- Expect 422 - PROPOSITO_INVALIDO - validate error message
		- Call POST Consent with data/payment/purpose as WITHDRAW and data/payment/schedule/single as D+2
		- Expect 422 - PROPOSITO_INVALIDO - validate error message
		- Call POST Consent with data/payment/purpose as CHANGE and data/payment/schedule/single as D+2
		- Expect 422 - PROPOSITO_INVALIDO - validate error message
		- Call POST Consent with data/payment/purpose as SINGLE_SCHEDULED and data/payment/schedule/daily as D+1
		- Expect 422 - PROPOSITO_INVALIDO - validate error message
		- Call POST Consent with data/payment/purpose as RECURRENT_SCHEDULED and data/payment/schedule/single as D+1
		- Expect 422 - PROPOSITO_INVALIDO - validate error message
		- Delete the created client
		""",
	profile = OBBProfile.OBB_PROFILE,
	configurationFields = {
		"server.authorisationServerId",
		"client.client_id",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca"
	}
)
public class FvpPaymentsApiConsentPurposeValidationUnhappyPathTestModuleV5 extends AbstractFvpPaymentsApiConsentPurposeValidationUnhappyPathTestModule {

	@Override
	protected Class<? extends Condition> paymentConsentErrorValidator() {
		return PostPaymentsConsentOASValidatorV5.class;
	}

	@Override
	protected Class<? extends AbstractGetXFromAuthServer> getConsentEndpoint() {
		return GetPaymentConsentsV5Endpoint.class;
	}
}