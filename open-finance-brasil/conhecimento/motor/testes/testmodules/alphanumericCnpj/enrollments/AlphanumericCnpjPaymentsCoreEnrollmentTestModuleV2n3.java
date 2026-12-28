package net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.enrollments;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.AddIdempotencyKeyHeader;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.support.RemoveProxyFromConsentConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.RemoveProxyFromPaymentConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.SelectMANUCodeLocalInstrument;
import net.openid.conformance.openbanking_brasil.testmodules.support.SelectMANUCodePixLocalInstrument;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetPaymentConsentsV5Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetPaymentV5Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.EnsureEnrollmentDoesNotContainExpirationDateTime;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.SignEnrollmentsRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.addNfcHeader.AddNfcHeaderAsFalse;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.createRequestBody.CreateRiskSignalsRequestBodyToRequestEntityClaims;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.editRequestBody.editRequestBodyToAddClientExtensionResults.EditRiskSignalsRequestBodyToRemoveFields;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.prepareTo.PrepareToPostRiskSignals;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.enrollments.v2n3.GetEnrollmentsOASValidatorV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.enrollments.v2n3.PostEnrollmentsOASValidatorV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.enrollments.v2n3.PostFidoRegistrationOptionsOASValidatorV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.enrollments.v2n3.PostFidoSignOptionsOASValidatorV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.GetPaymentsPixOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsConsentOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.payments.v5.PostPaymentsPixOASValidatorV5;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.AddImmediatePurposeToConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.PostEnrollmentsResourceSteps;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "enrollments_api_payments-core_alphanumeric_cnpj_test-module_v2-3",
	displayName = "enrollments_api_payments-core_alphanumeric_cnpj_test-module_v2-3",
	summary = """
		Ensure that payment reaches an accepted state when a payment without redirect is executed. This test also requires an indefinite enrollment (no expirationDateTime) to be set at user redirect time. Must use CNPJ containing both letters and numbers (e.g. PH.N4M.W03/0001-03). The payment initiator (cnpjInitiator) is the registered numeric CNPJ 44471172000119.

		This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

		- Obtain SSA from directory, check software_origin_uris, extract first URI
		- Execute full enrollment flow sending extracted origin, without optional risk signals (isRootedDevice, screenBrightness, elapsedTimeSinceBoot); extract enrollment ID and store the refresh_token; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
		- Call GET enrollments - Expect 200, validate status is AUTHORISED, verify expirationDateTime was not returned
		- Call POST consent with localInstrument as MANU and an explicit creditor account (no proxy, no debtor account), ensure businessEntity.document.identification and creditor.cpfCnpj contain letters and numbers - Expect 201
		- Call POST sign-options with consentId - Expect 201, extract challenge
		- Call POST Token with refresh_token grant; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
		- Call POST consent authorize with valid payload, signing challenge with compatible private key, sending x-bcb-nfc header as false, without optional risk signals - Expect 204
		- Call GET Consent - Expect 200, validate status is AUTHORISED
		- Call POST Payments using access token with nrp-consents, authorisationFlow as FIDO_FLOW and matching consentId - Expect 201
		- Poll GET Payments while status is RCVD, ACCP or ACPD
		- Expected state: Accepted (ACSC) - Validate response
		""",
	profile = OBBProfile.OBB_PROFIlE_PHASE3,
	configurationFields = {
		"server.discoveryUrl",
		"client.client_id",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"resource.enrollmentsUrl",
		"resource.loggedUserIdentification",
		"resource.businessEntityIdentification",
		"resource.debtorAccountIspb",
		"resource.debtorAccountIssuer",
		"resource.debtorAccountNumber",
		"resource.debtorAccountType",
		"directory.discoveryUrl",
		"directory.apibase"
	}
)
@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"resource.brazilPixPayment",
	"resource.brazilCpf",
	"resource.brazilCnpj",
	"resource.brazilOrganizationId",
	"resource.consentUrl",
	"consent.productType"
})
public class AlphanumericCnpjPaymentsCoreEnrollmentTestModuleV2n3 extends AbstractAlphanumericCnpjPaymentsCoreEnrollmentTestModule {

	@Override
	protected Class<? extends Condition> postFidoRegistrationOptionsValidator() {
		return PostFidoRegistrationOptionsOASValidatorV2n3.class;
	}

	@Override
	protected void executeFurtherSteps() {}

	@Override
	protected void configureDictInfo() {
		// The payments v5 consents endpoint requires data.payment.purpose when type is PIX (the v4-era enrollment
		// flow does not set it). For an immediate PIX payment the purpose is IMMEDIATE.
		callAndStopOnFailure(AddImmediatePurposeToConsentRequest.class);
		// DICT would need a homologated pix key bound to an alphanumeric CNPJ, which does not exist yet, so use MANU:
		// keep the injected creditor and fixed account, flip localInstrument to MANU and drop the proxy.
		callAndStopOnFailure(SelectMANUCodeLocalInstrument.class);
		callAndStopOnFailure(SelectMANUCodePixLocalInstrument.class);
		callAndStopOnFailure(RemoveProxyFromConsentConfig.class);
		callAndStopOnFailure(RemoveProxyFromPaymentConfig.class);
	}

	@Override
	protected Class<? extends Condition> postPaymentConsentValidator() {
		return PostPaymentsConsentOASValidatorV5.class;
	}

	@Override
	protected Class<? extends Condition> postPaymentValidator() {
		return PostPaymentsPixOASValidatorV5.class;
	}

	@Override
	protected Class<? extends Condition> getPaymentValidator() {
		return GetPaymentsPixOASValidatorV5.class;
	}

	@Override
	protected Class<? extends Condition> postFidoSignOptionsValidator() {
		return PostFidoSignOptionsOASValidatorV2n3.class;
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
		return sequenceOf(condition(GetPaymentConsentsV5Endpoint.class), condition(GetPaymentV5Endpoint.class));
	}

	@Override
	protected void getEnrollmentsAfterFidoRegistration() {
		super.getEnrollmentsAfterFidoRegistration();
		callAndContinueOnFailure(EnsureEnrollmentDoesNotContainExpirationDateTime.class, Condition.ConditionResult.FAILURE);
	}

	@Override
	protected ConditionSequence createConsentsAuthoriseSteps() {
		return super.createConsentsAuthoriseSteps()
			.insertAfter(AddIdempotencyKeyHeader.class, condition(AddNfcHeaderAsFalse.class));
	}

	@Override
	protected PostEnrollmentsResourceSteps createPostRiskSignalsSteps() {
		PostEnrollmentsResourceSteps steps = new PostEnrollmentsResourceSteps(new PrepareToPostRiskSignals(), CreateRiskSignalsRequestBodyToRequestEntityClaims.class, true);
		steps.insertBefore(SignEnrollmentsRequest.class, condition(EditRiskSignalsRequestBodyToRemoveFields.class));
		return steps;
	}
}