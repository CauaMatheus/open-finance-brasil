package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.abstracts;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.AddFAPIAuthDateToResourceEndpointRequest;
import net.openid.conformance.condition.client.AddFAPIInteractionIdToResourceEndpointRequest;
import net.openid.conformance.condition.client.CallProtectedResource;
import net.openid.conformance.condition.client.CreateRandomFAPIInteractionId;
import net.openid.conformance.condition.client.CallTokenEndpointAndReturnFullResponse;
import net.openid.conformance.condition.client.CreatePortabilityRequestEntityClaims;
import net.openid.conformance.condition.client.SetConsentsScopeOnTokenEndpointRequest;
import net.openid.conformance.condition.client.SetResourceMethodToPost;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.CheckPortabilityStatusWasAcceptedSettlementCompleted;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.CheckPortabilityStatusWasAcceptedSettlementInProgress;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.EnsureContractRejectionReasonWasRetencaoDoCliente;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.EnsureContractStatusWasAcceptedSettlementCompleted;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.EnsureContractStatusWasPortabilityCompleted;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.EnsureContractStatusWasRejected;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.EnsureContractRejectionReasonWasClienteComAcaoJudicial;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.EnsurePayrollCreditPortabilityIdRejectedByCredora;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.SetProtectedResourceUrlToPayrollCreditPortabilityRegisteringEntity;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.SetProtectedResourceUrlToPayrollCreditPortabilityRequestDischargeEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.payroll.GetPayrollCreditPortabilityRegisteringEntityOASValidatorV1;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.loans.PrepareUrlForFetchingLoanContractPaymentsResource;
import net.openid.conformance.openbanking_brasil.testmodules.support.CallConsentEndpointWithBearerTokenAnyHttpMethod;
import net.openid.conformance.openbanking_brasil.testmodules.support.ChuckWarning;
import net.openid.conformance.openbanking_brasil.testmodules.support.ClearContentTypeHeaderForResourceEndpointRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.ClearIdempotencyKeyHeaderForResourceEndpointRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.ClearRequestObjectFromEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.PrepareToDeleteConsent;
import net.openid.conformance.openbanking_brasil.testmodules.support.PrepareToFetchConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetContentTypeApplicationJson;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetResourceMethodToGet;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetResourceMethodToPatch;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.ExtractOutstandingBalance;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.PreparePortabilityCancellationWithReason;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.PreparePortabilityCancellationWithRejectedByUsuario;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.PreparePortabilityPaymentRequestWithAmountEqualToCTB;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.payroll.preparePortabilityRequest.PreparePayrollPortabilityRequestDischarge;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetLoansV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureConsentResponseCodeWas204;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas200;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas201;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas202;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas422;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.AddJWTAcceptHeaderRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.warningMessages.TestTimedOut;
import net.openid.conformance.sequence.ConditionSequence;

/**
 * 	This class should be responsible to implement toggleable parts for test modules that go further than the basic flow.
 * 	{value} should be flexible to change within payloads. The class implementation should allow you to: send the field with a compliant default value, change the default value or not send the field at all.
 * 	This represent toggleable parts, this may be used on some tests but not in others, they are grouped together to facilitate the implementation of steps in chunk:
 * 		- Call the PATCH /portabilities/{portabilityId}/cancel endpoint
 * 		- Expect {value} - Validate the response according to the specification
 *      - POLL the GET /portabilities/{portabilityId} for up to 10 minutes while the status is RECEIVED or PENDING
 * 		- Expect 200 - Validate the response and ensure the status field is equal to "{value}"
 * 		- Call the GET Loans Contracts/{contractId}/payments endpoint
 * 		- Expect 200 - Validate the response and retrieve contractOutstandingBalance
 * 		- Call the GET portabilities/{portabilityId}/account-data endpoint
 * 		- Expect 200 - Validate the response and retrieve account data for STR payment
 * 		- Call the POST /portabilities/{portabilityId}/payment, including payment details and setting paymentAmount {value} to contractOutstandingBalance
 * 		- Expect {value} - Validate the response according to the specification
 * 		- Call the PATCH /portabilities/{portabilityId}/cancel endpoint
 * 		- Expect 422 - Validate the response according to the specification
 * 		- POLL the GET /portabilities/{portabilityId} for up to 10 minutes while the status is ACCEPTED_SETTLEMENT_IN_PROGRESS
 * 		- Expect 200 - Validate the response and ensure the status is "{value}" and that the field paymentIssueDetail is present with discrepancy details
 */

