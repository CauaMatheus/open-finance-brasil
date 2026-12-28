package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.abstracts;

import net.openid.conformance.condition.as.CreateFapiInteractionIdIfNeeded;
import net.openid.conformance.condition.client.AddFAPIInteractionIdToResourceEndpointRequest;
import net.openid.conformance.condition.client.CallProtectedResource;
import net.openid.conformance.condition.client.FAPIBrazilExtractClientMTLSCertificateSubject;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.ContractCreditPortabilityEligibilityStatusEnum;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.ContractCreditPortabilityStatusEnum;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.EnsureContractStatusWasPendingOrAcceptedSettlementInProgress;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.EnsureCountIterationIsLessThan2;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.EnsurePortabilityEligibleIsTrue;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.ExtractContractStatus;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.SetProtectedResourceUrlToCreditPortabilityStatus;
import net.openid.conformance.openbanking_brasil.testmodules.support.ClearRequestObjectFromEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetResourceMethodToGet;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetCreditPortabilityV1Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas200;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.AddJWTAcceptHeaderRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.schedules.ScheduleNextDay0AM;
import net.openid.conformance.openbanking_brasil.testmodules.support.schedules.SelfScheduleNextWorkingDay10AM;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.OpenApiValidatorSequence;
import net.openid.conformance.testmodule.Environment;

public abstract class AbstractCreditPortabilityApiAcceptedSettlementAsyncScheduledTestModule extends AbstractCreditPortabilityApiAcceptedSettlementAsyncTestModule {

	protected boolean statusIsStillPending = false;

	@Override
	protected void performAuthorizationFlow() {
		extractFromConfig();
		createClientCredentialsToken();
		performPostAuthorizationFlow();
		onPostAuthorizationFlowComplete();
	}

	@Override
	protected void schedulingSteps() {
		if (statusIsStillPending) {
			callAndStopOnFailure(SelfScheduleNextWorkingDay10AM.class);
		}
		else {
			callAndStopOnFailure(ScheduleNextDay0AM.class);
		}
	}

	@Override
	protected void performPostAuthorizationFlow() {
		useClientCredentialsAccessToken();
		requestProtectedResource();
	}

	protected void extractFromConfig() {
		String consentId = getFieldFromConfig(env, "consent_id");
		String portabilityId = getFieldFromConfig(env, "portability_id");
		String refreshToken = getFieldFromConfig(env, "refresh_token");
		String clientId = getFieldFromConfig(env, "client_id");
		String countIteration = getFieldFromConfig(env, "count_iteration");
		String contractId = getFieldFromConfig(env, "contractId");
		env.putString("consent_id", consentId);
		env.putString("portability_id", portabilityId);
		env.putString("refresh_token", refreshToken);
		env.putString("client_id", clientId);
		env.putString("count_iteration", countIteration);
		env.putString("contractId", contractId);
	}

	protected void performEligibilityRequestFlow() {
		eventLog.startBlock("Call GET /credit-operations/{contractId}/portability-eligibility endpoint");
		callAndStopOnFailure(CreateFapiInteractionIdIfNeeded.class);
		call(getPortabilityEligibilitySequence().insertAfter(
			AddJWTAcceptHeaderRequest.class,
			condition(AddFAPIInteractionIdToResourceEndpointRequest.class)
		));
		env.putString(
			"expected_portability_status",
			ContractCreditPortabilityEligibilityStatusEnum.DISPONIVEL.toString()
		);
		env.putBoolean("expected_portability_isEligible", true);
		callAndStopOnFailure(FAPIBrazilExtractClientMTLSCertificateSubject.class);
		call(getPortabilityEligibilityValidationSequence());
		callAndStopOnFailure(EnsurePortabilityEligibleIsTrue.class);
		eventLog.endBlock();
	}

	protected void callGetCreditPortabilityEndpoint(String header) {
		eventLog.startBlock(header);
		callAndStopOnFailure(ClearRequestObjectFromEnvironment.class);
		callAndStopOnFailure(GetCreditPortabilityV1Endpoint.class);
		callAndStopOnFailure(SetResourceMethodToGet.class);
		callAndStopOnFailure(SetProtectedResourceUrlToCreditPortabilityStatus.class);
		callAndStopOnFailure(AddJWTAcceptHeaderRequest.class);
		callAndStopOnFailure(CreateFapiInteractionIdIfNeeded.class);
		callAndStopOnFailure(AddFAPIInteractionIdToResourceEndpointRequest.class);
		callAndStopOnFailure(CallProtectedResource.class);
		callAndStopOnFailure(FAPIBrazilExtractClientMTLSCertificateSubject.class);
		call(new OpenApiValidatorSequence(EnsureResourceResponseCodeWas200.class, getCreditPortabilityIdentificationOASValidator()));
		callAndStopOnFailure(EnsureContractStatusWasPendingOrAcceptedSettlementInProgress.class);
		callAndStopOnFailure(ExtractContractStatus.class);
		String contractStatus = env.getString("contract_status");
		if (contractStatus.equals(ContractCreditPortabilityStatusEnum.PENDING.toString())) {
			eventLog.endBlock();
			eventLog.startBlock("Contract is still pending. Checking iteration count and scheduling next check.");
			callAndStopOnFailure(EnsureCountIterationIsLessThan2.class);
			statusIsStillPending = true;
		}
		eventLog.endBlock();
	}

	private String getFieldFromConfig(Environment env, String field) {
		return env.getString("config", field);
	}
}
