package net.openid.conformance.openbanking_brasil.testmodules.fapibr;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "fapi-br_minimum-validity_test-module_v2-2-1",
	displayName = "FAPI-BR v2.2.1: request_uri minimum validity",
	summary = """
		Validate that the PAR endpoint returns an expires_in of at least 120 seconds and that a request_uri obtained under that minimum completes the journey.

		[User Interaction] This test requires the tester to complete the journey normally, authenticating and authorising the Consent.

		- Validate the mTLS certificate
		- Resolve the consent endpoint from the Directory, using the data consents family when the participant has it registered and the payment consents family otherwise
		- Call the POST token endpoint sending grant_type as client_credentials and the scope matching the resolved family
		- Expect a 200 response - Save the access_token
		- Call the POST consent endpoint resolved above
		- Expect a 201 response - Validate the consent status as AWAITING_AUTHORISATION and save the consentId
		- Call the GET consent endpoint with the saved consentId
		- Expect a 200 response - Validate the consent status as AWAITING_AUTHORISATION
		- Add the consentId to the authorization scope
		- Call the POST PAR endpoint sending a signed request object
		- Expect a 201 response - Validate the response and save the request_uri and the expires_in
		- Validate that expires_in is at least 120 seconds, as required by FAPI-BR v2.2.1 section 5.1 item 17
		- Redirect the user to authorise the Consent sending the request_uri
		- Validate the returned code and state
		- Call the GET consent endpoint with the saved consentId
		- Expect a 200 response - Ensure the consent status is AUTHORISED
		- Call the POST token endpoint sending grant_type as authorization_code and the received code
		- Expect a 200 response - Validate that a valid access_token is returned
		""",
	profile = OBBProfile.OBB_PROFILE_FAPI_BR_V2_2_1
)
public class FapiBrMinimumValidityTestModule extends AbstractFapiBrTestModule {

	@Override
	protected void performPreAuthorizationSteps() {
		super.performPreAuthorizationSteps();
		ensureCreatedConsentIsAwaitingAuthorisation();
		fetchConsentAndEnsureAwaitingAuthorisation();
	}

	@Override
	protected void performPostAuthorizationFlow() {
		fetchConsentAndEnsureAuthorised();
		super.performPostAuthorizationFlow();
	}
}
