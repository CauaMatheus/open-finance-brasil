package net.openid.conformance.openbanking_brasil.testmodules.phase3;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.FAPIBrazilCreatePaymentConsentRequest;
import net.openid.conformance.condition.client.SetPaymentsScopeOnTokenEndpointRequest;
import net.openid.conformance.openbanking_brasil.testmodules.AbstractFvpDcrXConsentsTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.PrepareToPostConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureConsentResponseCodeWas201;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureConsentResponseCodeWas422;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.ensureErrorResponse.EnsureErrorResponseCodeFieldWasPropositoInvalido;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.SetChangePurposeWithScheduleSingle;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.SetImmediatePurposeWithScheduleSingle;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.SetRecurrentScheduledPurposeWithDateToday;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.SetRecurrentScheduledPurposeWithScheduleSingleTomorrow;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.SetSingleScheduledPurposeWithDateToday;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.SetSingleScheduledPurposeWithScheduleDailyTomorrow;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.SetWithdrawPurposeWithScheduleSingle;
import net.openid.conformance.openbanking_brasil.testmodules.support.yacs.InsertBrazilPaymentConsentProdValues;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.TestFailureException;

import java.util.Optional;

public abstract class AbstractFvpPaymentsApiConsentPurposeValidationUnhappyPathTestModule extends AbstractFvpDcrXConsentsTestModule {

	protected abstract Class<? extends Condition> paymentConsentErrorValidator();

	@Override
	protected Class<? extends AbstractCondition> setConsentScopeOnTokenEndpointRequest() {
		return SetPaymentsScopeOnTokenEndpointRequest.class;
	}

	@Override
	protected void insertConsentProdValues() {
		callAndStopOnFailure(InsertBrazilPaymentConsentProdValues.class);
	}

	@Override
	protected void runTests() {
		saveBrazilPaymentConsent();

		runScenario("[1] IMMEDIATE purpose with schedule/single D+2", SetImmediatePurposeWithScheduleSingle.class);
		runScenario("[2] SINGLE_SCHEDULED purpose with date D", SetSingleScheduledPurposeWithDateToday.class);
		runScenario("[3] RECURRENT_SCHEDULED purpose with date D", SetRecurrentScheduledPurposeWithDateToday.class);
		runScenario("[4] WITHDRAW purpose with schedule/single D+2", SetWithdrawPurposeWithScheduleSingle.class);
		runScenario("[5] CHANGE purpose with schedule/single D+2", SetChangePurposeWithScheduleSingle.class);
		runScenario("[6] SINGLE_SCHEDULED purpose with schedule/daily D+1", SetSingleScheduledPurposeWithScheduleDailyTomorrow.class);
		runScenario("[7] RECURRENT_SCHEDULED purpose with schedule/single D+1", SetRecurrentScheduledPurposeWithScheduleSingleTomorrow.class);
	}

	@Override
	protected ConditionSequence getPaymentsConsentSequence() {
		return super.getPaymentsConsentSequence()
			.replace(EnsureConsentResponseCodeWas201.class, condition(EnsureConsentResponseCodeWas422.class).onFail(Condition.ConditionResult.FAILURE));
	}

	private void runScenario(String label, Class<? extends Condition> setupCondition) {
		eventLog.startBlock(label);
		restoreBrazilPaymentConsent();
		callAndStopOnFailure(setupCondition);
		call(consentCreationConditionSequence());
		validateResponse();
		eventLog.endBlock();
	}

	private ConditionSequence consentCreationConditionSequence() {
		return sequenceOf(
			condition(PrepareToPostConsentRequest.class),
			condition(FAPIBrazilCreatePaymentConsentRequest.class),
			sequence(this::getPaymentsConsentSequence)
		);
	}

	private void validateResponse() {
		callAndContinueOnFailure(EnsureErrorResponseCodeFieldWasPropositoInvalido.class, Condition.ConditionResult.FAILURE);
		callAndContinueOnFailure(paymentConsentErrorValidator(), Condition.ConditionResult.FAILURE);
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
}