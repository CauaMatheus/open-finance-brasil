package net.openid.conformance.openbanking_brasil.testmodules.support.sequences;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.ConditionSequenceRepeater;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetProtectedResourceUrlPageSize25;
import net.openid.conformance.sequence.ConditionSequence;

import java.util.function.Function;
import java.util.function.Supplier;

public class PollApiRootToExtractEveryIdFromEveryPageSize25 extends PollApiRootToExtractEveryIdFromEveryPage {


	public PollApiRootToExtractEveryIdFromEveryPageSize25(Function<Supplier<ConditionSequence>, ConditionSequenceRepeater> repeatSequenceFactory, Class<? extends Condition> idExtractingCondition) {
		super(repeatSequenceFactory, idExtractingCondition);
	}

	@Override
	protected Class<? extends Condition> pageSizeCondition() {
		return SetProtectedResourceUrlPageSize25.class;
	}
}
