package net.openid.conformance.openbanking_brasil.testmodules.ciba;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.ciba.CibaProductType;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "ciba_ping-to-poll-fallback_PF_test-module_v2-1",
	displayName = "Validate the ping to poll fallback on the consent",
	summary = """
		Validate the ping to poll fallback: when the ping callback fails repeatedly, the receiver falls back to polling the consent status until authorization completes.

		[User Interaction] This test requires the tester to access and approve the consent via a decoupled (CIBA) flow

		- [Setup] Before starting this test, register in the Directory, on the software statement of the client you will use, the field software_backchannel_client_notification_endpoint with the value https://mtls.web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/{alias}/cb, where {alias} is the value of the alias field on the test configuration
		- This module runs when both the configuration form and the Directory record of the authorisation server include personal products, that is 'Suporta Contas PF'. It is skipped when both exclude it, and the run fails at the start when the two disagree
		- Call the Discovery Endpoint (.well-known), verify that grant_types_supported contains the CIBA grant type, that backchannel_token_delivery_modes_supported carries ping and no other mode, that backchannel_user_code_parameter_supported is not true, that backchannel_authentication_request_signing_alg_values_supported contains PS256 and that mtls_endpoint_aliases carries backchannel_authentication_endpoint, and fetch backchannel_authentication_endpoint
		- Obtain a SSA from the Directory
		- Read software_backchannel_client_notification_endpoint from the SSA and validate it: the host must match the Conformance environment and the alias segment must match the alias field on the test configuration. Use that value as the backchannel_client_notification_endpoint when registering the client
		- Call the Registration Endpoint to create a CIBA-enabled Client, sending backchannel_client_notification_endpoint as the notification endpoint, backchannel_token_delivery_mode as 'ping', backchannel_authentication_request_signing_alg as 'PS256', backchannel_user_code_parameter as false, id_token_encrypted_response_alg as 'RSA-OAEP', id_token_encrypted_response_enc as 'A256GCM' and grant_types including "urn:openid:params:grant-type:ciba" - Expect 201 - Validate that the response returns the CIBA grant type, and that the delivery mode, the notification endpoint, the signing algorithm and backchannel_user_code_parameter, when returned, match what was sent
		- Call POST /token (grant_type=client_credentials) to obtain the transmitter access token - Expect 200, save the access_token
		- Call POST /consents to create a consent with the personal permission set, carrying loggedUser with the configured CPF - Expect 201, validate the consent status as AWAITING_AUTHORISATION and save the consentId
		- Call POST /bc-authorize sending the scopes including consent:{consentId}, 'login_hint' as the consentId and a client_notification_token - Expect 200 - verify the response contains a valid auth_req_id and the required expires_in field, plus an optional interval field that defaults to 5 seconds when absent
		- Call GET /consents/{consentId} with the saved id - Expect 200, validate the consent status as AWAITING_AUTHORISATION
		- Expect 3 incoming Ping Notifications on POST /cb, which must be mTLS protected for the defined client_notification_endpoint. Conformance Suite will wait a maximum of 10 minutes for this test purpose
		- Validate the client certificate presented with the ping: it must be within its validity period, chain to a root published by the Directory, follow the Open Finance Brasil certificate profile and belong to the organisation of the authorisation server under test - Return a 403 and fail the test otherwise
		- Validate that the Authorization header carries the client_notification_token as a bearer token - Return a 401 and fail the test otherwise
		- Conformance Suite will return 529 for every call that passes these checks, simulating callback failure. If fewer than 3 calls are received, the test fails
		- Call POST /token (grant_type=client_credentials) again with the consents scope to obtain a fresh access token from the transmitter before reading the consent status - Expect 200, save the access_token
		- After the third incoming ping notification, call GET /consents/{consentId} - Expect 200 and ensure the consent status is AUTHORISED
		- Call the Token endpoint sending the auth_req_id and the "urn:openid:params:grant-type:ciba" grant type to obtain the access_token, the refresh_token and the id_token - Expect 200 - Validate that the access_token expires between 300 and 900 seconds - Decrypt the id_token with the registered encryption key and validate its signature, signing algorithm, issuer, audience, validity and acr claim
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
		"resource.brazilCpf",
		"resource.brazilCnpj"
	}
)
public class CibaPingToPollFallbackTestModuleV2n1 extends AbstractCibaCustomerDataTestModule {

	private static final int EXPECTED_PING_NOTIFICATIONS = 3;

	/** "Site is overloaded", the code Open Finance Brasil uses to signal a transient delivery failure. */
	private static final int SITE_IS_OVERLOADED = 529;

	@Override
	protected CibaProductType declaredProductType() {
		return CibaProductType.PERSONAL;
	}

	@Override
	protected int expectedNotificationCount() {
		return EXPECTED_PING_NOTIFICATIONS;
	}

	@Override
	protected int notificationResponseStatus() {
		return SITE_IS_OVERLOADED;
	}

	@Override
	protected void performAfterPingNotifications() {
		runInBlock("Verify the consent was authorised even though every ping delivery failed",
			this::checkConsentIsAuthorised);
		runInBlock("Exchange the auth_req_id for tokens", this::callTokenEndpointForCibaGrant);
	}
}
