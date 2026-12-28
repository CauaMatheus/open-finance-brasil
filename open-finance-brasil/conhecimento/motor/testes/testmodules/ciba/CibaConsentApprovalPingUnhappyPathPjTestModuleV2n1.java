package net.openid.conformance.openbanking_brasil.testmodules.ciba;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.specLoader.consents.BuildPostConsentsRequest;
import net.openid.conformance.openbanking_brasil.specLoader.consents.CopyBuiltRequestBodyToConsentEndpointRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.ciba.CibaProductType;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.consentRejectionValidation.EnsureConsentRejectAspspMissingInformation;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.CibaConsentRejectionPollingSteps;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "ciba_consent-approval_ping_unhappy-path_PJ_test-module_v2-1",
	displayName = "Ensure a business entity consent without the requester name is rejected",
	summary = """
		Ensure that a consent created for a business entity without the requester name is rejected once the CIBA authorisation is requested. Consents v3.4.0 makes loggedUser.name mandatory for a PJ client under the CIBA protocol, and without it the holder has no requester to present to the approver.

		This module requires no tester interaction: nothing is ever presented for approval

		- [Setup] Before starting this test, register in the Directory, on the software statement of the client you will use, the field software_backchannel_client_notification_endpoint with the value https://mtls.web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/{alias}/cb, where {alias} is the value of the alias field on the test configuration
		- This module runs when both the configuration form and the Directory record of the authorisation server include business products, that is 'Suporta Contas PJ'. It is skipped when both exclude it, and the run fails at the start when the two disagree
		- This module deliberately omits loggedUser.name from the consent even though the test configuration carries one. That omission is the scenario, it is not a defect to be corrected
		- Call the Discovery Endpoint (.well-known), verify that grant_types_supported contains the CIBA grant type, that backchannel_token_delivery_modes_supported carries ping and no other mode, that backchannel_user_code_parameter_supported is not true, that backchannel_authentication_request_signing_alg_values_supported contains PS256 and that mtls_endpoint_aliases carries backchannel_authentication_endpoint, and fetch backchannel_authentication_endpoint
		- Obtain a SSA from the Directory
		- Read software_backchannel_client_notification_endpoint from the SSA and validate it: the host must match the Conformance environment and the alias segment must match the alias field on the test configuration. Use that value as the backchannel_client_notification_endpoint when registering the client
		- Call the Registration Endpoint to create a CIBA-enabled Client, sending backchannel_client_notification_endpoint as the notification endpoint, backchannel_token_delivery_mode as 'ping', backchannel_authentication_request_signing_alg as 'PS256', backchannel_user_code_parameter as false, id_token_encrypted_response_alg as 'RSA-OAEP', id_token_encrypted_response_enc as 'A256GCM' and grant_types including "urn:openid:params:grant-type:ciba" - Expect 201 - Validate that the response returns the CIBA grant type, and that the delivery mode, the notification endpoint, the signing algorithm and backchannel_user_code_parameter, when returned, match what was sent
		- Call POST /token (grant_type=client_credentials) to obtain the transmitter access token - Expect 200, save the access_token
		- Call POST /consents to create a consent with the business permission set, carrying businessEntity with the configured CNPJ and loggedUser with the configured CPF, and omitting loggedUser.name - Expect 201, validate the consent status as AWAITING_AUTHORISATION and save the consentId
		- Call POST /bc-authorize sending the scopes including consent:{consentId}, 'login_hint' as the consentId and a client_notification_token - Expect 200 - verify the response contains a valid auth_req_id and the required expires_in field, plus an optional interval field that defaults to 5 seconds when absent
		- Poll GET /consents/{consentId} with the saved id every 30 seconds for up to 2 minutes until the consent status is REJECTED - Expect 200, ensure that rejection.rejectedBy is present and set to ASPSP, and that rejection.reason.code is CONSENT_MISSING_INFORMATION
		- Delete the registered client, even in case of failure during the test
		""",
	profile = OBBProfile.OBB_PROFIlE_PHASE2_VERSION3,
	configurationFields = {
		"server.discoveryUrl",
		"directory.discoveryUrl",
		"directory.keystore",
		"directory.client_id",
		"directory.apibase",
		"client.client_id",
		"client.jwks",
		"server.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"resource.consentUrl",
		"consent.supportedProductTypes",
		"consent.loggedUserName",
		"resource.brazilCpf",
		"resource.brazilCnpj"
	}
)
public class CibaConsentApprovalPingUnhappyPathPjTestModuleV2n1 extends AbstractCibaCustomerDataTestModule {

	private static final int REJECTION_POLL_INTERVAL_SECONDS = 30;
	private static final int REJECTION_POLL_ATTEMPTS = 5;

	@Override
	protected CibaProductType declaredProductType() {
		return CibaProductType.BUSINESS;
	}

	@Override
	protected ConditionSequence consentRequestSequence() {
		return sequenceOf(
			condition(BuildPostConsentsRequest.class),
			condition(CopyBuiltRequestBodyToConsentEndpointRequest.class));
	}

	@Override
	protected void performAfterBackchannelAuthorization() {
		runInBlock("Verify the holder rejected the consent for the missing requester name", () -> {
			call(new CibaConsentRejectionPollingSteps(this::repeatSequence,
				REJECTION_POLL_INTERVAL_SECONDS, REJECTION_POLL_ATTEMPTS));
			callAndContinueOnFailure(EnsureConsentRejectAspspMissingInformation.class,
				Condition.ConditionResult.FAILURE);
		});
	}
}
