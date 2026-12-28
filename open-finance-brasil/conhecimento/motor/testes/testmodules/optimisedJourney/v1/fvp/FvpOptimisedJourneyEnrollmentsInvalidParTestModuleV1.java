package net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.fvp;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.enrollments.OptimisedJourneyEnrollmentsInvalidParTestModuleV1;
import net.openid.conformance.openbanking_brasil.testmodules.support.CleanBrazilIds;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.createRequestBody.CreateEnrollmentsRequestBodyWithoutDebtorAccount;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.prepareTo.PrepareToPostEnrollments;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.SetAuthorisationFlowIntentToFido;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "fvp-optimised-journey_enrollments-invalid_par_test-module-v1",
	displayName = "fvp-optimised-journey_enrollments-invalid_par_test-module-v1",
	summary = """
		Ensure Optimised Journey fails when PAR endpoint is called without the scope for the linked enrollmentId.

		- Call POST /consents with permissions ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ", "RESOURCES_READ") sending journey.isLinked = true
		- Expect 201 — retrieve consentId
		- Call POST /enrollments sending journey.isLinked as True
		- Expect 201 — retrieve enrollmentId; status = AWAITING_RISK_SIGNALS
		- Call POST /risk-signals with appropriate payload
		- Expect 204 (no content)
		- Call GET /enrollments/{enrollmentId}
		- Expect 200 — status = AWAITING_ACCOUNT_HOLDER_VALIDATION
		- Call PAR endpoint including only consentId (omit enrollmentId)
		- Expect 201 — retrieve request_uri
		- Redirect the user using request_uri
		- Expect failure and an authorization code is not created
		- Call GET /consents
		- Expect 200 — ensure status = REJECTED, rejectedBy = ASPSP, reason = "INTERNAL_SECURITY_REASON"
		- Call GET /enrollments/{enrollmentId}
		- Expect 200 — ensure status = REJECTED, rejectionReason = REJEITADO_SEGURANCA_INTERNA, cancelledFrom = "DETENTORA"
		""",
	profile = OBBProfile.OBB_PROFILE_PROD_FVP,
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
		"resource.businessEntityIdentification"
	}
)
@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"resource.enrollmentsUrl",
	"resource.consentUrl",
	"resource.resourceUrl",
})
public class FvpOptimisedJourneyEnrollmentsInvalidParTestModuleV1 extends OptimisedJourneyEnrollmentsInvalidParTestModuleV1 {

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		callAndStopOnFailure(CleanBrazilIds.class, Condition.ConditionResult.FAILURE);
		callAndStopOnFailure(SetAuthorisationFlowIntentToFido.class);
		callAndStopOnFailure(CreateEnrollmentsRequestBodyWithoutDebtorAccount.class);
		callAndStopOnFailure(PrepareToPostEnrollments.class);
	}

}
