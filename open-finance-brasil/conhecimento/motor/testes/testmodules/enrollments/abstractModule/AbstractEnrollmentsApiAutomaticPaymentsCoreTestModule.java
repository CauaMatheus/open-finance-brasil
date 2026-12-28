package net.openid.conformance.openbanking_brasil.testmodules.enrollments.abstractModule;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.AddFAPIInteractionIdToResourceEndpointRequest;
import net.openid.conformance.condition.client.AddScopeToTokenEndpointRequest;
import net.openid.conformance.condition.client.CallProtectedResource;
import net.openid.conformance.condition.client.CompareIdTokenClaims;
import net.openid.conformance.condition.client.CreateRandomFAPIInteractionId;
import net.openid.conformance.condition.client.EnsureAccessTokenValuesAreDifferent;
import net.openid.conformance.condition.client.ExtractAccessTokenFromTokenResponse;
import net.openid.conformance.condition.client.ExtractRefreshTokenFromTokenResponse;
import net.openid.conformance.condition.client.ExtractTLSTestValuesFromOBResourceConfiguration;
import net.openid.conformance.condition.client.ExtractTLSTestValuesFromResourceConfiguration;
import net.openid.conformance.condition.client.GetResourceEndpointConfiguration;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.RemoveRecurringConsentScopeFromTokenEndpointRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.SetPaymentsAndRecurringPaymentsScopeOnTokenEndpointRequest;
import net.openid.conformance.condition.client.SetProtectedResourceUrlToSingleResourceEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.ChuckWarning;
import net.openid.conformance.openbanking_brasil.testmodules.support.EnsureResponseDoesNotHaveLinks;
import net.openid.conformance.openbanking_brasil.testmodules.support.ExpectJWTResponse;
import net.openid.conformance.openbanking_brasil.testmodules.support.FAPIBrazilCallPaymentConsentEndpointWithBearerTokenAnyMethod;
import net.openid.conformance.openbanking_brasil.testmodules.support.LoadOldValues;
import net.openid.conformance.openbanking_brasil.testmodules.support.PrepareToFetchConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.PrepareToPostConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.RecurringPaymentConsentIdExtractor;
import net.openid.conformance.openbanking_brasil.testmodules.support.SaveAccessToken;
import net.openid.conformance.openbanking_brasil.testmodules.support.SaveOldValues;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetProtectedResourceUrlToPaymentsEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.AddAutomaticPaymentToTheResource;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.AddRecurringPaymentConsentRequestBodyToConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.AddRecurringPaymentResourceUrlToConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.SetProtectedResourceUrlToRecurringPaymentsEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.SetRecurringPaymentsScopeOnTokenEndpointRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createRecurringConfigurationObject.AbstractCreateRecurringConfigurationObject;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editConsentBody.EditRecurringPaymentsConsentBodyToAddDefinedCreditor;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editConsentBody.MoveStartDateTimeFromSweepingToRoot;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.EditRecurringPaymentBodyToSetDocumentIdentificationEqualsToCreditorCpfCnpj;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.EditRecurringPaymentBodyToSetFirstPaymentCreditorAccount;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.EditRecurringPaymentsBodyToRemoveProxy;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.GenerateNewE2EIDBasedOnPaymentDate;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.paymentReference.SetPaymentReferenceForFirstPayment;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.setDate.EditRecurringPaymentsBodyToSetDateToFirstPaymentDate;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.setAutomaticPaymentAmount.AbstractSetAutomaticPaymentAmount;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.setAutomaticPaymentAmount.SetAutomaticPaymentAmountTo1;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.EnsureTokenEndpointResponseContainsNrpConsentsScope;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.ExtractFidoRegistrationOptionsChallenge;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.GenerateFidoClientData;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.createRequestBody.CreateEnrollmentsFidoSignOptionsRecurringRequestBodyToRequestEntityClaims;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.createRequestBody.CreateFidoAuthorizeRequestBodyToRequestEntityClaims;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.prepareTo.PrepareToPostConsentsAuthorize;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.prepareTo.PrepareToPostFidoSignOptions;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.prepareTo.PrepareToPostRecurringConsentsAuthorize;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas200;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas204;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.AddJWTAcceptHeaderRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentConsentStatus.AbstractEnsurePaymentConsentStatusWas;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentConsentStatus.EnsurePaymentConsentStatusWasAuthorised;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentStatus.EnsurePaymentStatusWasAcsc;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentStatus.EnsureSettledPaymentDebtorAndCreditorIspbAreDifferent;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentStatus.ExtractAuthorisedConsentDebtorAccountIspb;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.paymentCheckPollStatus.CheckPaymentPollStatusRcvdOrAccpOrAcpdV2;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.ScopesAndPermissionsBuilder;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFScopesEnum;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.CallPixPaymentsEndpointSequence;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.OpenBankingBrazilAutomaticPaymentsPreAuthorizationSteps;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.PostEnrollmentsResourceSteps;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.ValidateSelfEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.warningMessages.TestTimedOut;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.sequence.client.RefreshTokenRequestSteps;

