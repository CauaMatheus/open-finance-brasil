package net.openid.conformance.openbanking_brasil.testmodules.phase3.v5;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.AbstractPaymentsApiUnmatchingLoggedUserTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.GetPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.SetPaymentsDataToBeJsonArray;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.RemoveIbgeTownCodeFromPaymentRequest;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "payments_api_unmatching-loggedUser_test-module_v5",
	displayName = "payments_api_unmatching-loggedUser_test-module_v5",
	summary = """
		Ensure the consent is REJECTED if the authorisation is performed by a LoggedUser that differs from the one provided in consent creation.

		For this test, the tester is expected to log in using information belonging to a different cpf during redirection.

		- Call the POST consents endpoint with loggedUser as the one informed in the config.
		- Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
		- Redirects the user to authorize the created consent - Expect Failure
		- Call the GET consents/{consentId} endpoint
		- Expect 200 - Validate Response and ensure status is REJECTED, ensure that rejectionReason.code is AUTENTICACAO_DIVERGENTE
		""",
	profile = OBBProfile.OBB_PROFILE,
	configurationFields = {
		"server.discoveryUrl",
		"client.client_id",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"resource.consentUrl"
	}
)
public class PaymentsApiUnmatchingLoggedUserTestModuleV5 extends AbstractPaymentsApiUnmatchingLoggedUserTestModule {

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		callAndStopOnFailure(SetPaymentsDataToBeJsonArray.class);
		super.onConfigure(config, baseUrl);
		callAndStopOnFailure(RemoveIbgeTownCodeFromPaymentRequest.class);
	}

	@Override
	protected Class<? extends Condition> postPaymentConsentValidator() {
		return PostPaymentsConsentOASValidatorV5.class;
	}

	@Override
	protected Class<? extends Condition> getPaymentConsentValidator() {
		return GetPaymentsConsentOASValidatorV5.class;
	}
}
