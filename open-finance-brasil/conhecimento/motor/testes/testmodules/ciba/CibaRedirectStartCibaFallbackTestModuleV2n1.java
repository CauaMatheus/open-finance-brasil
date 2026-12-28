package net.openid.conformance.openbanking_brasil.testmodules.ciba;

import com.google.gson.JsonObject;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import net.openid.conformance.condition.client.BuildRequestObjectPostToPAREndpoint;
import net.openid.conformance.condition.client.CallPAREndpoint;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.ciba.CibaProductType;
import net.openid.conformance.openbanking_brasil.testmodules.support.ciba.TellUserNotToCompleteTheRedirect;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.testmodule.TestFailureException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@PublishTestModule(
	testName = "ciba_redirect-start_ciba-fallback_PF_test-module_v2-1",
	displayName = "Validate the CIBA fallback after a redirect authorization is started",
	summary = """
		Begins as a standard redirect (FAPI hybrid) authorization and then falls back to CIBA to complete the authorization.

		[User Interaction] This test requires the tester to access and approve the consent via a decoupled (CIBA) flow

		- [Setup] Before starting this test, register in the Directory, on the software statement of the client you will use, the field software_backchannel_client_notification_endpoint with the value https://mtls.web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/{alias}/cb, where {alias} is the value of the alias field on the test configuration
		- This module runs when both the configuration form and the Directory record of the authorisation server include personal products, that is 'Suporta Contas PF'. It is skipped when both exclude it, and the run fails at the start when the two disagree
		- Call the Discovery Endpoint (.well-known), verify that grant_types_supported contains the CIBA grant type, that backchannel_token_delivery_modes_supported carries ping and no other mode, that backchannel_user_code_parameter_supported is not true, that backchannel_authentication_request_signing_alg_values_supported contains PS256 and that mtls_endpoint_aliases carries backchannel_authentication_endpoint, and fetch backchannel_authentication_endpoint
		- Obtain a SSA from the Directory
		- Read software_backchannel_client_notification_endpoint from the SSA and validate it: the host must match the Conformance environment and the alias segment must match the alias field on the test configuration. Use that value as the backchannel_client_notification_endpoint when registering the client
		- Call the Registration Endpoint to create a CIBA-enabled Client, sending backchannel_client_notification_endpoint as the notification endpoint, backchannel_token_delivery_mode as 'ping', backchannel_authentication_request_signing_alg as 'PS256', backchannel_user_code_parameter as false, id_token_encrypted_response_alg as 'RSA-OAEP', id_token_encrypted_response_enc as 'A256GCM' and grant_types including "urn:openid:params:grant-type:ciba" - Expect 201 - Validate that the response returns the CIBA grant type, and that the delivery mode, the notification endpoint, the signing algorithm and backchannel_user_code_parameter, when returned, match what was sent
		- Call POST /token (grant_type=client_credentials) to obtain the transmitter access token - Expect 200, save the access_token
		- Call POST /consents to create a consent with the personal permission set, carrying loggedUser with the configured CPF - Expect 201, validate the consent status as AWAITING_AUTHORISATION and save the consentId
		- Redirect the user using the traditional FAPI Hybrid process
		- Wait for the PAR endpoint response "expires_in" time, or the maximum of 10 minutes for this test purpose. If a callback response is received during the waiting time, this test will fail
		- If no callback response is received, call GET /consents/{consentId} - Expect 200, status still AWAITING_AUTHORISATION, which confirms the hybrid attempt did not authorise it and the fallback is justified
		- Call POST /bc-authorize sending the scopes including consent:{consentId}, 'login_hint' as the consentId and a client_notification_token - Expect 200 - verify the response contains a valid auth_req_id and the required expires_in field, plus an optional interval field that defaults to 5 seconds when absent
		- Call GET /consents/{consentId} with the saved id - Expect 200, validate the consent status as AWAITING_AUTHORISATION
		- Conformance Suite will now wait up to 10 minutes for the user to approve the request
		- Expect an incoming Ping Notification on POST /cb, which must be mTLS protected for the defined client_notification_endpoint
		- Validate the client certificate presented with the ping: it must be within its validity period, chain to a root published by the Directory, follow the Open Finance Brasil certificate profile and belong to the organisation of the authorisation server under test - Return a 403 and fail the test otherwise
		- Validate that the Authorization header carries the client_notification_token as a bearer token - Return a 401 and fail the test otherwise
		- Return a 204, then validate that the auth_req_id matches the one previously issued
		- Call the Token endpoint sending the auth_req_id and the "urn:openid:params:grant-type:ciba" grant type to obtain the access_token, the refresh_token and the id_token - Expect 200 - Validate that the access_token expires between 300 and 900 seconds - Decrypt the id_token with the registered encryption key and validate its signature, signing algorithm, issuer, audience, validity and acr claim
		- Call POST /token (grant_type=client_credentials) again with the consents scope to obtain a fresh access token from the transmitter before reading the consent status - Expect 200, save the access_token
		- Call the GET Consents API - Expect 200 and ensure the consent status is AUTHORISED
		- Poll the Resources API every 30 seconds for up to 5 minutes while it answers 202 - Expect 200
		- Call a data API the authorisation server declares in the Directory - Expect 200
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
public class CibaRedirectStartCibaFallbackTestModuleV2n1 extends AbstractCibaCustomerDataTestModule {

	public static final String REDIRECT_CALLBACK_RECEIVED_ENV_KEY = "ciba_redirect_callback_received";

	private static final long REDIRECT_WAIT_CAP_SECONDS = 600;
	private static final long REDIRECT_POLL_INTERVAL_SECONDS = 5;

	@Override
	protected CibaProductType declaredProductType() {
		return CibaProductType.PERSONAL;
	}

	@Override
	protected void performBeforeBackchannelAuthorization() {
		runInBlock("Start the authorization as a traditional FAPI hybrid redirect", () -> {
			callAndStopOnFailure(TellUserNotToCompleteTheRedirect.class);
			createAuthorizationRequest();
			createAuthorizationRequestObject();
			callAndStopOnFailure(BuildRequestObjectPostToPAREndpoint.class);
			addClientAuthenticationToPAREndpointRequest();
			performParAuthorizationRequestFlow();
		});

		waitForTheRedirectWindowToClose();

		runInBlock("Verify the redirect attempt did not authorise the consent",
			this::checkConsentIsAwaitingAuthorisation);
	}

	@Override
	public Object handleHttp(String path, HttpServletRequest req, HttpServletResponse res, HttpSession session, JsonObject requestParts) {
		if (callbackEndpoint.equals(path)) {
			recordRedirectCallback();
			eventLog.log(getName(), args("msg", "Received a redirect callback, which this scenario does not expect"));
			return new ResponseEntity<>(
				"This test requires the redirect authorization to be abandoned, so this callback should not have "
					+ "been sent. Return to the conformance suite for the result.", HttpStatus.OK);
		}

		return super.handleHttp(path, req, res, session, requestParts);
	}

	/**
	 * Waits out the authorization request the redirect leg created. The window is read from the PAR response
	 * rather than the shared {@code expires_in} key, which the client credentials token call also writes.
	 */
	private void waitForTheRedirectWindowToClose() {
		Long expiresIn = env.getLong(CallPAREndpoint.RESPONSE_KEY, "body_json.expires_in");
		long waitSeconds = expiresIn == null ? REDIRECT_WAIT_CAP_SECONDS : Math.min(expiresIn, REDIRECT_WAIT_CAP_SECONDS);

		runInBlock("Wait " + waitSeconds + " seconds for the redirect authorization to expire unused", () -> {
			long deadline = System.currentTimeMillis() + waitSeconds * 1000;
			if (getStatus() == Status.RUNNING) {
				setStatus(Status.WAITING);
			}
			while (!redirectCallbackReceived() && System.currentTimeMillis() < deadline) {
				try {
					Thread.sleep(REDIRECT_POLL_INTERVAL_SECONDS * 1000);
				} catch (InterruptedException e) {
					throw new TestFailureException(getId(), "Thread.sleep threw exception: " + e.getMessage());
				}
			}
			setStatus(Status.RUNNING);

			if (redirectCallbackReceived()) {
				throw new TestFailureException(getId(), "A callback was received from the authorization endpoint. "
					+ "This scenario requires the redirect authorization to be abandoned so that the journey has to "
					+ "fall back to CIBA, so the redirect must not be completed.");
			}

			eventLog.log(getName(), args("msg", "The " + waitSeconds + " second wait time elapsed and no callback "
				+ "was received from the authorization endpoint"));
		});
	}

	private synchronized void recordRedirectCallback() {
		env.putBoolean(REDIRECT_CALLBACK_RECEIVED_ENV_KEY, true);
	}

	private synchronized boolean redirectCallbackReceived() {
		return Boolean.TRUE.equals(env.getBoolean(REDIRECT_CALLBACK_RECEIVED_ENV_KEY));
	}
}
