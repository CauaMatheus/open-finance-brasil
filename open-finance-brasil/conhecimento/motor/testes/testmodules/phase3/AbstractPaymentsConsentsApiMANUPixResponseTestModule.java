package net.openid.conformance.openbanking_brasil.testmodules.phase3;


import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.RemoveProxyFromConsentConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.RemoveProxyFromPaymentConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.SelectMANUCodeLocalInstrument;
import net.openid.conformance.openbanking_brasil.testmodules.support.SelectMANUCodePixLocalInstrument;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "payments_api_manu-pix-response_test-module_v2",
	displayName = "Payments API test module for MANU local instrument pix response",
	summary = """
		Ensure response are valid when localInstrument is MANU

		- Calls POST Consents Endpoint with localInstrument as MANU, and no proxy or qrcode provided
		- Expects 201
		- Redirects the user to authorize the created consent
		- Call GET Consent
		- Expects 200 - Validate if status is "AUTHORISED"
		- Calls the POST Payments with localInstrument as MANU
		- Expects 201 - Validate response
		- Poll the Get Payments endpoint with the PaymentID Created while payment status is RCVD, ACCP or ACPD
		- Expectes Definitive  state (ACSC) - Validate Response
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
public abstract class AbstractPaymentsConsentsApiMANUPixResponseTestModule extends AbstractOBBrasilPaymentFunctionalTestModule {

	@Override
	protected  void configureDictInfo(){
		callAndStopOnFailure(SelectMANUCodeLocalInstrument.class);
		callAndStopOnFailure(SelectMANUCodePixLocalInstrument.class);
		callAndStopOnFailure(RemoveProxyFromConsentConfig.class);
		callAndStopOnFailure(RemoveProxyFromPaymentConfig.class);
	}
}
