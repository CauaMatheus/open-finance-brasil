package net.openid.conformance.openbanking_brasil.testmodules.enrollments.abstractModule;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.AddFAPIInteractionIdToResourceEndpointRequest;
import net.openid.conformance.condition.client.CallProtectedResource;
import net.openid.conformance.condition.client.CreatePaymentRequestEntityClaims;
import net.openid.conformance.condition.client.CreateRandomFAPIInteractionId;
import net.openid.conformance.condition.client.EnsureMatchingFAPIInteractionId;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.SetPaymentsAndRecurringPaymentsScopeOnTokenEndpointRequest;
import net.openid.conformance.condition.client.SetPaymentsScopeOnTokenEndpointRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddJWTAcceptHeader;
import net.openid.conformance.openbanking_brasil.testmodules.support.ClearContentTypeHeaderForResourceEndpointRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.ClearRequestObjectFromEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetResourceMethodToGet;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.SetProtectedResourceUrlToRecurringPaymentEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.addLocalInstrument.AddManuLocalInstrument;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.AddRecurringConsentIdToPaymentBody;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.webhook.ExtractRecurringPaymentId;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas200;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas201;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas201Or422;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureErrorResponse.AbstractEnsureErrorResponseCodeFieldWas;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureErrorResponse.EnsureErrorResponseCodeFieldWasParametroInvalido;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureErrorResponse.EnsureErrorResponseCodeFieldWasParametroNaoInformado;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentStatus.EnsurePaymentStatusWasRjct;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentsRejection.EnsurePaymentRejectionReasonCodeWasDetalhePagamentoInvalido;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv3.SetPaymentAuthorisationFlowToFidoFlow;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv3.SetPaymentAuthorisationFlowToHybridFlow;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.OIDFJSON;
import org.springframework.http.HttpStatus;

public abstract class AbstractEnrollmentsApiAutomaticPaymentsUnmatchingFieldsTestModule extends AbstractEnrollmentsApiAutomaticPaymentsCoreTestModule {

	protected int amountOfPayments = 2;
	protected int currentPayment = 0;

	@Override
	protected void validateRecurringPaymentsResponse() {
		if (OIDFJSON.getInt(env.getObject("resource_endpoint_response_full").get("status")) == HttpStatus.UNPROCESSABLE_ENTITY.value()) {
			validate422Response();
		} else {
			validate201Response();
		}
	}

	protected void validate422Response() {
		runInBlock("Validate 422 response", () -> {
			env.mapKey(AbstractEnsureErrorResponseCodeFieldWas.RESPONSE_ENV_KEY, "resource_endpoint_response_full");
			if (currentPayment == 1) {
				callAndContinueOnFailure(EnsureErrorResponseCodeFieldWasParametroInvalido.class, Condition.ConditionResult.FAILURE);
			} else if (currentPayment == 2) {
				callAndContinueOnFailure(EnsureErrorResponseCodeFieldWasParametroNaoInformado.class, Condition.ConditionResult.FAILURE);
			}
			env.unmapKey(AbstractEnsureErrorResponseCodeFieldWas.RESPONSE_ENV_KEY);
		});
	}

	protected void validate201Response() {
		runInBlock("Get recurring payments endpoint - Expects 200 with RJCT status for DETALHE_PAGAMENTO_INVALIDO", () -> {
			callAndStopOnFailure(ClearRequestObjectFromEnvironment.class);
			callAndStopOnFailure(ExtractRecurringPaymentId.class);
			callAndStopOnFailure(SetProtectedResourceUrlToRecurringPaymentEndpoint.class);
			callAndStopOnFailure(SetResourceMethodToGet.class);
			callAndStopOnFailure(ClearContentTypeHeaderForResourceEndpointRequest.class);
			callAndStopOnFailure(CreateRandomFAPIInteractionId.class);
			callAndStopOnFailure(AddFAPIInteractionIdToResourceEndpointRequest.class);
			callAndStopOnFailure(AddJWTAcceptHeader.class);
			callAndContinueOnFailure(CallProtectedResource.class, Condition.ConditionResult.FAILURE);
			callAndContinueOnFailure(EnsureResourceResponseCodeWas200.class, Condition.ConditionResult.FAILURE);
			callAndContinueOnFailure(EnsureMatchingFAPIInteractionId.class, Condition.ConditionResult.FAILURE);
			callAndContinueOnFailure(EnsurePaymentStatusWasRjct.class, Condition.ConditionResult.FAILURE);
			callAndContinueOnFailure(EnsurePaymentRejectionReasonCodeWasDetalhePagamentoInvalido.class, Condition.ConditionResult.FAILURE);
		});
	}

	@Override
	protected void executeFurtherSteps() {}

	@Override
	protected void onPostAuthorizationFlowComplete() {
		if (!isEnrollmentsFlowComplete) {
			isEnrollmentsFlowComplete = true;
		}
		if (currentPayment < amountOfPayments) {
			currentPayment++;
			configAutomaticPaymentsFlow();
			eventLog.log(getName(), String.format("Starting execution of payment flow #%d", currentPayment));
			performPreAuthorizationSteps();
			makeRefreshTokenCall();
			executeTestSteps();
			onPostAuthorizationFlowComplete();
		} else {
			fireTestFinished();
		}
	}

	@Override
	protected void configAutomaticPaymentsFlow() {
		callAndStopOnFailure(AddManuLocalInstrument.class);
		super.configAutomaticPaymentsFlow();
	}

	@Override
	protected void configureDictInfo() {
		super.configureDictInfo();
		if (currentPayment == 1) {
			callAndStopOnFailure(SetPaymentAuthorisationFlowToHybridFlow.class);
		} else {
			callAndStopOnFailure(SetPaymentAuthorisationFlowToFidoFlow.class);
		}
	}

	@Override
	protected void createPostEnrollments() {
		call(createPostEnrollmentsSteps().replace(SetPaymentsScopeOnTokenEndpointRequest.class,
			condition(SetPaymentsAndRecurringPaymentsScopeOnTokenEndpointRequest.class)));
	}

	@Override
	protected ConditionSequence getRecurringPaymentsSequence() {
		ConditionSequence sequence = super.getRecurringPaymentsSequence()
			.replace(EnsureResourceResponseCodeWas201.class,
				condition(EnsureResourceResponseCodeWas201Or422.class));

		if (currentPayment == 1) {
			sequence = sequence.insertAfter(
				CreatePaymentRequestEntityClaims.class,
				condition(AddRecurringConsentIdToPaymentBody.class)
			);
		}
		return sequence;
	}

}
