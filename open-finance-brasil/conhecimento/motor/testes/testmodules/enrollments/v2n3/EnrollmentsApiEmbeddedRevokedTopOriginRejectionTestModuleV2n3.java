package net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.AddIdempotencyKeyHeader;
import net.openid.conformance.condition.client.FAPIBrazilCallDirectorySoftwareStatementEndpointWithBearerToken;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.abstractModule.AbstractEnrollmentsApiConsentAuthoriseTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetPaymentConsentsV5Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetPaymentV5Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.EnsureTopOriginIsNoLongerRegistered;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.EnsureTopOriginPreconditionSteps;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.GenerateFidoClientData;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.SignEnrollmentsRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.addNfcHeader.AddNfcHeaderAsFalse;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.editRequestBody.EditConsentsAuthoriseRequestBodyToRemoveRiskSignalsFields;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.editRequestBody.EditEnrollmentsRequestBodyToAddEnrollmentNameVinculoJSR;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.errorResponseCodeFieldWas.EnsureErrorResponseCodeFieldWasOrigemFidoInvalida;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas422;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.enrollments.v2n3.GetEnrollmentsOASValidatorV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.enrollments.v2n3.PostEnrollmentsOASValidatorV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.enrollments.v2n3.PostFidoRegistrationOptionsOASValidatorV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.enrollments.v2n3.PostFidoSignOptionsOASValidatorV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv3.WaitFor5Minutes;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.CheckClientConfigurationEndpointResponseSteps;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.PerformDcmWithFreshSsaSteps;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.PostEnrollmentsSteps;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "enrollments_api_embedded-revoked-top-origin-rejection_test-module_v2-3",
	displayName = "enrollments_api_embedded-revoked-top-origin-rejection_test-module_v2-3",
	summary = """
		Ensure credentials created from an ITP-allowed domain are usable only while the ITP still allows that origin.

		This test requires the tester to configure the topOrigin, and the registration_client_uri and registration_access_token of the pre-registered client, in the plan config form. The origin sent as clientDataJSON.origin is derived from the first software_origin_uris entry of the SSA and is not configured. Both origin, the first entry, and the configured topOrigin must be present in software_origin_uris when the credential is created.

		- Obtain an SSA from the Directory ensuring software_origin_uris contains, as its first entry, the origin sent as clientDataJSON.origin, and also the configured topOrigin
		- Validate that the configured topOrigin is present in software_origin_uris and differs from origin, the first entry. If not, fail with a clear message
		- Call the POST enrollments endpoint sending the enrollmentName as "Vinculo JSR"
		- Expect a 201 response - Validate the response and check if the status is "AWAITING_RISK_SIGNALS"
		- Call the POST Risk Signals endpoint sending the appropriate signals
		- Expect a 204 response
		- Call the GET enrollments endpoint
		- Expect a 200 response - Validate the response and check if the status is "AWAITING_ACCOUNT_HOLDER_VALIDATION"
		- Redirect the user to authorize the enrollment
		- Call the GET enrollments endpoint
		- Expect a 200 response - Validate the response and check if the status is "AWAITING_ENROLLMENT"
		- Call the POST fido-registration-options endpoint
		- Expect a 201 response - Validate the response and extract the challenge
		- Call the POST fido-registration endpoint, sending a compatible attestationObject with clientDataJSON.crossOrigin = true, clientDataJSON.origin set to the first software_origin_uris entry and clientDataJSON.topOrigin set to the configured topOrigin
		- Expect a 204 response
		- Call the GET enrollments endpoint
		- Expect a 200 response - Validate the response and check if the status is "AUTHORISED"
		- Pause the flow for 5 minutes for a manual action: the tester must remove the configured topOrigin value from the software statement in the Directory. The pause message names the exact topOrigin to remove. The test then runs a DCM so the updated software_origin_uris is applied
		- After the DCM, re-read the SSA and validate that the configured topOrigin is no longer present in software_origin_uris. If it is still present, fail with a clear message that the configured topOrigin was not removed during the pause
		- Call the POST consents endpoint (payments consent) with a valid payload
		- Expect a 201 response - Validate the response
		- Call the FIDO sign-options endpoint for the created consentId
		- Expect a 201 response - Validate the response and extract the challenge
		- Call the POST Token endpoint with the refresh_token grant. If a scope is returned it must contain nrp-consents; an omitted scope is accepted as unchanged
		- Call the consent authorise endpoint with a valid payload, signing the challenge with the compatible private key, sending the header x-bcb-nfc as false and omitting the optional risk signals isRootedDevice, screenBrightness and elapsedTimeSinceBoot
		- Expect a 422 response with error ORIGEM_FIDO_INVALIDA
		""",
	profile = OBBProfile.OBB_PROFILE,
	configurationFields = {
		"server.discoveryUrl",
		"client.client_id",
		"client.jwks",
		"client.registration_client_uri",
		"client.registration_access_token",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"resource.enrollmentsUrl",
		"resource.consentUrl",
		"resource.loggedUserIdentification",
		"resource.businessEntityIdentification",
		"resource.debtorAccountIspb",
		"resource.debtorAccountIssuer",
		"resource.debtorAccountNumber",
		"resource.debtorAccountType",
		"resource.topOrigin",
		"directory.discoveryUrl",
		"directory.apibase"
	}
)
public class EnrollmentsApiEmbeddedRevokedTopOriginRejectionTestModuleV2n3 extends AbstractEnrollmentsApiConsentAuthoriseTestModule {

