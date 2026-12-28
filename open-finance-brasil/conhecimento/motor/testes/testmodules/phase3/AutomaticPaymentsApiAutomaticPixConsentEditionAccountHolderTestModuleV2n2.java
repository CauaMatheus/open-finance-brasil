package net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.v2n2;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.AddClientAssertionToRequest;
import net.openid.conformance.condition.client.AddClientIdToRequest;
import net.openid.conformance.condition.client.CallProtectedResource;
import net.openid.conformance.condition.client.CallTokenEndpointAndReturnFullResponse;
import net.openid.conformance.condition.client.CheckIfTokenEndpointResponseError;
import net.openid.conformance.condition.client.CheckTokenEndpointHttpStatus200;
import net.openid.conformance.condition.client.CompareIdTokenClaims;
import net.openid.conformance.condition.client.CreateClientAuthenticationAssertionClaims;
import net.openid.conformance.condition.client.CreateTokenEndpointRequestForClientCredentialsGrant;
import net.openid.conformance.condition.client.EnsureAccessTokenValuesAreDifferent;
import net.openid.conformance.condition.client.ExtractAccessTokenFromTokenResponse;
import net.openid.conformance.condition.client.ExtractRefreshTokenFromTokenResponse;
import net.openid.conformance.condition.client.SignClientAuthenticationAssertion;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.AbstractAutomaticPaymentsAutomaticPixConsentEditionPathV2n2TestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.ChuckWarning;
import net.openid.conformance.openbanking_brasil.testmodules.support.LoadOldValues;
import net.openid.conformance.openbanking_brasil.testmodules.support.SaveAccessToken;
import net.openid.conformance.openbanking_brasil.testmodules.support.SaveCurrentInstant;
import net.openid.conformance.openbanking_brasil.testmodules.support.SaveOldValues;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.CheckIsMaximumVariableAmountPresent;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.EnsureUpdatedAtDateTimeFieldWasUpdated;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ExtractMaximumVariableAmount;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.SetRecurringPaymentsScopeOnTokenEndpointRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createPatchConsentEdition.AbstractCreatePatchRecurringConsentsForEditionRequestBody;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createRecurringConfigurationObject.AbstractCreateRecurringConfigurationObject;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createRecurringConfigurationObject.automatic.CreateAutomaticRecurringConfigurationObjectSemanalReferenceStartDateAsDPlus2WithoutFirstPayment;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.paymentReference.v2n2.SetPaymentReferenceForSemanalPaymentV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensureUseOverdraftLimit.EnsureUseOverdraftLimitIsFalse;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensureUseOverdraftLimit.EnsureUseOverdraftLimitIsTrue;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.setAutomaticPaymentAmount.SetAutomaticPaymentAmountTo1AboveMaximumVariableAmount;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetAutomaticPaymentPixRecurringV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetAutomaticPaymentRecurringConsentV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas200;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.GetRecurringConsentOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.GetRecurringPaymentPixOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.PatchRecurringConsentOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.PostRecurringConsentOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.automaticPayments.v2n2.PostRecurringPaymentPixOASValidatorV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.AddJWTAcceptHeaderRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentConsentStatus.EnsurePaymentConsentStatusWasAuthorised;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.ValidateSelfEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.warningMessages.TestTimedOut;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.sequence.client.RefreshTokenRequestSteps;
import net.openid.conformance.testmodule.PublishTestModule;

