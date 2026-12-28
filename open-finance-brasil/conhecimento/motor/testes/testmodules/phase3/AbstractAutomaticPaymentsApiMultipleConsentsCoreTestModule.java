package net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.abstractModule;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.automaticPayments.AbstractAutomaticPaymentsFunctionalTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.ChuckWarning;
import net.openid.conformance.openbanking_brasil.testmodules.support.EnforceAbsenceOfDebtorAccount;
import net.openid.conformance.openbanking_brasil.testmodules.support.LoadOldValues;
import net.openid.conformance.openbanking_brasil.testmodules.support.SaveOldValues;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetProtectedResourceUrlToConsentSelfEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetProtectedResourceUrlToPaymentsEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetProtectedResourceUrlToSelfEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.AddRiskSignalsManualObjectToPixPaymentBody;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.EnsureRecurringPaymentsJointAccountCpfOrCnpjIsPresent;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.SetProtectedResourceUrlToRecurringPaymentsEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createRecurringConfigurationObject.AbstractCreateRecurringConfigurationObject;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createRecurringConfigurationObject.CreateSweepingRecurringConfigurationObjectWithOnlyAmount;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas200;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas201;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas422;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentStatus.EnsurePaymentStatusWasRcvdOrPatc;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentStatus.ExtractAuthorisedConsentDebtorAccountIspb;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.paymentCheckPollStatus.CheckPaymentPollStatusRcvdOrPatcOrAccpOrAcpdV2;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.ensureErrorResponse.EnsureErrorResponseCodeFieldWasConsentimentoPendeteAutorizacao;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.ensurePaymentConsentStatus.CheckPaymentConsentPollStatusWasPartiallyAccepted;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.ensurePaymentConsentStatus.EnsurePaymentConsentStatusWasPartiallyAccepted;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.CallPixPaymentsEndpointSequence;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.ValidateSelfEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.warningMessages.PaymentStatusAcscPollingTimeout;
import net.openid.conformance.sequence.ConditionSequence;

public abstract class AbstractAutomaticPaymentsApiMultipleConsentsCoreTestModule extends AbstractAutomaticPaymentsFunctionalTestModule {

	protected boolean firstPost = true;
	protected abstract Class<? extends Condition> paymentInitiationErrorValidator();

	@Override
	protected AbstractCreateRecurringConfigurationObject consentBodyCondition() {
		return new CreateSweepingRecurringConfigurationObjectWithOnlyAmount();
	}

	@Override
	protected void performPostAuthorizationFlow() {
		fetchConsentToCheckStatus("PARTIALLY_ACCEPTED", new EnsurePaymentConsentStatusWasPartiallyAccepted());
		env.unmapKey("access_token");
		validateGetConsentResponse();

		eventLog.startBlock(currentClientString() + "Call token endpoint");
		createAuthorizationCodeRequest();
		requestAuthorizationCode();
		requestProtectedResource();
		onPostAuthorizationFlowComplete();
	}

	@Override
	protected ConditionSequence postPaymentValidationSequence() {
		if (firstPost) {
			firstPost = false;
			return sequenceOf(
				condition(paymentInitiationErrorValidator())
					.dontStopOnFailure()
					.onFail(Condition.ConditionResult.FAILURE),
				condition(EnsureErrorResponseCodeFieldWasConsentimentoPendeteAutorizacao.class)
					.dontStopOnFailure()
					.onFail(Condition.ConditionResult.FAILURE)
			);
		}
		return super.postPaymentValidationSequence();
	}

	@Override
	protected void setupResourceEndpoint() {
		super.setupResourceEndpoint();
		env.putBoolean("continue_test", true);
		callAndContinueOnFailure(EnsureRecurringPaymentsJointAccountCpfOrCnpjIsPresent.class, Condition.ConditionResult.WARNING);
		if (!env.getBoolean("continue_test")) {
			fireTestSkipped("Test skipped since no 'Payment consent - Logged User CPF - Multiple Consents Test' was informed.");
		}
	}

