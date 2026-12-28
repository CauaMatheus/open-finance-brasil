package net.openid.conformance.openbanking_brasil.testmodules.enrollments.fvp.openFvp.v2n3;

import com.google.gson.JsonObject;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.AbstractPreFlightCertCheckPayments;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetEnrollmentsV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetPaymentConsentsV5Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetPaymentV5Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.ValidateWellKnownUriSteps;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "fvp-enrollments_api_pre-flight_open_test-module_v2-3",
	displayName = "Pre-Flights test that ensures that tested server accepted a DCR request and all the required tested URIs are registered within the Directory",
	summary = """
		Call the Tested Server Token endpoint with client_credentials grant - Make sure that server returns a 200 Call the Directory participants endpoint for either Sandbox or Production, depending on the platform used Make sure the provided Well-Known is registered within the Directory Make sure that the server has registered an ApiFamilyType of value enrollments. Return the ApiEndpoint that ends with enrollments/v2/enrollments Make sure that the server has registered an ApiFamilyType of value payments-consents with ApiVersion of value “5.0.0". Return the ApiEndpoint that ends with payments/v5/consents Make sure that the server has registered an ApiFamilyType of value payments-pix with ApiVersion of value “5.0.0". Return the ApiEndpoint that ends with payments/v5/pix/payments
		""",
	profile = OBBProfile.OBB_PROFILE_PROD_FVP,
	configurationFields = {
		"server.authorisationServerId",
		"client.client_id",
		"client.jwks",
		"directory.client_id",
		"resource.brazilCpf",
		"resource.brazilCnpj",
		"resource.consentUrl"
	}
)
public class FvpEnrollmentsApiPreFlightTestModuleV2n3 extends AbstractPreFlightCertCheckPayments {

	@Override
	protected ConditionSequence getPaymentAndPaymentConsentEndpoints() {
		return sequenceOf(
			condition(GetEnrollmentsV2Endpoint.class),
			condition(GetPaymentConsentsV5Endpoint.class),
			condition(GetPaymentV5Endpoint.class)
		);
	}

	@Override
	protected void preConfigure(JsonObject config, String baseUrl, String externalUrlOverride) {
		call(new ValidateWellKnownUriSteps());
	}
}
