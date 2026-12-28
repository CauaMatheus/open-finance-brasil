package net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.timezone;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.EnsureContentTypeApplicationJwt;
import net.openid.conformance.condition.client.ExtractSignedJwtFromResourceResponse;
import net.openid.conformance.condition.client.FAPIBrazilValidateResourceResponseSigningAlg;
import net.openid.conformance.condition.client.FAPIBrazilValidateResourceResponseTyp;
import net.openid.conformance.openbanking_brasil.condition.CachedFetchServerKeys;
import net.openid.conformance.condition.client.ValidateResourceResponseJwtClaims;
import net.openid.conformance.condition.client.ValidateResourceResponseSignature;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.AbstractPaymentsApiRecurringPaymentsPatchTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.FAPIBrazilCallPaymentConsentEndpointWithBearerTokenAnyMethod;
import net.openid.conformance.openbanking_brasil.testmodules.support.FAPIBrazilCallPaymentConsentEndpointWithBearerTokenAnyMethodAllowEmptyResponse;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureConsentResponseCodeWas200;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureConsentResponseCodeWas202;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.GetPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.GetPaymentsPixOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PatchPaymentsPixOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsPixOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.PrepareToPatchConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.AddAdditionalInformationToSchedule;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.PrepareToPatchConsentPaymentsRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.RemoveIbgeTownCodeFromPaymentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.checkCurrentTime.CheckCurrentTimeBefore10PM;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.AddRecurrentScheduledPurposeToConsentRequest;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "payments_api_recurring-payments-patch_timezone_test-module_v5",
	displayName = "payments_api_recurring-payments-patch_timezone_test-module_v5",
	summary = """
		Ensure that the PATCH endpoints can successfully cancel payments, depending on the type of cancellation being executed

		Timezone Scenario: This test needs to be executed before 22:00 (UTC-3).

		- Call the POST Consents endpoints with the schedule.daily.startDate field set as D+1, and schedule.daily.quantity as 5
		- Expects 201 - Validate response
		- Redirects the user to authorize the created consent
		- Call GET Consent
		- Expects 200 - Validate if status is “AUTHORISED” and validate response
		- Calls the POST Payments Endpoint with the 5 Payments, using the appropriate endToEndId for each of them
		- Expects 201 - Validate Response
		- Poll the Get Payments endpoint for each PaymentID Created while payment status is RCVD, PDNG or ACCP
		- Call the GET Payments for the 5 Payments
		- Expect Payment Scheduled in all of them (SCHD) - Validate Response
		- Call the PATCH PaymentId Endpoint with the first PaymentID
		- Expect 200 - Check if status is CANC, and cancellation reason is CANCELADO_AGENDAMENTO. Check if cancelledFrom is INICIADORA
		- Call the GET Payments for the 4 Payments left
		- Expect Payment Scheduled in all of them (SCHD) - Validate Response
		- Call the PATCH /consents/{consentId}/pix/payments Endpoint
		- Expect 202
		- Call the GET Payments for the 5 Payments
		- Expect Payment Cancelled in all of them (CANC) - Validate Response
		""",
	profile = OBBProfile.OBB_PROFILE,
	configurationFields = {
		"server.discoveryUrl",
		"client.client_id",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"resource.consentUrl",
		"resource.loggedUserIdentification",
		"resource.businessEntityIdentification",
		"resource.debtorAccountIspb",
		"resource.debtorAccountIssuer",
		"resource.debtorAccountNumber",
		"resource.debtorAccountType",
		"resource.paymentAmount"
	}
)
public class PaymentsApiRecurringPaymentsPatchTimezoneTestModuleV5 extends AbstractPaymentsApiRecurringPaymentsPatchTestModule {

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		super.onConfigure(config, baseUrl);
		callAndStopOnFailure(RemoveIbgeTownCodeFromPaymentRequest.class);
		callAndStopOnFailure(AddAdditionalInformationToSchedule.class);
		callAndStopOnFailure(AddRecurrentScheduledPurposeToConsentRequest.class);
	}

	@Override
	protected void executePostPollingSteps() {
		super.executePostPollingSteps();
		runInBlock("Checking timezone scenario: current time is before 22:00 (UTC-3)", () -> {
			callAndStopOnFailure(CheckCurrentTimeBefore10PM.class);
		});
	}

	@Override
	protected ConditionSequence getCallPatchConsentsConditionSequence() {
		String skipMessage = "There is no response body";
		return super.getCallPatchConsentsConditionSequence()
			.replace(PrepareToPatchConsentRequest.class, condition(PrepareToPatchConsentPaymentsRequest.class))
			.replace(FAPIBrazilCallPaymentConsentEndpointWithBearerTokenAnyMethod.class,
				condition(FAPIBrazilCallPaymentConsentEndpointWithBearerTokenAnyMethodAllowEmptyResponse.class))
			.replace(EnsureConsentResponseCodeWas200.class, condition(EnsureConsentResponseCodeWas202.class))
			.skip(EnsureContentTypeApplicationJwt.class, skipMessage)
			.skip(ExtractSignedJwtFromResourceResponse.class, skipMessage)
			.skip(FAPIBrazilValidateResourceResponseSigningAlg.class, skipMessage)
			.skip(FAPIBrazilValidateResourceResponseTyp.class, skipMessage)
			.skip(CachedFetchServerKeys.class, skipMessage)
			.skip(ValidateResourceResponseSignature.class, skipMessage)
			.skip(ValidateResourceResponseJwtClaims.class, skipMessage);
	}

	@Override
	protected ConditionSequence getPatchConsentsValidationSequence() {
		return sequenceOf(condition(EnsureConsentResponseCodeWas202.class));
	}

	@Override
	protected Class<? extends Condition> patchPaymentConsentValidator() {
		return null;
	}

	@Override
	protected Class<? extends Condition> patchPaymentValidator() {
		return PatchPaymentsPixOASValidatorV5.class;
	}

	@Override
	protected Class<? extends Condition> postPaymentConsentValidator() {
		return PostPaymentsConsentOASValidatorV5.class;
	}

	@Override
	protected Class<? extends Condition> postPaymentValidator() {
		return PostPaymentsPixOASValidatorV5.class;
	}

	@Override
	protected Class<? extends Condition> getPaymentConsentValidator() {
		return GetPaymentsConsentOASValidatorV5.class;
	}

	@Override
	protected Class<? extends Condition> getPaymentValidator() {
		return GetPaymentsPixOASValidatorV5.class;
	}
}
