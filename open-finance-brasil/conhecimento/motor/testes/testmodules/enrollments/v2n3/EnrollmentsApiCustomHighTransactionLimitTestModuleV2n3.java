package net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.abstractModule.AbstractEnrollmentsApiCoreEnrollmentTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetEnrollmentsV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.EnsureTransactionLimitEqualsAuthorizedValue;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.EnsureTransactionLimitIsAboveDefaultCeiling;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.extractFromEnrollmentResponse.ExtractTransactionLimitAtAuthorizationFromEnrollmentResponse;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.extractFromEnrollmentResponse.TryExtractTransactionLimitFromEnrollmentResponse;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.enrollments.v2n3.GetEnrollmentsOASValidatorV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.enrollments.v2n3.PostEnrollmentsOASValidatorV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.enrollments.v2n3.PostFidoRegistrationOptionsOASValidatorV2n3;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "enrollments_api_custom-high-transaction-limit_test-module_v2-3",
	displayName = "enrollments_api_custom-high-transaction-limit_test-module_v2-3",
	summary = """
		Ensure a user-defined transactionLimit above 500.00 is accepted and returned correctly. This module uses isolated conditions so that only the validated limit is greater than 500.00, with no relation to payment attempts in Sandbox and Production:

		- Call the POST enrollments endpoint
		- Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
		- Call the POST Risk Signals endpoint sending the appropriate signals
		- Expect a 204 response
		- Call the GET enrollments endpoint
		- Expect a 200 response - Validate the response and check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
		- Redirect the user to authorize the enrollment, setting a custom transactionLimit greater than 500.00
		- Call the GET enrollments endpoint
		- Expect a 200 response - Validate the response and check if the status is "AWAITING_ENROLLMENT", and extract the transactionLimit set by the user, ensuring it is above the default 500 BRL ceiling
		- Call the POST fido-registration-options endpoint
		- Expect a 201 response - Validate the response and extract the challenge
		- Call the POST fido-registration endpoint, sending the compliant attestationObject
		- Expect a 204 response
		- Call the GET enrollments endpoint
		- Expect a 200 response - Validate the response and check if the status is "AUTHORISED", and verify that transactionLimit equals the value set by the user at authorization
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
		"resource.debtorAccountType",
		"directory.discoveryUrl",
		"directory.apibase"
	}
)
public class EnrollmentsApiCustomHighTransactionLimitTestModuleV2n3 extends AbstractEnrollmentsApiCoreEnrollmentTestModule {

	@Override
	protected void checkStatusAfterAuthorization() {
		super.checkStatusAfterAuthorization();
		callAndStopOnFailure(ExtractTransactionLimitAtAuthorizationFromEnrollmentResponse.class);
		callAndStopOnFailure(EnsureTransactionLimitIsAboveDefaultCeiling.class);
	}

	@Override
	protected void getEnrollmentsAfterFidoRegistration() {
		super.getEnrollmentsAfterFidoRegistration();
		callAndStopOnFailure(TryExtractTransactionLimitFromEnrollmentResponse.class);
		callAndStopOnFailure(EnsureTransactionLimitEqualsAuthorizedValue.class);
	}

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
		//not required
	}
}