public abstract class AbstractCreditPortabilityAdditionalPathTestModule extends AbstractCreditPortabilityCorePathTestModule {

	@Override
	protected void requestProtectedResource() {
		if (isPayrollCreditPortability()) {
			env.putString("proposingCompanyCnpj", "98765432109876");
		}
		super.requestProtectedResource();

		if (enablePatchPortabilityCancellation()) {
			performPatchPortabilityCancellation();
		}

		if (enablePollingGetPortabilityId()) {
			performPollingGetPortabilityIdUntilStatus();
		}

		if (enablePaymentFlow()) {
			performPaymentFlow();
		}

		if (enableGetAccount()) {
			performGetAccount();
		}

		if (enablePostPortabibilityPayment()) {
			performPostPortabilityPayment();
		}

		if (enablePollingGetPortabilityAfterPostPayment()) {
			performPollingGetPortabilityIdAfterPostPayment();
		}

		if (enableGetPortabilityIdStatus()) {
			performGetPortabilityId();
			validateGetPortabilityIdResponseAndStatusReceived();
		}

		if (enablePollingGetPortabilityIdAfterPayment()) {
			performPollingGetPortabilityIdAfterPayment();
		}

		if (enablePatchPortabilityCancellationAfterPayment()) {
			performPatchPortabilityCancellationAfterPayment();
		}
		executeFinalSteps();
	}

	// Call the GET Loans Contracts/{contractId}/payments endpoint
	@Override
	protected void performPaymentFlow() {
		env.mapKey("access_token","authorization_code_access_token");
		callAndStopOnFailure(ClearRequestObjectFromEnvironment.class);
		callAndStopOnFailure(ClearContentTypeHeaderForResourceEndpointRequest.class);
		callAndStopOnFailure(GetLoansV2Endpoint.class);
		callAndStopOnFailure(PrepareUrlForFetchingLoanContractPaymentsResource.class);
		callAndStopOnFailure(SetResourceMethodToGet.class);
		preCallProtectedResource("Call the GET Loans Contracts/{contractId}/payments endpoint");
		eventLog.startBlock("Expect 200 - Validate the response and retrieve contractOutstandingBalance");
		callAndStopOnFailure(EnsureResourceResponseCodeWas200.class);
		callAndStopOnFailure(ExtractOutstandingBalance.class);
		env.unmapKey("access_token");
		eventLog.endBlock();
	}



	// GET /credit-operations/{contractId}/registering-entity
	protected void callRegisteringEntity() {
		useClientCredentialsAccessToken();
		callAndStopOnFailure(getCreditPortabilityEndpointCondition());
		callAndStopOnFailure(SetResourceMethodToGet.class);
		callAndStopOnFailure(SetProtectedResourceUrlToPayrollCreditPortabilityRegisteringEntity.class);
		preCallProtectedResource("GET /credit-operations/{contractId}/registering-entity - Expect 200 and Validate the response", true);
		validateRegisteringEntity();
		eventLog.endBlock();
	}

