package net.openid.conformance.openbanking_brasil.testmodules.v2.payments;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.client.ExtractMTLSCertificatesFromConfiguration;
import net.openid.conformance.condition.client.GetDynamicServerConfiguration;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.AbstractBlockLoggingTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.ValidateCaChainReturnedSequence;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.FAPIAuthRequestMethod;
import net.openid.conformance.variant.FAPIResponseMode;
import net.openid.conformance.variant.VariantNotApplicable;
import net.openid.conformance.variant.VariantParameters;

@PublishTestModule(
	testName = "fvp-payments-consents-server-certificate-v2",
	displayName = "Payments Consents Server Certificate - FVP",
	summary = """
		This test aims to confirm if the Certificate Used on the Server Endpoints is aligned with the Brazil Certificate Standards

		- Obtain all the base mTLS functional URI endpoints set in the major phase 2 and 3 tests, from the server retrieved from the Directory using the Directory participants API and the provided discoveryUrl.
		- At Most 12 Functional Endpoints are to be obtained : consents/v[0-9]/consents, accounts/v[0-9]/accounts, loans/v[0-9]/contracts, credit-cards-accounts/v[0-9]/accounts, customers/v[0-9]/personal/identifications, customers/v[0-9]/business/identifications, financings/v[0-9]/contracts, invoice-financings/v[0-9]/contracts, resources/v[0-9]/resources, unarranged-accounts-overdraft/v[0-9]/contracts, payments/v[0-9]/pix/payments
		- Extract the Token Endpoint Server Certificate - Validate the certificate chain follows the RFC5246 - 7.4.2 clause. Validate that the leaf certificate sent is issued from one of the Accepted OPF CAs
		- Extract the Registration Endpoint Server Certificate - Validate the certificate chain follows the RFC5246 - 7.4.2 clause. Validate that the leaf certificate sent is issued from one of the Accepted OPF CAs
		- Extract, for all the registered functional endpoints, the Endpoint Server Certificate - Validate the certificate chain follows the RFC5246 - 7.4.2 clause. Validate that the leaf certificate sent is issued from one of the Accepted OPF CAs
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
@VariantNotApplicable(parameter = FAPI1FinalOPProfile.class, values = {"openbanking_uk", "plain_fapi", "consumerdataright_au"})
@VariantParameters({
	ClientAuthType.class,
	FAPI1FinalOPProfile.class,
	FAPIResponseMode.class,
	FAPIAuthRequestMethod.class
})
@VariantNotApplicable(parameter = ClientAuthType.class, values = {
	"none", "client_secret_basic", "client_secret_post", "client_secret_jwt"
})

public class PaymentsConsentsServerTestModule extends AbstractBlockLoggingTestModule {
	@Override
	public void configure(JsonObject config, String baseUrl, String externalUrlOverride, String baseMtlsUrl) {
		env.putObject("config", config);
		callAndStopOnFailure(GetDynamicServerConfiguration.class);
		callAndStopOnFailure(ExtractMTLSCertificatesFromConfiguration.class);
		setStatus(Status.CONFIGURED);
	}

	@Override
	public void start() {
		setStatus(Status.RUNNING);
		ConditionSequence caSequence = new ValidateCaChainReturnedSequence();
		call(caSequence);
		fireTestFinished();
	}

	@Override
	protected void logFinalEnv(){

	}
}
