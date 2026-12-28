package net.openid.conformance.openbanking_brasil.testmodules.support.sequences;

import net.openid.conformance.ConditionSequenceRepeater;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.AddFAPIAuthDateToResourceEndpointRequest;
import net.openid.conformance.condition.client.AddFAPIInteractionIdToResourceEndpointRequest;
import net.openid.conformance.condition.client.AddIpV4FapiCustomerIpAddressToResourceEndpointRequest;
import net.openid.conformance.condition.client.CallProtectedResource;
import net.openid.conformance.condition.client.CreateEmptyResourceEndpointRequestHeaders;
import net.openid.conformance.condition.client.CreateRandomFAPIInteractionId;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetProtectedResourceUrlPageSize1000;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetProtectedResourceUrlToNextOrStopPolling;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas202;
import net.openid.conformance.openbanking_brasil.testmodules.support.warningMessages.ResourcesApiPollingTimeout;
import net.openid.conformance.sequence.AbstractConditionSequence;
import net.openid.conformance.sequence.ConditionSequence;

import java.util.function.Function;
import java.util.function.Supplier;

public class PollApiRootToExtractEveryIdFromEveryPage extends AbstractConditionSequence {

	protected final Function<Supplier<ConditionSequence>, ConditionSequenceRepeater> repeatSequenceFactory;
    protected final Class<? extends Condition> idExtractingCondition;


    public PollApiRootToExtractEveryIdFromEveryPage(Function<Supplier<ConditionSequence>, ConditionSequenceRepeater> repeatSequenceFactory, Class<? extends Condition> idExtractingCondition) {
        this.repeatSequenceFactory = repeatSequenceFactory;
        this.idExtractingCondition = idExtractingCondition;
    }

    @Override
    public void evaluate() {
        ConditionSequenceRepeater repeatSequence = repeatSequenceFactory.apply(
            () -> getPreCallProtectedResourceSequence()
                .then(getPollingSequence()))
            .untilTrue("is_last_page")
            .times(30)
            .trailingPause(1)
            .onTimeout(sequenceOf(
                condition(EnsureResourceResponseCodeWas202.class),
                condition(ResourcesApiPollingTimeout.class)));

        repeatSequence.run();
    }

    protected ConditionSequence getPreCallProtectedResourceSequence() {
        return sequenceOf(
            condition(CreateEmptyResourceEndpointRequestHeaders.class),
            condition(AddFAPIAuthDateToResourceEndpointRequest.class),
            condition(AddIpV4FapiCustomerIpAddressToResourceEndpointRequest.class),
            condition(CreateRandomFAPIInteractionId.class),
            condition(AddFAPIInteractionIdToResourceEndpointRequest.class),
			condition(pageSizeCondition()),
            condition(CallProtectedResource.class),
            condition(idExtractingCondition)
        );
    }

    protected ConditionSequence getPollingSequence() {
        return sequenceOf(
            condition(SetProtectedResourceUrlToNextOrStopPolling.class)
        );
    }

	protected Class<? extends Condition> pageSizeCondition() {
		return SetProtectedResourceUrlPageSize1000.class;
	}
}
