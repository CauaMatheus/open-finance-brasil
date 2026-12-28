package net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.RememberOriginalScopes;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.abstractModule.AbstractEnrollmentsApiAutomaticPaymentsAuthorisedTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.SignEnrollmentsRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.createRequestBody.CreateRiskSignalsRequestBodyToRequestEntityClaims;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.editRequestBody.EditConsentsAuthoriseRequestBodyToRemoveRiskSignalsFields;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.editRequestBody.editRequestBodyToAddClientExtensionResults.EditRiskSignalsRequestBodyToRemoveFields;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.prepareTo.PrepareToPostRiskSignals;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.PostEnrollmentsResourceSteps;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "enrollments_automatic-payments_authorised-executed-scheduled-successfully_v2-3",
	displayName = "enrollments_automatic-payments_authorised-executed-scheduled-successfully_v2-3",
	summary = """
		Ensure that after a successful device enrollment flow, the adhesion payment and the recurring weekly payments for automatic Pix can be successfully authorized, executed.

		This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

		- GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
		- Execute a full enrollment journey sending the origin extracted above and not sending the following optional riskSignals isRootedDevice, screenBrightness, elapsedTimeSinceBoot, extract the enrollment ID, and store the refresh_token generated ensuring it has the nrp-consents, recurring-payments scope and permissions as ["RECURRING_PAYMENTS_INITIATE"]
		- Call the GET enrollments endpoint
		- Expect a 200 response - Validate the response and check if the status is "AUTHORISED"
		- Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as D+1, interval as SEMANAL, a fixed Amount of 0.50 BRL, and sending firstPayment information with amount as 1 BRL, date as D+0
		- Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
		- Call the POST sign-options endpoint with the recurringConsentId created
		- Expect 201 - Validate response and extract challenge
		- Calls the POST Token endpoint with the refresh_token grant; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
		- Call POST recurring-consent authorize with valid payload, signing the challenge with the compliant private key and not sending the following optional riskSignals isRootedDevice, screenBrightness, elapsedTimeSinceBoot
		- Expect 204
		- Call the GET recurring-consents endpoint
		- Expect 200 - Validate Response and ensure status is AUTHORISED
		- Call the POST recurring-payments endpoint with the information defined firstPayment payload
		- Expect 201 - Validate Response
		- Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD, ACCP or ACPD
		- Call the GET recurring-payments {recurringPaymentId}
		- Expect 200 - Validate Response and ensure status is ACSC
		- Call the POST recurring-payments endpoint with the a payment for D+2, and amount as 0.5 BRL
		- Expect 201 - Validate Response
		- Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
		- Call the GET recurring-payments {recurringPaymentId}
		- Expect 200 - Validate Response and ensure status is SCHD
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
		"resource.consentUrl",
		"resource.loggedUserIdentification",
		"resource.businessEntityIdentification",
		"resource.debtorAccountIspb",
		"resource.debtorAccountIssuer",
		"resource.debtorAccountNumber",
		"resource.debtorAccountType",
		"resource.creditorCpfCnpj",
		"directory.discoveryUrl",
		"directory.apibase"
	}
)

public class EnrollmentsApiAutomaticPaymentsAuthorisedTestModuleV2n3 extends AbstractEnrollmentsApiAutomaticPaymentsAuthorisedTestModuleV2n3 {

	@Override
	protected void getEnrollmentsAfterFidoRegistration() {
		super.getEnrollmentsAfterFidoRegistration();
		callAndContinueOnFailure(RememberOriginalScopes.class, Condition.ConditionResult.FAILURE);
	}

	@Override
	protected PostEnrollmentsResourceSteps createPostRiskSignalsSteps() {
		PostEnrollmentsResourceSteps steps = new PostEnrollmentsResourceSteps(
			new PrepareToPostRiskSignals(),
			CreateRiskSignalsRequestBodyToRequestEntityClaims.class,
			true
		);
		steps.insertBefore(SignEnrollmentsRequest.class, condition(EditRiskSignalsRequestBodyToRemoveFields.class));
		return steps;
	}

	@Override
	protected ConditionSequence createConsentsAuthoriseSteps() {
		return super.createConsentsAuthoriseSteps()
			.insertBefore(SignEnrollmentsRequest.class, condition(EditConsentsAuthoriseRequestBodyToRemoveRiskSignalsFields.class));
	}
}
