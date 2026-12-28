package net.openid.conformance.openbanking_brasil.testmodules.phase3.v5;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.AbstractPaymentsApiConsentsRejectionReasonTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.GetPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.SetPaymentsDataToBeJsonArray;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.RemoveIbgeTownCodeFromPaymentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.AddImmediatePurposeToConsentRequest;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "payments_api_consents_rejection-reason_test-module_v5",
	displayName = "payments_api_consents_rejection-reason_test-module_v5",
	summary = """
		Ensure the correct rejectionReason is returned whe the consent is rejected in different scenarios

		1. 1. Ensure consent is rejected when the same account is sent on creditor and debtor account
		- Call POST consent with the same info on creditorAccount and debtorAccount
		- Call the POST Consents endpoints using token issued via client_credentials grant
		- Expects 422 DETALHE_PAGAMENTO_INVALIDO - Validate Error Message
		- If no errors are found:
		- Expects 201 - Validate response
		- Redirects the user
		- Ensure an error is returned and that the authorization code was not sent back
		- Call GET Consent
		- Expects 200 - Validate if status is "REJECTED" and rejectionReason is CONTAS_ORIGEM_DESTINO_IGUAIS
		2. 2. Ensure consent is rejected when the user rejects it manually
		- Call POST consent with valid payload
		- Expects 201 - Validate response
		- Redirects the user to reject the consent
		- Call GET Consent
		- Expects 200 - Validate if status is "REJECTED" and rejectionReason is REJEITADO_USUARIO
		3. 3. Ensure consent is rejected when the authorization time expires. This step will take 5 minutes to run.
		- Call POST consent with the expirationDateTime as creationDateTime + 5 minutes
		- Expects 201 - Validate response
		- Set the conformance suite to wait 5 minutes
		- Call GET Consent
		- Expects 200 - Validate if status is "REJECTED" and rejectionReason is TEMPO_EXPIRADO_AUTORIZACAO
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

public class PaymentsApiConsentsRejectionReasonTestModuleV5 extends AbstractPaymentsApiConsentsRejectionReasonTestModule {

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
	protected Class<? extends Condition> getPaymentConsentValidator() {
		return GetPaymentsConsentOASValidatorV5.class;
	}

	@Override
	protected Class<? extends Condition> paymentConsentErrorValidator() {
		return PostPaymentsConsentOASValidatorV5.class;
	}
}
