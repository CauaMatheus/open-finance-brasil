package net.openid.conformance.openbanking_brasil.testmodules.phase3;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.UnregisterDynamicallyRegisteredClient;
import net.openid.conformance.openbanking_brasil.testmodules.support.GetAuthServerFromParticipantsEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetPaymentConsentsV5Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetPaymentV5Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.SetPaymentAmountToLessThan1BRLValueAtConsent;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.SetPaymentAmountToLessThan1BRLValueAtPayments;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.CreatePatchConsentsRequestPayload;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.SavePaymentIds;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.PrepareToPatchConsentPaymentsRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.CallPatchConsentsV5EmptyResponseSequence;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.ValidateRegisteredEndpoints;

public abstract class AbstractFvpPaymentApiSchedulingTestModule extends AbstractPaymentApiSchedulingTestModule {
	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		setPaymentAmountOnConsent();
		super.onConfigure(config, baseUrl);
		setPaymentAmountOnPayment();
	}

	protected void setPaymentAmountOnConsent() {
		callAndStopOnFailure(SetPaymentAmountToLessThan1BRLValueAtConsent.class);
	}

	protected void setPaymentAmountOnPayment() {
		callAndStopOnFailure(SetPaymentAmountToLessThan1BRLValueAtPayments.class);
	}

	@Override
	protected void configureDictInfo() {
	}

	@Override
	protected void setupResourceEndpoint() {
		callAndStopOnFailure(GetAuthServerFromParticipantsEndpoint.class);
		validatePaymentEndpoints();
		super.setupResourceEndpoint();
	}

	protected void validatePaymentEndpoints() {
		call(new ValidateRegisteredEndpoints(
			sequenceOf(
				condition(GetPaymentV5Endpoint.class),
				condition(GetPaymentConsentsV5Endpoint.class))
			)
		);
	}

	@Override
	protected void validateAllPayments() {
		callAndStopOnFailure(SavePaymentIds.class);
		super.validateAllPayments();
	}

	protected void patchConsentsToCancel() {
		runInBlock("Patch consents endpoint - Expects 202", () -> {
			useClientCredentialsAccessToken();
			callAndStopOnFailure(PrepareToPatchConsentPaymentsRequest.class);
			callAndStopOnFailure(CreatePatchConsentsRequestPayload.class);
			call(new CallPatchConsentsV5EmptyResponseSequence());
		});
	}

	@Override
	protected void validateResponse() {
		super.validateResponse();
		testCleanup();
	}

	public void testCleanup() {
		patchConsentsToCancel();
		unregisterClient();
	}

	public void unregisterClient() {
		eventLog.startBlock(currentClientString() + "Unregister dynamically registered client");

		call(condition(UnregisterDynamicallyRegisteredClient.class)
			.skipIfObjectsMissing("client")
			.onSkip(Condition.ConditionResult.INFO)
			.onFail(Condition.ConditionResult.WARNING)
			.dontStopOnFailure());

		eventLog.endBlock();
	}

	@Override
	protected void validateSelfLink(String responseFull) {
		String httpMethod = env.getString("http_method");

		if (httpMethod.equals("PATCH") && responseFull.contains("consent")) {
			eventLog.log("Validate Consent Self link", "Validate self link skipped for link.self returned in the response");
			return;
		}
		super.validateSelfLink(responseFull);
	}
}
