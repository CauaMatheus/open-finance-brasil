package net.openid.conformance.openbanking_brasil.testmodules.phase3.v5;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.AbstractPaymentsApiQRESWithTransactionIdentifierTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.GetPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.GetPaymentsPixOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsPixOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.SetPaymentsDataToBeJsonArray;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.RemoveIbgeTownCodeFromPaymentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.AddImmediatePurposeToConsentRequest;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "payments_api_qres-with-transaction-identifier_test-module_v5",
	displayName = "Payments API QRES with transaction identifier test module",
	summary = """
		Ensures that a payment consent created with a QRES and a transaction identifier is rejected

		- Call POST Consents with localInstrument as QRES
		- Expects 201 - Validate Response
		- Redirects the user to authorize the created consent
		- Call GET Consent
		- Expects 200 - Validate if status is "AUTHORISED"
		- Call POST Payment Endpoint with a transactionIdentification
		- Expects 422 DETALHE_PAGAMENTO_INVALIDO
		- Validate Error Message
		- **If no errors are identified:**
		- Poll the Get Payments endpoint with the PaymentID Created while payment status is RCVD, ACCP or ACPD
		- Expects a payment with the definitive state (RJCT) status and rejectionReason equal to DETALHE_PAGAMENTO_INVALIDO
		- Validate Error message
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
public class PaymentsApiQRESWithTransactionIdentifierTestModuleV5 extends AbstractPaymentsApiQRESWithTransactionIdentifierTestModule {

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		callAndStopOnFailure(SetPaymentsDataToBeJsonArray.class);
		super.onConfigure(config, baseUrl);
		callAndStopOnFailure(AddImmediatePurposeToConsentRequest.class);
		callAndStopOnFailure(RemoveIbgeTownCodeFromPaymentRequest.class);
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

	@Override
	protected Class<? extends Condition> paymentInitiationErrorValidator() {
		return PostPaymentsPixOASValidatorV5.class;
	}


	@Override
	protected Class<? extends Condition> paymentConsentErrorValidator() {
		return PostPaymentsConsentOASValidatorV5.class;
	}
}