public abstract class AbstractEnrollmentsApiAutomaticPaymentsCoreTestModule extends AbstractCompleteEnrollmentsApiEnrollmentTestModule {

	/**
	 * This class makes all the steps for a complete no redirect journey for an automatic payment:
	 * - GET an SSA from the directory and ensure the field software_origin_uris, and extract the first uri from the array
	 * - Execute a full enrollment journey sending the origin extracted above, extract the enrollment ID, and store the refresh_token generated ensuring it has the nrp-consents scope
	 * - Call the GET enrollments endpoint
	 * - Expect a 200 response - Validate the response and check if the status is "AUTHORISED"
	 * - Call POST recurring-consent with valid payload
	 * - Expect 201 - Validate response
	 * - Call POST sign-options with the recurringConsentID created
	 * - Expect 201 - Validate response and extract challenge
	 * - Call POST recurring-consent authorise, signing the challenge with the compliant private key
	 * - Expect 204
	 * - Call GET recurring-consent
	 * - Expect 200 - Validate status "AUTHORISED"
	 * - Call the POST Token endpoint with the refresh_token grant, ensuring a token with the nrp-consents scope was issued
	 * - Call POST recurring-payments, using the access token with nrp-consents, authorisationFlow as FIDO_FLOW and the corresponding ConsentID
	 * - Expect 201 - Validate response
	 * - Poll GET recurring-payments while status is RCVD, ACCP or ACPD
	 * - Expect final ACSC state - Validate response
	 */

	protected boolean isEnrollmentsFlowComplete = false;


	@Override
	protected void addScopesToScopesPermissionsBuilder(ScopesAndPermissionsBuilder scopesAndPermissionsBuilder) {
		scopesAndPermissionsBuilder.addScopes(returnScope(), OPFScopesEnum.NRP_CONSENTS, OPFScopesEnum.OPEN_ID, OPFScopesEnum.PAYMENTS, OPFScopesEnum.RECURRING_PAYMENTS).build();
	}

	@Override
	protected boolean isRecurringPayments() {
		return true;
	}

	@Override
	protected OPFScopesEnum returnScope() {
		return OPFScopesEnum.RECURRING_PAYMENTS;
	}

	@Override
	protected void setupResourceEndpoint() {
		callAndStopOnFailure(AddRecurringPaymentResourceUrlToConfig.class);
		callAndStopOnFailure(consentBodyCondition().getClass());
		addRecurringPaymentConsentRequestBodyToConfig();
		editConsentBody();
		keepOldStartDateTime();
		callAndStopOnFailure(GetResourceEndpointConfiguration.class);
		callAndStopOnFailure(SetProtectedResourceUrlToSingleResourceEndpoint.class);
		callAndStopOnFailure(ExtractTLSTestValuesFromResourceConfiguration.class);
		callAndContinueOnFailure(ExtractTLSTestValuesFromOBResourceConfiguration.class, Condition.ConditionResult.INFO);
	}

	protected void addRecurringPaymentConsentRequestBodyToConfig() {
		callAndStopOnFailure(AddRecurringPaymentConsentRequestBodyToConfig.class);
	}

	protected void editConsentBody() {}

	protected void keepOldStartDateTime() {
		if (!isNewerVersion()) {
			callAndStopOnFailure(MoveStartDateTimeFromSweepingToRoot.class);
		}
	}

	protected abstract boolean isNewerVersion();

	protected abstract AbstractCreateRecurringConfigurationObject consentBodyCondition();

	@Override
	protected ConditionSequence createOBBPreauthSteps() {
		return new OpenBankingBrazilAutomaticPaymentsPreAuthorizationSteps(
			addTokenEndpointClientAuthentication,
			false
		).replace(SetRecurringPaymentsScopeOnTokenEndpointRequest.class,
			condition(SetPaymentsAndRecurringPaymentsScopeOnTokenEndpointRequest.class));
	}

	@Override
	protected void performPreAuthorizationSteps() {
		if (isEnrollmentsFlowComplete) {
			postAndValidateAutomaticPaymentsConsent();
			postAndValidateSignOptions();
		} else {
			super.performPreAuthorizationSteps();
		}
	}

