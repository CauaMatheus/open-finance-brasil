package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.abstracts;


import net.openid.conformance.ConditionSequenceRepeater;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.AddFAPIAuthDateToResourceEndpointRequest;
import net.openid.conformance.condition.client.AddFAPIInteractionIdToResourceEndpointRequest;
import net.openid.conformance.condition.client.CreateRandomFAPIInteractionId;
import net.openid.conformance.condition.client.FAPIBrazilAddExpirationToConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.CallConsentEndpointWithBearerTokenAnyHttpMethod;
import net.openid.conformance.openbanking_brasil.testmodules.support.ChuckWarning;
import net.openid.conformance.openbanking_brasil.testmodules.support.ClearIdempotencyKeyHeaderForResourceEndpointRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.ConsentIdExtractor;
import net.openid.conformance.openbanking_brasil.testmodules.support.LoadConsentsAccessToken;
import net.openid.conformance.openbanking_brasil.testmodules.support.LoadOldAccessToken;
import net.openid.conformance.openbanking_brasil.testmodules.support.PrepareToFetchConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.SaveAccessToken;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.addExpirationToConsentRequest.AddExpirationPlus5MinutesToConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.consentRejectionValidation.EnsureConsentMaxDateRevoked;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.consents.v3n3.GetConsentOASValidatorV3n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.warningMessages.TestTimedOut;
import net.openid.conformance.sequence.ConditionSequence;

public abstract class AbstractCreditPortabilityExpiredConsentTestModule extends AbstractCreditPortabilityCorePathTestModule {

	@Override
	protected void requestProtectedResource() {
		super.requestProtectedResource();
		callAndStopOnFailure(LoadConsentsAccessToken.class);
		ConditionSequenceRepeater repeatSequence = repeatSequence(() -> getPreConsentWithBearerTokenSequence()
			.then(getValidateConsentResponsePollingSequence()))
			.times(12)
			.trailingPause(30)
			.untilTrue("code_returned")
			.onTimeout(sequenceOf(
				condition(TestTimedOut.class),
				condition(ChuckWarning.class)));

		repeatSequence.run();

		env.mapKey("old_access_token", "authorization_code_access_token");
		callAndStopOnFailure(LoadOldAccessToken.class);
		callAndStopOnFailure(SaveAccessToken.class);
		performPortabilityRequestFlow(getPortabilityRequestTitle(), false);
		env.unmapKey("old_access_token");
	}

	protected ConditionSequence getPreConsentWithBearerTokenSequence(){
		return sequenceOf(
			condition(ConsentIdExtractor.class),
			condition(PrepareToFetchConsentRequest.class),
			condition(ClearIdempotencyKeyHeaderForResourceEndpointRequest.class),
			condition(CreateRandomFAPIInteractionId.class),
			condition(AddFAPIInteractionIdToResourceEndpointRequest.class),
			condition(AddFAPIAuthDateToResourceEndpointRequest.class),
			condition(CallConsentEndpointWithBearerTokenAnyHttpMethod.class)
		);
	}

	protected ConditionSequence getValidateConsentResponsePollingSequence(){
		return sequenceOf(
			condition(getConsentValidator()),
			condition(EnsureConsentMaxDateRevoked.class)
		);
	}

	protected Class<? extends Condition> getConsentValidator() {
		return GetConsentOASValidatorV3n3.class;
	}

	@Override
	protected ConditionSequence createOBBPreauthSteps() {
		return super.createOBBPreauthSteps()
			.replace(FAPIBrazilAddExpirationToConsentRequest.class,
				condition(AddExpirationPlus5MinutesToConsentRequest.class));
	}
}
