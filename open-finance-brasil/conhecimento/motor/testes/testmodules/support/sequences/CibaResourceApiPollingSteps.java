package net.openid.conformance.openbanking_brasil.testmodules.support.sequences;

import net.openid.conformance.ConditionSequenceRepeater;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.testmodules.support.resourcesAPI.CheckForFAPIInteractionIdInResourceResponseIfStatusWas200Or202;
import net.openid.conformance.openbanking_brasil.testmodules.support.resourcesAPI.EnsureMatchingFAPIInteractionIdIfStatusWas200Or202;
import net.openid.conformance.sequence.ConditionSequence;

import java.util.function.Function;
import java.util.function.Supplier;

public class CibaResourceApiPollingSteps extends ResourceApiV2PollingSteps {

	public CibaResourceApiPollingSteps(Function<Supplier<ConditionSequence>, ConditionSequenceRepeater> repeatSequenceFactory, int trailingPause, int times, boolean failOnTimeout) {
		super(repeatSequenceFactory, trailingPause, times, failOnTimeout);
	}

	@Override
	protected ConditionSequence getPollingSequence() {
		return sequenceOf(
			condition(CheckForFAPIInteractionIdInResourceResponseIfStatusWas200Or202.class)
				.onFail(Condition.ConditionResult.FAILURE)
				.dontStopOnFailure()
				.requirements("FAPI-R-6.2.1-11", "FAPI1-BASE-6.2.1-11"),
			condition(EnsureMatchingFAPIInteractionIdIfStatusWas200Or202.class)
				.onFail(Condition.ConditionResult.FAILURE)
				.dontStopOnFailure()
				.requirement("FAPI1-BASE-6.2.1-11"))
			.then(super.getPollingSequence());
	}
}
