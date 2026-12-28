package net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.abstractModule.AbstractAutomaticPaymentsApiRejectedConsentTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetAutomaticPaymentRecurringConsentV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.GetRecurringConsentOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.PatchRecurringConsentOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.PostRecurringConsentOASValidatorV2n2;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "automatic-payments_api_rejected-consent_test-module_v2-2-1",
	displayName = "automatic-payments_api_rejected-consent_test-module_v2-2-1",
	summary = """
		Ensure a consent is REJECTED when the PATCH recurring-consentId endpoint is called before approval.

		- Call the POST recurring-consents endpoint with sweeping accounts fields
		- Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
		- Call the GET recurring-consents endpoint
		- Expect 200 - Validate Response and ensure status as AWAITING_AUTHORISATION
		- Call the PATCH {recurringConsentId} endpoint with status as REJECTED, rejectedBy is USUARIO, rejectedFrom is INICIADORA and reason.code is REJEITADO_USUARIO
		- Expect 200 - Validate Message
		- Call the GET recurring-consents endpoint
		- Expect 200 - Validate Response and ensure status as REJECTED, rejectedBy is USUARIO, rejectedFrom is INICIADORA and reason.code is REJEITADO_USUARIO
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
		"resource.creditorName"
	}
)
public class AutomaticPaymentsApiRejectedConsentTestModuleV2n2 extends AbstractAutomaticPaymentsApiRejectedConsentTestModule {

	@Override
	protected Class<? extends Condition> postPaymentConsentValidator() {
		return PostRecurringConsentOASValidatorV2n2.class;
	}

	@Override
	protected Class<? extends Condition> getPaymentConsentValidator() {
		return GetRecurringConsentOASValidatorV2n2.class;
	}

	@Override
	protected Class<? extends Condition> patchPaymentConsentValidator() {
		return PatchRecurringConsentOASValidatorV2n2.class;
	}

	@Override
	protected boolean isNewerVersion() {
		return true;
	}

	@Override
	protected ConditionSequence getConsentAndResourceEndpointSequence() {
		return sequenceOf(condition(GetAutomaticPaymentRecurringConsentV2Endpoint.class));
	}
}
