package net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.extensions.scheduling.EnumScheduleGroup;
import net.openid.conformance.extensions.scheduling.ScheduleTestModule;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.abstractModule.AbstractEnrollmentsApiAutomaticPixSchedulingTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetAutomaticPaymentPixRecurringV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetAutomaticPaymentRecurringConsentV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetEnrollmentsV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.ExtractAndCopyDebtorFromEnrollmentResponse;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.enrollments.v2n3.GetEnrollmentsOASValidatorV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.enrollments.v2n3.PostEnrollmentsOASValidatorV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.enrollments.v2n3.PostFidoRegistrationOptionsOASValidatorV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.enrollments.v2n3.PostFidoSignOptionsOASValidatorV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentConsentStatus.EnsurePaymentConsentStatusWasAwaitingAuthorisation;
import net.openid.conformance.openbanking_brasil.testmodules.support.schedules.Schedule3Days;
import net.openid.conformance.openbanking_brasil.testmodules.support.yacs.AddContractDebtorProdValuesToConfig;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "enrollments_api_automatic-payments_automatic-pix-scheduling_1-2_test-module_v2-3",
	displayName = "enrollments_api_automatic-payments_automatic-pix-scheduling_1-2_test-module_v2-3",
	summary = """
		Ensure a recurring-payment is scheduled through No Redirect Journey and store information necessary for the verification test.

		This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if the creditor account has the same ISPB as the debtor account of the authorised consent, the test fails before creating the payment.

		- GET an SSA from the Directory and ensure the field software_origin_uris, and extract the first uri from the array
		- Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1) and permissions as ["RECURRING_PAYMENTS_INITIATE"]
		- Call the GET enrollments endpoint
		- Expect a 200 response - Validate the response and check if the status is "AUTHORISED"
		- Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as D+1, expirationDateTime as D+180, interval as SEMANAL, isRetryAccepted as FALSE, and not sending firstPayment information
		- Expect 201 - Ensure status is AWAITING_AUTHORISATION
		- Call the POST sign-options endpoint with the recurringConsentId created
		- Expect 201 - Validate response and extract challenge
		- Call the POST Token endpoint with the refresh_token grant; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
		- Call POST recurring-consents authorise with valid payload, signing the challenge with the compliant private key
		- Expect 204
		- Call the GET recurring-consents endpoint
		- Expect 200 - Ensure status is AUTHORISED
		- Ensure the creditor account ISPB is different from the debtor account ISPB of the authorised consent
		- Call the POST recurring-payments endpoint with amount as 1.00 BRL, and date as D+2
		- Expect 201
		- Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
		- Call the GET recurring-payments {recurringPaymentId}
		- Expect 200 - Ensure status is SCHD
		- Schedule enrollments_api_automatic-payments_automatic-pix-scheduling_2-2_test-module_v2-3 for this Auth Server ID, for D+3 at 9PM BRT, saving the consentID, paymentID, enrollmentID and refresh_token used
		""",
	profile = OBBProfile.OBB_PROFILE,
	configurationFields = {
		"server.authorisationServerId",
		"client.client_id",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"resource.loggedUserIdentification",
		"resource.businessEntityIdentification",
		"resource.creditorCpfCnpj",
		"resource.contractDebtorName",
		"resource.contractDebtorIdentification",
		"resource.creditorName",
		"resource.creditorAccountIspb",
		"resource.creditorAccountIssuer",
		"resource.creditorAccountNumber",
		"resource.creditorAccountAccountType"
	}
)
@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"resource.contractDebtorName",
	"resource.contractDebtorIdentification",
})
@ScheduleTestModule(
	targetTestModule = EnrollmentsApiAutomaticPixScheduling22TestModuleV2n3.class,
	scheduleGroup = EnumScheduleGroup.ENROLLMENTS_API_AUTOMATIC_PIX_SCHEDULING
)
public class EnrollmentsApiAutomaticPixScheduling12TestModuleV2n3 extends AbstractEnrollmentsApiAutomaticPixSchedulingTestModule {

	@Override
	protected void configureClient() {
		super.configureClient();
		callAndStopOnFailure(AddContractDebtorProdValuesToConfig.class);
	}

	@Override
	protected void getEnrollmentsAfterFidoRegistration() {
		super.getEnrollmentsAfterFidoRegistration();
		callAndStopOnFailure(ExtractAndCopyDebtorFromEnrollmentResponse.class);
	}

	@Override
	protected void postAndValidateAutomaticPaymentsConsent() {
		super.postAndValidateAutomaticPaymentsConsent();
		callAndContinueOnFailure(EnsurePaymentConsentStatusWasAwaitingAuthorisation.class, Condition.ConditionResult.FAILURE);
	}

	@Override
	protected void schedulingSteps() {
		callAndContinueOnFailure(Schedule3Days.class, Condition.ConditionResult.FAILURE);
	}

	@Override
	protected Class<? extends Condition> postFidoSignOptionsValidator() {
		return PostFidoSignOptionsOASValidatorV2n3.class;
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
		return sequenceOf(condition(GetAutomaticPaymentRecurringConsentV2Endpoint.class), condition(GetAutomaticPaymentPixRecurringV2Endpoint.class), condition(GetEnrollmentsV2Endpoint.class));
	}
}
