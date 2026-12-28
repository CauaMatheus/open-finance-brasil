package net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.payments;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.AbstractAlphanumericCnpjPaymentsTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.ChuckWarning;
import net.openid.conformance.openbanking_brasil.testmodules.support.EnforceAbsenceOfDebtorAccount;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.EnsurePaymentsConsentMultiAuthorizationCpfOrCnpjIsPresent;
import net.openid.conformance.openbanking_brasil.testmodules.support.LoadOldValues;
import net.openid.conformance.openbanking_brasil.testmodules.support.RemoveProxyFromConsentConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.RemoveProxyFromPaymentConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.SaveOldValues;
import net.openid.conformance.openbanking_brasil.testmodules.support.SelectMANUCodeLocalInstrument;
import net.openid.conformance.openbanking_brasil.testmodules.support.SelectMANUCodePixLocalInstrument;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetProtectedResourceUrlToConsentSelfEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetProtectedResourceUrlToPaymentsEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetProtectedResourceUrlToSelfEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas200;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas201;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas422;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentConsentStatus.EnsurePaymentConsentStatusWasAuthorised;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.paymentCheckPollStatus.CheckPaymentPollStatusRcvdOrAccpOrAcpdV2;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.EnsureExpirationDateTime;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.SetPaymentsDataToBeJsonArray;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.ensureErrorResponse.EnsureErrorResponseCodeFieldWasConsentimentoPendeteAutorizacao;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.ensurePaymentConsentStatus.CheckPaymentConsentPollStatusWasPartiallyAccepted;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.ensurePaymentConsentStatus.EnsurePaymentConsentStatusWasPartiallyAccepted;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.RemoveIbgeTownCodeFromPaymentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.AddImmediatePurposeToConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.CallPixPaymentsEndpointSequence;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.ValidateSelfEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.warningMessages.TestTimedOut;
import net.openid.conformance.sequence.ConditionSequence;

public abstract class AbstractPaymentsApiMultipleConsentsConditionalAlphanumericCnpjTestModule extends AbstractAlphanumericCnpjPaymentsTestModule {

	protected boolean firstPost = true;

	protected abstract Class<? extends Condition> paymentInitiationErrorValidator();

	@Override
	protected void setupResourceEndpoint() {
		super.setupResourceEndpoint();
		env.putBoolean("continue_test", true);
		callAndContinueOnFailure(EnsurePaymentsConsentMultiAuthorizationCpfOrCnpjIsPresent.class, Condition.ConditionResult.WARNING);
		if (!env.getBoolean("continue_test")) {
			fireTestSkipped("Test skipped since no 'Payment consent - Logged User CPF - Multiple Consents Test' was informed.");
		}
		// This is the alphanumeric CNPJ test: without a CNPJ joint account there is no businessEntity CNPJ to validate
		// as alphanumeric, so the CNPJ field is required (not merely CPF-or-CNPJ).
		if (env.getElementFromObject("config", "conditionalResources.brazilCnpjJointAccount") == null) {
			fireTestSkipped("Test skipped since no 'Payment consent - CNPJ - Multiple Consents Test' was informed; an alphanumeric CNPJ is required for this test.");
		}
	}

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		callAndStopOnFailure(SetPaymentsDataToBeJsonArray.class);
		super.onConfigure(config, baseUrl);
		callAndStopOnFailure(AddImmediatePurposeToConsentRequest.class);
		callAndStopOnFailure(RemoveIbgeTownCodeFromPaymentRequest.class);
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

		fetchConsentToCheckStatus("AUTHORISED", new EnsurePaymentConsentStatusWasAuthorised());

		userAuthorisationCodeAccessToken();
		eventLog.startBlock(currentClientString() + "Call pix/payments endpoint");
		callAndStopOnFailure(SetProtectedResourceUrlToPaymentsEndpoint.class);
		call(new CallPixPaymentsEndpointSequence());
		eventLog.endBlock();

		eventLog.startBlock(currentClientString() + "Validate response");
		validateSecondPostResponse();
	}

	protected void validateSecondPostResponse() {
		call(postPaymentValidationSequence());
		useClientCredentialsAccessToken();

		repeatSequence(this::getRepeatSequence)
			.untilTrue("payment_proxy_check_for_reject")
			.trailingPause(30)
			.times(5)
			.validationSequence(this::getPaymentValidationSequence)
			.onTimeout(sequenceOf(
				condition(TestTimedOut.class),
				condition(ChuckWarning.class)))
			.run();

		validateFinalState();
	}

	protected ConditionSequence getRepeatConsentSequence() {
		return new ValidateSelfEndpoint()
			.replace(SetProtectedResourceUrlToSelfEndpoint.class, condition(SetProtectedResourceUrlToConsentSelfEndpoint.class))
			.skip(SaveOldValues.class, "Not saving old values")
			.skip(LoadOldValues.class, "Not loading old values")
			.insertAfter(EnsureResourceResponseCodeWas200.class, condition(getConsentPollStatusCondition()));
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
			exec().unmapKey("consent_endpoint_response_full")
		);
	}

	@Override
	protected void configureDictInfo() {
		callAndStopOnFailure(EnforceAbsenceOfDebtorAccount.class);
		// DICT would need a homologated pix key bound to an alphanumeric CNPJ, which does not exist yet, so use MANU:
		// keep the injected creditor, flip localInstrument to MANU and drop the proxy.
		callAndStopOnFailure(SelectMANUCodeLocalInstrument.class);
		callAndStopOnFailure(SelectMANUCodePixLocalInstrument.class);
		callAndStopOnFailure(RemoveProxyFromConsentConfig.class);
		callAndStopOnFailure(RemoveProxyFromPaymentConfig.class);
	}

	@Override
	protected void validatePostConsentResponse() {
		super.validatePostConsentResponse();
		env.mapKey("resource_endpoint_response_full", "consent_endpoint_response_full");
		validateBusinessEntityCnpjIfPresent();
		env.unmapKey("resource_endpoint_response_full");
	}

	@Override
	protected void validateGetConsentResponse() {
		super.validateGetConsentResponse();
		env.mapKey("resource_endpoint_response_full", "consent_endpoint_response_full");
		callAndContinueOnFailure(EnsureExpirationDateTime.class, Condition.ConditionResult.FAILURE);
		validateBusinessEntityCnpjIfPresent();
		callAndContinueOnFailure(validateCnpjAtPath("$.data.creditor.cpfCnpj"), Condition.ConditionResult.FAILURE);
		env.unmapKey("resource_endpoint_response_full");
	}

	// businessEntity is only sent when the PJ CNPJ joint-account field was filled in the configuration.
	protected void validateBusinessEntityCnpjIfPresent() {
		if (env.getElementFromObject("config", "conditionalResources.brazilCnpjJointAccount") != null) {
			callAndContinueOnFailure(validateCnpjAtPath("$.data.businessEntity.document.identification"), Condition.ConditionResult.FAILURE);
		}
	}

	@Override
	protected ConditionSequence getPixPaymentSequence() {
		return new CallPixPaymentsEndpointSequence()
			.replace(EnsureResourceResponseCodeWas201.class, condition(EnsureResourceResponseCodeWas422.class));
	}

	@Override
	protected Class<? extends Condition> getPaymentPollStatusCondition() {
		return CheckPaymentPollStatusRcvdOrAccpOrAcpdV2.class;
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

}
