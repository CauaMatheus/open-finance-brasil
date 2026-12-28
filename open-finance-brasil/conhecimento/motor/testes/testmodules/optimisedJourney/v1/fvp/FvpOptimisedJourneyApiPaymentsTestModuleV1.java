package net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.fvp;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.OptimisedJourneyApiPaymentsTestModuleV1;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddBrazilPixPaymentToTheResource;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddPaymentConsentRequestBodyToConfigWithoutDebtorAndProxy;
import net.openid.conformance.openbanking_brasil.testmodules.support.CleanBrazilIds;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.setPaymentAmountTo.SetPaymentAmountTo1BRLOnConsent;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.AddImmediatePurposeToConsentRequest;

@PublishTestModule(
	testName = "fvp-optimised-journey_payments_test-module-v1",
	displayName = "fvp-optimised-journey_payments_test-module-v1",
	summary = """
		Ensure an optimised journey cannot be executed with payments API.

		- Creates a Consent with the complete set of the accounts permission group ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ"), and set journey.isLinked to true.
		- Expect 201 — Validate the response and retrieve consentId.
		- Call the POST payments consents endpoint
		- Expect 201
		- Call the GET payments consents endpoint
		- Expect 200 — Ensure status as AWAITING_AUTHORISATION
		- Call PAR endpoint including consentId and the payments consent ID
		- Expect 201 — Retrieve request_uri
		- Redirect the user to authorize the Consent using the provided request_uri
		- Expect failure and an authorization code is not created
		- Set the conformance Suite to sleep for 5 minutes
		- Call the GET payments consents endpoint
		- Expect 200 — Ensure status is REJECTED with reason set to "TEMPO_EXPIRADO_AUTORIZACAO".
		- Call the GET /consents endpoint.
		- Expect 200 — Ensure status is REJECTED with rejectedBy as 'ASPSP' and reason is set to "INTERNAL_SECURITY_REASON".
		""",
	profile = OBBProfile.OBB_PROFILE_PROD_FVP,
	configurationFields = {
		"server.authorisationServerId",
		"client.client_id",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"resource.consentUrl",
		"resource.loggedUserIdentification",
		"resource.businessEntityIdentification",
		"resource.creditorAccountIspb",
		"resource.creditorAccountIssuer",
		"resource.creditorAccountNumber",
		"resource.creditorAccountAccountType",
		"resource.creditorName",
		"resource.creditorCpfCnpj"
	}
)
@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"resource.consentUrl",
	"resource.resourceUrl",
})
public class FvpOptimisedJourneyApiPaymentsTestModuleV1 extends OptimisedJourneyApiPaymentsTestModuleV1 {

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		callAndStopOnFailure(CleanBrazilIds.class, Condition.ConditionResult.FAILURE);
		super.onConfigure(config, baseUrl);
	}

	@Override
	protected void addRecurringPaymentConsentRequestBodyToConfig() {
		callAndStopOnFailure(AddPaymentConsentRequestBodyToConfigWithoutDebtorAndProxy.class);
		callAndStopOnFailure(SetPaymentAmountTo1BRLOnConsent.class);
		callAndStopOnFailure(AddBrazilPixPaymentToTheResource.class);
		callAndStopOnFailure(AddImmediatePurposeToConsentRequest.class);
	}

}
