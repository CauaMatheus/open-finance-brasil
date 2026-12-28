package net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.abstractModule.AbstractEnrollmentsApiRejectedHolderMismatchTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetEnrollmentsV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.enrollments.v2n3.GetEnrollmentsOASValidatorV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.enrollments.v2n3.PostEnrollmentsOASValidatorV2n3;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "enrollments_api_rejected-holder-mismatch_test-module_v2-3",
	displayName = "enrollments_api_rejected-holder-mismatch_test-module_v2-3",
	summary = """
		Ensure that enrollment is rejected when account holder information sent during redirection diverges from the one registered at the ASPSP, returning the rejectionReason as REJEITADO_TITULARIDADE_DIVERGENTE.

		On this test, during redirection, it is expected that the user logs in with credentials for the account holder different from the one informed in the configuration

		- Call the POST enrollments endpoint
		- Expect 201 - Validate Response and ensure status as AWAITING_RISK_SIGNALS
		- Call the POST Risk Signals endpoint sending the appropriate signals
		- Expect a 204 response
		- Call the GET enrollments endpoint
		- Expect 200 response - Validate the response and check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
		- Redirect the user to authorize the enrollment, the user must use a different document than from the one informed in the configuration - Expect Failure
		- Call the GET enrollments endpoint
		- Expect 200 - Validate Response and ensure status as REJECTED, and ensure cancelledFrom as DETENTORA, and ensure rejectionReason as REJEITADO_TITULARIDADE_DIVERGENTE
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
public class EnrollmentsApiRejectedHolderMismatchTestModuleV2n3 extends AbstractEnrollmentsApiRejectedHolderMismatchTestModule {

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