	@Override
	protected void onPostAuthorizationFlowComplete() {
		if (!isEnrollmentsFlowComplete) {
			isEnrollmentsFlowComplete = true;
			configAutomaticPaymentsFlow();
			performPreAuthorizationSteps();
			makeRefreshTokenCall();
			executeTestSteps();
			onPostAuthorizationFlowComplete();
		} else {
			fireTestFinished();
		}
	}

	@Override
	protected void requestAuthorizationCode() {
		super.requestAuthorizationCode();
		callAndStopOnFailure(ExtractRefreshTokenFromTokenResponse.class);
		if (shouldValidateNrpConsentsScope()) {
			callAndContinueOnFailure(EnsureTokenEndpointResponseContainsNrpConsentsScope.class, Condition.ConditionResult.FAILURE);
		}
	}

	protected void makeRefreshTokenCall() {
		userAuthorisationCodeAccessToken();
		call(new RefreshTokenRequestSteps(false, addTokenEndpointClientAuthentication)
			.skip(EnsureAccessTokenValuesAreDifferent.class, "Will not compare tokens")
			.skip(CompareIdTokenClaims.class, "Will not compare tokens")
			.insertAfter(AddScopeToTokenEndpointRequest.class, condition(RemoveRecurringConsentScopeFromTokenEndpointRequest.class))
		);
		if (shouldValidateNrpConsentsScope()) {
			callAndContinueOnFailure(EnsureTokenEndpointResponseContainsNrpConsentsScope.class, Condition.ConditionResult.FAILURE);
		}
	}

	protected void configAutomaticPaymentsFlow() {
		callAndStopOnFailure(addAutomaticPaymentToTheResource());
		callAndStopOnFailure(setAutomaticPaymentAmount().getClass());
		callAndStopOnFailure(editRecurringPaymentsConsentsCreditor());
		callAndStopOnFailure(PrepareToPostConsentRequest.class);
		callAndStopOnFailure(SetProtectedResourceUrlToRecurringPaymentsEndpoint.class);
		configureDictInfo();
	}

	protected Class<? extends Condition> addAutomaticPaymentToTheResource() {
		return AddAutomaticPaymentToTheResource.class;
	}

	protected AbstractSetAutomaticPaymentAmount setAutomaticPaymentAmount() {
		return new SetAutomaticPaymentAmountTo1();
	}

	protected Class<? extends Condition> editRecurringPaymentsConsentsCreditor() {
		return EditRecurringPaymentsConsentBodyToAddDefinedCreditor.class;
	}

	protected void configureDictInfo(){
		callAndStopOnFailure(EditRecurringPaymentsBodyToRemoveProxy.class);
		configurePaymentDate();
		configureCreditorFields();
	}

	protected void configurePaymentDate() {
		editRecurringPaymentsBodyToSetDate();
		setPaymentReference();
		callAndStopOnFailure(GenerateNewE2EIDBasedOnPaymentDate.class);
	}

	protected void configureCreditorFields() {
		callAndStopOnFailure(EditRecurringPaymentsConsentBodyToAddDefinedCreditor.class);
		editRecurringPaymentBodyToSetCreditorAccountCondition();
		callAndStopOnFailure(EditRecurringPaymentBodyToSetDocumentIdentificationEqualsToCreditorCpfCnpj.class);
	}

	protected void editRecurringPaymentBodyToSetCreditorAccountCondition() {
		callAndStopOnFailure(EditRecurringPaymentBodyToSetFirstPaymentCreditorAccount.class);
	}

	protected void editRecurringPaymentsBodyToSetDate() {
		callAndStopOnFailure(EditRecurringPaymentsBodyToSetDateToFirstPaymentDate.class);
	}

	protected void setPaymentReference() {
		callAndStopOnFailure(SetPaymentReferenceForFirstPayment.class);
	}


	protected void postAndValidateAutomaticPaymentsConsent() {
		userAuthorisationCodeAccessToken();
		callAndStopOnFailure(PrepareToPostConsentRequest.class);
		call(createOBBPreauthSteps().insertAfter(ExtractAccessTokenFromTokenResponse.class, condition(SaveAccessToken.class)));
		userAuthorisationCodeAccessToken();
	}

	protected PostEnrollmentsResourceSteps createPostSignOptionsSteps() {
		return new PostEnrollmentsResourceSteps(
			new PrepareToPostFidoSignOptions(),
			CreateEnrollmentsFidoSignOptionsRecurringRequestBodyToRequestEntityClaims.class
		);
	}

	protected void postAndValidateSignOptions() {
		runInBlock("Post fido-sign-options - Expects 201", () -> call(createPostSignOptionsSteps()));
		runInBlock("Validate fido-sign-options response", () -> {
			validateResourceResponse(postFidoSignOptionsValidator());
			callAndContinueOnFailure(EnsureResponseDoesNotHaveLinks.class, Condition.ConditionResult.FAILURE);
			callAndStopOnFailure(ExtractFidoRegistrationOptionsChallenge.class);
		});
	}

