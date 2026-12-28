package net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.enrollments;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.RememberOriginalScopes;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.SignEnrollmentsRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.createRequestBody.CreateRiskSignalsRequestBodyToRequestEntityClaims;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.editRequestBody.editRequestBodyToAddClientExtensionResults.EditRiskSignalsRequestBodyToRemoveFields;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.prepareTo.PrepareToPostRiskSignals;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.PostEnrollmentsResourceSteps;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

@PublishTestModule(
	testName = "enrollments_api_automatic-payments_alphanumeric_cnpj_test-module_v2-3",
	displayName = "enrollments_api_automatic-payments_alphanumeric_cnpj_test-module_v2-3",
	summary = """
		Ensure that after a successful device enrollment flow, the subscription payment and weekly recurring payments for automatic Pix can be authorized and executed successfully. Must use CNPJ containing both letters and numbers (e.g. PH.N4M.W03/0001-03). The payment initiator (cnpjInitiator) is the registered numeric CNPJ 44471172000119.

		This test requires the debtor account and the creditor account to be at different institutions, so their ISPB MUST be different. A payment between accounts at the same institution can be settled by book transfer inside the account holder, so if a payment reaches ACSC with the same ISPB on both accounts, the test fails.

		- Obtain SSA from directory, check software_origin_uris, extract first URI
		- Execute full enrollment flow without optional risk signals; extract enrollment ID, store the refresh_token; if the token response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1), with permissions RECURRING_PAYMENTS_INITIATE
		- Call GET enrollments - Expect 200, validate status is AUTHORISED
		- Call POST recurring-consents with automatic Pix fields, referenceStartDate D+1, interval SEMANAL, fixed value 0.50 BRL, firstPayment 1 BRL at D+0 - Expect 201, status AWAITING_AUTHORISATION
		- Call POST sign-options with recurringConsentId - Expect 201, extract challenge
		- Call POST Token with refresh_token grant; if the response returns a scope field, it must contain nrp-consents (an omitted scope is accepted as unchanged, per RFC 6749 §5.1)
		- Call POST recurring-consent authorize with valid payload, signing challenge with compatible private key, without optional risk signals - Expect 204
		- Call GET recurring-consents - Expect 200, status AUTHORISED, verify businessEntity.document.identification and creditors.cpfCnpj contain letters and numbers
		- Call POST recurring-payments with firstPayment info - Expect 201, verify document/identification contains letters and numbers
		- Poll GET recurring-payments while status is RCVD, ACCP or ACPD
		- Call GET recurring-payments - Expect 200, status ACSC, verify document/identification contains letters and numbers
		- Call POST recurring-payments for D+2, value 0.50 BRL - Expect 201
		- Poll GET recurring-payments while status is RCVD, ACCP or ACPD
		- Call GET recurring-payments - Expect 200, status SCHD, verify document/identification contains letters and numbers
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
		"resource.creditorCpfCnpj",
		"resource.creditorName",
		"resource.contractDebtorName",
		"resource.contractDebtorIdentification",
		"resource.creditorAccountIspb",
		"resource.creditorAccountIssuer",
		"resource.creditorAccountNumber",
		"resource.creditorAccountAccountType",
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
public class AlphanumericCnpjAutomaticPaymentsEnrollmentTestModuleV2n3 extends AbstractAlphanumericCnpjAutomaticPaymentsEnrollmentTestModule {

	@Override
	protected void getEnrollmentsAfterFidoRegistration() {
		super.getEnrollmentsAfterFidoRegistration();
		callAndContinueOnFailure(RememberOriginalScopes.class, Condition.ConditionResult.FAILURE);
		callAndContinueOnFailure(validateCnpjAtPath("$.data.businessEntity.document.identification"), Condition.ConditionResult.FAILURE);
	}

	@Override
	protected PostEnrollmentsResourceSteps createPostRiskSignalsSteps() {
		PostEnrollmentsResourceSteps steps = new PostEnrollmentsResourceSteps(
			new PrepareToPostRiskSignals(),
			CreateRiskSignalsRequestBodyToRequestEntityClaims.class,
			true
		);
		steps.insertBefore(SignEnrollmentsRequest.class, condition(EditRiskSignalsRequestBodyToRemoveFields.class));
		return steps;
	}
}