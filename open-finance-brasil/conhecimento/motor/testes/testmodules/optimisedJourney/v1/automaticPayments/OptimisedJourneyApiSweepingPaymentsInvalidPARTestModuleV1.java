package net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.automaticPayments;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.abstractModule.AbstractOptimisedJourneyApiSweepingPaymentsUnhappyPath;
import net.openid.conformance.openbanking_brasil.testmodules.support.CreatePaymentConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.FAPIBrazilAddRecurringConsentIdToClientScope;
import net.openid.conformance.openbanking_brasil.testmodules.support.optimisedJourney.AddJourneyObjectToConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.OpenBankingBrazilAutomaticPaymentsPreAuthorizationSteps;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "optimised-journey_sweeping_invalid-par_test-module-v1",
	displayName = "optimised-journey_sweeping_invalid-par_test-module-v1",
	summary = """
		Ensure Optimised Journey fails when PAR endpoint is called without the scope for the linked recurringConsentId.

		- Call POST /consents with permissions ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", "RESOURCES_READ") sending journey.isLinked = true
		- Expect 201 — retrieve consentId
		- Call POST /recurring-consents sending journey.isLinked as True
		- Expect 201 — retrieve recurringConsentId
		- Call the GET recurring-consents endpoint
		- Expect 200 — Ensure status as AWAITING_AUTHORISATION
		- Call PAR endpoint including only consentId omitting recurringConsentId
		- Expect 201 — retrieve request_uri
		- Redirect the user using request_uri
		- Expect failure and an authorization code is not created
		- Call GET /consents
		- Expect 200 — ensure status = REJECTED, rejectedBy = ASPSP, reason = "INTERNAL_SECURITY_REASON"
		- Call GET /recurring-consents/{recurringConsentId}
		- Expect 200 — ensure status = REJECTED, rejectedBy = DETENTORA, reason = "FLUXO_NAO_SUPORTADO_PRODUTO"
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
		"resource.creditorName"
	}
)

public class OptimisedJourneyApiSweepingPaymentsInvalidPARTestModuleV1 extends AbstractOptimisedJourneyApiSweepingPaymentsUnhappyPath {

	@Override
	protected ConditionSequence createOBBPaymentsPreAuthSteps() {
		return new OpenBankingBrazilAutomaticPaymentsPreAuthorizationSteps(addTokenEndpointClientAuthentication, false)
			.insertAfter(CreatePaymentConsentRequest.class, condition(AddJourneyObjectToConsentRequest.class))
			.skip(FAPIBrazilAddRecurringConsentIdToClientScope.class, "Not required for this test");
	}
}
