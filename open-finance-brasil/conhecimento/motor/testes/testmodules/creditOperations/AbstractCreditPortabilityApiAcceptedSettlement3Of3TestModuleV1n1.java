package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.fvp.restricted.v1n1;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.AddScopeToTokenEndpointRequest;
import net.openid.conformance.condition.client.CompareIdTokenClaims;
import net.openid.conformance.condition.client.EnsureAccessTokenValuesAreDifferent;
import net.openid.conformance.condition.client.FAPIBrazilAddConsentIdToClientScope;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.abstracts.AbstractCreditPortabilityApiAcceptedSettlementAsyncScheduledTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.PreparePortabilityRequestV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.GetCreditPortabilityAccountDataOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.GetCreditPortabilityEligibilityOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.GetCreditPortabilityIdentificationOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.PatchCreditPortabilityIdentificationOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.PostCreditPortabilitiesOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.PostCreditPortabilityIdentificationPaymentOASValidatorV1n1;
import net.openid.conformance.sequence.client.RefreshTokenRequestSteps;

public abstract class AbstractCreditPortabilityApiAcceptedSettlement3Of3TestModuleV1n1 extends AbstractCreditPortabilityApiAcceptedSettlementAsyncScheduledTestModule {

	@Override
	protected void requestProtectedResource() {
		performEligibilityRequestFlow();
		fetchTokenAndDeleteConsent(true);
	}

	@Override
	protected void performAuthorizationFlow() {
		extractFromConfig();
		createRefreshToken();
		performPostAuthorizationFlow();
		onPostAuthorizationFlowComplete();
	}

	protected void createRefreshToken() {
		userAuthorisationCodeAccessToken();
		callAndStopOnFailure(FAPIBrazilAddConsentIdToClientScope.class);
		call(new RefreshTokenRequestSteps(false, addTokenEndpointClientAuthentication)
			.skip(EnsureAccessTokenValuesAreDifferent.class, "Will not compare tokens")
			.skip(CompareIdTokenClaims.class, "Will not compare tokens")
			.skip(AddScopeToTokenEndpointRequest.class, "Will not add scopes")
		);
	}

	@Override
	protected void performPostAuthorizationFlow() {
		requestProtectedResource();
	}

	@Override
	protected void schedulingSteps() {}

	@Override
	public void cleanup() {}

	@Override
	protected Class<? extends OpenApiValidator> setGetCreditPortabilityEligibilityOASValidator() {
		return GetCreditPortabilityEligibilityOASValidatorV1n1.class;
	}

	@Override
	protected Class<? extends OpenApiValidator> setPostCreditPortabilityPortabilitiesOASValidator() {
		return PostCreditPortabilitiesOASValidatorV1n1.class;
	}

	@Override
	protected Class<? extends OpenApiValidator> setGetCreditPortabilityAccountDataOASValidator() {
		return GetCreditPortabilityAccountDataOASValidatorV1n1.class;
	}

	@Override
	protected Class<? extends OpenApiValidator> setPostCreditPortabilityIdentificationPaymentOASValidator() {
		return PostCreditPortabilityIdentificationPaymentOASValidatorV1n1.class;
	}

	@Override
	protected Class<? extends OpenApiValidator> setPatchCreditPortabilityIdentificationOASValidator() {
		return PatchCreditPortabilityIdentificationOASValidatorV1n1.class;
	}

	@Override
	protected Class<? extends OpenApiValidator> setGetCreditPortabilityIdentificationDataOASValidator() {
		return GetCreditPortabilityIdentificationOASValidatorV1n1.class;
	}

	@Override
	protected Class<? extends Condition> getCreditPortabilityRequestPreparer() {
		return PreparePortabilityRequestV1n1.class;
	}
}
