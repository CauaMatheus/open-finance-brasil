package net.openid.conformance.openbanking_brasil.testmodules.phase3;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.AddFAPIAuthDateToResourceEndpointRequest;
import net.openid.conformance.condition.client.AddFAPIInteractionIdToResourceEndpointRequest;
import net.openid.conformance.condition.client.CheckForFAPIInteractionIdInResourceResponse;
import net.openid.conformance.condition.client.CreateRandomFAPIInteractionId;
import net.openid.conformance.condition.client.EnsureHttpStatusCodeIs201;
import net.openid.conformance.condition.client.EnsureMatchingFAPIInteractionId;
import net.openid.conformance.condition.client.ExtractConsentIdFromConsentEndpointResponse;
import net.openid.conformance.condition.client.FAPIBrazilAddConsentIdToClientScope;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureConsentResponseCodeWas422;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureErrorResponse.AbstractEnsureErrorResponseCodeFieldWas;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.ensureErrorResponse.EnsureErrorResponseCodeFieldWasPropositoInvalido;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.SetChangePurposeWithScheduleSingle;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.SetImmediatePurposeWithScheduleSingle;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.SetRecurrentScheduledPurposeWithDateToday;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.SetRecurrentScheduledPurposeWithScheduleSingleTomorrow;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.SetSingleScheduledPurposeWithDateToday;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.SetSingleScheduledPurposeWithScheduleDailyTomorrow;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.SetWithdrawPurposeWithScheduleSingle;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.sequence.client.OpenBankingBrazilPreAuthorizationSteps;
import net.openid.conformance.testmodule.TestFailureException;

import java.util.Optional;


public abstract class AbstractPaymentsPurposeValidationUnhappyPathTestModule extends AbstractOBBrasilPaymentFunctionalTestModule {

	protected abstract Class<? extends Condition> paymentConsentErrorValidator();

	@Override
	protected void configureDictInfo() {
		// Not needed in this test
	}

	@Override
	protected void createAuthorizationCodeRequest() {
		// Not needed in this test
	}

	@Override
	protected void requestAuthorizationCode() {
		// Not needed in this test
	}

	@Override
	protected void requestProtectedResource() {
		// Not needed in this test
	}

	@Override
	protected Class<? extends Condition> postPaymentConsentValidator() {
		return paymentConsentErrorValidator();
	}

	@Override
	protected Class<? extends Condition> postPaymentValidator() {
		return paymentConsentErrorValidator();
	}

	@Override
	protected Class<? extends Condition> getPaymentConsentValidator() {
		return paymentConsentErrorValidator();
	}

	@Override
	protected Class<? extends Condition> getPaymentValidator() {
		return paymentConsentErrorValidator();
	}

	@Override
	public void start() {
		setStatus(Status.RUNNING);

		saveBrazilPaymentConsent();

		runInBlock("1. IMMEDIATE purpose with schedule/single D+2", () -> {
			executeUnhappyPath(SetImmediatePurposeWithScheduleSingle.class);
		});

		runInBlock("2. SINGLE_SCHEDULED purpose with date D", () -> {
			executeUnhappyPath(SetSingleScheduledPurposeWithDateToday.class);
		});

		runInBlock("3. RECURRENT_SCHEDULED purpose with date D", () -> {
			executeUnhappyPath(SetRecurrentScheduledPurposeWithDateToday.class);
		});

		runInBlock("4. WITHDRAW purpose with schedule/single D+2", () -> {
			executeUnhappyPath(SetWithdrawPurposeWithScheduleSingle.class);
		});

		runInBlock("5. CHANGE purpose with schedule/single D+2", () -> {
			executeUnhappyPath(SetChangePurposeWithScheduleSingle.class);
		});

		runInBlock("6. SINGLE_SCHEDULED purpose with schedule/daily D+1", () -> {
			executeUnhappyPath(SetSingleScheduledPurposeWithScheduleDailyTomorrow.class);
		});

		runInBlock("7. RECURRENT_SCHEDULED purpose with schedule/single D+1", () -> {
			executeUnhappyPath(SetRecurrentScheduledPurposeWithScheduleSingleTomorrow.class);
		});

		fireTestFinished();
	}

	protected void executeUnhappyPath(Class<? extends Condition> setupCondition) {
		restoreBrazilPaymentConsent();
		callAndStopOnFailure(setupCondition);
		call(postConsentSequence().replace(EnsureHttpStatusCodeIs201.class, condition(EnsureConsentResponseCodeWas422.class)));
		validateErrorMessage();
		env.mapKey(AbstractEnsureErrorResponseCodeFieldWas.RESPONSE_ENV_KEY, "consent_endpoint_response_full");
		callAndContinueOnFailure(EnsureErrorResponseCodeFieldWasPropositoInvalido.class, Condition.ConditionResult.FAILURE);
		env.unmapKey(AbstractEnsureErrorResponseCodeFieldWas.RESPONSE_ENV_KEY);
	}

	protected ConditionSequence postConsentSequence() {
		return new OpenBankingBrazilPreAuthorizationSteps(false, false, addTokenEndpointClientAuthentication, true, false, false, false)
			.insertAfter(AddFAPIAuthDateToResourceEndpointRequest.class,
				sequenceOf(condition(CreateRandomFAPIInteractionId.class),
					condition(AddFAPIInteractionIdToResourceEndpointRequest.class)))
			.skip(ExtractConsentIdFromConsentEndpointResponse.class, "Not needed in this test")
			.skip(FAPIBrazilAddConsentIdToClientScope.class, "Not needed in this test")
			.insertAfter(CheckForFAPIInteractionIdInResourceResponse.class,
				condition(EnsureMatchingFAPIInteractionId.class));
	}

	protected void saveBrazilPaymentConsent() {
		JsonObject brazilPaymentConsent = Optional.ofNullable(env.getElementFromObject("resource", "brazilPaymentConsent"))
			.orElseThrow(() -> new TestFailureException(getId(), "Could not extract brazilPaymentConsent")).getAsJsonObject();

		env.putObject("resource", "brazilPaymentConsentSave", brazilPaymentConsent.deepCopy());
	}

	protected void restoreBrazilPaymentConsent() {
		JsonObject brazilPaymentConsentSave = Optional.ofNullable(env.getElementFromObject("resource", "brazilPaymentConsentSave"))
			.orElseThrow(() -> new TestFailureException(getId(), "Could not extract brazilPaymentConsentSave")).getAsJsonObject();

		env.putObject("resource", "brazilPaymentConsent", brazilPaymentConsentSave.deepCopy());
	}

	protected void validateErrorMessage() {
		callAndContinueOnFailure(paymentConsentErrorValidator(), Condition.ConditionResult.FAILURE);
	}
}
