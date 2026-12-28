package net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments;

public abstract class AbstractAutomaticPaymentsAutomaticPixUnhappyCorePathV2n2TestModule extends AbstractAutomaticPaymentsAutomaticPixUnhappyCorePathTestModule {
	/**
	 * This class should be extended by automatic pix tests that follow the steps bellow:
	 *    - Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as {value}, interval as SEMANAL, a fixed Amount of {value}, minimumVariableAmount of {value}, maximumVariableAmount as {value}, and sending firstPayment information with amount as 1 BRL, date as D+0
	 *    - Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
	 *    - Redirect the user to authorize consent
	 *    - Call the GET recurring-consents endpoint
	 *    - Expect 201 - Validate Response and ensure status is AUTHORISED
	 *    - Call the POST recurring-payments endpoint with the information defined firstPayment payload
	 *    - Expect 201 - Validate Response
	 *    - Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, ACCP or ACPD
	 *    - Call the GET recurring-payments {recurringPaymentId}
	 *    - Expect 200 - Validate Response and ensure status is ACSC
	 *    - Call the POST recurring-payments endpoint with {value}, date as {value}, proxy as {value}, and creditorAccount number as {value}
	 *    - Expect 422 {value} or 201 - Validate Response
	 *     If a 201 is returned:
	 *    - Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, ACCP
	 *    - Call the GET recurring-payments {recurringPaymentId}
	 *    - Expect 200 - Validate Response and ensure status is RJCT, ensure that rejectionReason.code is {value}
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
