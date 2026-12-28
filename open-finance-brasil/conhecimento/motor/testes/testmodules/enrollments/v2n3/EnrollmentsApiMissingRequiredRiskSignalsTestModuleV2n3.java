package net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.abstractModule.AbstractEnrollmentsApiMissingRequiredRiskSignalsTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetEnrollmentsV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.enrollments.v2n3.GetEnrollmentsOASValidatorV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.enrollments.v2n3.PostEnrollmentsOASValidatorV2n3;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "enrollments_api_missing-required-risk-signals_test-module_v2-3",
	displayName = "enrollments_api_missing-required-risk-signals_test-module_v2-3",
	summary = """
		Ensure that enrollments are rejected when a mandatory risk signal is not sent.

		- Call the POST enrollments endpoint sending the enrollmentName as "Falha Risk Signals"
		- Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
		- Call the POST Risk Signals endpoint sending riskSignals without deviceId field
		- Expect a 422 response - PARAMETRO_NAO_INFORMADO
		- Call the GET enrollments endpoint
		- Expect a 200 response - Validate the response and check if the status is REJECTED, and cancelledFrom as DETENTORA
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
public class EnrollmentsApiMissingRequiredRiskSignalsTestModuleV2n3 extends AbstractEnrollmentsApiMissingRequiredRiskSignalsTestModule {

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
}
