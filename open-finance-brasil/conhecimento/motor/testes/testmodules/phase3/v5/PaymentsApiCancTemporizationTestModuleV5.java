package net.openid.conformance.openbanking_brasil.testmodules.phase3.v5;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.AbstractPaymentsApiCancTemporizationTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.GetPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.GetPaymentsPixOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PatchPaymentsPixOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsPixOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.SetPaymentsDataToBeJsonArray;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.RemoveIbgeTownCodeFromPaymentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.AddImmediatePurposeToConsentRequest;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "payments_api_canc-temporization-conditional_test-module_v5",
	displayName = "Payments API v5 test module for checking the optional flow for temporization",
	summary = """
		This test module is optional and should be executed only by institutions that wish to test the different flows for a payment that will fall into a PDNG state, meaning it was halted for additional verification. The test will only be executed if the "Payment consent - Logged User CPF - Temporization" is provided on the test configuration.

		The test modules validates is a CANC state is reached when the payment is deleted while at PDNG status

		- Validates if the user has provided the field “Payment consent - Logged User CPF - Temporization”. If field is not provided the whole test scenario must be SKIPPED
		- Set the payload to be customer business if Payment consent - Business Entity CNPJ - Temporization was provided. If left blank, it should be customer personal
		- Creates consent request_body with valid email proxy specific for this test (cliente-a00002@pix.bcb.gov.br), localInstrument as DICT, Payment consent - Logged User CPF - Temporization” on the loggedUser identification field, Value as 12445,67, and IBGE Town Code as 1400704 (Uiramutã), Debtor account should not be sent
		- Call the POST Consents API
		- Expects 201 - Validate that the response_body is in line with the specifications
		- Redirects the user to authorize the created consent - Expect Successful Authorization
		- Calls the POST Payments Endpoint
		- Expects a 201 with status set as either PDNG or RCVD - Validate response_body
		- Poll the Get Payments endpoint
		- End Polling when payment response returns a PDNG status
		- Call the PATCH Payments Endpoint
		- Expect a 200 to be returned
		- Call the Get Payments endpoint
		- Expect 200 on Canceled State (CANC) - Confirm that cancellation.cancelledFrom:"INICIADORA" and cancellation.reason:"CANCELADO_PENDENCIA"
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
		"resource.paymentAmount",
		"conditionalResources.brazilCpfTemporization",
		"conditionalResources.brazilCnpjTemporization",
	}
)
public class PaymentsApiCancTemporizationTestModuleV5 extends AbstractPaymentsApiCancTemporizationTestModule {

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		callAndStopOnFailure(SetPaymentsDataToBeJsonArray.class);
		super.onConfigure(config, baseUrl);
		callAndStopOnFailure(AddImmediatePurposeToConsentRequest.class);
		callAndStopOnFailure(RemoveIbgeTownCodeFromPaymentRequest.class);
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
	protected Class<? extends Condition> patchPaymentValidator() {
		return PatchPaymentsPixOASValidatorV5.class;
	}
}
