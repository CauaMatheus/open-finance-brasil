package net.openid.conformance.openbanking_brasil.testmodules.phase3.v5;


import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.FAPIBrazilCreatePaymentConsentRequest;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.AbstractPaymentsConsentsApiEnforceQRDNTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddBrazilPixPaymentToTheResource;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddResourceUrlToConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.PrepareToPostConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureConsentResponseCodeWas422;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.AddQrdnPaymentConsentRequestBodyToConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.RemoveIbgeTownCodeFromPaymentConsentConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.RemoveQrCodeFromPaymentConsentConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureErrorResponse.EnsureErrorResponseCodeFieldWasDetalhePagamentoInvalido;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.EnsureQrdnQrCodeRepresentsCobv;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.AddImmediatePurposeToConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.PaymentConsentErrorTestingSequence;
import net.openid.conformance.testmodule.PublishTestModule;


@PublishTestModule(
	testName = "payments_api_qrdn-code-enforcement_test-module_v5",
	displayName = "Payments Consents API test module to enforce qrdn local instrument",
	summary = """
		Ensure a QR code is required when the local instrument is QRDN

		- Create consent with “localInstrument” as QRDN, but no “qrcode” in the payload
		- Expects 422 PARAMETRO_NAO_INFORMADO
		- Validate Error response
		- Ensure ibgeTownCode is mandatory for QRDN with COBV.
		- Call the POST Consents with localInstrument = QRDN and a qrCode URL representing a COBV, but omitting the field /data/payment/ibgeTownCode
		- Expects 422 DETALHE_PAGAMENTO_INVALIDO
		- Validate Error response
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
		"resource.paymentAmount",
		"resource.brazilQrdnPaymentConsent"
	}
)
public  class PaymentsConsentsApiEnforceQRDNTestModuleV5 extends AbstractPaymentsConsentsApiEnforceQRDNTestModule {

	@Override
	protected void preConfigure(JsonObject config, String baseUrl, String externalUrlOverride) {
		callAndStopOnFailure(EnsureQrdnQrCodeRepresentsCobv.class);
		callAndStopOnFailure(AddQrdnPaymentConsentRequestBodyToConfig.class);
		callAndStopOnFailure(RemoveQrCodeFromPaymentConsentConfig.class);
		callAndStopOnFailure(AddResourceUrlToConfig.class);
	}

	@Override
	protected void postConfigure(JsonObject config, String baseUrl, String externalUrlOverride) {
		callAndStopOnFailure(AddImmediatePurposeToConsentRequest.class);
		callAndStopOnFailure(AddBrazilPixPaymentToTheResource.class);
	}

	@Override
	protected Class<? extends Condition> paymentConsentErrorValidator() {
		return PostPaymentsConsentOASValidatorV5.class;
	}

	@Override
	protected void runTests() {
		super.runTests();
		runInBlock("Validate ibgeTownCode is mandatory for QRDN with COBV", () -> {
			callAndStopOnFailure(AddQrdnPaymentConsentRequestBodyToConfig.class);
			callAndStopOnFailure(RemoveIbgeTownCodeFromPaymentConsentConfig.class);
			callAndStopOnFailure(PrepareToPostConsentRequest.class);
			callAndStopOnFailure(FAPIBrazilCreatePaymentConsentRequest.class);

			call(sequence(PaymentConsentErrorTestingSequence.class));
			callAndStopOnFailure(EnsureConsentResponseCodeWas422.class);
			callAndStopOnFailure(EnsureErrorResponseCodeFieldWasDetalhePagamentoInvalido.class);
			callAndStopOnFailure(paymentConsentErrorValidator());
		});
	}
}
