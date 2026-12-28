package net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.abstractModule.AbstractEnrollmentsApiAutomaticPaymentSequenceTestModuleV2n3;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "enrollments_api_automatic-payment_enrollment-limits_negative_test-module_v2-3",
	displayName = "enrollments_api_automatic-payment_enrollment-limits_negative_test-module_v2-3",
	summary = """
		Ensure that an Automatic Pix first payment will fail if it is above the enrollment limits

		- GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
		- Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
		- Call the GET /enrollments/{enrollment_id}
		- Expect a 200 response - Validate the response and check if the status is "AUTHORISED", and retrieve transactionLimit
		- Call the POST /recurring-consents endpoint sending product as "AUTOMATIC_PIX", referenceStartDate as D+1, interval as "SEMANAL", automatic.fixedAmount and firstPayment.amount as enrollment transactionLimit + 1.00 BRL, firstPayment.date as D+0
		- Expect a 201 response
		- Call the POST /recurring-payments endpoint sending, payment.amount as transactionLimit + 1.00 BRL, data.date as D+0
		- Expect a 201 response or 422 - Validate response error.code as "LIMITE_VALOR_TRANSACAO_CONSENTIMENTO_EXCEDIDO"
		- If 201
		- Poll the GET /pix/recurring-payments/{recurringPaymentId} Endpoint for up to 40 seconds
		- Expect 200 with RJCT status, and rejectionReason as "LIMITE_VALOR_TRANSACAO_CONSENTIMENTO_EXCEDIDO"
		""",
	profile = OBBProfile.OBB_PROFILE,
	configurationFields = {
		"server.discoveryUrl",
		"client.client_id",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"resource.enrollmentsUrl",
		"resource.consentUrl",
		"resource.loggedUserIdentification",
		"resource.businessEntityIdentification",
		"resource.debtorAccountIspb",
		"resource.debtorAccountIssuer",
		"resource.debtorAccountNumber",
		"resource.debtorAccountType",
		"resource.creditorCpfCnpj",
		"directory.discoveryUrl",
		"directory.apibase"
	}
)
public class EnrollmentsApiAutomaticPaymentEnrollmentLimitsNegativeTestModuleV2n3 extends AbstractEnrollmentsApiAutomaticPaymentSequenceTestModuleV2n3 {
}