	// Call the POST /portabilities/{portabilityId}/payment
	protected void performPostPortabilityPayment() {
		runInBlock(String.format("Call the POST /portabilities/{portabilityId}/payment, including payment details and setting paymentAmount %s contractOutstandingBalance",
			getExpectedPortabilityPaymentAmount()), () -> {
			callAndStopOnFailure(ClearRequestObjectFromEnvironment.class);
			callAndStopOnFailure(ClearContentTypeHeaderForResourceEndpointRequest.class);
			call(callEndpointStepOneSequence());
			callAndStopOnFailure(getCreditPortabilityEndpointCondition());
			callAndStopOnFailure(SetResourceMethodToPost.class);
			callAndStopOnFailure(setResourceUrlToCreditPortabilityPaymentEndpoint());
			getPortabilityPaymentRequestPreparer();
			call(callEndpointStepTwoSequence());
			validateIdentificationPayment();
		});
	}

	// Call the POST /portabilities/{portabilityId}/request-discharge
	protected void performPostPortabilityRequestDischarge() {
		runInBlock("Call the POST /portabilities/{portabilityId}/request-discharge", () -> {
			callAndStopOnFailure(ClearRequestObjectFromEnvironment.class);
			callAndStopOnFailure(ClearContentTypeHeaderForResourceEndpointRequest.class);
			call(callEndpointStepOneSequence());
			callAndStopOnFailure(getCreditPortabilityEndpointCondition());
			callAndStopOnFailure(SetResourceMethodToPost.class);
			callAndStopOnFailure(SetProtectedResourceUrlToPayrollCreditPortabilityRequestDischargeEndpoint.class);
			callAndStopOnFailure(PreparePayrollPortabilityRequestDischarge.class);
			call(callEndpointStepTwoSequence());
			validateRequestDischarge();
		});
	}

	// PATCH /portabilities/{portabilityId}/cancel endpoint - Expecting 422
	protected void performPatchPortabilityCancellationAfterPayment() {
		eventLog.startBlock("PATCH /portabilities/{portabilityId}/cancel endpoint - Expect 422");
		call(callEndpointStepOneSequence());
		callAndStopOnFailure(getCreditPortabilityEndpointCondition());
		callAndStopOnFailure(SetResourceMethodToPatch.class);
		callAndStopOnFailure(setProtectedResourceUrlCreditPortabilityCancelEndpoint());
		preparePortabilityCancellation();
		callAndStopOnFailure(CreatePortabilityRequestEntityClaims.class);
		call(callEndpointStepTwoSequence());
		validatePatchPortability();
		ensureErrorCodeWas();
		eventLog.endBlock();
	}

	protected void ensureErrorCodeWas() {
		// override if needed, use validateErrorResponseCode
	}

	protected void validateRegisteringEntity() {
		callAndContinueOnFailure(getPayrollCreditPortabilityRegisteringEntityOASValidator(), Condition.ConditionResult.FAILURE);
	}

	protected Class<? extends OpenApiValidator> getPayrollCreditPortabilityRegisteringEntityOASValidator() {
		return GetPayrollCreditPortabilityRegisteringEntityOASValidatorV1.class;
	}

	protected void validateIdentificationPayment() {
		validateStep(getExpectedPortabilityPaymentResponseCode(), getPostCreditPortabilityIdentificationPaymentOASValidator());
	}

	protected void validateRequestDischarge() {
		validateStep(EnsureResourceResponseCodeWas202.class, getCreditPortabilityRequestDischargeOASValidator());
	}

	protected void validatePatchPortability() {
		validateStep(EnsureResourceResponseCodeWas422.class, getPatchCreditPortabilityIdentificationOASValidator());
	}

	protected void validateGetPortability() {
		callAndContinueOnFailure(getCreditPortabilityIdentificationOASValidator(), Condition.ConditionResult.FAILURE);
	}

	protected void preparePortabilityCancellation(){
		callAndStopOnFailure(PreparePortabilityCancellationWithReason.class);
	}

