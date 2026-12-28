package net.openid.conformance.openbanking_brasil.testmodules.support.sequences;

import net.openid.conformance.ConditionSequenceRepeater;
import net.openid.conformance.condition.client.AddFAPIAuthDateToResourceEndpointRequest;
import net.openid.conformance.condition.client.AddFAPIInteractionIdToResourceEndpointRequest;
import net.openid.conformance.condition.client.AddIpV4FapiCustomerIpAddressToResourceEndpointRequest;
import net.openid.conformance.condition.client.CallProtectedResource;
import net.openid.conformance.condition.client.CreateEmptyResourceEndpointRequestHeaders;
import net.openid.conformance.condition.client.CreateRandomFAPIInteractionId;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas200or202;
import net.openid.conformance.openbanking_brasil.testmodules.support.resourcesAPI.ResourcesApiPollingTimeoutUnlessPollingStopped;
import net.openid.conformance.openbanking_brasil.testmodules.support.resourcesAPI.SetResourcesPollingPauseIfStatusWas202;
import net.openid.conformance.sequence.AbstractConditionSequence;
import net.openid.conformance.sequence.ConditionSequence;

import java.util.function.Function;
import java.util.function.Supplier;

public class ResourceApiV2PollingSteps extends AbstractConditionSequence {

	private final Function<Supplier<ConditionSequence>, ConditionSequenceRepeater> repeatSequenceFactory;
	private final int trailingPause;
	private final int times;
	private final boolean failOnTimeout;


	public ResourceApiV2PollingSteps(Function<Supplier<ConditionSequence>, ConditionSequenceRepeater> repeatSequenceFactory) {
		this.repeatSequenceFactory = repeatSequenceFactory;
		this.trailingPause = 10;
		this.times = 4;
		this.failOnTimeout = true;
	}

	public ResourceApiV2PollingSteps(Function<Supplier<ConditionSequence>, ConditionSequenceRepeater> repeatSequenceFactory, int trailingPause, int times, boolean failOnTimeout) {
		this.repeatSequenceFactory = repeatSequenceFactory;
		this.trailingPause = trailingPause;
		this.times = times;
		this.failOnTimeout = failOnTimeout;
	}


	@Override
	public void evaluate() {

		ConditionSequenceRepeater repeatSequence;
		repeatSequence = repeatSequenceFactory.apply(
			() -> getPreCallProtectedResourceSequence()
			.then(getPollingSequence()))
			.untilTrue(VerifyResourcePollingSequenceStopCondition.STOP_POLLING_ENV_KEY)
			.times(times)
			.onTimeout(getOnTimeoutSequence());

		repeatSequence.run();
	}

	protected ConditionSequence getPreCallProtectedResourceSequence() {
		return sequenceOf(
			condition(CreateEmptyResourceEndpointRequestHeaders.class),
			condition(AddFAPIAuthDateToResourceEndpointRequest.class),
			condition(AddIpV4FapiCustomerIpAddressToResourceEndpointRequest.class),
			condition(CreateRandomFAPIInteractionId.class),
			condition(AddFAPIInteractionIdToResourceEndpointRequest.class),
			condition(CallProtectedResource.class)
		);
	}

	protected ConditionSequence getPollingSequence() {
		ConditionSequence conditionSequence = sequenceOf(
			condition(VerifyResourcePollingSequenceStopCondition.class),
			condition(new SetResourcesPollingPauseIfStatusWas202(trailingPause)));
		return conditionSequence;
	}

	protected ConditionSequence getOnTimeoutSequence() {
		ConditionSequence onTimeoutSequence = sequenceOf(condition(EnsureResourceResponseCodeWas200or202.class));
		if (failOnTimeout) {
			onTimeoutSequence.insertAfter(EnsureResourceResponseCodeWas200or202.class, condition(ResourcesApiPollingTimeoutUnlessPollingStopped.class));
		}
		return onTimeoutSequence;
	}
}
