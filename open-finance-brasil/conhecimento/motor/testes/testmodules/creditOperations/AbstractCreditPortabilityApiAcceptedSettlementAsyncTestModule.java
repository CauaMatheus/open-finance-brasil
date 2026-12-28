package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.abstracts;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.EnsurePortabilityEligibleIsTrue;
import net.openid.conformance.openbanking_brasil.testmodules.support.schedules.CancelSchedule;
import net.openid.conformance.openbanking_brasil.testmodules.support.schedules.ScheduleNextWorkingDay10AM;

public abstract class AbstractCreditPortabilityApiAcceptedSettlementAsyncTestModule extends AbstractCreditPortabilityAdditionalPathTestModule {

	protected void schedulingSteps() {
		callAndStopOnFailure(ScheduleNextWorkingDay10AM.class);
	}

	@Override
	protected void onPostAuthorizationFlowComplete() {
		schedulingSteps();
		super.onPostAuthorizationFlowComplete();
	}

	@Override
	protected boolean enableCreateClientCredentialsToken() {
		return true;
	}

	@Override
	protected void handleNoEligibleContractFoundEvent() {
		callAndContinueOnFailure(EnsurePortabilityEligibleIsTrue.class, Condition.ConditionResult.FAILURE);
		callAndStopOnFailure(CancelSchedule.class);
		fireTestFinished();
	}

	@Override
	protected void handleNoSupportedPeriodicityContractFoundEvent() {
		handleNoEligibleContractFoundEvent();
	}

	@Override
	protected boolean enableFvpCompanyDataInPortabilityRequest() {
		return true;
	}
}
