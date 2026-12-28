package net.openid.conformance.openbanking_brasil.testmodules.enrollments.fvp.v2n3;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "fvp-enrollments_api_automatic-payment_enrollment-limits_negative_test-module_v2-3",
	displayName = "fvp-enrollments_api_automatic-payment_enrollment-limits_negative_test-module_v2-3",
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
		- Call the GET /pix/recurring-payments/{recurringPaymentId} Endpoint
		- Expect 200 with RJCT status, and rejectionReason as "LIMITE_VALOR_TRANSACAO_CONSENTIMENTO_EXCEDIDO"
		- Call the PATCH Enrollments {EnrollmentID}
		- Expect 204
		""",
	profile = OBBProfile.OBB_PROFILE,
	configurationFields = {
		"server.authorisationServerId",
		"client.client_id",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"resource.enrollmentsUrl",
		"resource.consentUrl",
		"resource.loggedUserIdentification",
		"resource.businessEntityIdentification",
		"resource.creditorCpfCnpj",
		"resource.contractDebtorName",
		"resource.contractDebtorIdentification",
		"resource.creditorName",
		"resource.creditorAccountIspb",
		"resource.creditorAccountIssuer",
		"resource.creditorAccountNumber",
		"resource.creditorAccountAccountType"
	}
)
@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"resource.enrollmentsUrl",
	"resource.consentUrl",
	"resource.resourceUrl",
})
public class FvpEnrollmentsApiAutomaticPaymentsLimitNegativeTestModuleV2n3 extends AbstractFvpEnrollmentsApiAutomaticPaymentSequenceTestModuleV2n3 {
}