	// POLL the GET /portabilities/{portabilityId} while status is X
	protected void performPollingGetPortabilityIdAfterPayment() {
		callAndStopOnFailure(ClearRequestObjectFromEnvironment.class);
		callAndStopOnFailure(ClearContentTypeHeaderForResourceEndpointRequest.class);
		eventLog.startBlock(String.format("POLL the GET /portabilities/{portabilityId} while status is %s", getPollPortabilityPaymentTitle()));
		repeatSequence(this::getPollingAfterPaymentSequence)
			.untilTrue("portability_status_check_for_reject")
			.trailingPause(10)
			.times(60)
			.onTimeout(sequenceOf(
				condition(TestTimedOut.class),
				condition(ChuckWarning.class)))
			.run();
		eventLog.endBlock();

		runInBlock(String.format("Expect 200 - Validate status is %s", getPollPortabilityPaymentStatus()), () -> {
			validateGetPortability();
			callAndStopOnFailure(EnsureResourceResponseCodeWas200.class);
			callAndStopOnFailure(ensurePollFinalStatusAfterPayment());
		});
	}

	// POLL the GET /portabilities/{portabilityId} for up to 10 minutes while the status is ACCEPTED_SETTLEMENT_IN_PROGRESS
	protected void performPollingGetPortabilityIdAfterPostPayment() {
		eventLog.startBlock("POLL the GET /portabilities/{portabilityId} for up to 10 minutes while the status is ACCEPTED_SETTLEMENT_IN_PROGRESS");
		repeatSequence(this::getPortabilityPollingSequenceAfterPostPayment)
			.untilTrue("portability_status_check_for_reject")
			.trailingPause(10)
			.times(60)
			.onTimeout(sequenceOf(
				condition(TestTimedOut.class),
				condition(ChuckWarning.class)))
			.run();
		eventLog.endBlock();

		runInBlock("Expect 200 - Validate the response and ensure the status is equal to ACCEPTED_SETTLEMENT_COMPLETED", () -> {
			validateGetPortability();
			callAndStopOnFailure(EnsureResourceResponseCodeWas200.class);
			callAndStopOnFailure(EnsureContractStatusWasAcceptedSettlementCompleted.class);
		});
	}

	// POLL the GET /portabilities/{portabilityId} for up to 10 minutes while the status is ACCEPTED_SETTLEMENT_COMPLETED
	protected void performPollingGetPortabilityIdWhileStatusAcceptedSettlementCompleted() {
		eventLog.startBlock("POLL the GET /portabilities/{portabilityId} for up to 10 minutes while the status is ACCEPTED_SETTLEMENT_COMPLETED");
		repeatSequence(this::getPortabilityPollingSequenceWhileStatusAcceptedSettlementCompleted)
			.untilTrue("portability_status_check_for_reject")
			.trailingPause(10)
			.times(60)
			.onTimeout(sequenceOf(
				condition(TestTimedOut.class),
				condition(ChuckWarning.class)))
			.run();
		eventLog.endBlock();
		validateResponseAndEnsureStatusAndStatusReason();
	}

	protected void validateResponseAndEnsureStatusAndStatusReason() {
		runInBlock("Expect 200 - Validate the response and ensure the status is equal to REJECTED and statusReason.reasonType as CLIENTE_COM_ACAO_JUDICIAL", () -> {
			validateGetPortability();
			callAndStopOnFailure(EnsureResourceResponseCodeWas200.class);
			callAndStopOnFailure(EnsureContractStatusWasRejected.class);
			callAndStopOnFailure(EnsureContractRejectionReasonWasClienteComAcaoJudicial.class);
		});
	}

