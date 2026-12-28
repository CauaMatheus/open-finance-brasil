package net.openid.conformance.openbanking_brasil.testmodules.support.sequences;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.AddFAPIInteractionIdToResourceEndpointRequest;
import net.openid.conformance.condition.client.CreateRandomFAPIInteractionId;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.ensureConsentStatusWas.EnsureConsentWasAuthorised;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.simplifiedConsents.AddCustomerUserAgentHeader;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.simplifiedConsents.AddDummyCustomerIpAddress;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.simplifiedConsents.CallConsentExtensionEndpointWithBearerTokenAnyMethod;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.simplifiedConsents.CreateDefiniteConsentExpiryTime;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.simplifiedConsents.EnsureConsentStatusUpdateTimeHasNotChanged;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.simplifiedConsents.FAPIBrazilOpenBankingCreateConsentExtensionRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.simplifiedConsents.PrepareToPostConsentExtension;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.simplifiedConsents.ValidateExtensionExpirationTimeReturned;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureConsentResponseCodeWas201;
import net.openid.conformance.sequence.AbstractConditionSequence;

public class CallPostConsentExtensionsSequence extends AbstractConditionSequence {
	@Override
	public void evaluate() {
		callAndStopOnFailure(PrepareToPostConsentExtension.class);
		callAndStopOnFailure(CreateDefiniteConsentExpiryTime.class);
		callAndStopOnFailure(FAPIBrazilOpenBankingCreateConsentExtensionRequest.class);
		callAndStopOnFailure(PrepareToPostConsentExtension.class);
		callAndStopOnFailure(AddDummyCustomerIpAddress.class);
		callAndStopOnFailure(AddCustomerUserAgentHeader.class);
		callAndStopOnFailure(CreateRandomFAPIInteractionId.class);
		callAndStopOnFailure(AddFAPIInteractionIdToResourceEndpointRequest.class, "FAPI1-BASE-6.2.2-5");
		callAndContinueOnFailure(CallConsentExtensionEndpointWithBearerTokenAnyMethod.class, Condition.ConditionResult.FAILURE);
		call(exec().mapKey("resource_endpoint_response_full", "consent_endpoint_response_full"));
		callAndStopOnFailure(EnsureConsentResponseCodeWas201.class, Condition.ConditionResult.FAILURE);
		callAndStopOnFailure(ValidateExtensionExpirationTimeReturned.class);
		callAndContinueOnFailure(EnsureConsentWasAuthorised.class, Condition.ConditionResult.FAILURE);
		call(exec().unmapKey("resource_endpoint_response_full"));
		callAndStopOnFailure(EnsureConsentStatusUpdateTimeHasNotChanged.class, Condition.ConditionResult.FAILURE);
	}
}
