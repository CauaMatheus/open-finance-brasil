package net.openid.conformance.openbanking_brasil.testmodules.enrollments.abstractModule;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.AddFAPIInteractionIdToResourceEndpointRequest;
import net.openid.conformance.condition.client.CreateRandomFAPIInteractionId;
import net.openid.conformance.condition.client.ExtractTLSTestValuesFromOBResourceConfiguration;
import net.openid.conformance.condition.client.ExtractTLSTestValuesFromResourceConfiguration;
import net.openid.conformance.condition.client.GetResourceEndpointConfiguration;
import net.openid.conformance.condition.client.SetPaymentsScopeOnTokenEndpointRequest;
import net.openid.conformance.condition.client.SetProtectedResourceUrlToSingleResourceEndpoint;
import net.openid.conformance.condition.client.SetResourceMethodToPost;
import net.openid.conformance.openbanking_brasil.testmodules.ResetScopesToConfigured;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddJWTAcceptHeader;
import net.openid.conformance.openbanking_brasil.testmodules.support.ChuckWarning;
import net.openid.conformance.openbanking_brasil.testmodules.support.ExpectJWTResponse;
import net.openid.conformance.openbanking_brasil.testmodules.support.FAPIBrazilCallPaymentConsentEndpointWithBearerTokenAnyMethod;
import net.openid.conformance.openbanking_brasil.testmodules.support.PrepareToFetchConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.PrepareToPostConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetProtectedResourceUrlToPaymentsEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.AddAutomaticPaymentToTheResource;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.AddRecurringPaymentConsentRequestBodyToConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.AddRecurringPaymentResourceUrlToConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.CreatePatchRecurringPaymentsConsentsForRejectionRequestBody;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.CreatePatchRecurringPaymentsConsentsForRevocationWithoutRiskSignalsRequestBody;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.SetPaymentsAndRecurringPaymentsScopeOnTokenEndpointRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.SetProtectedResourceUrlToRecurringPaymentsEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.addLocalInstrument.AddManuLocalInstrument;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createRecurringConfigurationObject.AbstractCreateRecurringConfigurationObject;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createRecurringConfigurationObject.automatic.CreateAutomaticRecurringConfigurationObjectSemanal;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editConsentBody.EditRecurringPaymentsConsentBodyToAddDefinedCreditor;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.AddRecurringConsentIdToPaymentBody;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.EditRecurringPaymentBodyToSetDocumentIdentificationEqualsToCreditorCpfCnpj;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.EditRecurringPaymentBodyToSetFirstPaymentCreditorAccount;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.EditRecurringPaymentsBodyToRemoveProxy;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.GenerateNewE2EIDBasedOnPaymentDate;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.paymentReference.AbstractSetPaymentReference;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.paymentReference.SetPaymentReferenceForFirstPayment;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.paymentReference.v2n2.SetPaymentReferenceForSemanalPaymentV2n2;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.setDate.EditRecurringPaymentsBodyToSetDateToFirstPaymentDate;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.setDate.EditRecurringPaymentsBodyToSetDateToTwoDaysInTheFuture;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.setAutomaticPaymentAmount.AbstractSetAutomaticPaymentAmount;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.setAutomaticPaymentAmount.SetAutomaticPaymentAmountTo50Cents;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.setAutomaticPaymentAmount.SetAutomaticPaymentAmountToFirstPaymentAmount;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.setLocalInstrument.SetLocalInstrumentToAuto;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetAutomaticPaymentPixRecurringV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetAutomaticPaymentRecurringConsentV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.GenerateFidoClientData;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.SaveEnrollmentsTokenAsOldAccessToken;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.createRequestBody.CreateEnrollmentsFidoSignOptionsRecurringRequestBodyToRequestEntityClaims;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.prepareTo.PrepareToPostConsentsAuthorize;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.prepareTo.PrepareToPostFidoSignOptions;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.prepareTo.PrepareToPostRecurringConsentsAuthorize;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas204;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.AddMapFromPaymentIdToEndToEndId;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.PrepareToPatchConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsNrj.SetConsentIdInPaymentsRequestBody;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentConsentStatus.AbstractEnsurePaymentConsentStatusWas;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentConsentStatus.EnsurePaymentConsentStatusWasAwaitingAuthorisation;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentStatus.EnsurePaymentStatusWasSchd;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentStatus.ExtractAuthorisedConsentDebtorAccountIspb;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv3.SetPaymentAuthorisationFlowToFidoFlow;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.ScopesAndPermissionsBuilder;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFScopesEnum;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.CallPatchAutomaticPaymentsConsentsEndpointSequence;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.OpenBankingBrazilAutomaticPaymentsPreAuthorizationSteps;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.PostEnrollmentsResourceSteps;
import net.openid.conformance.openbanking_brasil.testmodules.support.warningMessages.TestTimedOut;
import net.openid.conformance.sequence.ConditionSequence;