	@Override
	protected void configureDictInfo() {
		callAndStopOnFailure(EnforceAbsenceOfDebtorAccount.class);
		callAndStopOnFailure(AddRiskSignalsManualObjectToPixPaymentBody.class);
	}

	@Override
	protected void validateResponse() {
		env.mapKey("endpoint_response","resource_endpoint_response_full");
		call(postPaymentValidationSequence());
		env.unmapKey("endpoint_response");

		useClientCredentialsAccessToken();
		repeatSequence(this::getRepeatConsentSequence)
			.untilTrue("payment_proxy_check_for_reject")
			.trailingPause(30)
			.times(19)
			.validationSequence(this::getPaymentConsentValidationSequence)
			.run();

		userAuthorisationCodeAccessToken();
		eventLog.startBlock(currentClientString() + "Call pix/payments endpoint");
		call(new CallPixPaymentsEndpointSequence()
			.insertAfter(EnsureResourceResponseCodeWas201.class, condition(EnsurePaymentStatusWasRcvdOrPatc.class))
			.replace(SetProtectedResourceUrlToPaymentsEndpoint.class, condition(SetProtectedResourceUrlToRecurringPaymentsEndpoint.class)));
		eventLog.endBlock();

		useClientCredentialsAccessToken();
		eventLog.startBlock(currentClientString() + "Validate response");
		validateSecondPostResponse();
	}

	protected void validateSecondPostResponse() {
		call(postPaymentValidationSequence());

		repeatSequence(this::getRepeatSequence)
			.untilTrue("payment_proxy_check_for_reject")
			.trailingPause(30)
			.times(5)
			.validationSequence(this::getPaymentValidationSequence)
			.onTimeout(sequenceOf(
				condition(PaymentStatusAcscPollingTimeout.class),
				condition(ChuckWarning.class)))
			.run();

		validateFinalState();
	}

	protected ConditionSequence getRepeatConsentSequence() {
		callAndStopOnFailure(SetProtectedResourceUrlToConsentSelfEndpoint.class);
		return new ValidateSelfEndpoint()
			.skip(SetProtectedResourceUrlToSelfEndpoint.class, "The protected resource url was already set")
			.skip(SaveOldValues.class, "Not saving old values")
			.skip(LoadOldValues.class, "Not loading old values")
			.insertAfter(EnsureResourceResponseCodeWas200.class, condition(getConsentPollStatusCondition()))
			.then(
				exec().mapKey(ExtractAuthorisedConsentDebtorAccountIspb.CONSENT_RESPONSE_ENV_KEY, "resource_endpoint_response_full"),
				condition(ExtractAuthorisedConsentDebtorAccountIspb.class).dontStopOnFailure().onFail(Condition.ConditionResult.INFO),
				exec().unmapKey(ExtractAuthorisedConsentDebtorAccountIspb.CONSENT_RESPONSE_ENV_KEY)
			);
	}

	protected Class<? extends Condition> getConsentPollStatusCondition() {
		return CheckPaymentConsentPollStatusWasPartiallyAccepted.class;
	}

	protected ConditionSequence getPaymentConsentValidationSequence() {
		return sequenceOf(
			exec().mapKey("consent_endpoint_response_full", "resource_endpoint_response_full"),
			condition(getPaymentConsentValidator())
				.dontStopOnFailure()
				.onFail(Condition.ConditionResult.FAILURE),
			exec().unmapKey("consent_endpoint_response_full"));
	}

	@Override
	protected ConditionSequence getPixPaymentSequence() {
		return new CallPixPaymentsEndpointSequence()
			.replace(EnsureResourceResponseCodeWas201.class, condition(EnsureResourceResponseCodeWas422.class).dontStopOnFailure().onFail(Condition.ConditionResult.FAILURE))
			.replace(SetProtectedResourceUrlToPaymentsEndpoint.class, condition(SetProtectedResourceUrlToRecurringPaymentsEndpoint.class));
	}

	@Override
	protected Class<? extends Condition> getPaymentPollStatusCondition() {
		return CheckPaymentPollStatusRcvdOrPatcOrAccpOrAcpdV2.class;
	}
}
