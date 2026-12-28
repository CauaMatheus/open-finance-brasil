package net.openid.conformance.openbanking_brasil.testmodules.enrollments.abstractModule;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.ExtractTLSTestValuesFromOBResourceConfiguration;
import net.openid.conformance.condition.client.ExtractTLSTestValuesFromResourceConfiguration;
import net.openid.conformance.condition.client.GetResourceEndpointConfiguration;
import net.openid.conformance.condition.client.SetProtectedResourceUrlToSingleResourceEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.PrepareToPostConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.SaveAccessToken;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.AddAutomaticPaymentToTheResource;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.AddRecurringPaymentConsentRequestBodyToConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.AddRecurringPaymentResourceUrlToConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.EnsureCreditorIdentificationIsCnpj;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.FAPIBrazilAddRecurringConsentIdToClientScope;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.SetProtectedResourceUrlToRecurringPaymentsEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.addLocalInstrument.AddManuLocalInstrument;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createRecurringConfigurationObject.AbstractCreateRecurringConfigurationObject;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editConsentBody.EditRecurringPaymentsConsentBodyToAddDefinedCreditor;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.EditRecurringPaymentBodyToSetDocumentIdentificationEqualsToCreditorCpfCnpj;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.EditRecurringPaymentBodyToSetFirstPaymentCreditorAccount;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.EditRecurringPaymentsBodyToRemoveProxy;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.GenerateNewE2EIDBasedOnPaymentDate;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.paymentReference.SetPaymentReferenceForFirstPayment;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.setDate.EditRecurringPaymentsBodyToSetDateToFirstPaymentDate;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.setAutomaticPaymentAmount.SetAutomaticPaymentAmountToFirstPaymentAmount;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.SignEnrollmentsRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.createRequestBody.CreateEnrollmentsFidoRegistrationOptionsRequestBody;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.createRequestBody.CreateEnrollmentsFidoSignOptionsRecurringRequestBodyToRequestEntityClaims;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.editRequestBody.EditEnrollmentsRequestBodyToAddEnrollmentNameNoPermission;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.errorResponseCodeFieldWas.EnsureErrorResponseCodeFieldWasPermissaoInvalidaVinculoConsentimento;
import net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.prepareTo.PrepareToPostFidoSignOptions;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas422;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.OpenBankingBrazilAutomaticPaymentsPreAuthorizationSteps;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.PostEnrollmentsResourceSteps;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.PostEnrollmentsSteps;
import net.openid.conformance.sequence.ConditionSequence;

public abstract class AbstractEnrollmentsApiSignOptionsInvalidPermissionTestModule extends AbstractCompleteEnrollmentsApiEnrollmentTestModule {
	@Override
	protected void executeTestSteps() {
		postAndValidateRecurringConsent();

		runInBlock("Call POST sign-options endpoint with the recurringConsentID created - Expect 422 PERMISSAO_INVALIDA_VINCULO_CONSENTIMENTO", () -> {
			callAndContinueOnFailure(CreateEnrollmentsFidoRegistrationOptionsRequestBody.class, Condition.ConditionResult.FAILURE);

			PostEnrollmentsResourceSteps signOptionsSteps = new PostEnrollmentsResourceSteps(
				new PrepareToPostFidoSignOptions(),
				CreateEnrollmentsFidoSignOptionsRecurringRequestBodyToRequestEntityClaims.class,
				true
			);
			env.putObject("access_token", env.getObject("old_access_token_copy"));
			call(signOptionsSteps);
			callAndContinueOnFailure(EnsureResourceResponseCodeWas422.class, Condition.ConditionResult.FAILURE);
			env.mapKey(EnsureErrorResponseCodeFieldWasPermissaoInvalidaVinculoConsentimento.RESPONSE_ENV_KEY, "resource_endpoint_response_full");
			callAndContinueOnFailure(EnsureErrorResponseCodeFieldWasPermissaoInvalidaVinculoConsentimento.class, Condition.ConditionResult.FAILURE);
			env.unmapKey(EnsureErrorResponseCodeFieldWasPermissaoInvalidaVinculoConsentimento.RESPONSE_ENV_KEY);
		});
	}

	protected void postAndValidateRecurringConsent() {
		userAuthorisationCodeAccessToken();

		callAndStopOnFailure(AddRecurringPaymentResourceUrlToConfig.class);
		callAndStopOnFailure(consentBodyCondition().getClass());
		callAndStopOnFailure(AddRecurringPaymentConsentRequestBodyToConfig.class);
		callAndStopOnFailure(GetResourceEndpointConfiguration.class);
		callAndStopOnFailure(SetProtectedResourceUrlToSingleResourceEndpoint.class);
		callAndStopOnFailure(ExtractTLSTestValuesFromResourceConfiguration.class);
		callAndContinueOnFailure(ExtractTLSTestValuesFromOBResourceConfiguration.class, Condition.ConditionResult.INFO);

		callAndStopOnFailure(EnsureCreditorIdentificationIsCnpj.class);
		callAndStopOnFailure(AddManuLocalInstrument.class);
		callAndStopOnFailure(AddAutomaticPaymentToTheResource.class);
		callAndStopOnFailure(SetAutomaticPaymentAmountToFirstPaymentAmount.class);
		callAndStopOnFailure(SetProtectedResourceUrlToRecurringPaymentsEndpoint.class);
		callAndStopOnFailure(EditRecurringPaymentsBodyToRemoveProxy.class);
		callAndStopOnFailure(EditRecurringPaymentsBodyToSetDateToFirstPaymentDate.class);
		callAndStopOnFailure(SetPaymentReferenceForFirstPayment.class);
		callAndStopOnFailure(GenerateNewE2EIDBasedOnPaymentDate.class);
		callAndStopOnFailure(EditRecurringPaymentsConsentBodyToAddDefinedCreditor.class);
		callAndStopOnFailure(EditRecurringPaymentBodyToSetFirstPaymentCreditorAccount.class);
		callAndStopOnFailure(EditRecurringPaymentBodyToSetDocumentIdentificationEqualsToCreditorCpfCnpj.class);

		callAndStopOnFailure(PrepareToPostConsentRequest.class);
		env.putObject("old_access_token_copy", env.getObject("old_access_token"));
		useClientCredentialsAccessToken();
		call(createOBBPreauthSteps()
			.skip(FAPIBrazilAddRecurringConsentIdToClientScope.class, "Recurring consent id is not added to the scope in non-redirect tests"));
		userAuthorisationCodeAccessToken();
		callAndStopOnFailure(SaveAccessToken.class);
		runInBlock(currentClientString() + "Validate consents response", this::validatePostRecurringConsentResponse);
	}

	@Override
	protected ConditionSequence createOBBPreauthSteps() {
		return new OpenBankingBrazilAutomaticPaymentsPreAuthorizationSteps(
			addTokenEndpointClientAuthentication,
			false
		);
	}

	@Override
	protected PostEnrollmentsSteps createPostEnrollmentsSteps() {
		return (PostEnrollmentsSteps) super.createPostEnrollmentsSteps()
			.insertBefore(SignEnrollmentsRequest.class, condition(EditEnrollmentsRequestBodyToAddEnrollmentNameNoPermission.class));
	}

	protected void validatePostRecurringConsentResponse() {
		callAndContinueOnFailure(postRecurringConsentValidator(), Condition.ConditionResult.FAILURE);
	}

	protected abstract Class<? extends Condition> postRecurringConsentValidator();

	protected abstract AbstractCreateRecurringConfigurationObject consentBodyCondition();
}
