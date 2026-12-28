package net.openid.conformance.openbanking_brasil.testmodules.v3n.v3n3;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.ConsentExpiryDateTimeInThePast;
import net.openid.conformance.openbanking_brasil.testmodules.support.ConsentExpiryDateTimePoorlyFormed;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureConsentResponseCodeWas400;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureConsentResponseCodeWas422;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n3.PostConsentOASValidatorV3n3;
import net.openid.conformance.openbanking_brasil.testmodules.v3n.AbstractConsentApiNegativeTests;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "consents_api_negative_test-module_v3-3-1",
	displayName = "Runs various negative tests",
	summary = """
		Runs various negative tests

		- Creates a Consent with only RESOURCES_READ permissions V3-3
		- Expects failure with a 422 COMBINACAO_PERMISSOES_INCORRETA - Validate error message
		- Creates consent with only customers identification permission group ("CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ") or ("CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ")
		- Expects failure with a 422 COMBINACAO_PERMISSOES_INCORRETA - Validate error message
		- Creates consent with incomplete credit card permission group ("CREDIT_CARDS_ACCOUNTS_BILLS_READ","CREDIT_CARDS_ACCOUNTS_READ","RESOURCES_READ")
		- Expects failure with a 422 COMBINACAO_PERMISSOES_INCORRETA - Validate error message
		- Creates consent with incomplete account permission group 1 ("ACCOUNTS_READ")
		- Expects failure with a 422 COMBINACAO_PERMISSOES_INCORRETA - Validate error message
		- Creates consent with incomplete account permission group 2 ("ACCOUNTS_READ","RESOURCES_READ")
		- Expects failure with a 422 COMBINACAO_PERMISSOES_INCORRETA - Validate error message
		- Creates consent with incomplete Limits & Credit Operations Contract Data permissions group ("ACCOUNTS_OVERDRAFT_LIMITS_READ", "RESOURCES_READ", "LOANS_READ", "LOANS_WARRANTIES_READ", "LOANS_SCHEDULED_INSTALMENTS_READ", "LOANS_PAYMENTS_READ", "FINANCINGS_READ", "FINANCINGS_WARRANTIES_READ", "FINANCINGS_SCHEDULED_INSTALMENTS_READ", "FINANCINGS_PAYMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_WARRANTIES_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_SCHEDULED_INSTALMENTS_READ", "UNARRANGED_ACCOUNTS_OVERDRAFT_PAYMENTS_READ", "INVOICE_FINANCINGS_READ", "INVOICE_FINANCINGS_WARRANTIES_READ", "INVOICE_FINANCINGS_SCHEDULED_INSTALMENTS_READ", "INVOICE_FINANCINGS_PAYMENTS_READ", "RESOURCES_READ")
		- Expects failure with a 422 COMBINACAO_PERMISSOES_INCORRETA - Validate error message
		- Creates consent with non-existent permission group 2 ("BAD_PERMISSION")
		- Expects failure with a 400 Error
		- Creates consent api V3-3 request for DateTime in the past
		- Expects failure with a 422 - DATA_EXPIRACAO_INVALIDA Error
		- Creates consent api V3-3 request for DateTime poorly formed.
		- Expects failure with a 400 Error
		""",
	profile = OBBProfile.OBB_PROFILE,
	configurationFields = {
		"server.discoveryUrl",
		"client.client_id",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"directory.discoveryUrl",
		"resource.brazilCpf"
	}
)
@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"client.org_jwks", "resource.consentUrl"
})
public class ConsentApiNegativeTestsV3n3 extends AbstractConsentApiNegativeTests {
	@Override
	protected Class<? extends Condition> postConsentValidator() {
		return PostConsentOASValidatorV3n3.class;
	}

	@Override
	protected void validateBadExpirations() {
		validateBadExpiration(ConsentExpiryDateTimeInThePast.class, "DateTime in the past", EnsureConsentResponseCodeWas422.class, true);
		validateBadExpiration(ConsentExpiryDateTimePoorlyFormed.class, "DateTime poorly formed", EnsureConsentResponseCodeWas400.class, false);
	}
}
