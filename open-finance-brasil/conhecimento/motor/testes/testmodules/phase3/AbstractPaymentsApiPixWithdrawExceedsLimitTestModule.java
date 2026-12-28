package net.openid.conformance.openbanking_brasil.testmodules.phase3;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.CheckMatchingCallbackParameters;
import net.openid.conformance.openbanking_brasil.testmodules.support.ValidateStateInAuthorizationResponse;
import net.openid.conformance.condition.client.RejectAuthCodeInAuthorizationEndpointResponse;
import net.openid.conformance.condition.client.RejectStateInUrlQueryForHybridFlow;
import net.openid.conformance.condition.client.ValidateIssIfPresentInAuthorizationResponse;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddBrazilPixPaymentToTheResource;
import net.openid.conformance.openbanking_brasil.testmodules.support.CheckAuthorizationEndpointHasError;
import net.openid.conformance.openbanking_brasil.testmodules.support.LoadOldAccessToken;
import net.openid.conformance.openbanking_brasil.testmodules.support.RemoveConsentIdFromClientScopes;
import net.openid.conformance.openbanking_brasil.testmodules.support.SelectQRDNCodeLocalInstrument;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.AddQrdnPaymentConsentRequestBodyToConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.CaptureBrazilQrdnFss;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.EnsureBrazilQrdnFssMatchesReference;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.EnsureQrdnPayloadJwsModalidadeAlteracaoIsOne;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.SelectFirstBrazilQrdnPaymentConsent;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.SelectQRDNCodePixLocalInstrument;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.SelectSecondBrazilQrdnPaymentConsent;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.ValidateQrdnConfigWithoutRemittance;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.AddTransactionIdentificationFromConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.checkCurrentTime.CheckCurrentTimeBetween6AMAnd8PM;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.AddWithdrawPurposeToConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.rejectionReason.EnsureConsentsRejectionReasonCodeWasValorAcimaLimite;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.setPaymentAmountTo.SetPaymentAmountTo1500BRLOnConsent;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.setPaymentAmountTo.SetPaymentAmountTo1500BRLOnPayment;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.setPaymentAmountTo.SetPaymentAmountTo1501BRLOnConsent;
import net.openid.conformance.openbanking_brasil.testmodules.v2.payments.webhook.EnsureConsentStatusWasRejected;

public abstract class AbstractPaymentsApiPixWithdrawExceedsLimitTestModule extends AbstractOBBrasilPaymentFunctionalTestModule {

	private int batch = 1;

	@Override
	protected void configureDictInfo() {
		callAndStopOnFailure(SelectFirstBrazilQrdnPaymentConsent.class);
		callAndStopOnFailure(ValidateQrdnConfigWithoutRemittance.class);
		callAndStopOnFailure(EnsureQrdnPayloadJwsModalidadeAlteracaoIsOne.class);
		callAndStopOnFailure(CaptureBrazilQrdnFss.class);

		callAndStopOnFailure(SelectSecondBrazilQrdnPaymentConsent.class);
		callAndStopOnFailure(ValidateQrdnConfigWithoutRemittance.class);
		callAndStopOnFailure(EnsureQrdnPayloadJwsModalidadeAlteracaoIsOne.class);
		callAndStopOnFailure(EnsureBrazilQrdnFssMatchesReference.class);

		callAndStopOnFailure(SelectFirstBrazilQrdnPaymentConsent.class);
		callAndStopOnFailure(AddQrdnPaymentConsentRequestBodyToConfig.class);
		callAndStopOnFailure(SetPaymentAmountTo1500BRLOnConsent.class);
		callAndStopOnFailure(SetPaymentAmountTo1500BRLOnPayment.class);
		callAndStopOnFailure(SelectQRDNCodeLocalInstrument.class);
		callAndStopOnFailure(SelectQRDNCodePixLocalInstrument.class);
		callAndStopOnFailure(AddBrazilPixPaymentToTheResource.class);
		callAndStopOnFailure(AddTransactionIdentificationFromConfig.class);
	}

	@Override
	protected void performPreAuthorizationSteps() {
		if (batch == 1) {
			runInBlock("Checking time scenario: current time is between 06:00 and 20:00 (UTC-3)", () ->
				callAndStopOnFailure(CheckCurrentTimeBetween6AMAnd8PM.class));
		}
		super.performPreAuthorizationSteps();
	}

	@Override
	protected void onAuthorizationCallbackResponse() {
		if (batch == 1) {
			super.onAuthorizationCallbackResponse();
		} else {
			callAndContinueOnFailure(CheckMatchingCallbackParameters.class, Condition.ConditionResult.FAILURE);

			callAndContinueOnFailure(RejectStateInUrlQueryForHybridFlow.class, Condition.ConditionResult.FAILURE, "OIDCC-3.3.2.5");

			callAndStopOnFailure(ValidateStateInAuthorizationResponse.class, "OIDCC-3.2.2.5", "JARM-4.4-2");

			callAndContinueOnFailure(ValidateIssIfPresentInAuthorizationResponse.class, Condition.ConditionResult.WARNING, "OAuth2-iss-2");

			callAndStopOnFailure(CheckAuthorizationEndpointHasError.class);

			callAndStopOnFailure(RejectAuthCodeInAuthorizationEndpointResponse.class);

			performPostAuthorizationFlow();
		}
	}

	@Override
	protected void performPostAuthorizationFlow() {
		if (batch == 1) {
			super.performPostAuthorizationFlow();
		} else {
			callAndStopOnFailure(LoadOldAccessToken.class);
			fetchConsentToCheckStatus("REJECTED", new EnsureConsentStatusWasRejected());
			callAndStopOnFailure(getEnsureConsentsRejectionReasonCode());
			validateGetConsentResponse();
			fireTestFinished();
		}
	}

	@Override
	protected void onPostAuthorizationFlowComplete() {
		if (batch == 1) {
			batch++;
			validationStarted = false;
			runInBlock("Switching to the second QRDN and setting payment amount to BRL 1501.00 for second consent", () -> {
				callAndStopOnFailure(RemoveConsentIdFromClientScopes.class);
				callAndStopOnFailure(SelectSecondBrazilQrdnPaymentConsent.class);
				callAndStopOnFailure(ValidateQrdnConfigWithoutRemittance.class);
				callAndStopOnFailure(AddQrdnPaymentConsentRequestBodyToConfig.class);
				callAndStopOnFailure(AddWithdrawPurposeToConsentRequest.class);
				callAndStopOnFailure(SetPaymentAmountTo1501BRLOnConsent.class);
			});
			performAuthorizationFlow();
		} else {
			fireTestFinished();
		}
	}

	protected Class<? extends Condition> getEnsureConsentsRejectionReasonCode() {
		return EnsureConsentsRejectionReasonCodeWasValorAcimaLimite.class;
	}
}