	@Override
	protected boolean isPaymentsApiV5() {
		return true;
	}

	@Override
	protected void afterEnrollmentPhaseComplete() {
		pauseForManualTopOriginRemoval();
		call(new PerformDcmWithFreshSsaSteps());
		ensureTopOriginNoLongerRegistered();
	}

	@Override
	protected void onSecondPhaseComplete() {
		eventLog.startBlock("Retrieve client configuration (twice)");
		getClientDetails();

		// a second call; if the client registration token was rotated this checks the new token works
		getClientDetails();

		super.onSecondPhaseComplete();
	}

	protected void pauseForManualTopOriginRemoval() {
		eventLog.startBlock("Manual action required");
		eventLog.log(getId(), String.format(
			"Remove the configured topOrigin (%s) from this client's software statement in the Directory now. " +
				"The test will resume automatically once the pause below elapses.",
			env.getString("top_origin")));
		callAndStopOnFailure(WaitFor5Minutes.class);
		eventLog.endBlock();
	}

	protected void ensureTopOriginNoLongerRegistered() {
		eventLog.startBlock("Re-reading the SSA to confirm topOrigin was removed");
		callAndStopOnFailure(FAPIBrazilCallDirectorySoftwareStatementEndpointWithBearerToken.class);
		callAndStopOnFailure(EnsureTopOriginIsNoLongerRegistered.class);
		eventLog.endBlock();
	}

	protected void getClientDetails() {
		call(new CheckClientConfigurationEndpointResponseSteps(true));
	}

	@Override
	protected void postAndValidateConsentAuthorise() {
		runInBlock("Post consents authorise with revoked topOrigin - Expects 422 ORIGEM_FIDO_INVALIDA", () -> {
			env.putBoolean("is_client_data_registration", false);
			callAndStopOnFailure(GenerateFidoClientData.class);
			call(createConsentsAuthoriseSteps());
			callAndContinueOnFailure(EnsureResourceResponseCodeWas422.class, Condition.ConditionResult.FAILURE);
			env.mapKey(EnsureErrorResponseCodeFieldWasOrigemFidoInvalida.RESPONSE_ENV_KEY, "resource_endpoint_response_full");
			callAndContinueOnFailure(EnsureErrorResponseCodeFieldWasOrigemFidoInvalida.class, Condition.ConditionResult.FAILURE);
			env.unmapKey(EnsureErrorResponseCodeFieldWasOrigemFidoInvalida.RESPONSE_ENV_KEY);
		});
	}

	@Override
	protected ConditionSequence createConsentsAuthoriseSteps() {
		return super.createConsentsAuthoriseSteps()
			.insertBefore(SignEnrollmentsRequest.class, condition(EditConsentsAuthoriseRequestBodyToRemoveRiskSignalsFields.class))
			.insertAfter(AddIdempotencyKeyHeader.class, condition(AddNfcHeaderAsFalse.class));
	}

	@Override
	protected void executeTestSteps() {
		if (isEnrollmentsFlowComplete) {
			postAndValidateConsentAuthorise();
		}
	}

	@Override
	protected void afterSoftwareOriginUriExtraction() {
		call(new EnsureTopOriginPreconditionSteps());
	}

	@Override
	protected PostEnrollmentsSteps createPostEnrollmentsSteps() {
		return (PostEnrollmentsSteps) super.createPostEnrollmentsSteps()
			.insertBefore(SignEnrollmentsRequest.class, condition(EditEnrollmentsRequestBodyToAddEnrollmentNameVinculoJSR.class));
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
		return sequenceOf(condition(GetPaymentConsentsV5Endpoint.class), condition(GetPaymentV5Endpoint.class));
	}

	@Override
	protected void configureDictInfo() {
	}

	@Override
	protected Class<? extends Condition> postPaymentConsentValidator() {
		return PostPaymentsConsentOASValidatorV5.class;
	}

	@Override
	protected Class<? extends Condition> postFidoSignOptionsValidator() {
		return PostFidoSignOptionsOASValidatorV2n3.class;
	}
}
