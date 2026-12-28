package net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.apdn;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.AbstractPaymentsApiAPDNUnhappyPathTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetEnrollmentsV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetPaymentConsentsV5Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetPaymentV5Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.GetPaymentsPixOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsPixOASValidatorV5;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "payments_api_apdn-unhappy-path_test-module_v5",
	displayName = "payments_api_apdn-unhappy-path_test-module_v5",
	summary = """
		Ensure APDN payments enforce TxId (mandatory, 26–35 alphanumeric characters) and require qrCode and proxy; violations must return 422 DETALHE_PAGAMENTO_INVALIDO or result in rejection (RJCT) if accepted.

		- GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
		- Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
		- Call the GET enrollments endpoint
		- Expect a 200 response - Validate the response and check if the status is "AUTHORISED"
		- Call POST Consents with payment.details.localInstrument as APDN
		- Expects 201 - Validate response
		- Call the POST sign-options endpoint with the consentID created
		- Expect 201 - Validate response and extract challenge
		- Calls the POST Token endpoint with the refresh_token grant; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
		- Call POST consent authorize with valid payload, signing the challenge with the compliant private key, and sending the x-bcb-nfc header as true
		- Expects 204
		- Call GET Consent
		- Expects 200 - Validate if status is "AUTHORISED"
		1. 1. (Invalid TxId length - business rule not respected)
		- Call POST /pix/payments using the access token with the nrp-consents, authorisationFlow as FIDO_FLOW, consentId with the corresponding ConsentID, localInstrument as APDN, valid qrCode and proxy, but transactionIdentification with less or more than length of characters
		- Expects 201 or 422 - DETALHE_PAGAMENTO_INVALIDO
		- Validate Error response
		- If 201
		- Call GET /pix/payments/{paymentId}
		- Expects 200 - Validate status is "RJCT" with rejectionReason DETALHE_PAGAMENTO_INVALIDO
		2. 2. (Missing TxId - mandatory field not provided)
		- Call POST /pix/payments using the access token with the nrp-consents, authorisationFlow as FIDO_FLOW, consentId with the corresponding ConsentID, localInstrument as APDN, qrCode and proxy without transactionIdentification
		- Expects 201 or 422 - DETALHE_PAGAMENTO_INVALIDO
		- Validate Error response
		- If 201
		- Call GET /pix/payments/{paymentId}
		- Expects 200 - Validate status is "RJCT" with rejectionReason DETALHE_PAGAMENTO_INVALIDO
		3. 3. (Missing or invalid proxy - Pix key mandatory for APDN)
		- Call POST /pix/payments using the access token with the nrp-consents, authorisationFlow as FIDO_FLOW, consentId with the corresponding ConsentID, localInstrument as APDN, qrCode with transactionIdentification but without valid proxy
		- Expects 201 or 422 - DETALHE_PAGAMENTO_INVALIDO
		- Validate Error response
		- If 201
		- Call GET /pix/payments/{paymentId}
		- Expects 200 - Validate status is "RJCT" with rejectionReason DETALHE_PAGAMENTO_INVALIDO
		4. 4. (Missing qrCode - required field not provided for APDN)
		- Call POST /pix/payments using the access token with the nrp-consents, authorisationFlow as FIDO_FLOW, consentId with the corresponding ConsentID, localInstrument as APDN but no qrCode
		- Expects 201 or 422 - DETALHE_PAGAMENTO_INVALIDO
		- Validate Error response
		- If 201
		- Call GET /pix/payments/{paymentId}
		- Expects 200 - Validate status is "RJCT" with rejectionReason DETALHE_PAGAMENTO_INVALIDO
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
		"resource.paymentAmount",
		"resource.brazilApdnPaymentConsent",
		"resource.brazilApdnCnpj",
		"resource.transactionIdentifier",
		"directory.discoveryUrl",
		"directory.apibase"
	}
)
public class PaymentsApiAPDNUnhappyPathTestModuleV5 extends AbstractPaymentsApiAPDNUnhappyPathTestModule {

	@Override
	protected Class<? extends Condition> postPaymentConsentValidator() {
		return PostPaymentsConsentOASValidatorV5.class;
	}

	@Override
	protected Class<? extends Condition> postPaymentValidator() {
		return PostPaymentsPixOASValidatorV5.class;
	}

	@Override
	protected Class<? extends Condition> getPaymentValidator() {
		return GetPaymentsPixOASValidatorV5.class;
	}

	@Override
	protected ConditionSequence getConsentAndResourceEndpointSequence() {
		return sequenceOf(condition(GetPaymentConsentsV5Endpoint.class), condition(GetPaymentV5Endpoint.class), condition(GetEnrollmentsV2Endpoint.class));
	}
}
