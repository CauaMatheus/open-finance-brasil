package net.openid.conformance.openbanking_brasil.testmodules.phase3.v5;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.AddFAPIInteractionIdToResourceEndpointRequest;
import net.openid.conformance.condition.client.CreateRandomFAPIInteractionId;
import net.openid.conformance.openbanking_brasil.testmodules.phase3.AbstractOBBrasilPaymentFunctionalTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddBrazilPixPaymentToTheResource;
import net.openid.conformance.openbanking_brasil.testmodules.support.ChuckWarning;
import net.openid.conformance.openbanking_brasil.testmodules.support.ExpectJWTResponse;
import net.openid.conformance.openbanking_brasil.testmodules.support.FAPIBrazilCallPaymentConsentEndpointWithBearerTokenAnyMethod;
import net.openid.conformance.openbanking_brasil.testmodules.support.LoadOldValues;
import net.openid.conformance.openbanking_brasil.testmodules.support.PaymentConsentIdExtractor;
import net.openid.conformance.openbanking_brasil.testmodules.support.PrepareToFetchConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.SaveAccessToken;
import net.openid.conformance.openbanking_brasil.testmodules.support.SaveOldValues;
import net.openid.conformance.openbanking_brasil.testmodules.support.SelectQRESCodeLocalInstrument;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetProtectedResourceUrlToConsentSelfEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetProtectedResourceUrlToSelfEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas200;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.InjectQresPaymentConsentIntoConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.SelectQRESCodePixLocalInstrument;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.ValidateQresConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentConsentStatus.EnsurePaymentConsentStatusWasRejected;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv3.ensureConsentsRejection.EnsureConsentsRejectionReasonCodeWasPermissaoInsuficienteV3;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.SetPaymentsDataToBeJsonArray;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.ensurePaymentConsentStatus.CheckPaymentConsentPollStatusIsRejected;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.EnsurePaymentsConsentMultiAuthorizationCpfOrCnpjIsPresent;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.AddWithdrawPurposeToConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.ValidateSelfEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.warningMessages.TestTimedOut;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.sequence.client.OpenBankingBrazilPreAuthorizationSteps;

public abstract class AbstractPaymentsApiPixConsentsMultiAuthorizationPermissionTestModule extends AbstractOBBrasilPaymentFunctionalTestModule {

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		callAndStopOnFailure(SetPaymentsDataToBeJsonArray.class);
		super.onConfigure(config, baseUrl);
		callAndStopOnFailure(AddWithdrawPurposeToConsentRequest.class);
	}

	@Override
	protected void configureDictInfo() {
		callAndStopOnFailure(ValidateQresConfig.class);
		callAndStopOnFailure(InjectQresPaymentConsentIntoConfig.class);
		callAndStopOnFailure(AddBrazilPixPaymentToTheResource.class);
		callAndStopOnFailure(SelectQRESCodeLocalInstrument.class);
		callAndStopOnFailure(SelectQRESCodePixLocalInstrument.class);

		env.putBoolean("continue_test", true);
		callAndContinueOnFailure(EnsurePaymentsConsentMultiAuthorizationCpfOrCnpjIsPresent.class, Condition.ConditionResult.WARNING);
		if (!env.getBoolean("continue_test")) {
			fireTestSkipped("Test skipped since neither 'Payment consent - Logged User CPF - Multiple Consents Test' nor 'Payment consent - Business Entity CNPJ - Multiple Consents Test' was informed in the test configuration.");
		}
	}

	@Override
	protected ConditionSequence createOBBPreauthSteps() {
		return new OpenBankingBrazilPreAuthorizationSteps(
			isSecondClient(),
			false,
			addTokenEndpointClientAuthentication,
			true,
			false,
			false,
			false);
	}

	@Override
	protected void performPreAuthorizationSteps() {
		call(createOBBPreauthSteps());
		callAndStopOnFailure(SaveAccessToken.class);
		runInBlock(currentClientString() + "Validate consents response", this::validatePostConsentResponse);
	}

	@Override
	protected void performPostAuthorizationFlow() {
		fetchConsentExpecting200();
		env.unmapKey("access_token");
		validateGetConsentResponse();

		env.mapKey("resource_endpoint_response_full", "consent_endpoint_response_full");
		callAndStopOnFailure(getPaymentPollStatusCondition());
		env.unmapKey("resource_endpoint_response_full");

		if (!env.getBoolean("payment_proxy_check_for_reject")) {
			eventLog.startBlock(currentClientString() + "Polling GET Consents endpoint while status is not REJECTED");
			runRepeatSequence();
			eventLog.endBlock();
			env.mapKey("consent_endpoint_response_full", "resource_endpoint_response_full");
		}

		runInBlock("Validate consent status is REJECTED with rejectionReason PERMISSAO_INSUFICIENTE", () -> {
			callAndContinueOnFailure(EnsurePaymentConsentStatusWasRejected.class, Condition.ConditionResult.FAILURE);
			callAndContinueOnFailure(getPaymentConsentValidator(), Condition.ConditionResult.FAILURE);
			callAndContinueOnFailure(EnsureConsentsRejectionReasonCodeWasPermissaoInsuficienteV3.class, Condition.ConditionResult.FAILURE);
			env.unmapKey("consent_endpoint_response_full");
		});

		fireTestFinished();
	}

	protected void fetchConsentExpecting200() {
		runInBlock(currentClientString() + "Checking the created consent - Expecting 200", () -> {
			callAndStopOnFailure(PaymentConsentIdExtractor.class);
			callAndStopOnFailure(ExpectJWTResponse.class);
			callAndStopOnFailure(PrepareToFetchConsentRequest.class);
			callAndStopOnFailure(CreateRandomFAPIInteractionId.class);
			callAndStopOnFailure(AddFAPIInteractionIdToResourceEndpointRequest.class, "FAPI1-BASE-6.2.2-5");
			callAndContinueOnFailure(FAPIBrazilCallPaymentConsentEndpointWithBearerTokenAnyMethod.class, Condition.ConditionResult.FAILURE);
		});
	}

	@Override
	protected ConditionSequence getRepeatSequence() {
		return new ValidateSelfEndpoint()
			.replace(SetProtectedResourceUrlToSelfEndpoint.class, condition(SetProtectedResourceUrlToConsentSelfEndpoint.class))
			.skip(SaveOldValues.class, "Not saving old values")
			.skip(LoadOldValues.class, "Not loading old values")
			.insertAfter(EnsureResourceResponseCodeWas200.class, condition(getPaymentPollStatusCondition()));
	}

	@Override
	protected Class<? extends Condition> getPaymentPollStatusCondition() {
		return CheckPaymentConsentPollStatusIsRejected.class;
	}

	@Override
	protected void runRepeatSequence() {
		repeatSequence(this::getRepeatSequence)
			.untilTrue("payment_proxy_check_for_reject")
			.trailingPause(30)
			.times(20)
			.onTimeout(sequenceOf(
				condition(TestTimedOut.class),
				condition(ChuckWarning.class)))
			.run();
	}
}
