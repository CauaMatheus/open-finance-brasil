package net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.abstractModule.AbstractEnrollmentsApiAutomaticPaymentsUnmatchingFieldsTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createRecurringConfigurationObject.AbstractCreateRecurringConfigurationObject;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createRecurringConfigurationObject.automatic.CreateAutomaticRecurringConfigurationObjectSemanal;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetAutomaticPaymentPixRecurringV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetAutomaticPaymentRecurringConsentV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.enrollments.v2n3.GetEnrollmentsOASValidatorV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.enrollments.v2n3.PostEnrollmentsOASValidatorV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.enrollments.v2n3.PostFidoRegistrationOptionsOASValidatorV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.enrollments.v2n3.PostFidoSignOptionsOASValidatorV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureErrorResponse.AbstractEnsureErrorResponseCodeFieldWas;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureErrorResponse.EnsureErrorResponseCodeFieldWasDetalhePagamentoInvalido;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "enrollments_api_automatic_payments-unmatching-fields_test-module_v2-3",
	displayName = "enrollments_api_automatic_payments-unmatching-fields_test-module_v2-3",
	summary = """
		Ensure Error when fields for the Fido Flow are not sent at the POST PIX Recurring Payments Endpoints

		- GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
		- Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
		- Call the GET enrollments endpoint
		- Expect a 200 response - Validate the response and check if the status is "AUTHORISED"
		1. 1. Ensure recurring payment is failed when an unmatching authorisationFlow field is sent
		- Call POST recurring consent with valid payload
		- Expects 201 - Validate response
		- Call the POST sign-options endpoint with the recurringConsentId created
		- Expect 201 - Validate response and extract challenge
		- Call POST recurring consent authorize with valid payload, signing the challenge with the compliant private key
		- Expects 204 - Validate response
		- Call GET recurring consent
		- Expects 200 - Validate if status is "AUTHORISED"
		- Calls the POST Token endpoint with the refresh_token grant; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
		- Calls the POST Recurring Payments Endpoint, using the access token with the nrp-consents, authorisationFlow as HYBRID_FLOW and recurringConsentId with the corresponding recurringConsentId
		- Expects 201 or 422 DETALHE_PAGAMENTO_INVALIDO - Validate Error Response
		  - **If response is 201:**
		- Call the GET recurring payments Endpoint
		- Expects 200 with a RJCT status, and rejectionReason as DETALHE_PAGAMENTO_INVALIDO
		2. 2. Ensure recurring payment is failed when a recurringConsentId is not sent at the POST Pix Recurring Payments Endpoint
		- Call POST recurring consent with valid payload
		- Expects 201 - Validate response
		- Call the POST sign-options endpoint with the recurringConsentId created
		- Expect 201 - Validate response and extract challenge
		- Call POST recurring consent authorize with valid payload, signing the challenge with the compliant private key
		- Expects 204 - Validate response
		- Call GET recurring consent
		- Expects 200 - Validate if status is "AUTHORISED"
		- Calls the POST Token endpoint with the refresh_token grant; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
		- Calls the POST recurring payments Endpoint, using the access token with the nrp-consents, authorisationFlow as FIDO_FLOW and without sending the recurringConsentId field
		- Expects 201 or 422 DETALHE_PAGAMENTO_INVALIDO - Validate Error Response
		  - **If response is 201:**
		- Call the GET Payments Endpoint
		- Expects 200 with a RJCT status, and rejectionReason as DETALHE_PAGAMENTO_INVALIDO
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
		"resource.contractDebtorName",
		"resource.contractDebtorIdentification",
		"resource.creditorName",
		"resource.creditorAccountIspb",
		"resource.creditorAccountIssuer",
		"resource.creditorAccountAccountType",
		"resource.creditorAccountNumber",
		"resource.paymentAmount",
		"directory.discoveryUrl",
		"directory.apibase"
	}
)
public class EnrollmentsApiAutomaticPaymentsUnmatchingFieldsTestModuleV2n3 extends AbstractEnrollmentsApiAutomaticPaymentsUnmatchingFieldsTestModule {

	@Override
	protected Class<? extends Condition> postFidoRegistrationOptionsValidator() {
		return PostFidoRegistrationOptionsOASValidatorV2n3.class;
	}

	@Override
	protected boolean isNewerVersion() {
		return true;
	}

	@Override
	protected AbstractCreateRecurringConfigurationObject consentBodyCondition() {
		return new CreateAutomaticRecurringConfigurationObjectSemanal();
	}

	@Override
	protected Class<? extends Condition> postFidoSignOptionsValidator() {
		return PostFidoSignOptionsOASValidatorV2n3.class;
	}

	@Override
	protected Class<? extends Condition> postEnrollmentsValidator() {
		return PostEnrollmentsOASValidatorV2n3.class;
	}

	@Override
	protected Class<? extends Condition> getEnrollmentsValidator() {
		return GetEnrollmentsOASValidatorV2n3.class;
	}

	@Override
	protected ConditionSequence getConsentAndResourceEndpointSequence() {
		return sequenceOf(condition(GetAutomaticPaymentRecurringConsentV2Endpoint.class), condition(GetAutomaticPaymentPixRecurringV2Endpoint.class));
	}

	@Override
	public void cleanup() {
		//not required
	}

	@Override
	protected void validate422Response() {
		runInBlock("Validate 422 response", () -> {
			env.mapKey(AbstractEnsureErrorResponseCodeFieldWas.RESPONSE_ENV_KEY, "resource_endpoint_response_full");
			callAndContinueOnFailure(EnsureErrorResponseCodeFieldWasDetalhePagamentoInvalido.class, Condition.ConditionResult.FAILURE);
			env.unmapKey(AbstractEnsureErrorResponseCodeFieldWas.RESPONSE_ENV_KEY);
		});
	}
}