	protected void performPollingGetPortabilityIdWhilePending() {
		eventLog.startBlock("POLL the GET /portabilities/{portabilityId} for up to 10 minutes while the status is PENDING");
		repeatSequence(this::getPortabilityPollingSequenceAfterPostPayment)
			.untilTrue("portability_status_check_for_reject")
			.trailingPause(10)
			.times(60)
			.onTimeout(sequenceOf(
				condition(TestTimedOut.class),
				condition(ChuckWarning.class)))
			.run();
		eventLog.endBlock();

		runInBlock("Expect 200 - Validate the response and ensure the status is equal to REJECTED and data.rejection.rejectedBy as 'CREDORA' and statusReason.reasonType is RETENCAO_DO_CLIENTE", () -> {
			validateGetPortability();
			callAndStopOnFailure(EnsureResourceResponseCodeWas200.class);
			callAndStopOnFailure(EnsureContractStatusWasRejected.class);
			callAndStopOnFailure(EnsurePayrollCreditPortabilityIdRejectedByCredora.class);
			callAndStopOnFailure(EnsureContractRejectionReasonWasRetencaoDoCliente.class);
		});
	}

	protected ConditionSequence getPortabilityPollingSequenceAfterPostPayment() {
		return sequenceOf(
			condition(ClearRequestObjectFromEnvironment.class),
			condition(ClearContentTypeHeaderForResourceEndpointRequest.class),
			condition(ClearIdempotencyKeyHeaderForResourceEndpointRequest.class),
			condition(setResourceUrlToCreditPortabilityStatus()),
			condition(SetResourceMethodToGet.class),
			condition(AddJWTAcceptHeaderRequest.class),
			condition(CreateRandomFAPIInteractionId.class),
			condition(AddFAPIInteractionIdToResourceEndpointRequest.class),
			condition(AddFAPIAuthDateToResourceEndpointRequest.class),
			condition(CallProtectedResource.class),
			condition(EnsureResourceResponseCodeWas200.class),
			condition(getStatusPollStatusConditionAfterPostPayment())
		);
	}

	protected ConditionSequence getPortabilityPollingSequenceWhileStatusAcceptedSettlementCompleted() {
		return sequenceOf(
			condition(ClearRequestObjectFromEnvironment.class),
			condition(ClearContentTypeHeaderForResourceEndpointRequest.class),
			condition(ClearIdempotencyKeyHeaderForResourceEndpointRequest.class),
			condition(setResourceUrlToCreditPortabilityStatus()),
			condition(SetResourceMethodToGet.class),
			condition(AddJWTAcceptHeaderRequest.class),
			condition(CreateRandomFAPIInteractionId.class),
			condition(AddFAPIInteractionIdToResourceEndpointRequest.class),
			condition(AddFAPIAuthDateToResourceEndpointRequest.class),
			condition(CallProtectedResource.class),
			condition(EnsureResourceResponseCodeWas200.class),
			condition(getStatusPollStatusConditionWhileStatusAcceptedSettlementCompleted())
		);
	}

	protected ConditionSequence getPollingAfterPaymentSequence() {
		return sequenceOf(
			condition(ClearRequestObjectFromEnvironment.class),
			condition(ClearContentTypeHeaderForResourceEndpointRequest.class),
			condition(ClearIdempotencyKeyHeaderForResourceEndpointRequest.class),
			condition(SetResourceMethodToGet.class),
			condition(setResourceUrlToCreditPortabilityStatus()),
			condition(AddJWTAcceptHeaderRequest.class),
			condition(CreateRandomFAPIInteractionId.class),
			condition(AddFAPIInteractionIdToResourceEndpointRequest.class),
			condition(AddFAPIAuthDateToResourceEndpointRequest.class),
			condition(CallProtectedResource.class),
			condition(EnsureResourceResponseCodeWas200.class),
			condition(getPollStatusConditionAfterPayment())
		);
	}

