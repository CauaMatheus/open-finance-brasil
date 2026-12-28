package net.openid.conformance.openbanking_brasil.testmodules.enrollments.fvp.v2n3;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3.EnrollmentsApiAutomaticPaymentsLimitTestModuleV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.CleanBrazilIds;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.SetPaymentsAndRecurringPaymentsScopeOnTokenEndpointRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.SetRecurringPaymentsScopeOnTokenEndpointRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetAutomaticPaymentPixRecurringV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetAutomaticPaymentRecurringConsentV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetEnrollmentsV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.createRequestBody.CreateEnrollmentsRequestBodyWithoutDebtorAccount;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.prepareTo.PrepareToPostEnrollments;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.SetAuthorisationFlowIntentToFido;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.SetPaymentsDataToBeJsonArray;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.RenewClientCredentialsAccessTokenSteps;
import net.openid.conformance.openbanking_brasil.testmodules.support.yacs.AddContractDebtorProdValuesToConfig;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "fvp-enrollments_api_automatic-payments_enrollment-limits_v2-3",
	displayName = "fvp-enrollments_api_automatic-payments_enrollment-limits_v2-3",
	summary = """
		Ensure that an Automatic Pix recurring payment can be executed if it is above the enrollment limits, provided it respects consent limits

		This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

		- GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
		- Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
		- Call the GET /enrollments/{enrollment_id} endpoint
		- Expect a 200 response - Validate the response and check if the status is "AUTHORISED", and retrieve transactionLimit
		- Call the POST /recurring-consents endpoint sending product as "AUTOMATIC_PIX", referenceStartDate as D+1, interval as "SEMANAL", automatic.fixedAmount as enrollment transactionLimit + 1.00 BRL and firstPayment.amount as enrollment transactionLimit, firstPayment.date as D+0
		- Expect a 201 response
		- Call the POST /sign-options
		- Expect a 201 response
		- Call the POST /recurring-consents/authorise
		- Expect a 204 response
		- Call the POST /recurring-payments endpoint sending payment.amount as enrollment transactionLimit, date as D+0
		- Expect a 201 response - Validate response
		- Poll the GET /recurring-payments/{recurringPaymentId} endpoint while status is "RCVD", "ACCP" or "ACPD"
		- Call the GET /recurring-payments/{recurringPaymentId} endpoint
		- Expect a 200 response - Validate response: status as "ACSC"
		- Call the POST Token endpoint with the client_credentials grant to renew the token used by GET /recurring-payments/{recurringPaymentId}
		- Call the POST /recurring-payments endpoint sending payment.amount as enrollment transactionLimit + 1.00 BRL, date as D+2
		- Expect a 201 response
		- Poll the GET /recurring-payments/{recurringPaymentId} endpoint while status is "RCVD", "ACCP" or "ACPD"
		- Call the GET /recurring-payments/{recurringPaymentId} endpoint
		- Expect a 200 response - Validate status as "SCHD"
		- Call the POST Token endpoint with the client_credentials grant to renew the token used by PATCH /recurring-consents/{recurringConsentId}
		- Call the PATCH /recurring-consents/{recurringConsentId} endpoint to revoke it
		- Expect a 200 response
		- Call the POST Token endpoint with the client_credentials grant to renew the token used by PATCH Enrollments
		- Call the PATCH Enrollments {EnrollmentID}
		- Expect 204
		""",
	profile = OBBProfile.OBB_PROFILE,
	configurationFields = {
		"server.authorisationServerId",
		"client.client_id",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"resource.enrollmentsUrl",
		"resource.consentUrl",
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
	"resource.enrollmentsUrl",
	"resource.consentUrl",
	"resource.resourceUrl",
})
public class FvpEnrollmentsApiAutomaticPaymentsLimitTestModuleV2n3 extends EnrollmentsApiAutomaticPaymentsLimitTestModuleV2n3 {

	@Override
	protected void configureClient() {
		super.configureClient();
		callAndStopOnFailure(AddContractDebtorProdValuesToConfig.class);
	}

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		callAndStopOnFailure(CleanBrazilIds.class, Condition.ConditionResult.FAILURE);
		callAndStopOnFailure(SetPaymentsDataToBeJsonArray.class);
		callAndStopOnFailure(SetAuthorisationFlowIntentToFido.class);
		callAndStopOnFailure(CreateEnrollmentsRequestBodyWithoutDebtorAccount.class);
		callAndStopOnFailure(PrepareToPostEnrollments.class);
	}

	@Override
	protected ConditionSequence getConsentAndResourceEndpointSequence() {
		return sequenceOf(condition(GetAutomaticPaymentRecurringConsentV2Endpoint.class), condition(GetAutomaticPaymentPixRecurringV2Endpoint.class), condition(GetEnrollmentsV2Endpoint.class));
	}

	@Override
	public void cleanup() {
		runIndependentCleanupSteps(this::renewRecurringConsentCleanupToken, this::cleanupRecurringConsent,
			this::renewEnrollmentCleanupToken, this::cleanupEnrollment);
	}

	protected void renewRecurringConsentCleanupToken() {
		if (env.getString("consent_id") == null) {
			return;
		}
		call(new RenewClientCredentialsAccessTokenSteps(addTokenEndpointClientAuthentication,
			SetRecurringPaymentsScopeOnTokenEndpointRequest.class, "old_access_token"));
	}

	protected void renewEnrollmentCleanupToken() {
		if (env.getString("enrollment_id") == null) {
			return;
		}
		call(new RenewClientCredentialsAccessTokenSteps(addTokenEndpointClientAuthentication,
			SetPaymentsAndRecurringPaymentsScopeOnTokenEndpointRequest.class, "enrollments_token"));
	}

	@Override
	protected void executeFurtherSteps() {
		call(new RenewClientCredentialsAccessTokenSteps(addTokenEndpointClientAuthentication,
			SetRecurringPaymentsScopeOnTokenEndpointRequest.class, "old_access_token"));
		super.executeFurtherSteps();
	}

}
