package net.openid.conformance.openbanking_brasil.testmodules.phase3.v5;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.AbstractPaymentsXFapiTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.GetPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.GetPaymentsPixOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PatchPaymentsPixOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsPixOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddBrazilPixPaymentToTheResource;
import net.openid.conformance.openbanking_brasil.testmodules.support.PrepareToPostConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetProtectedResourceUrlToPaymentsEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.RemovePaymentConsentDate;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureScheduledPaymentDateIs.EnsureScheduledDateIsTomorrow;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.SetPaymentsDataToBeJsonArray;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.AddAdditionalInformationToSchedule;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.RemoveIbgeTownCodeFromPaymentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.AddImmediatePurposeToConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.AddSingleScheduledPurposeToConsentRequest;
import net.openid.conformance.testmodule.PublishTestModule;


@PublishTestModule(
	testName = "payments_api_x-fapi_test-module_v5",
	displayName = "Ensure x-fapi-interaction-id is being required at payments endpoints",
	summary = """
		Ensure x-fapi-interaction-id is being required at payments endpoints

		**1 - Validate the Behaviour on the POST/GET Payments-Consents Endpoints**

		- Call the POST Consents endpoint without the x-fapi-interaction-id
		- Expects 400 - Validate Error message, ensure a x-fapi-interaction-id is sent on the response
		- Call the POST Consents endpoint with the x-fapi-interaction-id, set date to be of a scheduled payment (D+1)
		- Expects 201 - Validate response, ensure x-fapi-interaction-id is the same one sent back
		- Call GET Consent without the x-fapi-interaction-id
		- Expects 400 - Validate Error message, ensure a x-fapi-interaction-id is sent on the response
		- Call GET Consent with the x-fapi-interaction-id
		- Expects 200 - Validate if status is "AWAITING_AUTHORISATION"
		- Redirect the user to authorize the Consent

		**2 - Validate the Behaviour on the POST/GET Pix-Payments Endpoints**

		- Call the POST Payments without the x-fapi-interaction-id
		- Expects 400 - Validate Error message, ensure a x-fapi-interaction-id is sent on the response
		- Call the POST Payments with the x-fapi-interaction-id
		- Expects 201 - Validate response, ensure x-fapi-interaction-id is the same one sent back
		- Call GET Payments without the x-fapi-interaction-id
		- Expects 400 - Validate Error message, ensure a x-fapi-interaction-id is sent on the response
		- Call GET Payments with the x-fapi-interaction-id
		- Expects 200 - Validate response, ensure x-fapi-interaction-id is the same one sent back

		**3 - Validate the Behaviour on the PATCH Pix-Payments Endpoints**

		- Call the PATCH Payments without the x-fapi-interaction-id
		- Expects 400 - Validate Error message, ensure a x-fapi-interaction-id is sent on the response
		- Call PATCH Payments with the x-fapi-interaction-id
		- Expects 200 - Validate response, ensure x-fapi-interaction-id is the same one sent back
		""" ,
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
public class PaymentsApiXFapiTestModuleV5 extends AbstractPaymentsXFapiTestModule {

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		callAndStopOnFailure(SetPaymentsDataToBeJsonArray.class);
		super.onConfigure(config, baseUrl);
		callAndStopOnFailure(AddImmediatePurposeToConsentRequest.class);
	}

	@Override
	protected void createScheduledPaymentConsent() {
		// Replicate parent logic but add V5 fields before performAuthorizationFlow
		callAndStopOnFailure(RemovePaymentConsentDate.class);
		callAndStopOnFailure(EnsureScheduledDateIsTomorrow.class);
		// Add V5 specific fields after schedule is created but before posting consent
		callAndStopOnFailure(AddAdditionalInformationToSchedule.class);
		callAndStopOnFailure(AddSingleScheduledPurposeToConsentRequest.class);
		callAndStopOnFailure(AddBrazilPixPaymentToTheResource.class);
		callAndStopOnFailure(RemoveIbgeTownCodeFromPaymentRequest.class);
		callAndStopOnFailure(PrepareToPostConsentRequest.class);
		callAndStopOnFailure(SetProtectedResourceUrlToPaymentsEndpoint.class);
		configureDictInfo();
		performAuthorizationFlow();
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

	@Override
	protected Class<? extends Condition> paymentConsentErrorValidator() {
		return PostPaymentsConsentOASValidatorV5.class;
	}

	@Override
	protected Class<? extends Condition> patchValidator() {
		return PatchPaymentsPixOASValidatorV5.class;
	}
}
