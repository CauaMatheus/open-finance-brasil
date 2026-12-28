package net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.abstractModule.AbstractEnrollmentsApiExpiredPostAuthorisationEnrollmentTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetEnrollmentsV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.enrollments.v2n3.GetEnrollmentsOASValidatorV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.enrollments.v2n3.PostEnrollmentsOASValidatorV2n3;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
    testName = "enrollments_api_expired-postauthorisation-enrollment_test-module_v2-3",
    displayName = "enrollments_api_expired-postauthorisation-enrollment_test-module_v2-3",
    summary = """
    	Ensure that enrollment is expired in 5 minutes when status is AWAITING_ENROLLMENT

    	- Call the POST enrollments endpoint
    	- Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
    	- Call the POST Risk Signals endpoint sending the appropriate signals
    	- Expect a 204 response
    	- Call the GET enrollments endpoint
    	- Expect a 200 response - Validate the response and check if the status is AWAITING_ACCOUNT_HOLDER_VALIDATION
    	- Redirect the user to authorize the enrollment
    	- Call the GET enrollments endpoint
    	- Expect a 200 response - Validate the response and check if the status is "AWAITING_ENROLLMENT"
    	- Set the conformance Suite to sleep for 5 minutes
    	- Call the GET enrollments endpoint
    	- Expect a 200 response - Validate the response and check if the status is "REJECTED", cancelledFrom is DETENTORA, and rejectionReason is REJEITADO_TEMPO_EXPIRADO_ENROLLMENT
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
public class EnrollmentsApiExpiredPostAuthorisationEnrollmentTestModuleV2n3 extends AbstractEnrollmentsApiExpiredPostAuthorisationEnrollmentTestModule {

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
