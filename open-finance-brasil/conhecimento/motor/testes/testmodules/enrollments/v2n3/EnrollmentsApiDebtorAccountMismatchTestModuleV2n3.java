package net.openid.conformance.openbanking_brasil.testmodules.enrollments.v2n3;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.enrollments.abstractModule.AbstractEnrollmentsApiDebtorAccountMismatchTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createRecurringConfigurationObject.AbstractCreateRecurringConfigurationObject;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createRecurringConfigurationObject.automatic.CreateAutomaticRecurringConfigurationObjectSemanal;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetAutomaticPaymentPixRecurringV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetAutomaticPaymentRecurringConsentV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetEnrollmentsV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.enrollments.v2n3.GetEnrollmentsOASValidatorV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.enrollments.v2n3.PostEnrollmentsOASValidatorV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.enrollments.v2n3.PostFidoRegistrationOptionsOASValidatorV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.enrollments.v2n3.PostFidoSignOptionsOASValidatorV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.enrollments.v2n3.PostRecurringConsentsAuthoriseOASValidatorV2n3;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "enrollments_api_debit-account-mismatch_test-module_v2-3",
	displayName = "enrollments_api_debit-account-mismatch_test-module_v2-3",
	summary = """
		Ensure that an automatic Pix consent is rejected with error code CONTA_DEBITO_DIVERGENTE_CONSENTIMENTO_VINCULO when the debtor account provided in the consent differs from the one linked in the authorized enrollment.

		- GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
		- Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
		- Call the GET enrollments endpoint
		- Expect a 200 response - Validate the response and check if the status is "AUTHORISED"
		- Call POST recurring-consents with automatic pix fields, with referenceStartDate as D+1, interval as SEMANAL, a fixed Amount of 0.50 BRL, and sending firstPayment information with amount as 1 BRL, date as D+0, and providing a debtorAccount.number+1.
		- Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
		- Call the POST recurring-consents authorise endpoint with the enrollmentId linked, valid riskSignals, and FIDO assertion
		- Expect 422 - Validate the business error returned with code CONTA_DEBITO_DIVERGENTE_CONSENTIMENTO_VINCULO
		- Call the GET recurring-consents endpoint
		- Expect 200 - Validate Response and ensure status is REJECTED and the rejection.reason.code is CONTA_NAO_PERMITE_PAGAMENTO
		""",
	profile = OBBProfile.OBB_PROFILE,
	configurationFields = {
		"server.discoveryUrl",
		"client.client_id",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"resource.enrollmentsUrl",
		"resource.consentUrl",
		"resource.loggedUserIdentification",
		"resource.businessEntityIdentification",
		"resource.debtorAccountIspb",
		"resource.debtorAccountIssuer",
		"resource.debtorAccountNumber",
		"resource.debtorAccountType",
		"resource.creditorCpfCnpj",
		"directory.discoveryUrl",
		"directory.apibase"
	}
)
public class EnrollmentsApiDebtorAccountMismatchTestModuleV2n3 extends AbstractEnrollmentsApiDebtorAccountMismatchTestModule {

	@Override
	protected Class<? extends Condition> postRecurringConsentsAuthoriseValidator() {
		return PostRecurringConsentsAuthoriseOASValidatorV2n3.class;
	}

	@Override
	protected boolean isNewerVersion() {
		return true;
	}

	@Override
	protected AbstractCreateRecurringConfigurationObject consentBodyCondition() {
		return new CreateAutomaticRecurringConfigurationObjectSemanal();
	}

	@Override
	protected Class<? extends Condition> postFidoSignOptionsValidator() {
		return PostFidoSignOptionsOASValidatorV2n3.class;
	}

	@Override
	protected Class<? extends Condition> postFidoRegistrationOptionsValidator() {
		return PostFidoRegistrationOptionsOASValidatorV2n3.class;
	}

	@Override
	protected Class<? extends Condition> postEnrollmentsValidator() {
		return PostEnrollmentsOASValidatorV2n3.class;
	}

	@Override
	protected Class<? extends Condition> getEnrollmentsValidator() {
		return GetEnrollmentsOASValidatorV2n3.class;
	}

	@Override
	protected ConditionSequence getConsentAndResourceEndpointSequence() {
		return sequenceOf(condition(GetAutomaticPaymentRecurringConsentV2Endpoint.class), condition(GetAutomaticPaymentPixRecurringV2Endpoint.class), condition(GetEnrollmentsV2Endpoint.class));
	}

	@Override
	public void cleanup() {}
}
