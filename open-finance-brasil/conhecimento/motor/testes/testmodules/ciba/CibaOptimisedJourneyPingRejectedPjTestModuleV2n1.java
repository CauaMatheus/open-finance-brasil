package net.openid.conformance.openbanking_brasil.testmodules.ciba;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.ciba.CibaProductType;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "ciba_consent-optimised-journey_ping_rejected_PJ_test-module_v2-1",
	displayName = "Ensure a business Optimised Journey consent cannot be authorised through CIBA",
	summary = """
		Ensure that a data consent created for an Optimised Journey cannot be authorised through the decoupled CIBA flow, and that an institution that does not offer the Optimised Journey refuses the consent at creation.

		- [Setup] Before starting this test, register in the Directory, on the software statement of the client you will use, the field software_backchannel_client_notification_endpoint with the value https://mtls.web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/{alias}/cb, where {alias} is the value of the alias field on the test configuration
		- This module runs when both the configuration form and the Directory record of the authorisation server include business products, that is 'Suporta Contas PJ'. It is skipped when both exclude it, and the run fails at the start when the two disagree
		- Call DiscoveryEndpointDiscoveryUrl (.well-known), verify that backchannel_token_delivery_modes_supported is present and fetch backchannel_authentication_endpoint
		- Obtain a SSA from the Directory
		- Read software_backchannel_client_notification_endpoint from the SSA and validate it: the host must match the Conformance environment and the alias segment must match the alias field on the test configuration. Use that value as the backchannel_client_notification_endpoint when registering the client
		- Call the Registration Endpoint to create a CIBA-enabled Client, sending backchannel_client_notification_endpoint as the notification endpoint, backchannel_token_delivery_mode as 'ping', backchannel_authentication_request_signing_alg as 'PS256', backchannel_user_code_parameter as false and grant_types including "urn:openid:params:grant-type:ciba" - Expect 201 - Validate Response
		- Call POST /token (grant_type=client_credentials) to obtain the receiver access token - Expect 200, save the access_token
		- Call POST /consents to create a consent with the complete set of the accounts permission group ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ"), carrying businessEntity with the configured CNPJ, loggedUser with the configured CPF and loggedUser.name with the configured name, and sending isLinked as true
		- When 'Consents - Offers Optimised Journey' is set to False, expect 422 with the error code COMBINACAO_PERMISSOES_INCORRETA, and the test ends after the registered client is deleted
		- When 'Consents - Offers Optimised Journey' is set to True, expect 201, validate the consent status as AWAITING_AUTHORISATION and save the consentId
		- Call GET /consents/{consentId} with the saved id - Expect 200, validate that the journey object is returned with isLinked as true
		- Call POST /bc-authorize sending the scopes including consent:{consentId}, 'login_hint' as the consentId and a client_notification_token - Expect 200 - verify the response contains a valid auth_req_id and the required expires_in field, plus an optional interval field that defaults to 5 seconds when absent
		- Poll GET /consents/{consentId} with the saved id every 30 seconds for up to 2 minutes until the consent status is REJECTED - Expect 200, ensure that rejection.rejectedBy is present and set to ASPSP, and that rejection.reason.code is CONSENT_TECHNICAL_ISSUE
		- Call the Token endpoint sending the auth_req_id and the "urn:openid:params:grant-type:ciba" grant type - Expect 400 with error access_denied - Ensure no access_token or refresh_token is issued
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
		"resource.brazilCnpj",
		"resource.offersOptimisedJourney"
	}
)
public class CibaOptimisedJourneyPingRejectedPjTestModuleV2n1 extends AbstractCibaOptimisedJourneyRejectedTestModule {

	@Override
	protected CibaProductType declaredProductType() {
		return CibaProductType.BUSINESS;
	}
}