public abstract class AbstractEnrollmentsApiAutomaticPaymentsAuthorisedTestModule extends AbstractEnrollmentsApiPaymentsCoreTestModule {

	protected boolean isFirstPayment = true;

	@Override
	protected Class<? extends Condition> postPaymentConsentValidator() {
		return null;
	}

	@Override
	protected void addScopesToScopesPermissionsBuilder(ScopesAndPermissionsBuilder scopesAndPermissionsBuilder) {
		scopesAndPermissionsBuilder.addScopes(returnScope(), OPFScopesEnum.NRP_CONSENTS, OPFScopesEnum.OPEN_ID, OPFScopesEnum.PAYMENTS, OPFScopesEnum.RECURRING_PAYMENTS).build();
	}

	@Override
	protected Class<? extends Condition> postPaymentValidator() {
		return null;
	}

	@Override
	protected Class<? extends Condition> getPaymentValidator() {
		return null;
	}

	@Override
	protected ConditionSequence getConsentAndResourceEndpointSequence() {
		return sequenceOf(condition(GetAutomaticPaymentRecurringConsentV2Endpoint.class), condition(GetAutomaticPaymentPixRecurringV2Endpoint.class));
	}

	@Override
	protected void setupResourceEndpoint() {
		callAndStopOnFailure(GetResourceEndpointConfiguration.class);
		callAndStopOnFailure(SetProtectedResourceUrlToSingleResourceEndpoint.class);
		callAndStopOnFailure(ExtractTLSTestValuesFromResourceConfiguration.class);
		callAndContinueOnFailure(ExtractTLSTestValuesFromOBResourceConfiguration.class, Condition.ConditionResult.INFO);
	}

	@Override
	protected void onPostAuthorizationFlowComplete() {
		if (!isEnrollmentsFlowComplete) {
			isEnrollmentsFlowComplete = true;
			configPaymentsFlow();
			performPreAuthorizationSteps();
			callAndStopOnFailure(ResetScopesToConfigured.class);
			makeRefreshTokenCall();
			executeTestSteps();
			onPostAuthorizationFlowComplete();
		} else {
			fireTestFinished();
		}
	}

	@Override
	protected boolean isRecurringPayments() {
		return true;
	}

	@Override
	protected void postAndValidateFidoRegistrationOptions() {
		super.postAndValidateFidoRegistrationOptions();
		env.putObject("enrollments_token", env.getObject("old_access_token"));
	}

	@Override
	protected void configPaymentsFlow() {
		callAndStopOnFailure(AddRecurringPaymentResourceUrlToConfig.class);
		callAndStopOnFailure(consentBodyCondition().getClass());
		callAndStopOnFailure(AddRecurringPaymentConsentRequestBodyToConfig.class);
		callAndStopOnFailure(AddManuLocalInstrument.class);
		callAndStopOnFailure(addAutomaticPaymentToTheResource());
		callAndStopOnFailure(EditRecurringPaymentsConsentBodyToAddDefinedCreditor.class);
		callAndStopOnFailure(setAutomaticPaymentAmount().getClass());
		callAndStopOnFailure(PrepareToPostConsentRequest.class);
		callAndStopOnFailure(SetProtectedResourceUrlToRecurringPaymentsEndpoint.class);
		call(createOBBPreauthSteps());
		configureDictInfo();
	}

	@Override
	protected ConditionSequence createOBBPreauthSteps() {
		return new OpenBankingBrazilAutomaticPaymentsPreAuthorizationSteps(
			addTokenEndpointClientAuthentication,
			false);
	}

	@Override
	protected void configureDictInfo() {
		callAndStopOnFailure(EditRecurringPaymentsBodyToRemoveProxy.class);
		configurePaymentDate();
		configureCreditorFields();
	}

