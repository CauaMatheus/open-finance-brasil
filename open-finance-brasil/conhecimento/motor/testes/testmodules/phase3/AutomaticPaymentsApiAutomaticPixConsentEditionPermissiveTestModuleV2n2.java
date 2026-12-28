package net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.AbstractAutomaticPaymentsAutomaticPixConsentEditionPathV2n2TestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.SaveCurrentInstant;
import net.openid.conformance.openbanking_brasil.testmodules.support.SaveConsentResponse;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.CallPatchAutomaticPaymentsConsentsEndpointSequence;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.CreatePatchRecurringPaymentsConsentsForRejectionRequestBody;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createPatchConsentEdition.CreatePatchRecurringConsentsForEditionRequestBodyNoExpirationAmount50Cents;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensureOnlyXFieldWasUpdated.EnsureOnlyCreditorNameFieldWasUpdated;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensureOnlyXFieldWasUpdated.EnsureOnlyExpirationDateTimeFieldWasUpdated;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensureOnlyXFieldWasUpdated.EnsureOnlyMaximumVariableAmountFieldWasUpdated;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensureOnlyXFieldWasUpdated.AbstractEnsureOnlyXFieldWasUpdated;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.EnsureRecurringConsentFieldsAreAsInPatchRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.EnsureRecurringConsentFieldsAreAsInPatchRequestOnlyCreditorName;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.EnsureUpdatedAtDateTimeFieldWasUpdated;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createPatchConsentEdition.AbstractCreatePatchRecurringConsentsForEditionRequestBody;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createPatchConsentEdition.CreatePatchRecurringConsentsForEditionRequestBodyExpirationInTwoDaysAmount50Cents;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createPatchConsentEdition.CreatePatchRecurringConsentsForEditionRequestBodyNoExpirationNoAmount;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createRecurringConfigurationObject.AbstractCreateRecurringConfigurationObject;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createRecurringConfigurationObject.automatic.CreateAutomaticRecurringConfigurationObjectSemanalReferenceStartDateAsDPlus1WithoutFirstPayment;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetAutomaticPaymentPixRecurringV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetAutomaticPaymentRecurringConsentV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.GetRecurringConsentOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.GetRecurringPaymentPixOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.PatchRecurringConsentOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.PostRecurringConsentOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.PostRecurringPaymentPixOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentConsentStatus.EnsurePaymentConsentStatusWasAuthorised;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "automatic-payments_api_automatic-pix-consent-edition-permissive_test-module_v2-2-1",
	displayName = "automatic-payments_api_automatic-pix-consent-edition-permissive_test-module_v2-2-1",
	summary = """
		Ensure consent edition can be applied to make limits more permissive

		- Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as D+1, expirationDateTime as D+180, interval as SEMANAL, and not sending firstPayment information
		- Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
		- Redirect the user to authorize consent
		- Call the GET recurring-consents endpoint
		- Expect 200 - Validate Response and ensure status is AUTHORISED
		- Call the PATCH recurring-consents endpoint with consent edition, sending creditor name as "Openflix"
		- Expect 200 - Validate Response and ensure status is AUTHORISED
		- Call the GET recurring-consents endpoint
		- Expect 200 - Validate Response and ensure that only the creditor name was updated, and that the field updatedAtDateTime has changed
		- Call the PATCH recurring-consents endpoint with consent edition, sending creditor name as "Openflix" and maximumVariableAmount as 0.50 BRL
		- Expect 200 - Validate Response and ensure status is AUTHORISED
		- Call the GET recurring-consents endpoint
		- Expect 200 - Validate Response and ensure that only the maximumVariableAmount was updated, and that the field updatedAtDateTime has changed
		- Call the PATCH recurring-consents endpoint with consent edition, sending creditor name as "Openflix", maximumVariableAmount as 0.50 BRL, and expirationDateTime as D+2
		- Expect 200 - Validate Response and ensure status is AUTHORISED
		- Call the GET recurring-consents endpoint
		- Expect 200 - Validate Response and ensure that only the expirationDateTime was updated, and that the field updatedAtDateTime has changed
		- Call the POST recurring-payments endpoint with amount as 0.30 BRL, and date as D+2 and paymentReference as D+1
		- Expect 201 - Validate Response and extract recurringPaymentId
		- Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
		- Call the GET recurring-payments {recurringPaymentId}
		- Expect 200 - Validate Response and ensure status is SCHD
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
		"resource.contractDebtorName",
		"resource.contractDebtorIdentification",
		"resource.creditorAccountIspb",
		"resource.creditorAccountIssuer",
		"resource.creditorAccountNumber",
		"resource.creditorAccountAccountType",
		"resource.creditorName",
		"resource.creditorCpfCnpj"
	}
)
public class AutomaticPaymentsApiAutomaticPixConsentEditionPermissiveTestModuleV2n2 extends AbstractAutomaticPaymentsAutomaticPixConsentEditionPathV2n2TestModule {

	@Override
	protected void performPostAuthorizationFlow() {
		fetchConsentToCheckStatus("AUTHORISED", new EnsurePaymentConsentStatusWasAuthorised());
		env.unmapKey("access_token");
		validateGetConsentResponse();
		makeFirstPatchConsentsRequest();
		makeSecondPatchConsentsRequest();
		makeThirdPatchConsentsRequest();

		eventLog.startBlock(currentClientString() + "Call token endpoint");
		createAuthorizationCodeRequest();
		requestAuthorizationCode();
		requestProtectedResource();
		onPostAuthorizationFlowComplete();
	}

	protected void makeFirstPatchConsentsRequest() {
		makePatchConsentsRequest(
			"only creditor name",
			new CreatePatchRecurringConsentsForEditionRequestBodyNoExpirationNoAmount(),
			new EnsureRecurringConsentFieldsAreAsInPatchRequestOnlyCreditorName(),
			new EnsureOnlyCreditorNameFieldWasUpdated()
		);
	}

	protected void makeSecondPatchConsentsRequest() {
		makePatchConsentsRequest(
			"creditor name and maximumVariableAmount",
			new CreatePatchRecurringConsentsForEditionRequestBodyNoExpirationAmount50Cents(),
			new EnsureRecurringConsentFieldsAreAsInPatchRequest(),
			new EnsureOnlyMaximumVariableAmountFieldWasUpdated()
		);
	}

	protected void makeThirdPatchConsentsRequest() {
		makePatchConsentsRequest(
			"creditor name, maximumVariableAmount, and expirationDateTime",
			new CreatePatchRecurringConsentsForEditionRequestBodyExpirationInTwoDaysAmount50Cents(),
			new EnsureRecurringConsentFieldsAreAsInPatchRequest(),
			new EnsureOnlyExpirationDateTimeFieldWasUpdated()
		);
	}

	protected void makePatchConsentsRequest(
		String blockHeaderText,
		AbstractCreatePatchRecurringConsentsForEditionRequestBody createRequestBodyCondition,
		EnsureRecurringConsentFieldsAreAsInPatchRequest ensureFieldsNotUpdatedCondition,
		AbstractEnsureOnlyXFieldWasUpdated ensureFieldUpdatedCondition
	) {
		callAndStopOnFailure(SaveConsentResponse.class);
		callAndStopOnFailure(SaveCurrentInstant.class);
		runInBlock(String.format("Call PATCH consents sending %s - Expects 200", blockHeaderText), () -> {
			call(new CallPatchAutomaticPaymentsConsentsEndpointSequence()
				.replace(CreatePatchRecurringPaymentsConsentsForRejectionRequestBody.class,
					condition(createRequestBodyCondition.getClass())));
			callAndContinueOnFailure(patchPaymentConsentValidator(), Condition.ConditionResult.FAILURE);
		});

		fetchConsentToCheckStatus("AUTHORISED", new EnsurePaymentConsentStatusWasAuthorised());
		runInBlock("Validate PATCH consent response", () -> {
			callAndContinueOnFailure(ensureFieldsNotUpdatedCondition.getClass(), Condition.ConditionResult.FAILURE);
			callAndContinueOnFailure(EnsureUpdatedAtDateTimeFieldWasUpdated.class, Condition.ConditionResult.FAILURE);
			callAndContinueOnFailure(ensureFieldUpdatedCondition.getClass(), Condition.ConditionResult.FAILURE);
		});
		userAuthorisationCodeAccessToken();
	}


	@Override
	protected AbstractCreatePatchRecurringConsentsForEditionRequestBody createPatchRequestCondition() {
		return null;
	}

	@Override
	protected boolean isHappyPath() {
		return true;
	}

	@Override
	protected AbstractCreateRecurringConfigurationObject consentBodyCondition() {
		return new CreateAutomaticRecurringConfigurationObjectSemanalReferenceStartDateAsDPlus1WithoutFirstPayment();
	}

	@Override
	protected Class<? extends Condition> patchPaymentConsentValidator() {
		return PatchRecurringConsentOASValidatorV2n2.class;
	}

	@Override
	protected Class<? extends Condition> postPaymentConsentValidator() {
		return PostRecurringConsentOASValidatorV2n2.class;
	}

	@Override
	protected Class<? extends Condition> postPaymentValidator() {
		return PostRecurringPaymentPixOASValidatorV2n2.class;
	}

	@Override
	protected Class<? extends Condition> getPaymentConsentValidator() {
		return GetRecurringConsentOASValidatorV2n2.class;
	}

	@Override
	protected Class<? extends Condition> getPaymentValidator() {
		return GetRecurringPaymentPixOASValidatorV2n2.class;
	}

	@Override
	protected boolean isNewerVersion() {
		return true;
	}

	@Override
	protected ConditionSequence getConsentAndResourceEndpointSequence() {
		return sequenceOf(condition(GetAutomaticPaymentRecurringConsentV2Endpoint.class), condition(GetAutomaticPaymentPixRecurringV2Endpoint.class));
	}
}
