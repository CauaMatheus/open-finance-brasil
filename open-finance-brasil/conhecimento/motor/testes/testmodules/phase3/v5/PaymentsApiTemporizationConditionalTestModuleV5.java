package net.openid.conformance.openbanking_brasil.testmodules.phase3.v5;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.AbstractPaymentsApiTemporizationConditionalTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.GetPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.GetPaymentsPixOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsPixOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.SetPaymentsDataToBeJsonArray;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.RemoveIbgeTownCodeFromPaymentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.AddImmediatePurposeToConsentRequest;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "payments_api_temporization-conditional_test-module_v5",
	displayName = "Payments API v5 test module for checking the optional flow for temporization",
	summary = """
		This test module is optional and should be executed only by institutions that wish to test the different flows for a payment that will fall into a PDNG state, meaning it was halted for additional verification. The test will only be executed if the "Payment consent - Logged User CPF - Temporization Test" is provided on the test configuration.

		The test modules validate if the payment will reach a final state is reached after a PDNG status

		This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

		- Validates if the user has provided the field “Payment consent - Logged User CPF - Temporization”. If field is not provided the whole test scenario must be SKIPPED
		- Set the payload to be customer business if Payment consent - Business Entity CNPJ - Temporization was provided. If left blank, it should be customer personal
		- Creates consent request_body with valid email proxy specific for this test (cliente-a00002@pix.bcb.gov.br), localInstrument as DICT, Payment consent - Logged User CPF - Temporization” on the loggedUser identification field, Value as 12345.00, and IBGE Town Code as 1400704 (Uiramutã), Debtor account should not be sent
		- Call the POST Consents API
		- Expects 201 - Validate that the response_body is in line with the specifications
		- Redirects the user to authorize the created consent - Expect Successful Authorization
		- Calls the POST Payments Endpoint
		- Expects a 201 with status set as either PDNG or RCVD - Validate response_body
		- Poll the Get Payments endpoint - End Polling when payment response returns a PDNG status
		- Poll the Get Payments endpoint with the PaymentID Created while payment status is PDNG - Wait for user to provide approval
		- Expect 200 with either:
		- Rejected State (RJCT) - Confirm that rejectionReason equal to NAO_INFORMADO is returned
		- Accepted State (ACSC)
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
public class PaymentsApiTemporizationConditionalTestModuleV5 extends AbstractPaymentsApiTemporizationConditionalTestModule {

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
}
