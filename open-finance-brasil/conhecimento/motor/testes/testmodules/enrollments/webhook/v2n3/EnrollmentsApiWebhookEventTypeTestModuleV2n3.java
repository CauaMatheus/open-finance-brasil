package net.openid.conformance.openbanking_brasil.testmodules.enrollments.webhook.v2n3;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.webhook.AbstractEnrollmentsApiWebhookEventTypeTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetEnrollmentsV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.ValidateEnrollmentDataChangedWebhooksWithAuthServerId;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.WebhookWithEnrollmentIdV2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.enrollments.v2n3.GetEnrollmentsOASValidatorV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.enrollments.v2n3.PostEnrollmentsOASValidatorV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.enrollments.v2n3.PostFidoRegistrationOptionsOASValidatorV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.webhook.v1n3.PostWebhookEnrollmentsOASValidatorV1n3;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "enrollments_api_webhook_event-type_test-module_v2-3",
	displayName = "enrollments_api_webhook_event-type_test-module_v2-3",
	summary = """
		Ensure that when the account holder edits transactionLimit, dailyLimit or expirationDateTime on an AUTHORISED enrollment, a webhook is triggered to the ITP containing eventType DATA_CHANGED. This Test module will fetch the information required for the test based on the Auth Server ID from the Test Plan Configuration.

		For this test the institution will need to register on it's software statement a webhook under the following format - https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/`<alias>`

		- Obtain a SSA from the Directory
		- Ensure that on the SSA the attribute software_api_webhook_uris contains the URI https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/`<alias>`, where the alias is to be obtained from the field alias on the test configuration
		- Ensure the field software_origin_uris is present in the SSA and extract the first uri from the array
		- Fetch endpoints based on the Auth Server ID from the Test Plan Configuration
		- Call the Registration Endpoint, also sending the field "webhook_uris":["https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/`<alias>`"]
		- Expect 201 - Validate Response
		- Set the test to wait for X seconds, where X is the time in seconds provided on the test configuration for the attribute webhookWaitTime. If no time is provided, X is defaulted to 600 seconds
		- Set the enrollments webhook notification endpoint to be equal to https://web.conformance.directory.openbankingbrasil.org.br/test-mtls/a/`<alias>`/open-banking/enrollments/v2/enrollments/{enrollmentId}, where the alias is to be obtained from the field alias on the test configuration
		- Call the POST enrollments endpoint
		- Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
		- Call the POST Risk Signals endpoint sending the appropriate signals
		- Expect a 204 response
		- Call the GET enrollments endpoint
		- Expect a 200 response - Validate the response and check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
		- Redirect the user to authorize the enrollment
		- Call the GET enrollments endpoint
		- Expect a 200 response - Validate the response and check if the status is "AWAITING_ENROLLMENT"
		- Call the POST fido-registration-options endpoint
		- Expect a 201 response - Validate the response and extract the challenge
		- Create the FIDO Credentials and create the attestationObject
		- Call the POST fido-registration endpoint, sending the compliant attestationObject, with the origin extracted on the SSA at the clientDataJSON.origin
		- Expect a 204 response
		- Call the GET enrollments endpoint
		- Expect a 200 response - Validate the response and check if the status is "AUTHORISED"
		- At this point, the value of the any of the fields transactionLimit, dailyLimit or expirationDateTime must be modified within the account holder's system ("detentora"), and after that, the following notification must be sent.
		- Expect an incoming webhook message for enrollments up to 10 minutes, which must be mtls protected
		- Return 202 - Validate Response and ensure eventType as DATA_CHANGED, ensure x-webhook-interaction-id has value, ensure header x-authorization-server-id is present, and with the same value as defined at the test plan configuration, and ensure timestamp is within test time window
		- Call the GET /enrollments/{enrollmentId} endpoint
		- Expect 200 - Validate Response and ensure any of the fields transactionLimit, dailyLimit or expirationDateTime are different from the value sent on previous steps
		""",
	profile = OBBProfile.OBB_PROFILE,
	configurationFields = {
		"server.discoveryUrl",
		"server.authorisationServerId",
		"client.client_id",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"resource.brazilOrganizationId",
		"resource.enrollmentsUrl",
		"directory.apibase",
		"resource.loggedUserIdentification",
		"resource.businessEntityIdentification",
		"resource.debtorAccountIspb",
		"resource.debtorAccountIssuer",
		"resource.debtorAccountNumber",
		"resource.debtorAccountType",
		"server.discoveryUrl",
		"directory.discoveryUrl",
		"server.authorisationServerId"
	}
)
public class EnrollmentsApiWebhookEventTypeTestModuleV2n3 extends AbstractEnrollmentsApiWebhookEventTypeTestModule {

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
		return sequenceOf(condition(GetEnrollmentsV2Endpoint.class));
	}

	@Override
	protected Class<? extends Condition> getPostFidoRegistrationOptionsValidator() {
		return PostFidoRegistrationOptionsOASValidatorV2n3.class;
	}

	@Override
	protected Class<? extends Condition> validateWebhookRequest() {
		return PostWebhookEnrollmentsOASValidatorV1n3.class;
	}

	@Override
	protected void validateEnrollmentDataChangedWebhooks() {
		callAndContinueOnFailure(validateWebhookRequest(), Condition.ConditionResult.FAILURE);
		env.putBoolean("enrollment_webhook_received", false);
		callAndStopOnFailure(ValidateEnrollmentDataChangedWebhooksWithAuthServerId.class);
	}

	@Override
	protected void createEnrollmentWebhook() {
		callAndStopOnFailure(WebhookWithEnrollmentIdV2.class);
		exposeEnvString("webhook_uri_enrollment_id");
	}
}
