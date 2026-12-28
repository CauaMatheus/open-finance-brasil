package net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments;

import com.google.gson.JsonObject;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.EnsureCreditorIdentificationIsCnpj;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.addLocalInstrument.AddAutoLocalInstrument;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.paymentReference.v2n2.SetPaymentReferenceForSemanalPaymentV2n2;

public abstract class AbstractAutomaticPaymentsAutomaticPixConsentEditionPathV2n2TestModule extends AbstractAutomaticPaymentsAutomaticPixConsentEditionPathTestModule {
	/**
	 * This class should be extended by automatic pix tests that follow the steps bellow (what defines which bracket path will be taken is the method isHappyPath()):
	 *     - Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as {value}, expirationDateTime as {value}, period as SEMANAL, a maximumVariableAmount of {value}, and not sending firstPayment information
	 *     - Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
	 *     - Redirect the user to authorize consent
	 *     - Call the GET recurring-consents endpoint
	 *     - Expect 201 - Validate Response and ensure status is AUTHORISED
	 *     - Call the PATCH recurring-consents endpoint with consent edition, sending creditor name as "Openflix", expirationDateTime as {value} and maximumVariableAmount as {value}
	 *     - Expect {value}- Validate Response and ensure status is AUTHORISED
	 *     - Poll the the GET recurring-consents endpoint while the maximumVariableAmount is not sent back or for 10 minutes
	 *     - Call the GET recurring-consents endpoint
	 *     - Expect 201 - Validate response, ensure status is AUTHORISED and and ensure {value}
	 *     - Call the POST recurring-payments endpoint with amount as 0.3 BRL and date as D+2
	 *     {
	 *         - Expect 422 LIMITE_VALOR_TRANSACAO_CONSENTIMENTO_EXCEDIDO or 201 - Validate Response
	 *         If a 201 is returned:
	 *         - Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, ACCP
	 *         - Call the GET recurring-payments {recurringPaymentId}
	 *         - Expect 200 - Validate Response and ensure status is RJCT, ensure that rejectionReason.code is LIMITE_VALOR_TRANSACAO_CONSENTIMENTO_EXCEDIDO
	 *     } OR
	 *     {
	 *         - Expect 201 - Validate Response
	 *         - Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, ACCP
	 *         - Call the GET recurring-payments {recurringPaymentId}
	 *         - Expect 200 - Validate Response and ensure status is SCHD
	 *     }
	 * In order to properly create the recurring-consents and recurring-payments request bodies, the user will need to provide the following fields:
	 *     - resource.debtorAccountIspb
	 *     - resource.debtorAccountIssuer
	 *     - resource.debtorAccountNumber
	 *     - resource.debtorAccountType
	 *     - resource.contractDebtorName
	 *     - resource.contractDebtorIdentification
	 *     - resource.creditorAccountIspb
	 *     - resource.creditorAccountIssuer
	 *     - resource.creditorAccountNumber
	 *     - resource.creditorAccountAccountType
	 *     - resource.creditorName
	 *     - resource.creditorCpfCnp
	 */

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		callAndStopOnFailure(EnsureCreditorIdentificationIsCnpj.class);
		super.onConfigure(config, baseUrl);
	}

	@Override
	protected void addLocalInstrument() {
		callAndStopOnFailure(AddAutoLocalInstrument.class);
	}

	@Override
	protected void setPaymentReference() {
		callAndStopOnFailure(SetPaymentReferenceForSemanalPaymentV2n2.class);
	}
}