	protected ConditionSequence createConsentsAuthoriseSteps() {
		return new PostEnrollmentsResourceSteps(new PrepareToPostConsentsAuthorize(), CreateFidoAuthorizeRequestBodyToRequestEntityClaims.class, true)
			.replace(PrepareToPostConsentsAuthorize.class, condition(PrepareToPostRecurringConsentsAuthorize.class));
	}

	protected void postAndValidateConsentAuthorise() {
		runInBlock("Post recurring-consent authorise - Expects 204", () -> {
			env.putBoolean("is_client_data_registration", false);
			callAndStopOnFailure(GenerateFidoClientData.class);
			call(createConsentsAuthoriseSteps());
			callAndContinueOnFailure(EnsureResourceResponseCodeWas204.class, Condition.ConditionResult.FAILURE);
		});
	}

	protected void getRecurringConsentAfterConsentAuthorise() {
		fetchConsentToCheckStatus("AUTHORISED", new EnsurePaymentConsentStatusWasAuthorised());
	}

	protected void fetchConsentToCheckStatus(String status, AbstractEnsurePaymentConsentStatusWas statusCondition) {
		runInBlock(String.format("Checking the created recurring consent - Expecting %s status", status), () -> {
			callAndStopOnFailure(RecurringPaymentConsentIdExtractor.class);
			callAndStopOnFailure(ExpectJWTResponse.class);
			callAndStopOnFailure(PrepareToFetchConsentRequest.class);
			callAndStopOnFailure(CreateRandomFAPIInteractionId.class);
			callAndStopOnFailure(AddFAPIInteractionIdToResourceEndpointRequest.class, "FAPI1-BASE-6.2.2-5");
			callAndContinueOnFailure(FAPIBrazilCallPaymentConsentEndpointWithBearerTokenAnyMethod.class, Condition.ConditionResult.FAILURE);
			callAndContinueOnFailure(statusCondition.getClass(), Condition.ConditionResult.FAILURE);
			callAndContinueOnFailure(ExtractAuthorisedConsentDebtorAccountIspb.class, Condition.ConditionResult.INFO);
		});
	}

	@Override
	protected void executeTestSteps() {
		if (isEnrollmentsFlowComplete) {
			postAndValidateConsentAuthorise();
			getRecurringConsentAfterConsentAuthorise();
			postAndValidateRecurringPayment();
			executeFurtherSteps();
		}
	}

	protected abstract void executeFurtherSteps();


	protected void postAndValidateRecurringPayment() {
		userAuthorisationCodeAccessToken();
		runInBlock(currentClientString() + "Call recurring-payments endpoint", () -> {
			call(getRecurringPaymentsSequence());
		});
		validateRecurringPaymentsResponse();
	}

	protected ConditionSequence getRecurringPaymentsSequence() {
		return new CallPixPaymentsEndpointSequence()
			.replace(SetProtectedResourceUrlToPaymentsEndpoint.class, condition(SetProtectedResourceUrlToRecurringPaymentsEndpoint.class));
	}

	protected ConditionSequence getPixPaymentSequence() {
		return new CallPixPaymentsEndpointSequence();
	}

	protected void validateRecurringPaymentsResponse() {
		repeatSequence(this::getRecurringPaymentRepeatSequence)
			.untilTrue("payment_proxy_check_for_reject")
			.trailingPause(30)
			.times(5)
			.onTimeout(sequenceOf(
				condition(TestTimedOut.class),
				condition(ChuckWarning.class)))
			.run();

		validateFinalRecurringPaymentState();
	}

	protected void validateFinalRecurringPaymentState() {
		callAndStopOnFailure(EnsurePaymentStatusWasAcsc.class);
		callAndStopOnFailure(EnsureSettledPaymentDebtorAndCreditorIspbAreDifferent.class);
	}

	protected ConditionSequence getRecurringPaymentRepeatSequence() {
		return new ValidateSelfEndpoint()
			.replace(CallProtectedResource.class, sequenceOf(
				condition(AddJWTAcceptHeaderRequest.class),
				condition(CallProtectedResource.class)
			))
			.skip(SaveOldValues.class, "Not saving old values")
			.skip(LoadOldValues.class, "Not loading old values")
			.insertAfter(EnsureResourceResponseCodeWas200.class, condition(getRecurringPaymentPollStatusCondition()));
	}

	protected Class<? extends Condition> getRecurringPaymentPollStatusCondition() {
		return CheckPaymentPollStatusRcvdOrAccpOrAcpdV2.class;
	}

	protected abstract Class<? extends Condition> postFidoSignOptionsValidator();
}
