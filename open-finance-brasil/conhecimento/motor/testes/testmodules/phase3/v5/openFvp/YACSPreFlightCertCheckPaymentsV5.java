package net.openid.conformance.openbanking_brasil.testmodules.phase3.v5.openFvp;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.AbstractPreFlightCertCheckPayments;
import net.openid.conformance.openbanking_brasil.testmodules.support.StopIfWarning;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetPaymentConsentsV5Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetPaymentV5Endpoint;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "fvp-preflight-cert-check-payments-test-v5",
	displayName = "Pre-Flights test that ensures that tested server accepted a DCR request and all the required tested URIs are registered within the Directory",
	summary = """
		- Make sure the brazilCpf has been provided
		- Make sure a client_id has been generated on the DCR
		- Call the Tested Server Token endpoint with client_credentials grant - Make sure that server returns a 200
		- Call the Directory participants endpoint for either Sandbox or Production, depending on the used platform
		- Make sure The Provided Well-Known is registered within the Directory
		- Make sure that the server has registered an ApiFamilyType of value payments-consents with ApiVersion of value “5.0.0". Return the ApiEndpoint that ends with payments/v5/consents
		- Make sure that the server has registered an ApiFamilyType of value payments-pix with ApiVersion of value “5.0.0". Return the ApiEndpoint that ends with payments/v5/pix/payments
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
public class YACSPreFlightCertCheckPaymentsV5 extends AbstractPreFlightCertCheckPayments {

	@Override
	protected ConditionSequence getPaymentAndPaymentConsentEndpoints() {
		return sequenceOf(
			condition(GetPaymentConsentsV5Endpoint.class),
			condition(StopIfWarning.class),
			condition(GetPaymentV5Endpoint.class)
		);
	}
}
