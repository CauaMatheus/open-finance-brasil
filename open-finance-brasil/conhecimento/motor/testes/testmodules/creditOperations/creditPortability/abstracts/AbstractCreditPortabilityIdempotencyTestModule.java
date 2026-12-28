package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.abstracts;

import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.EnsurePortabilityIdempotentResponseMatchesFirst;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.ExtractTimeSensitiveFieldsFromPayload;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.SaveFirstPortabilityResponseIdentity;

public abstract class AbstractCreditPortabilityIdempotencyTestModule extends AbstractCreditPortabilityCorePathTestModule {

	@Override
	protected void requestProtectedResource() {
		super.requestProtectedResource();
		callAndStopOnFailure(SaveFirstPortabilityResponseIdentity.class);
		callAndStopOnFailure(ExtractTimeSensitiveFieldsFromPayload.class);
		String title = "Call the POST /portabilities endpoint with same x-idempotency-key and payload as previous request";
		performPortabilityRequestFlowWithExistingIdempotencyKey(title, false);
		callAndStopOnFailure(EnsurePortabilityIdempotentResponseMatchesFirst.class);

		title = "Call the POST /portabilities endpoint with same x-idempotency-key but different payload from previous request";
		performPortabilityRequestFlowWithExistingIdempotencyKey(title, true);
	}

}
