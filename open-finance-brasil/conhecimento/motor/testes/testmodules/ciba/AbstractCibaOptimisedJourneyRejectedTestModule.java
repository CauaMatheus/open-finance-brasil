package net.openid.conformance.openbanking_brasil.testmodules.ciba;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.AddAuthReqIdToTokenEndpointRequest;
import net.openid.conformance.condition.client.CallTokenEndpointAndReturnFullResponse;
import net.openid.conformance.condition.client.CheckForFAPIInteractionIdInResourceResponse;
import net.openid.conformance.condition.client.CheckTokenEndpointHttpStatus400;
import net.openid.conformance.condition.client.CreateTokenEndpointRequestForCIBAGrant;
import net.openid.conformance.condition.client.EnsureHttpStatusCodeIs201;
import net.openid.conformance.condition.client.EnsureMatchingFAPIInteractionId;
import net.openid.conformance.condition.client.EnsureNoRefreshTokenInTokenResponse;
import net.openid.conformance.condition.client.ExtractConsentIdFromConsentEndpointResponse;
import net.openid.conformance.condition.client.FAPIBrazilAddConsentIdToClientScope;
import net.openid.conformance.condition.client.FAPIBrazilConsentEndpointResponseValidatePermissions;
import net.openid.conformance.openbanking_brasil.specLoader.consents.BuildPostConsentsRequest;
import net.openid.conformance.openbanking_brasil.specLoader.consents.BuildPostConsentsRequestWithIsLinked;
import net.openid.conformance.openbanking_brasil.testmodules.support.AbstractProductOfferedGate;
import net.openid.conformance.openbanking_brasil.testmodules.support.CheckOffersOptimisedJourney;
import net.openid.conformance.openbanking_brasil.testmodules.support.ciba.CheckErrorFromTokenEndpointResponseErrorAccessDenied;
import net.openid.conformance.openbanking_brasil.testmodules.support.ciba.EnsureNoAccessTokenInTokenResponse;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.consentRejectionValidation.EnsureConsentRejectAspspTechnicalIssue;
import net.openid.conformance.openbanking_brasil.testmodules.support.optimisedJourney.EnsureConsentJourneyIsLinked;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensureErrorResponse.EnsureErrorResponseCodeWasCombinacaoPermissoesIncorreta;
import net.openid.conformance.openbanking_brasil.testmodules.support.resource.EnsureHttpStatusIs422;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.ScopesAndPermissionsBuilder;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFPermissionsEnum;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.CibaConsentRejectionPollingSteps;
import net.openid.conformance.sequence.ConditionSequence;

public abstract class AbstractCibaOptimisedJourneyRejectedTestModule extends AbstractCibaCustomerDataTestModule {

	private static final OPFPermissionsEnum[] OPTIMISED_JOURNEY_PERMISSIONS = {
		OPFPermissionsEnum.ACCOUNTS_READ,
		OPFPermissionsEnum.ACCOUNTS_BALANCES_READ,
		OPFPermissionsEnum.RESOURCES_READ,
		OPFPermissionsEnum.ACCOUNTS_OVERDRAFT_LIMITS_READ
	};

	private static final int REJECTION_POLL_INTERVAL_SECONDS = 30;
	private static final int REJECTION_POLL_ATTEMPTS = 5;

	boolean offersOptimisedJourney;

	@Override
	protected void beforeClientConfiguration() {
		runInBlock("Read the Optimised Journey self-declaration",
			() -> callAndStopOnFailure(CheckOffersOptimisedJourney.class));
		offersOptimisedJourney = "true".equals(env.getString(AbstractProductOfferedGate.IS_PRODUCT_OFFERED_ENV_KEY));
	}

	@Override
	protected void buildConsentPermissions() {
		new ScopesAndPermissionsBuilder(env, eventLog)
			.addPermissions(OPTIMISED_JOURNEY_PERMISSIONS)
			.build();
	}

	@Override
	protected ConditionSequence consentRequestSequence() {
		return super.consentRequestSequence()
			.replace(BuildPostConsentsRequest.class, condition(BuildPostConsentsRequestWithIsLinked.class));
	}

	@Override
	protected ConditionSequence createOBBPreauthSteps() {
		if (offersOptimisedJourney) {
			return super.createOBBPreauthSteps();
		}
		return super.createOBBPreauthSteps()
			.replace(EnsureHttpStatusCodeIs201.class, condition(EnsureHttpStatusIs422.class)
				.onFail(Condition.ConditionResult.FAILURE)
				.dontStopOnFailure())
			.insertAfter(EnsureHttpStatusCodeIs201.class,
				condition(EnsureErrorResponseCodeWasCombinacaoPermissoesIncorreta.class)
					.onFail(Condition.ConditionResult.FAILURE)
					.dontStopOnFailure())
			.skip(FAPIBrazilConsentEndpointResponseValidatePermissions.class, "No consent is created")
			.skip(ExtractConsentIdFromConsentEndpointResponse.class, "No consent is created")
			.skip(FAPIBrazilAddConsentIdToClientScope.class, "No consent is created")
			.skip(CheckForFAPIInteractionIdInResourceResponse.class, "A 422 response does not declare x-fapi-interaction-id")
			.skip(EnsureMatchingFAPIInteractionId.class, "A 422 response does not declare x-fapi-interaction-id");
	}

	@Override
	public void start() {
		if (offersOptimisedJourney) {
			super.start();
			return;
		}
		setStatus(Status.RUNNING);
		performPreAuthorizationSteps();
		fireTestFinished();
	}

	@Override
	protected void performBeforeBackchannelAuthorization() {
		runInBlock("Verify the consent is linked to an Optimised Journey", () -> {
			fetchConsent();
			callAndContinueOnFailure(EnsureConsentJourneyIsLinked.class, Condition.ConditionResult.FAILURE);
		});
	}

	@Override
	protected void performAfterBackchannelAuthorization() {
		runInBlock("Verify the holder rejected the Optimised Journey consent", () -> {
			call(new CibaConsentRejectionPollingSteps(this::repeatSequence,
				REJECTION_POLL_INTERVAL_SECONDS, REJECTION_POLL_ATTEMPTS));
			callAndContinueOnFailure(EnsureConsentRejectAspspTechnicalIssue.class,
				Condition.ConditionResult.FAILURE);
		});
		runInBlock("Verify the token endpoint denies the rejected consent", this::callTokenEndpointExpectingAccessDenied);
	}

	private void callTokenEndpointExpectingAccessDenied() {
		callAndStopOnFailure(CreateTokenEndpointRequestForCIBAGrant.class, "CIBA-10.1");
		callAndStopOnFailure(AddAuthReqIdToTokenEndpointRequest.class, "CIBA-10.1");
		addClientAuthenticationToTokenEndpointRequest();
		env.removeObject("token_endpoint_response");
		callAndStopOnFailure(CallTokenEndpointAndReturnFullResponse.class);
		callAndContinueOnFailure(CheckTokenEndpointHttpStatus400.class, Condition.ConditionResult.FAILURE, "CIBA-11");
		callAndContinueOnFailure(CheckErrorFromTokenEndpointResponseErrorAccessDenied.class,
			Condition.ConditionResult.FAILURE, "CIBA-11");
		callAndContinueOnFailure(EnsureNoAccessTokenInTokenResponse.class, Condition.ConditionResult.FAILURE);
		callAndContinueOnFailure(EnsureNoRefreshTokenInTokenResponse.class, Condition.ConditionResult.FAILURE);
	}
}
