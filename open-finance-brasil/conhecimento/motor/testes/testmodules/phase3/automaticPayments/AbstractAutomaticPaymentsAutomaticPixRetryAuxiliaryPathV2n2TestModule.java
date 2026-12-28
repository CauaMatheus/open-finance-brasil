package net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments;

import com.google.gson.JsonObject;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.EnsureCreditorIdentificationIsCnpj;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.addLocalInstrument.AddAutoLocalInstrument;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.paymentReference.v2n2.SetPaymentReferenceAccordingToUserDefinedIntervalV2n2;

public abstract class AbstractAutomaticPaymentsAutomaticPixRetryAuxiliaryPathV2n2TestModule extends AbstractAutomaticPaymentsAutomaticPixRetryAuxiliaryPathTestModule {
	/**
	 * This class should be extended by automatic pix tests that follow the steps bellow (the steps inside the bracket are repeated amountOfPayments() times):
	 *     - Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate, expirationDateTime, isRetryAccepted and interval as defined at the configuration, and not sending firstPayment information
	 *     - Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
	 *     - Redirect the user to authorize consent
	 *     - Call the GET recurring-consents endpoint
	 *     - Expect 201 - Validate Response and ensure status is AUTHORISED
	 *     {
	 *         - Call the POST recurring-payments endpoint with the amount and date defined at the configuration for payment i
	 *         - Expect 201 - Validate Response
	 *     }
	 *     - Log the consentID, paymentIDs and refresh_token used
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
	 *     - resource.referenceStartDate
	 *     - resource.expirationDateTime
	 *     - resource.isRetryAccepted
	 *     - resource.interval
	 *     - resource.paymentAmount
	 *     - resource.paymentDate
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
		callAndStopOnFailure(SetPaymentReferenceAccordingToUserDefinedIntervalV2n2.class);
	}
}
