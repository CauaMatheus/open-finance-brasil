package net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments;

public abstract class AbstractAutomaticPaymentsAutomaticPixHappyCorePathV2n2TestModule extends AbstractAutomaticPaymentsAutomaticPixHappyCorePathTestModule {
	/**
	 * This class should be extended by automatic pix tests that follow the steps bellow (Steps with ? are optional):
	 *     - Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as D+1, period as {value}, a fixed Amount of {value}, and sending firstPayment information {value}
	 *     - Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
	 *     - Redirect the user to authorize consent
	 *     - Call the GET recurring-consents endpoint
	 *     - Expect 201 - Validate Response and ensure status is AUTHORISED
	 *     - Call the POST recurring-payments endpoint with the amount as {value}, and date as {value}
	 *     - Expect 201 - Validate Response
	 *     - Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, ACCP or ACPD
	 *     - Call the GET recurring-payments {recurringPaymentId}
	 *     - Expect 200 - Validate Response and ensure status is {value}
	 *     - Call the POST recurring-payments endpoint with the a payment for {value}, and amount as 0.5 BRL
	 *     - Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
	 *     - Call the GET recurring-payments {recurringPaymentId}
	 *     - Expect 200 - Validate Response and ensure status is SCHD
	 *     ? Call the PATCH {value} endpoint
	 *     ? Expect {value} - Validate Response
	 *     - Call the GET recurring-payments endpoint with the recurringConsentId sent as a query parameter.
	 *     - Expect 200 - Validate Response and both paymentIDs are retrieved, with the correct status for it, as {value} and {value}, with rejectionReason as {value}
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

}
