package net.openid.conformance.openbanking_brasil.testmodules.phase3.v5;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.AddFAPIAuthDateToResourceEndpointRequest;
import net.openid.conformance.condition.client.AddFAPIInteractionIdToResourceEndpointRequest;
import net.openid.conformance.condition.client.CreateEmptyResourceEndpointRequestHeaders;
import net.openid.conformance.condition.client.CreateRandomFAPIInteractionId;
import net.openid.conformance.condition.client.EnsureMatchingFAPIInteractionId;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.AbstractPaymentsApiRecurringPaymentsCustomCoreTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddJWTAcceptHeader;
import net.openid.conformance.openbanking_brasil.testmodules.support.ExpectJWTResponse;
import net.openid.conformance.openbanking_brasil.testmodules.support.FAPIBrazilCallPaymentConsentEndpointWithBearerTokenAnyMethod;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.validateVersionHeader.ValidateVersionHeader5d0d0;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureConsentResponseCodeWas200;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.GetConsentsPaymentsOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.GetPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.GetPaymentsPixOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsPixOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.AddMapFromPaymentIdToEndToEndId;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.ExtractPaymentIdFromLastPayment;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.schedulePayment.AbstractSchedulePayment;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.AddAdditionalInformationToSchedule;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.AddStartAndEndDateQueryParams;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.EnsureAllPaymentsAreScheduled;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.PrepareToFetchConsentsPixPayments;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.RemoveIbgeTownCodeFromPaymentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.AddRecurrentScheduledPurposeToConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.schedulePayment.CustomSchedulePaymentsWithStandardPayloadV5;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "payments_api_recurring-payments-custom-core_test-module_v5",
	displayName = "payments_api_recurring-payments-custom-core_test-module_v5",
	summary = """
		Ensure that consent for custom recurring payments can be carried out and that the payment is successfully scheduled

		- Call the POST Consents endpoints with the schedule.custom.dates field set as D+1, D+7, D+32, D+129 and D+500
		- Expects 201 - Validate response and ensure presence of the x-v header with version 5.0.0
		- Redirects the user to authorize the created consent
		- Call GET Consent
		- Expects 200 - Validate if status is “AUTHORISED” and validate response
		- Calls the POST Payments Endpoint with the 5 Payments, using the appropriate endToEndId for each of them
		- Expects 201 - Validate Response
		- Poll the Get Payments endpoint for each PaymentID Created while payment status is RCVD, PDNG or ACCP
		- Call GET /pix/payments/{paymentId}
		- Expect Payment Scheduled (SCHD) - Validate Response
		- Call GET /consents/{consentId}/pix/payments
		- Expect Payment Scheduled in all of them (SCHD) - Validate Response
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
public class PaymentsApiRecurringPaymentsCustomCoreTestModuleV5 extends AbstractPaymentsApiRecurringPaymentsCustomCoreTestModule {

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		super.onConfigure(config, baseUrl);
		callAndStopOnFailure(AddRecurrentScheduledPurposeToConsentRequest.class);
		callAndStopOnFailure(AddAdditionalInformationToSchedule.class);
		callAndStopOnFailure(RemoveIbgeTownCodeFromPaymentRequest.class);
	}

	@Override
	protected AbstractSchedulePayment schedulingCondition() {
		return new CustomSchedulePaymentsWithStandardPayloadV5();
	}

	@Override
	protected void validateResponse() {
		callAndStopOnFailure(ExtractPaymentIdFromLastPayment.class);
		extractNPaymentIds();
		callAndStopOnFailure(AddMapFromPaymentIdToEndToEndId.class);
		call(postPaymentValidationSequence());
		runRepeatSequence();
		validateFinalState();
		runInBlock("Validate that all the remaining payments are SCHD", this::validateAllPayments);
	}

	@Override
	protected void validatePostConsentResponse() {
		super.validatePostConsentResponse();
		callAndContinueOnFailure(ValidateVersionHeader5d0d0.class, Condition.ConditionResult.FAILURE);
	}

	protected ConditionSequence getPaymentsValidationSequence() {
		return sequenceOf(
			condition(PrepareToFetchConsentsPixPayments.class),
			exec().putInteger("start_date_days", 1),
			exec().putInteger("end_date_days", 5),
			condition(AddStartAndEndDateQueryParams.class),
			condition(CreateEmptyResourceEndpointRequestHeaders.class),
			condition(CreateRandomFAPIInteractionId.class),
			condition(AddFAPIInteractionIdToResourceEndpointRequest.class),
			condition(AddFAPIAuthDateToResourceEndpointRequest.class),
			condition(AddJWTAcceptHeader.class),
			condition(ExpectJWTResponse.class),
			condition(FAPIBrazilCallPaymentConsentEndpointWithBearerTokenAnyMethod.class),
			condition(EnsureConsentResponseCodeWas200.class).onFail(Condition.ConditionResult.FAILURE).dontStopOnFailure(),
			condition(getConsentsPaymentsValidator()).onFail(Condition.ConditionResult.FAILURE).dontStopOnFailure(),
			condition(EnsureAllPaymentsAreScheduled.class).onFail(Condition.ConditionResult.FAILURE).dontStopOnFailure(),
			condition(EnsureMatchingFAPIInteractionId.class).onFail(Condition.ConditionResult.FAILURE).dontStopOnFailure()
		);
	}

	@Override
	protected void validateAllPayments() {
		pollRemainingPayments();
		call(getPaymentsValidationSequence());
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

	protected Class<? extends Condition> getConsentsPaymentsValidator() {
		return GetConsentsPaymentsOASValidatorV5.class;
	}
}