	protected void fetchTokenAndDeleteConsent(boolean validateResponseCode) {
		// not necessary if a previous consents request is made in the beginning of the test,
		// use LoadConsentsAccessToken then
		call(callTokenEndpointShortVersion().insertBefore(
			CallTokenEndpointAndReturnFullResponse.class,
			condition(SetConsentsScopeOnTokenEndpointRequest.class))
		);
		eventLog.startBlock("Deleting consent");
		callAndContinueOnFailure(PrepareToFetchConsentRequest.class, Condition.ConditionResult.FAILURE);
		callAndContinueOnFailure(PrepareToDeleteConsent.class, Condition.ConditionResult.FAILURE);
		callAndStopOnFailure(CreateRandomFAPIInteractionId.class);
		callAndStopOnFailure(AddFAPIInteractionIdToResourceEndpointRequest.class, "FAPI1-BASE-6.2.2-5");
		callAndStopOnFailure(SetContentTypeApplicationJson.class);
		env.putObject("consent_endpoint_request", new JsonObject());
		callAndContinueOnFailure(CallConsentEndpointWithBearerTokenAnyHttpMethod.class, Condition.ConditionResult.FAILURE);
		if (validateResponseCode) {
			callAndContinueOnFailure(EnsureConsentResponseCodeWas204.class, Condition.ConditionResult.FAILURE);
		}
		eventLog.endBlock();
	}

	protected void executeFinalSteps() {
		// for override
	}

	protected Class<? extends Condition> getStatusPollStatusConditionAfterPostPayment() {
		return CheckPortabilityStatusWasAcceptedSettlementInProgress.class;
	}

	protected Class<? extends Condition> getStatusPollStatusConditionWhileStatusAcceptedSettlementCompleted() {
		return CheckPortabilityStatusWasAcceptedSettlementCompleted.class;
	}

	protected void getPortabilityPaymentRequestPreparer() {
		callAndStopOnFailure(PreparePortabilityPaymentRequestWithAmountEqualToCTB.class);
	}

	protected Class<? extends Condition> ensurePollFinalStatusAfterPayment() {
		return EnsureContractStatusWasPortabilityCompleted.class;
	}

	protected Class<? extends Condition> getPollStatusConditionAfterPayment() {
		return CheckPortabilityStatusWasAcceptedSettlementInProgress.class;
	}

	// toggle methods to enable/disable specific test steps
	protected boolean enablePatchPortabilityCancellation() {
		return false;
	}

	protected boolean enablePollingGetPortabilityId() {
		return false;
	}

	protected boolean enablePaymentFlow() {
		return false;
	}

	protected boolean enableGetAccount() {
		return false;
	}

	protected boolean enablePostPortabibilityPayment() {
		return false;
	}

	protected boolean enablePatchPortabilityCancellationAfterPayment() {
		return false;
	}

	protected boolean enablePollingGetPortabilityIdAfterPayment() {
		return false;
	}

	protected boolean enablePollingGetPortabilityAfterPostPayment() {
		return  false;
	}

	protected boolean enableGetPortabilityIdStatus() {
		return false;
	}

	// values that need to be overridden in some test modules
	protected String getExpectedPortabilityPaymentAmount() {
		return "equal to";
	}



	protected String getPollPortabilityPaymentStatus() {
		return "PORTABILITY_COMPLETED";
	}

	protected Class<? extends Condition> getExpectedPortabilityPaymentResponseCode() {
		return EnsureResourceResponseCodeWas201.class;
	}



	protected void deletePortabilityIfExists() {
		if (env.getString("portability_id") != null && !Boolean.TRUE.equals(env.getBoolean("portability_cancelled"))) {
			eventLog.startBlock("Calling the PATCH /portabilities/{portabilityId}/cancel endpoint to delete portability");
			useClientCredentialsAccessToken();
			call(callEndpointStepOneSequence());
			callAndContinueOnFailure(SetResourceMethodToPatch.class, Condition.ConditionResult.INFO);
			callAndContinueOnFailure(PreparePortabilityCancellationWithRejectedByUsuario.class, Condition.ConditionResult.INFO);
			callAndContinueOnFailure(setProtectedResourceUrlCreditPortabilityCancelEndpoint(), Condition.ConditionResult.INFO);
			callAndContinueOnFailure(CreatePortabilityRequestEntityClaims.class, Condition.ConditionResult.INFO);
			call(callEndpointStepTwoSequence());
			eventLog.endBlock();
		}
	}
}
