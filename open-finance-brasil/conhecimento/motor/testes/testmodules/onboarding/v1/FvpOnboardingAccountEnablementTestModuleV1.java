package net.openid.conformance.openbanking_brasil.testmodules.onboarding.v1;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.onboarding.AbstractOnboardingAccountEnablementTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.AbstractGetXFromAuthServer;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetPaymentConsentsV5Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.v3.GetConsentV3Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n3.GetConsentOASValidatorV3n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n3.PostConsentOASValidatorV3n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.GetPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsConsentOASValidatorV5;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "fvp_onboarding_account-enablement_test-module_v1",
	displayName = "fvp_onboarding_account-enablement_test-module_v1",
	summary = """
		Validate that the tested account is enabled, on the customer data flow or, when that API is absent, on the payment initiation flow

		- Obtain the consents and the payments-consents endpoints for the server from the directory using the directory participants API
		- Expect a failure when neither of the two endpoints is registered
		- Call the POST Consents V3 Endpoint with all existing permissions choosing either personal or business, depending if a CPF or CNPJ was provided, and do not send the expirationDateTime
		- Expect 201 - Validate Response
		- Call the GET Consent V3 Endpoint
		- Expect 200 - Validate Response and check status is AWAITING_AUTHORISATION, and that expirationDateTime is not present in the response
		- Redirect the user to authorize the consent
		- Call the GET Consent V3 Endpoint
		- Expect 200 - Validate Response and check status is AUTHORISED
		- Delete the created consent
		- If the consent creation was skipped:
		  - Call the POST Payments Consents V5 Endpoint with the provided CPF and, if provided, CNPJ, and with no debtor account information
		  - Expect 201 - Validate Response and check status is AWAITING_AUTHORISATION
		  - Redirect the user to authorize the consent
		  - Call the GET Payments Consents V5 Endpoint
		  - Expect 200 - Validate Response, check status is AUTHORISED and report the debtorAccount returned
		  - A payment won't be concluded, leaving the AUTHORISED consent to be expired
		""",
	profile = OBBProfile.OBB_PROFILE,
	configurationFields = {
		"server.authorisationServerId",
		"client.client_id",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"directory.discoveryUrl",
		"resource.brazilCpf",
		"resource.brazilCnpj",
		"conditionalResources.creditorAccountIspb",
		"conditionalResources.creditorAccountIssuer",
		"conditionalResources.creditorAccountNumber",
		"conditionalResources.creditorAccountAccountType",
		"conditionalResources.creditorName",
		"conditionalResources.creditorCpfCnpj"
	}
)
@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"client.org_jwks", "resource.consentUrl"
})
public class FvpOnboardingAccountEnablementTestModuleV1 extends AbstractOnboardingAccountEnablementTestModule {

	@Override
	protected Class<? extends AbstractGetXFromAuthServer> getConsentsEndpoint() {
		return GetConsentV3Endpoint.class;
	}

	@Override
	protected Class<? extends AbstractGetXFromAuthServer> getPaymentConsentsEndpoint() {
		return GetPaymentConsentsV5Endpoint.class;
	}

	@Override
	protected Class<? extends Condition> getPostCustomerDataConsentValidator() {
		return PostConsentOASValidatorV3n3.class;
	}

	@Override
	protected Class<? extends Condition> getConsentValidator() {
		return GetConsentOASValidatorV3n3.class;
	}

	@Override
	protected Class<? extends Condition> getPostPaymentConsentValidator() {
		return PostPaymentsConsentOASValidatorV5.class;
	}

	@Override
	protected Class<? extends Condition> getPaymentConsentValidator() {
		return GetPaymentsConsentOASValidatorV5.class;
	}
}
