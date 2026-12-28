package net.openid.conformance.openbanking_brasil.testmodules.phase3.v5;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.AbstractFvpPaymentsConsentsApiNegativeTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.AbstractGetXFromAuthServer;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetPaymentConsentsV5Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsConsentOASValidatorV5;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "fvp-payments_api_consents_negative_test-module_v5",
	displayName = "Ensure an error status is sent on the POST Consents API in different inconsistent scenarios",
	summary = """
		Ensure an error status is sent on the POST Consents API in different inconsistent scenarios

		- Create a client by performing a DCR against the provided server - Expect Success
		1. 1. Ensure error when Payment Type is "BAD"
		- Calls POST Consents Endpoint with payment type as "BAD"
		- Expect 422 PARAMETRO_INVALIDO - validate error message
		2. 2. Ensure error when an invalid person type is sent
		- Calls POST Consents Endpoint with person type as "INVALID"
		- Expect 422 PARAMETRO_INVALIDO - Validate error message
		3. 3. Ensure error when invalid currency is sent
		- Calls POST Consents Endpoint with currency as "XXX"
		- Expect 422 PARAMETRO_INVALIDO - Validate error message
		4. 4. Ensure error when invalid date is sent
		- Calls POST Consents Endpoint with past date value
		- Expect 422 DATA_PAGAMENTO_INVALIDA - Validate error message
		5. 5. Ensure x-fapi-interaction-id is validated, and a valid one is sent back in the response
		- Calls POST consents Endpoint with the x-fapi-interaction-id as "123456"
		- Expect 400 or 422 PARAMETRO_INVALIDO - Validate Error message, ensure a valid x-fapi-interaction-id is sent in the response and it's a UUID as RFC4122
		- Delete the created client
		""",
	profile = OBBProfile.OBB_PROFILE,
	configurationFields = {
		"server.authorisationServerId",
		"client.client_id",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca"
	}
)
public class FvpPaymentsConsentsApiNegativeTestModuleV5 extends AbstractFvpPaymentsConsentsApiNegativeTestModule {

	@Override
	protected Class<? extends Condition> paymentConsentErrorValidator() {
		return PostPaymentsConsentOASValidatorV5.class;
	}

	@Override
	protected Class<? extends AbstractGetXFromAuthServer> getConsentEndpoint() {
		return GetPaymentConsentsV5Endpoint.class;
	}
}