@PublishTestModule(
	testName = "automatic-payments_api_automatic-pix-consent-edition-account-holder_test-module_v2-2-1",
	displayName = "automatic-payments_api_automatic-pix-consent-edition-account-holder_test-module_v2-2-1",
	summary = """
		Ensure that consent edition can be performed by the account holder. This test requires action from the tester. It will poll for 10 minutes, waiting for the 'maximumVariableAmount' field to be defined and for changes to the 'useOverdraftLimit' setting. This test will required that the useOverdraftLimit is set as true on user redirection.

		- Call the POST recurring-consents endpoint with automatic pix fields, with referenceStartDate as D+2, expirationDateTime as D+180, interval as SEMANAL, without sending fixedAmount, maximumVariableAmount or minimumVariableAmount
		- Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
		- Redirect the user to authorize consent
		- Call the GET recurring-consents endpoint
		- Expect 200 - Validate Response and ensure status is AUTHORISED, and check that the value of useOverdraftLimit is true
		- Poll the the GET recurring-consents endpoint while the maximumVariableAmount is not sent back or for 10 minutes
		- Call the GET recurring-consents endpoint
		- Expect 200 - Validate response, ensure status is AUTHORISED and and ensure that fields maximumVariableAmount is defined, and that useOverdraftLimit is false, and that the field updatedAtDateTime has been updated
		- Call the POST recurring-payments endpoint with amount as 1 BRL above the maximumVariableAmount, and date as D+2
		- Expect 422 LIMITE_VALOR_TRANSACAO_CONSENTIMENTO_EXCEDIDO or 201 - Validate Response
		- **If a 201 is returned:**
		- Poll the GET recurring-payments {recurringPaymentId} while the Status is RCVD or ACCP
		- Call the GET recurring-payments {recurringPaymentId}
		- Expect 200 - Validate Response and ensure status is RJCT, ensure that rejectionReason.code is LIMITE_VALOR_TRANSACAO_CONSENTIMENTO_EXCEDIDO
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
public class AutomaticPaymentsApiAutomaticPixConsentEditionAccountHolderTestModuleV2n2 extends AbstractAutomaticPaymentsAutomaticPixConsentEditionPathV2n2TestModule {

	@Override
	protected boolean isHappyPath() {
		return false;
	}

	@Override
	protected void setPaymentReference() {
		callAndStopOnFailure(SetPaymentReferenceForSemanalPaymentV2n2.class);
	}

	@Override
	protected AbstractCreatePatchRecurringConsentsForEditionRequestBody createPatchRequestCondition() {
		return null;
	}

	@Override
	protected AbstractCreateRecurringConfigurationObject consentBodyCondition() {
		return new CreateAutomaticRecurringConfigurationObjectSemanalReferenceStartDateAsDPlus2WithoutFirstPayment();
	}

	@Override
	protected void requestAuthorizationCode() {
		super.requestAuthorizationCode();
		callAndStopOnFailure(ExtractRefreshTokenFromTokenResponse.class);
	}

	@Override
	protected void makePatchConsentsRequest() {
		callAndContinueOnFailure(EnsureUseOverdraftLimitIsTrue.class, Condition.ConditionResult.FAILURE);
	}

	@Override
	protected void requestProtectedResource() {
		useClientCredentialsAccessToken();
		callAndStopOnFailure(SaveCurrentInstant.class);
		runGetRecurringConsentRepeatSequence();

		fetchConsentToCheckStatus("AUTHORISED", new EnsurePaymentConsentStatusWasAuthorised());
		runInBlock("Validate PATCH consent response", () -> {
			callAndContinueOnFailure(EnsureUseOverdraftLimitIsFalse.class, Condition.ConditionResult.FAILURE);
			callAndContinueOnFailure(EnsureUpdatedAtDateTimeFieldWasUpdated.class, Condition.ConditionResult.FAILURE);
			callAndContinueOnFailure(ExtractMaximumVariableAmount.class, Condition.ConditionResult.FAILURE);
			callAndStopOnFailure(SetAutomaticPaymentAmountTo1AboveMaximumVariableAmount.class);
		});
		userAuthorisationCodeAccessToken();

		makeRefreshTokenCall();

		super.requestProtectedResource();
	}

	protected void makeRefreshTokenCall() {
		call(new RefreshTokenRequestSteps(false, addTokenEndpointClientAuthentication)
			.skip(EnsureAccessTokenValuesAreDifferent.class, "Will not compare tokens")
			.skip(CompareIdTokenClaims.class, "Will not compare tokens"));
	}

	protected void runGetRecurringConsentRepeatSequence() {
		executeRepeatSequence();

		if (!env.getBoolean("max_var_amount_present")) {
			call(callTokenEndpointShortVersion());
			executeRepeatSequenceWithTimeout();
		}
	}

	protected void executeRepeatSequence() {
		runInBlock("Create new client_credentials token to continue test", () -> {
			call(callTokenEndpointShortVersion());
		});
		repeatSequence(this::getRecurringConsentRepeatSequence)
			.untilTrue("max_var_amount_present")
			.trailingPause(30)
			.times(10)
			.validationSequence(this::getRecurringConsentValidationSequence)
			.run();
	}

	protected void executeRepeatSequenceWithTimeout() {
		repeatSequence(this::getRecurringConsentRepeatSequence)
			.untilTrue("max_var_amount_present")
			.trailingPause(30)
			.times(10)
			.validationSequence(this::getRecurringConsentValidationSequence)
			.onTimeout(sequenceOf(
				condition(TestTimedOut.class),
				condition(ChuckWarning.class)))
			.run();
	}

	protected ConditionSequence getRecurringConsentRepeatSequence() {
		return new ValidateSelfEndpoint()
			.replace(CallProtectedResource.class, sequenceOf(
				condition(AddJWTAcceptHeaderRequest.class),
				condition(CallProtectedResource.class)
			))
			.skip(SaveOldValues.class, "Not saving old values")
			.skip(LoadOldValues.class, "Not loading old values")
			.insertAfter(EnsureResourceResponseCodeWas200.class, condition(CheckIsMaximumVariableAmountPresent.class));
	}

	protected ConditionSequence getRecurringConsentValidationSequence() {
		return sequenceOf(
			condition(getPaymentConsentValidator())
				.dontStopOnFailure()
				.onFail(Condition.ConditionResult.FAILURE)
		);
	}

	protected ConditionSequence callTokenEndpointShortVersion() {
		return sequenceOf(
			condition(CreateTokenEndpointRequestForClientCredentialsGrant.class),
			condition(SetRecurringPaymentsScopeOnTokenEndpointRequest.class),
			exec().mapKey("request_form_parameters", "token_endpoint_request_form_parameters"),
			condition(AddClientIdToRequest.class),
			condition(CreateClientAuthenticationAssertionClaims.class).dontStopOnFailure(),
			condition(SignClientAuthenticationAssertion.class).dontStopOnFailure(),
			condition(AddClientAssertionToRequest.class).dontStopOnFailure(),
			exec().unmapKey("request_form_parameters"),
			condition(CallTokenEndpointAndReturnFullResponse.class),
			condition(CheckTokenEndpointHttpStatus200.class),
			condition(CheckIfTokenEndpointResponseError.class),
			condition(ExtractAccessTokenFromTokenResponse.class),
			condition(SaveAccessToken.class)
		);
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