	@Override
	protected void createPostEnrollments() {
		call(createPostEnrollmentsSteps().replace(SetPaymentsScopeOnTokenEndpointRequest.class,
			condition(SetPaymentsAndRecurringPaymentsScopeOnTokenEndpointRequest.class)));
	}

	@Override
	protected void postAndValidateConsent() {
		fetchConsentToCheckStatus("AWAITING_AUTHORISATION", new EnsurePaymentConsentStatusWasAwaitingAuthorisation());
		env.putObject("consents_token", env.getObject("access_token"));
		validateGetConsentResponse();
		updateAutomaticPaymentsRequestBody();
	}

	@Override
	protected void postAndValidateSignOptions() {
		env.putObject("access_token", env.getObject("enrollments_token"));
		super.postAndValidateSignOptions();
	}

	@Override
	protected PostEnrollmentsResourceSteps createPostSignOptionsSteps() {
		return new PostEnrollmentsResourceSteps(
			new PrepareToPostFidoSignOptions(),
			CreateEnrollmentsFidoSignOptionsRecurringRequestBodyToRequestEntityClaims.class
		);
	}

	@Override
	protected ConditionSequence createConsentsAuthoriseSteps() {
		return super.createConsentsAuthoriseSteps().
			replace(PrepareToPostConsentsAuthorize.class,
				condition(PrepareToPostRecurringConsentsAuthorize.class)
			);
	}

	@Override
	protected void getConsentAfterConsentAuthorise() {
		env.putObject("old_access_token", env.getObject("consents_token"));
		super.getConsentAfterConsentAuthorise();
	}

	@Override
	protected ConditionSequence getPixPaymentSequence() {
		return super.getPixPaymentSequence()
			.insertAfter(SetResourceMethodToPost.class,
				condition(SetPaymentAuthorisationFlowToFidoFlow.class))
			.replace(SetProtectedResourceUrlToPaymentsEndpoint.class, condition(SetProtectedResourceUrlToRecurringPaymentsEndpoint.class));
	}

	@Override
	protected void executeFurtherSteps() {
		configureSecondPayment();
		postAndValidateSecondPayment();
	}

	protected void configurePaymentDate() {
		editRecurringPaymentsBodyToSetDate();
		setPaymentReference();
		callAndStopOnFailure(GenerateNewE2EIDBasedOnPaymentDate.class);
	}

	protected void editRecurringPaymentsBodyToSetDate() {
		callAndStopOnFailure(EditRecurringPaymentsBodyToSetDateToFirstPaymentDate.class);
	}

	protected void setPaymentReference() {
		callAndStopOnFailure(SetPaymentReferenceForFirstPayment.class);
	}

	protected void configureCreditorFields() {
		editRecurringPaymentBodyToSetCreditorAccountCondition();
		callAndStopOnFailure(EditRecurringPaymentBodyToSetDocumentIdentificationEqualsToCreditorCpfCnpj.class);
	}

	protected void editRecurringPaymentBodyToSetCreditorAccountCondition() {
		callAndStopOnFailure(EditRecurringPaymentBodyToSetFirstPaymentCreditorAccount.class);
	}

	protected AbstractCreateRecurringConfigurationObject consentBodyCondition() {
		return new CreateAutomaticRecurringConfigurationObjectSemanal();
	}

	protected AbstractSetAutomaticPaymentAmount setAutomaticPaymentAmount() {
		return new SetAutomaticPaymentAmountToFirstPaymentAmount();
	}

	protected void updateAutomaticPaymentsRequestBody() {
		callAndStopOnFailure(AddRecurringConsentIdToPaymentBody.class);
	}

	protected Class<? extends Condition> addAutomaticPaymentToTheResource() {
		return AddAutomaticPaymentToTheResource.class;
	}

	@Override
	protected OPFScopesEnum returnScope() {
		return OPFScopesEnum.RECURRING_PAYMENTS;
	}

	@Override
	protected void fetchConsentToCheckStatus(String status, AbstractEnsurePaymentConsentStatusWas statusCondition) {
		runInBlock(String.format("Checking the created consent - Expecting %s status", status), () -> {
			callAndStopOnFailure(AddJWTAcceptHeader.class);
			callAndStopOnFailure(ExpectJWTResponse.class);
			callAndStopOnFailure(PrepareToFetchConsentRequest.class);
			callAndStopOnFailure(CreateRandomFAPIInteractionId.class);
			callAndStopOnFailure(AddFAPIInteractionIdToResourceEndpointRequest.class, "FAPI1-BASE-6.2.2-5");
			callAndContinueOnFailure(FAPIBrazilCallPaymentConsentEndpointWithBearerTokenAnyMethod.class, Condition.ConditionResult.FAILURE);
			callAndStopOnFailure(statusCondition.getClass(), Condition.ConditionResult.FAILURE);
			callAndContinueOnFailure(ExtractAuthorisedConsentDebtorAccountIspb.class, Condition.ConditionResult.INFO);
		});
	}

