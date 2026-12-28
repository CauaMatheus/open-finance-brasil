package net.openid.conformance.openbanking_brasil.testmodules.v2.consents.simplifiedConsents.v3n;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.AbstractGetXFromAuthServer;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.v3.GetConsentV3Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n3.PostConsentOASValidatorV3n3;
import net.openid.conformance.openbanking_brasil.testmodules.v2.consents.simplifiedConsents.AbstractFvpConsentApiNegativeTests;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "fvp-consents_api_negative_test-module_v3-3-1",
	displayName = "Runs various negative tests",
	summary = """
		Runs various negative tests

		- Creates a Consent with only RESOURCES_READ permissions V3-3-1
		- Expects failure with a 422 COMBINACAO_PERMISSOES_INCORRETA - Validate error message
		- Creates consent with only customers identification permission group ("CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ") or ("CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ")
		- Expects failure with a 422 COMBINACAO_PERMISSOES_INCORRETA - Validate error message
		- Creates consent with incomplete credit card permission group ("CREDIT_CARDS_ACCOUNTS_BILLS_READ","CREDIT_CARDS_ACCOUNTS_READ","RESOURCES_READ")
		- Expects failure with a 422 COMBINACAO_PERMISSOES_INCORRETA - Validate error message
		- Creates consent with incomplete account permission group 1 ("ACCOUNTS_READ")
		- Expects failure with a 422 COMBINACAO_PERMISSOES_INCORRETA - Validate error message
		- Creates consent with incomplete account permission group 2 ("ACCOUNTS_READ","RESOURCES_READ")
		- Expects failure with a 422 COMBINACAO_PERMISSOES_INCORRETA - Validate error message
		- Creates consent with incomplete Limits & Credit Operations Contract Data permissions group ("RESOURCES_READ", "LOANS_READ", "LOANS_WARRANTIES_READ", "LOANS_SCHEDULED_INSTALMENTS_READ", "LOANS_PAYMENTS_READ", "FINANCINGS_READ", "FINANCINGS_WARRANTIES_READ", "FINANCINGS_SCHEDULED_INSTALMENTS_READ", "FINANCINGS_PAYMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_WARRANTIES_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_SCHEDULED_INSTALMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_PAYMENTS_READ", "INVOICE_FINANCINGS_READ", "INVOICE_FINANCINGS_WARRANTIES_READ", "INVOICE_FINANCINGS_SCHEDULED_INSTALMENTS_READ", "INVOICE_FINANCINGS_PAYMENTS_READ", "RESOURCES_READ")
		- Expects failure with a 422 COMBINACAO_PERMISSOES_INCORRETA - Validate error message
		- Creates consent with non-existent permission group 2 ("BAD_PERMISSION")
		- Expects failure with a 400 Error
		- Creates consent api V3-3-1 request for DateTime in the past
		- Expects failure with a 422 - DATA_EXPIRACAO_INVALIDA Error
		- Creates consent api V3-3-1 request for DateTime poorly formed.
		- Expects failure with a 400 Error
		""",
	profile = OBBProfile.OBB_PROFILE,
	configurationFields = {
		"server.authorisationServerId",
		"client.client_id",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"directory.discoveryUrl"
	}
)
public class FvpConsentApiNegativeTestsV3n extends AbstractFvpConsentApiNegativeTests {

	@Override
	protected Class<? extends Condition> postConsentValidator() {
		return PostConsentOASValidatorV3n3.class;
	}

	@Override
	protected Class<? extends AbstractGetXFromAuthServer> getConsentEndpoint() {
		return GetConsentV3Endpoint.class;
	}
}
