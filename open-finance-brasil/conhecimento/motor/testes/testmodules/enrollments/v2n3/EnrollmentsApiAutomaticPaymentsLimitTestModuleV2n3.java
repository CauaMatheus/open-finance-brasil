package net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.abstractModule.AbstractEnrollmentsApiAutomaticPaymentsAuthorisedTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createRecurringConfigurationObject.AbstractCreateRecurringConfigurationObject;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createRecurringConfigurationObject.automatic.CreateAutomaticRecurringConfigurationObjectSemanalWithEnrollmentTransactionLimitAmount;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.setAutomaticPaymentAmount.AbstractSetAutomaticPaymentAmount;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.setAutomaticPaymentAmount.SetAutomaticPaymentAmountTo1AboveTransactionLimit;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.setAutomaticPaymentAmount.SetAutomaticPaymentAmountToTransactionLimit;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.extractFromEnrollmentResponse.ExtractTransactionLimitFromEnrollmentResponse;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "enrollments_api_automatic-payments_enrollment-limits_v2-3",
	displayName = "enrollments_api_automatic-payments_enrollment-limits_v2-3",
	summary = """
		Ensure that an Automatic Pix recurring payment can be executed if it is above the enrollment limits, provided it respects consent limits

		This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

		- GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
		- Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
		- Call the GET /enrollments/{enrollment_id} endpoint
		- Expect a 200 response - Validate the response and check if the status is "AUTHORISED", and retrieve transactionLimit
		- Call the POST /recurring-consents endpoint sending product as "AUTOMATIC_PIX", referenceStartDate as D+1, interval as "SEMANAL", automatic.fixedAmount as enrollment transactionLimit + 1.00 BRL and firstPayment.amount as enrollment transactionLimit, firstPayment.date as D+0
		- Expects a 201 response
		- Call the POST /sign-options
		- Expect a 201 response
		- Call the POST /recurring-consents/authorise
		- Expect a 204 response
		- Call the POST /recurring-payments endpoint sending payment.amount as enrollment transactionLimit, date as D+0
		- Expect a 201 response - Validate response
		- Poll the GET /recurring-payments/{recurringPaymentId} endpoint while status is "RCVD", "ACCP" or "ACPD"
		- Call the GET /recurring-payments/{recurringPaymentId} endpoint
		- Expect a 200 response - Validate response: status as "ACSC"
		- Call the POST /recurring-payments endpoint sending payment.amount as enrollment transactionLimit + 1.00 BRL, date as D+2
		- Expect a 201 response
		- Poll the GET /recurring-payments/{recurringPaymentId} endpoint while status is "RCVD", "ACCP" or "ACPD"
		- Call the GET /recurring-payments/{recurringPaymentId} endpoint
		- Expect a 200 response - Validate status as "SCHD"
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
		"directory.discoveryUrl",
		"directory.apibase"
	}
)
public class EnrollmentsApiAutomaticPaymentsLimitTestModuleV2n3 extends AbstractEnrollmentsApiAutomaticPaymentsAuthorisedTestModuleV2n3 {

	@Override
	protected void onPostAuthorizationFlowComplete() {
		if (!isEnrollmentsFlowComplete) {
			isEnrollmentsFlowComplete = true;
			configPaymentsFlow();
			performPreAuthorizationSteps();
			executeTestSteps();
			onPostAuthorizationFlowComplete();
		} else {
			fireTestFinished();
		}
	}

	@Override
	protected void getEnrollmentsAfterFidoRegistration() {
		super.getEnrollmentsAfterFidoRegistration();
		callAndContinueOnFailure(ExtractTransactionLimitFromEnrollmentResponse.class, Condition.ConditionResult.FAILURE);
	}
	@Override
	protected AbstractCreateRecurringConfigurationObject consentBodyCondition() {
		return new CreateAutomaticRecurringConfigurationObjectSemanalWithEnrollmentTransactionLimitAmount();
	}

	@Override
	protected AbstractSetAutomaticPaymentAmount setAutomaticPaymentAmount() {
		return new SetAutomaticPaymentAmountToTransactionLimit();
	}

	@Override
	protected void configureSecondPaymentAmount() {
		callAndStopOnFailure(SetAutomaticPaymentAmountTo1AboveTransactionLimit.class);
	}
}
