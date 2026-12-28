package net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.abstractModule.AbstractEnrollmentsApiMaxChallengesTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetEnrollmentsV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.enrollments.v2n3.GetEnrollmentsOASValidatorV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.enrollments.v2n3.PostEnrollmentsOASValidatorV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.enrollments.v2n3.PostFidoRegistrationOptionsOASValidatorV2n3;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "enrollments_api_max-challenges_test-module_v2-3",
	displayName = "enrollments_api_max-challenges_test-module_v2-3",
	summary = """
		Ensure that the API returns a 422 MAXIMO_CHALLENGES_ATINGIDO error when multiple calls to POST /enrollments/{enrollmentId}/fido-registration-options are made with different idempotency keys for the same enrollmentId

		- Call the POST enrollments endpoint
		- Expect 201 - Validate Response and ensure status as AWAITING_RISK_SIGNALS
		- Call the POST Risk Signals endpoint sending the appropriate signals
		- Expect a 204 response
		- Call the GET enrollments endpoint
		- Expect 200 - Validate Response and ensure status as AWAITING_ACCOUNT_HOLDER_VALIDATION
		- Redirect the user to authorize the enrollment
		- Call the GET enrollments endpoint
		- Expect 200 - Validate Response and ensure status as AWAITING_ENROLLMENT
		- Call the POST fido-registration-options endpoint
		- Expect 201 - Validate Response
		- Call the POST fido-registration-options endpoint with the same idempotency key
		- Expect 201 - Validate Response and ensure challenge has the same value as the previous request
		- Call the POST fido-registration-options endpoint with a different idempotency key
		- Expect 422 - Validate Response and ensure errors code as MAXIMO_CHALLENGES_ATINGIDO
		- Call the GET enrollments endpoint
		- Expect 200 - Validate Response and ensure status as REJECTED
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
		"resource.loggedUserIdentification",
		"resource.businessEntityIdentification",
		"resource.debtorAccountIspb",
		"resource.debtorAccountIssuer",
		"resource.debtorAccountNumber",
		"resource.debtorAccountType"
	}
)
public class EnrollmentsApiMaxChallengesTestModuleV2n3 extends AbstractEnrollmentsApiMaxChallengesTestModule {

	@Override
	protected Class<? extends Condition> postFidoRegistrationOptionsValidator() {
		return PostFidoRegistrationOptionsOASValidatorV2n3.class;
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
		return sequenceOf(condition(GetEnrollmentsV2Endpoint.class));
	}

	@Override
	public void cleanup() {
		//not needed here
	}
}
