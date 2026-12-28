package net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1;

import net.openid.conformance.condition.client.CallConsentEndpointWithBearerToken;
import net.openid.conformance.condition.client.FAPIBrazilAddExpirationToConsentRequest;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.abstractModule.AbstractOptimisedJourneyApiSweepingPaymentsUnhappyPath;
import net.openid.conformance.openbanking_brasil.testmodules.support.LoadConsentsAccessToken;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.AddRecurringPaymentConsentRequestBodyToConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.EnsureCreditorIdentificationIsCnpj;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createRecurringConfigurationObject.AbstractCreateRecurringConfigurationObject;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createRecurringConfigurationObject.automatic.CreateAutomaticRecurringConfigurationObjectAnual;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editConsentBody.EditRecurringPaymentsConsentBodyToAddDefinedCreditor;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.rejectedBy.EnsureRecurringPaymentsConsentsRejectedByDetentora;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.rejectionReason.EnsureRecurringPaymentsConsentsRejectionReasonWasFluxoNaoSuportadoProduto;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.consentRejectionValidation.EnsureConsentInternalSecurityRevoked;
import net.openid.conformance.openbanking_brasil.testmodules.support.optimisedJourney.AddExpirationPlus180DaysToConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.optimisedJourney.AddJourneyIsLinkedToConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentConsentStatus.EnsurePaymentConsentStatusWasRejected;
import net.openid.conformance.openbanking_brasil.testmodules.v2.payments.webhook.EnsureConsentStatusWasRejected;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "optimised-journey_automatic-pix_test-module-v1",
	displayName = "optimised-journey_automatic-pix_test-module-v1",
	summary = """
		Ensure an optimised journey cannot be executed with automatic pix payments API.

		- Create a Consent with the complete set of the accounts permission group ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ"), and set journey.isLinked to true.
		- Expect 201 — Validate the response and retrieve consentId.
		- Call the POST recurring-consents endpoint with automatic pix fields sending journey.isLinked as True
		- Expect 201
		- Call the GET recurring-consents endpoint
		- Expect 200 — Ensure status as AWAITING_AUTHORISATION
		- Call PAR endpoint including consentId and recurringConsentId
		- Expect 201 — Retrieve request_uri
		- Redirect the user to authorize the Consent using the provided request_uri
		- Expect failure and an authorization code is not created
		- Call the GET recurring-consents endpoint
		- Expect 200 — Ensure status is REJECTED with rejectedBy as ‘DETENTORA’ and  reason is set to "FLUXO_NAO_SUPORTADO_PRODUTO".
		- Call the GET /consents endpoint.
		- Expect 200 — Ensure status is REJECTED with rejectedBy as ‘ASPSP’ and  reason is set to "INTERNAL_SECURITY_REASON".
		""",
	profile = OBBProfile.OBB_PROFILE,
	configurationFields = {
		"server.discoveryUrl",
		"client.client_id",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"resource.loggedUserIdentification",
		"resource.businessEntityIdentification",
		"resource.debtorAccountIspb",
		"resource.debtorAccountIssuer",
		"resource.debtorAccountNumber",
		"resource.debtorAccountType",
		"resource.creditorAccountIspb",
		"resource.creditorAccountIssuer",
		"resource.creditorAccountNumber",
		"resource.creditorAccountAccountType",
		"resource.creditorName",
		"resource.contractDebtorName",
		"resource.contractDebtorIdentification",
		"resource.creditorCpfCnpj"
	}
)

public class OptimisedJourneyApiPixPaymentsTestModuleV1 extends AbstractOptimisedJourneyApiSweepingPaymentsUnhappyPath {

	@Override
	protected AbstractCreateRecurringConfigurationObject consentBodyCondition() {
		return new CreateAutomaticRecurringConfigurationObjectAnual();
	}

	@Override
	protected void addRecurringPaymentConsentRequestBodyToConfig() {
		callAndStopOnFailure(AddRecurringPaymentConsentRequestBodyToConfig.class);
		callAndStopOnFailure(EnsureCreditorIdentificationIsCnpj.class);
		callAndStopOnFailure(EditRecurringPaymentsConsentBodyToAddDefinedCreditor.class);
	}

	@Override
	protected ConditionSequence createOBBPreAuthSteps() {
		return super.createOBBPreauthSteps().replace(FAPIBrazilAddExpirationToConsentRequest.class,
			condition(AddExpirationPlus180DaysToConsentRequest.class))
			.insertBefore(CallConsentEndpointWithBearerToken.class,
				condition(AddJourneyIsLinkedToConsentRequest.class));
	}

	@Override
	protected void performPostAuthorizationFlow() {
		fetchConsentToCheckStatus("recurring-consents", "REJECTED", new EnsurePaymentConsentStatusWasRejected());
		callAndStopOnFailure(EnsureRecurringPaymentsConsentsRejectedByDetentora.class);
		callAndStopOnFailure(EnsureRecurringPaymentsConsentsRejectionReasonWasFluxoNaoSuportadoProduto.class);
		callAndStopOnFailure(LoadConsentsAccessToken.class);
		addResourceOrConsentUrlToResourceObj("consentUrl", env.getString("consents_url"));
		env.putString("consent_id",env.getString("data_consent_id"));
		fetchConsentToCheckStatus("consents", "REJECTED", new EnsureConsentStatusWasRejected());
		callAndStopOnFailure(EnsureConsentInternalSecurityRevoked.class);
		onPostAuthorizationFlowComplete();
	}
}
