package net.openid.conformance.openbanking_brasil.testmodules.phase3.v5;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.CreateRandomFAPIInteractionId;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.AbstractPaymentsConsentsApiNegativeTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.SelectBADPaymentType;
import net.openid.conformance.openbanking_brasil.testmodules.support.SelectInvalidPersonType;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetConsentDateInPast;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.CreateInvalidFAPIInteractionId;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.GetPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.GetPaymentsPixOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsPixOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.SetInvalidPaymentCurrency;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureErrorResponse.EnsureErrorResponseCodeFieldWasDataPagamentoInvalida;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureErrorResponse.EnsureErrorResponseCodeFieldWasParametroInvalido;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureErrorResponse.EnsureErrorResponseCodeFieldWasParametroNaoInformado;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.RemoveAdditionalInformationFromSchedule;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.AddImmediatePurposeToConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.AddSingleScheduledPurposeToConsentRequest;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "payments_api_consents_negative_test-module_v5",
	displayName = "Ensure an error status is sent on the POST Payments API in different inconsistent scenarios",
	summary = """
		Ensure an error status is sent on the POST Payments API in different inconsistent scenarios

		1. Ensure error when Payment Type is "BAD"
		- Calls POST Consents Endpoint with payment type as "BAD"
		- Expects 422 PARAMETRO_INVALIDO - validate error message
		2. Ensure error when an invalid person type is sent
		- Calls POST Consents Endpoint with person type as "INVALID"
		- Expects 422 PARAMETRO_INVALIDO - Validate error message
		3. Ensure error when invalid currency is sent
		- Calls POST Consents Endpoint with currency as "XXX"
		- Expects 422 PARAMETRO_INVALIDO - Validate error message
		4. Ensure error when required parameter is not sent
		- Calls POST Consents Endpoint without additionalInformation
		- Expects 422 PARAMETRO_NAO_INFORMADO - Validate error message
		5. Ensure error when invalid date is sent
		- Calls POST Consents Endpoint with past date value
		- Expects 422 DATA_PAGAMENTO_INVALIDA - Validate error message
		6. Ensure x-fapi-interaction-id is validated, and sent back when not requested
		- Calls POST consents Endpoint with the x-fapi-interaction-id as "123456"
		- Expects 400 or 422 PARAMETRO_INVALIDO - Validate Error message, ensure a valid x-fapi-interaction-id is sent on the response and it's a UUID as RFC4122
		7. Ensure POST Consents is successful when valid payload is sent
		- Calls POST Consents Endpoint with valid payload, using DICT as the localInstrument
		- Expects 201 - Validate response and ensure x-fapi-interaction-id is the same as the one sent
		- Redirects the user to authorize the created consent
		- Call GET Consent
		- Expects 200 - Validate if status is "AUTHORISED"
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
public class PaymentsConsentsApiNegativeTestModuleV5 extends AbstractPaymentsConsentsApiNegativeTestModule {

	@Override
	public void start() {
		setStatus(Status.RUNNING);

		callAndStopOnFailure(AddImmediatePurposeToConsentRequest.class);
		saveBrazilPaymentConsent();

		runInBlock("1. Ensure error when Payment Type is \"BAD\"", () -> {
			executeUnhappyPath(SelectBADPaymentType.class, EnsureErrorResponseCodeFieldWasParametroInvalido.class);
		});

		runInBlock("2. Ensure error when an invalid person type is sent", () -> {
			executeUnhappyPath(SelectInvalidPersonType.class, EnsureErrorResponseCodeFieldWasParametroInvalido.class);
		});

		runInBlock("3. Ensure error when invalid currency is sent", () -> {
			executeUnhappyPath(SetInvalidPaymentCurrency.class, EnsureErrorResponseCodeFieldWasParametroInvalido.class);
		});

		runInBlock("4. Ensure error when required parameter is not sent", () -> {
			executeUnhappyPath(
				sequenceOf(
					condition(RemoveAdditionalInformationFromSchedule.class),
					condition(AddSingleScheduledPurposeToConsentRequest.class)
				),
				EnsureErrorResponseCodeFieldWasParametroNaoInformado.class
			);
		});

		runInBlock("5. Ensure error when invalid date is sent", () -> {
			executeUnhappyPath(SetConsentDateInPast.class, EnsureErrorResponseCodeFieldWasDataPagamentoInvalida.class);
		});

		runInBlock("6. Ensure x-fapi-interaction-id is validated", () -> {
			executeUnhappyPathReplacingStep(
				CreateRandomFAPIInteractionId.class,
				CreateInvalidFAPIInteractionId.class,
				EnsureErrorResponseCodeFieldWasParametroInvalido.class
			);
		});

		runInBlock("7. Ensure POST Consents is successful when valid payload is sent", () -> {
			restoreBrazilPaymentConsent();
			performAuthorizationFlow();
		});
	}

	@Override
	protected Class<? extends Condition> paymentConsentErrorValidator() {
		return PostPaymentsConsentOASValidatorV5.class;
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
