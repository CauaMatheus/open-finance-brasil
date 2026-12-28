package net.openid.conformance.openbanking_brasil.testmodules.support.sequences;

import net.openid.conformance.ConditionSequenceRepeater;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.AddFAPIInteractionIdToResourceEndpointRequest;
import net.openid.conformance.condition.client.CreateRandomFAPIInteractionId;
import net.openid.conformance.openbanking_brasil.testmodules.support.CallConsentEndpointWithBearerTokenAnyHttpMethod;
import net.openid.conformance.openbanking_brasil.testmodules.support.LoadConsentsAccessToken;
import net.openid.conformance.openbanking_brasil.testmodules.support.PrepareToFetchConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.ciba.VerifyConsentRejectedPollingStopCondition;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.CheckForFAPIInteractionIdInConsentResponseIfStatusWas200;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.EnsureMatchingFAPIInteractionIdInConsentResponseIfStatusWas200;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.ensureConsentStatusWas.EnsureConsentWasRejected;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureConsentResponseCodeWas200;
import net.openid.conformance.sequence.AbstractConditionSequence;
import net.openid.conformance.sequence.ConditionSequence;

import java.util.function.Function;
import java.util.function.Supplier;

public class CibaConsentRejectionPollingSteps extends AbstractConditionSequence {

	private final Function<Supplier<ConditionSequence>, ConditionSequenceRepeater> repeatSequenceFactory;
	private final int intervalSeconds;
	private final int attempts;

	public CibaConsentRejectionPollingSteps(
		Function<Supplier<ConditionSequence>, ConditionSequenceRepeater> repeatSequenceFactory,
		int intervalSeconds, int attempts) {
		this.repeatSequenceFactory = repeatSequenceFactory;
		this.intervalSeconds = intervalSeconds;
		this.attempts = attempts;
	}

	@Override
	public void evaluate() {
		repeatSequenceFactory.apply(() -> fetchConsentSequence().then(stopConditionSequence()))
			.untilTrue(VerifyConsentRejectedPollingStopCondition.STOP_POLLING_ENV_KEY)
			.times(attempts)
			.trailingPause(intervalSeconds)
			.onTimeout(onTimeoutSequence())
			.run();
	}

	protected ConditionSequence fetchConsentSequence() {
		return sequenceOf(
			condition(LoadConsentsAccessToken.class),
			condition(PrepareToFetchConsentRequest.class),
			condition(CreateRandomFAPIInteractionId.class),
			condition(AddFAPIInteractionIdToResourceEndpointRequest.class).requirement("FAPI1-BASE-6.2.2-5"),
			condition(CallConsentEndpointWithBearerTokenAnyHttpMethod.class),
			condition(CheckForFAPIInteractionIdInConsentResponseIfStatusWas200.class)
				.onFail(Condition.ConditionResult.FAILURE)
				.dontStopOnFailure()
				.requirements("FAPI-R-6.2.1-11", "FAPI1-BASE-6.2.1-11"),
			condition(EnsureMatchingFAPIInteractionIdInConsentResponseIfStatusWas200.class)
				.onFail(Condition.ConditionResult.FAILURE)
				.dontStopOnFailure()
				.requirement("FAPI1-BASE-6.2.1-11"));
	}

	protected ConditionSequence stopConditionSequence() {
		return sequenceOf(condition(VerifyConsentRejectedPollingStopCondition.class));
	}

	protected ConditionSequence onTimeoutSequence() {
		return sequenceOf(
			condition(EnsureConsentResponseCodeWas200.class)
				.onFail(Condition.ConditionResult.FAILURE)
				.dontStopOnFailure(),
			condition(EnsureConsentWasRejected.class)
				.onFail(Condition.ConditionResult.FAILURE)
				.dontStopOnFailure());
	}
}
