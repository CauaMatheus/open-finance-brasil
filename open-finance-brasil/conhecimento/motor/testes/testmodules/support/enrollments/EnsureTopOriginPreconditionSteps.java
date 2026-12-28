package net.openid.conformance.openbanking_brasil.testmodules.support.enrollments;

import net.openid.conformance.sequence.AbstractConditionSequence;

public class EnsureTopOriginPreconditionSteps extends AbstractConditionSequence {

	@Override
	public void evaluate() {
		callAndStopOnFailure(SetCrossOriginTrueAndTopOriginFromConfig.class);
		callAndStopOnFailure(EnsureTopOriginIsRegisteredAndDiffersFromOrigin.class);
	}
}
