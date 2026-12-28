package net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.abstractModule.AbstractEnrollmentsApiInvalidStatusOptionsTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetEnrollmentsV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.enrollments.v2n3.GetEnrollmentsOASValidatorV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.enrollments.v2n3.PostEnrollmentsOASValidatorV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.enrollments.v2n3.PostFidoRegistrationOptionsOASValidatorV2n3;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "enrollments_api_invalid-status-options_test-module_v2-3",
	displayName = "enrollments_api_invalid-status-options_test-module_v2-3",
	summary = """
		Ensure that enrollment-options cannot be created if enrollment status is AWAITING_ACCOUNT_HOLDER_VALIDATION:

		- Call the POST enrollments endpoint
		- Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
		- Call the POST Risk Signals endpoint sending the appropriate signals
		- Expect a 204 response
		- Call the GET enrollments endpoint
		- Expect a 200 response - Validate the response and check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
		- Call the POST fido-registration-options endpoint with client_credentials token
		- Expect 401 - Validate Error response
		- Call the GET enrollments endpoint
		- Expect a 200 response - Validate the response and check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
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
public class EnrollmentsApiInvalidStatusOptionsTestModuleV2n3 extends AbstractEnrollmentsApiInvalidStatusOptionsTestModule {

	@Override
	protected Class<? extends Condition> postFidoRegistrationOptionsValidator() {
		return PostFidoRegistrationOptionsOASValidatorV2n3.class;
	}

	@Override
	protected ConditionSequence getConsentAndResourceEndpointSequence() {
		return sequenceOf(condition(GetEnrollmentsV2Endpoint.class));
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
	public void cleanup() {
		//not required
	}
}