	@Override
	protected void postAndValidateConsentAuthorise() {
		runInBlock("Post recurring-consents authorise - Expects 204", () -> {
			env.putBoolean("is_client_data_registration", false);
			callAndStopOnFailure(GenerateFidoClientData.class);
			userAuthorisationCodeAccessToken();
			call(createConsentsAuthoriseSteps());
			callAndContinueOnFailure(EnsureResourceResponseCodeWas204.class, Condition.ConditionResult.FAILURE);
		});
	}

	protected void configureSecondPayment() {
		isFirstPayment = false;
		configureSecondPaymentDate();
		callAndStopOnFailure(setPaymentReferenceForSecondPayment().getClass());
		configureSecondPaymentAmount();
		callAndStopOnFailure(SetLocalInstrumentToAuto.class);
	}

	protected void configureSecondPaymentDate() {
		callAndStopOnFailure(EditRecurringPaymentsBodyToSetDateToTwoDaysInTheFuture.class);
	}

	protected AbstractSetPaymentReference setPaymentReferenceForSecondPayment() {
		return new SetPaymentReferenceForSemanalPaymentV2n2();
	}

	protected void configureSecondPaymentAmount() {
		callAndStopOnFailure(SetAutomaticPaymentAmountTo50Cents.class);
	}

	protected void postAndValidateSecondPayment() {
		userAuthorisationCodeAccessToken();
		runInBlock("Call pix/payments endpoint", () -> {
			callAndStopOnFailure(GenerateNewE2EIDBasedOnPaymentDate.class);
			call(getPixPaymentSequence());
			callAndStopOnFailure(AddMapFromPaymentIdToEndToEndId.class);
		});
		validatePaymentsResponse();
	}

	@Override
	protected void postAndValidatePayment() {
		userAuthorisationCodeAccessToken();
		runInBlock(currentClientString() + "Call pix/payments endpoint", () -> {
			callAndStopOnFailure(SetConsentIdInPaymentsRequestBody.class);
			call(getPixPaymentSequence());
		});
		validatePaymentsResponse();
	}

	@Override
	protected void validatePaymentsResponse() {
		repeatSequence(this::getRepeatSequence)
			.untilTrue("payment_proxy_check_for_reject")
			.trailingPause(30)
			.times(5)
			.onTimeout(sequenceOf(
				condition(TestTimedOut.class),
				condition(ChuckWarning.class)))
			.run();
		validateFinalState();
	}

	@Override
	protected void validateFinalState() {
		if (isFirstPayment) {
			super.validateFinalState();
		} else {
			callAndContinueOnFailure(EnsurePaymentStatusWasSchd.class, Condition.ConditionResult.FAILURE);
		}
	}

	@Override
	public void cleanup() {
		//not required
	}

	@Override
	protected void cleanupEnrollment() {
		callAndContinueOnFailure(SaveEnrollmentsTokenAsOldAccessToken.class, Condition.ConditionResult.INFO);
		super.cleanupEnrollment();
	}

	protected void cleanupRecurringConsent() {
		if (env.getString("consent_id") != null) {
			runInBlock("Patch recurring consent - Revoking if applicable", () -> {
				env.putBoolean("expects_self_link", false);
				useClientCredentialsAccessToken();
				String consentUrl = env.getString("config", "resource.consentUrl");
				String consentId = env.getString("consent_id");
				env.putString("consent_url", String.format("%s/%s", consentUrl, consentId));
				env.putString("http_method", "PATCH");
				call(new CallPatchAutomaticPaymentsConsentsEndpointSequence()
					.skip(PrepareToPatchConsentRequest.class, "URL already set for recurring consent")
					.replace(CreatePatchRecurringPaymentsConsentsForRejectionRequestBody.class,
						condition(CreatePatchRecurringPaymentsConsentsForRevocationWithoutRiskSignalsRequestBody.class)));
			});
		}
	}
}
