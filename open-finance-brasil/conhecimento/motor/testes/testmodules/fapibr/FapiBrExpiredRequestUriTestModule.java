package net.openid.conformance.openbanking_brasil.testmodules.fapibr;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.EnsureInvalidRequestUriError;
import net.openid.conformance.condition.client.BuildRequestObjectByReferenceRedirectToAuthorizationEndpoint;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.fapibr.CallAuthorizationEndpointWithRequestUri;
import net.openid.conformance.openbanking_brasil.testmodules.support.fapibr.CheckPARResponseExpiresInIsNotLongerThan600Seconds;
import net.openid.conformance.openbanking_brasil.testmodules.support.fapibr.EnsureAuthorizationEndpointDidNotReturnInvalidRequestUri;
import net.openid.conformance.openbanking_brasil.testmodules.support.fapibr.WaitAFurtherMarginPastRequestUriExpiry;
import net.openid.conformance.openbanking_brasil.testmodules.support.fapibr.WaitUntilShortlyBeforeRequestUriExpiry;

@PublishTestModule(
	testName = "fapi-br_expired-request-uri_test-module_v2-2-1",
	displayName = "FAPI-BR v2.2.1: request_uri expiry boundary",
	summary = """
		Validate that the request_uri is still usable shortly before the validity period the institution declared and is rejected after it, showing the declared expires_in is honoured at both ends.

		[User Interaction] None. The suite performs both checks on its own.

		- Validate the mTLS certificate
		- Resolve the consent endpoint from the Directory, using the data consents family when the participant has it registered and the payment consents family otherwise
		- Call the POST token endpoint sending grant_type as client_credentials and the scope matching the resolved family
		- Expect a 200 response - Save the access_token
		- Call the POST consent endpoint resolved above
		- Expect a 201 response - Validate the response and save the consentId
		- Add the consentId to the authorization scope
		- Call the POST PAR endpoint sending a signed request object
		- Expect a 201 response - Validate the response and save the request_uri and the expires_in
		- For this test purpose, fail the test if expires_in is longer than 600 seconds, reporting the value read
		- Wait until 10 seconds before the declared expires_in, then issue a GET to the authorization endpoint with the request_uri
		- Expect the response not to carry an invalid_request_uri error, showing the request_uri was still valid up to the declared limit
		- Wait until expires_in has fully elapsed
		- Issue a GET to the authorization endpoint with the same request_uri
		- Expect an invalid_request_uri error, showing the request_uri stopped being valid when the institution said it would

		This test may take several minutes, as it has to wait out the request_uri lifetime the participant declared.
		""",
	profile = OBBProfile.OBB_PROFILE_FAPI_BR_V2_2_1
)
public class FapiBrExpiredRequestUriTestModule extends AbstractFapiBrTestModule {

	@Override
	protected void performPARRedirectWithRequestUri() {
		checkRequestUriMinimumValidity();

		callAndStopOnFailure(CheckPARResponseExpiresInIsNotLongerThan600Seconds.class);

		callAndStopOnFailure(BuildRequestObjectByReferenceRedirectToAuthorizationEndpoint.class, "PAR-4");

		eventLog.startBlock("Checking the request_uri shortly before the declared expiry - expecting it to still be usable");
		callAndStopOnFailure(WaitUntilShortlyBeforeRequestUriExpiry.class);
		callAndStopOnFailure(CallAuthorizationEndpointWithRequestUri.class);
		callAndContinueOnFailure(EnsureAuthorizationEndpointDidNotReturnInvalidRequestUri.class, Condition.ConditionResult.FAILURE, "FAPI-BR-5.1-17");
		eventLog.endBlock();

		eventLog.startBlock("Checking the request_uri after the declared expiry - expecting it to be rejected");
		callAndStopOnFailure(WaitAFurtherMarginPastRequestUriExpiry.class);
		callAndStopOnFailure(CallAuthorizationEndpointWithRequestUri.class);
		callAndContinueOnFailure(EnsureInvalidRequestUriError.class, Condition.ConditionResult.FAILURE, "FAPI-BR-5.1-17");
		eventLog.endBlock();

		fireTestFinished();
	}
}
