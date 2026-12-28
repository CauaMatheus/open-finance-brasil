package net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.apes;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.AbstractPaymentsApiAPESUnhappyPathTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetEnrollmentsV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetPaymentConsentsV5Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetPaymentV5Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.GetPaymentsPixOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsPixOASValidatorV5;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "payments_api_apes-code-unhappy-path-required_test-module_v5",
	displayName = "payments_api_apes-code-unhappy-path-required_test-module_v5",
	summary = """
		Ensure APES payments require qrCode and proxy, enforce TxId rules (≤25 characters when present), and reject any violations with 422 DETALHE_PAGAMENTO_INVALIDO or 200 with status as RJCT and DETALHE_PAGAMENTO_INVALIDO.

		- GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
		- Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
		- Call the GET enrollments endpoint
		- Expect a 200 response - Validate the response and check if the status is "AUTHORISED"
		- Call POST Consents with payment.details.localInstrument as APES
		- Expects 201 - Validate response
		- Call the POST sign-options endpoint with the consentID created
		- Expect 201 - Validate response and extract challenge
		- Calls the POST Token endpoint with the refresh_token grant; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
		- Call POST consent authorize with valid payload, signing the challenge with the compliant private key, and sending the x-bcb-nfc header as true
		- Expects 204
		- Call GET Consent
		- Expects 200 - Validate if status is "AUTHORISED"
		1. 1. (Missing qrCode - required field for APES not provided)
		- Call POST /pix/payments using the access token with the nrp-consents, authorisationFlow as FIDO_FLOW, consentId with the corresponding ConsentID,
		- localInstrument as APES without qrCode
		- Expects 201 or 422 - DETALHE_PAGAMENTO_INVALIDO
		- Validate Error response
		- If 201
		- Call GET /pix/payments/{paymentId}
		- Expects 200 - Validate status is "RJCT" with rejectionReason DETALHE_PAGAMENTO_INVALIDO
		2. 2. (Missing proxy - Pix key mandatory for APES)
		- Call POST Consents with payment.details.localInstrument as APES
		- Expects 201 - Validate response
		- Call the POST sign-options endpoint with the consentID created
		- Expect 201 - Validate response and extract challenge
		- Calls the POST Token endpoint with the refresh_token grant; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
		- Call POST consent authorize with valid payload, signing the challenge with the compliant private key, and sending the x-bcb-nfc header as true
		- Expects 204
		- Call GET Consent
		- Expects 200 - Validate if status is "AUTHORISED"
		- Call POST /pix/payments using the access token with the nrp-consents, authorisationFlow as FIDO_FLOW, consentId with the corresponding ConsentID,
		- localInstrument as APES with qrCode valid but withou proxy
		- Expects 201 or 422 - DETALHE_PAGAMENTO_INVALIDO
		- Validate Error response
		- If 201
		- Call GET /pix/payments/{paymentId}
		- Expects 200 - Validate status is "RJCT" with rejectionReason DETALHE_PAGAMENTO_INVALIDO
		3. 3. (Invalid TxId length - exceeds 25 characters for static QR)
		- Call POST Consents with payment.details.localInstrument as APES
		- Expects 201 - Validate response
		- Call the POST sign-options endpoint with the consentID created
		- Expect 201 - Validate response and extract challenge
		- Calls the POST Token endpoint with the refresh_token grant; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
		- Call POST consent authorize with valid payload, signing the challenge with the compliant private key, and sending the x-bcb-nfc header as true
		- Expects 204
		- Call GET Consent
		- Expects 200 - Validate if status is "AUTHORISED"
		- Call POST /pix/payments using the access token with the nrp-consents, authorisationFlow as FIDO_FLOW, consentId with the corresponding ConsentID,
		- localInstrument as APES, qrCode (with TxId), proxy and transactionIdentification with 26+ characters
		- Expects 201 or 422 - DETALHE_PAGAMENTO_INVALIDO
		- Validate Error response
		- If 201
		- Call GET /pix/payments/{paymentId}
		- Expects 200 - Validate status is "RJCT" with rejectionReason DETALHE_PAGAMENTO_INVALIDO
		4. 4. (TxId sent when static QR has no TxId - rule violation)
		- Call POST Consents with payment.details.localInstrument as APES
		- Expects 201 - Validate response
		- Call the POST sign-options endpoint with the consentID created
		- Expect 201 - Validate response and extract challenge
		- Calls the POST Token endpoint with the refresh_token grant; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
		- Call POST consent authorize with valid payload, signing the challenge with the compliant private key, and sending the x-bcb-nfc header as true
		- Expects 204
		- Call GET Consent
		- Expects 200 - Validate if status is "AUTHORISED"
		- Call POST /pix/payments using the access token with the nrp-consents, authorisationFlow as FIDO_FLOW, consentId with the corresponding ConsentID,
		- localInstrument as APES, qrCode without TxId, proxy and with transactionIdentification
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
		"directory.discoveryUrl",
		"directory.apibase"
	}
)
public class PaymentsApiAPESUnhappyPathTestModuleV5 extends AbstractPaymentsApiAPESUnhappyPathTestModule {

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
