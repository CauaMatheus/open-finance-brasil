package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.abstracts;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.AddFAPIAuthDateToResourceEndpointRequest;
import net.openid.conformance.condition.client.AddFAPIInteractionIdToResourceEndpointRequest;
import net.openid.conformance.condition.client.AddIdempotencyKeyHeader;
import net.openid.conformance.condition.client.AddIpV4FapiCustomerIpAddressToResourceEndpointRequest;
import net.openid.conformance.condition.client.CallProtectedResource;
import net.openid.conformance.condition.client.CreateEmptyResourceEndpointRequestHeaders;
import net.openid.conformance.condition.client.CreatePortabilityRequestEntityClaims;
import net.openid.conformance.condition.client.CreateRandomFAPIInteractionId;
import net.openid.conformance.condition.client.EnsureContentTypeApplicationJwt;
import net.openid.conformance.condition.client.ExtractSignedJwtFromResourceResponse;
import net.openid.conformance.condition.client.FAPIBrazilExtractClientMTLSCertificateSubject;
import net.openid.conformance.condition.client.FAPIBrazilGetKeystoreJwksUri;
import net.openid.conformance.condition.client.FAPIBrazilValidateResourceResponseSigningAlg;
import net.openid.conformance.condition.client.FAPIBrazilValidateResourceResponseTyp;
import net.openid.conformance.openbanking_brasil.condition.CachedFetchServerKeys;
import net.openid.conformance.condition.client.SetApplicationJwtAcceptHeaderForResourceEndpointRequest;
import net.openid.conformance.condition.client.SetApplicationJwtContentTypeHeaderForResourceEndpointRequest;
import net.openid.conformance.condition.client.SetProtectedResourceUrlToSingleResourceEndpoint;
import net.openid.conformance.condition.client.SetResourceMethodToPost;
import net.openid.conformance.condition.client.ValidateResourceResponseJwtClaims;
import net.openid.conformance.condition.client.ValidateResourceResponseSignature;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.CheckPortabilityStatusWasAcceptedSettlementCompletedOrRejected;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.CheckPortabilityStatusWasRcvdOrPndg;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.ContractCreditPortabilityEligibilityStatusEnum;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.ContractCreditPortabilityStatusEnum;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.EnsureContractRejectionReasonWasCanceladoPeloCliente;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.EnsureContractStatusWasCancelled;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.EnsureContractStatusWasReceived;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.EnsureContractStatusWasRejected;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.SetFvpCompanyData;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.SetProtectedResourceUrlToCreditPortabilityAccountData;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.SetProtectedResourceUrlToCreditPortabilityCancelEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.SetProtectedResourceUrlToCreditPortabilityEligibility;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.SetProtectedResourceUrlToCreditPortabilityPaymentEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.SetProtectedResourceUrlToCreditPortabilityPortabilitiesEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.SetProtectedResourceUrlToCreditPortabilityStatus;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.SetProtectedResourceUrlToPayrollCreditPortabilityAccountData;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.SetProtectedResourceUrlToPayrollCreditPortabilityCancelEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.SetProtectedResourceUrlToPayrollCreditPortabilityEligibility;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.SetProtectedResourceUrlToPayrollCreditPortabilityPaymentEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.SetProtectedResourceUrlToPayrollCreditPortabilityPortabilitiesEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.SetProtectedResourceUrlToPayrollCreditPortabilityRequestDischargeEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.payroll.SetProtectedResourceUrlToPayrollCreditPortabilityStatus;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.loans.PrepareUrlForFetchingLoanContractInstallmentsResource;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.loans.PrepareUrlForFetchingLoanContractPaymentsResource;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.loans.PrepareUrlForFetchingLoanContractResource;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.loans.PrepareUrlForFetchingLoanContractWarrantiesResource;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.loans.PrepareUrlForLoansRoot;
import net.openid.conformance.openbanking_brasil.testmodules.support.ChuckWarning;
import net.openid.conformance.openbanking_brasil.testmodules.support.ClearContentTypeHeaderForResourceEndpointRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.ClearIdempotencyKeyHeaderForResourceEndpointRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.ClearRequestObjectFromEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.LoadOldAccessToken;
import net.openid.conformance.openbanking_brasil.testmodules.support.SaveAccessToken;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetResourceMethodToGet;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetResourceMethodToPatch;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.ensureConsentStatusWas.EnsureConsentWasAuthorised;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.ensureConsentStatusWas.EnsureConsentWasAwaitingAuthorisation;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.CheckContractDoesNotHaveWarranty;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.CheckContractInstalmentPeriodicityIsSupportedByPortability;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.CheckPortabilityEligibility;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.CheckPortabilityEligibilityWithExpectedValues;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.ExtractContractIdByProductSubType;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.ExtractContractIdByProductSubTypeCategory;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.ExtractContractIdentificationValues;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.ExtractDueInstalments;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.ExtractInstalmentPeriodicity;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.ExtractOutstandingBalance;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.ExtractPortabilityId;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.EnsureLoanContractInterestRatesContainsNominalAndEfetivaAA;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.ExtractTotalRemainingAmount;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.ModifyPayloadToOldValues;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.ModifyPortabilityPayloadCustomerContact;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.PreparePortabilityCancellationWithRejectedByUsuario;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.PreparePortabilityRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.payroll.preparePortabilityRequest.PreparePayrollPortabilityRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetLoansV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.v3.GetResourcesV3Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas200;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas200or202;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas202;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas422;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.OpenApiValidatorSequence;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.payroll.GetPayrollCreditPortabilityAccountDataOASValidatorV1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.payroll.GetPayrollCreditPortabilityEligibilityOASValidatorV1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.payroll.GetPayrollCreditPortabilityIdentificationOASValidatorV1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.payroll.PatchPayrollCreditPortabilityIdentificationOASValidatorV1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.payroll.PostPayrollCreditPortabilityIdentificationPaymentOASValidatorV1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.payroll.PostPayrollCreditPortabilityPortabilitiesOASValidatorV1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.payroll.PostPayrollCreditPortabilityRequestDischargeOASValidatorV1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1.GetCreditPortabilityAccountDataOASValidatorV1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1.GetCreditPortabilityEligibilityOASValidatorV1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1.GetCreditPortabilityIdentificationOASValidatorV1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1.PatchCreditPortabilityIdentificationOASValidatorV1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1.PostCreditPortabilitiesOASValidatorV1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1.PostCreditPortabilityIdentificationPaymentOASValidatorV1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.ensureErrorResponse.EnsureErrorResponseCodeFieldWasErroIdempotencia;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.resources.v3.GetResourcesOASValidatorV3;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.AddJWTAcceptHeaderRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.resource.ResourceBuilder;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.ResourceApiV2PollingSteps;
import net.openid.conformance.openbanking_brasil.testmodules.support.warningMessages.TestTimedOut;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.OIDFJSON;
import net.openid.conformance.testmodule.TestFailureException;
import org.springframework.http.HttpStatus;

import java.util.Optional;

/**
 * This class should be used as a base for all Credit Portability test modules. It's responsible for all the core steps of all test modules.
 * 		- Call the POST /consents endpoint with 'Credit Operations' permission group(s)
 * 		- Expect 201 - Validate Response and ensure status as AWAITING_AUTHORISATION
 * 		- Redirect the user to authorize consent
 * 		- Call the GET /consents/{consentId} endpoint
 * 		- Expect 201 - Validate Response and ensure status is AUTHORISED
 * 		- Call the GET Loans Contracts API
 * 		- Expect 200 - Validate the response and retrieve all contractIds with productSubType as CREDITO_PESSOAL_SEM_CONSIGNACAO
 * 		- Call GET /credit-operations/{contractId}/portability-eligibility for each contractId with productSubType as CREDITO_PESSOAL_SEM_CONSIGNACAO until one is found with status "{value}" and isEligible equal to '{value}'
 * 		- Call the GET Loans Contracts/{contractId} API
 * 		- Expect 200 - Validate the response
 * 		- Call the GET Loans Contracts/{contractId}/scheduled-instalments endpoint
 * 		- Expect 200 - Validate the response and retrieve dueInstalments
 * 		- Call the POST /portabilities endpoint with proposedContract totalNumberOfInstalments {value} the original contract dueInstalments
 * 		- Expect {value} - Validate the response according to the specification
 *
 * 	{value} should be flexible to change within payloads. The class implementation should allow you to: send the field with a compliant default value, change the default value or not send the field at all.
 */

public abstract class AbstractCreditPortabilityCorePathTestModule extends AbstractCreditPortabilityFunctionalTestModule {

	@Override
	protected void requestProtectedResource() {
		if (isPayrollCreditPortability()) {
			env.putString("proposingCompanyCnpj", "98765432109876");
		}
		saveAuthorizationCode();
		checkConsentAuthorisedStatus();

		if (enableResourcesApiV3Polling()) {
			performResourcesApiV3Polling();
		}

		callAndStopOnFailure(PrepareUrlForLoansRoot.class);
		callGetLoansSetProductSubTypeAndValidateResponse();
		eventLog.endBlock();

		if (requiresWarrantyCheck()) {
			getAndValidateWarranties();
		}

		defineExpectedEligibilityValues();
		searchForEligibleContractAndSave();

		callAndStopOnFailure(GetLoansV2Endpoint.class);
		callAndStopOnFailure(PrepareUrlForFetchingLoanContractInstallmentsResource.class);
		preCallProtectedResource("GET Loans Contracts/{contractId}/scheduled-instalments");
		eventLog.startBlock("Expect 200 - Validate the GET Loans Contracts/{contractId}/scheduled-instalments response");
		call(validateGetLoansContract());
		eventLog.endBlock();
		if (enablePaymentFlowAndExtractContractOutstandingBalance()) {
			executePaymentFlowAndExtractContractOutstandingBalance();
		}
		if (enableFvpCompanyDataInPortabilityRequest()) {
			callAndStopOnFailure(SetFvpCompanyData.class);
		}
		if (enablePortabilityRequest()) {
			String title = getPortabilityRequestTitle();
			boolean extractId = shouldExtractPortabilityId();
			performPortabilityRequestFlow(title, extractId);
		}
		if (enableCreateClientCredentialsToken()) {
			createClientCredentialsToken();
		}
		executeParticularTestSteps();
		validateResponse();
	}

	@Override
	protected void performPreAuthorizationSteps() {
		super.performPreAuthorizationSteps();
		fetchConsentToCheckStatus("AWAITING_AUTHORISATION", new EnsureConsentWasAwaitingAuthorisation());
	}

	protected void defineExpectedEligibilityValues() {
		env.putBoolean("onlyIsEligibleCheck", false);
		env.putString("expected_portability_status", getExpectedPortabilityEligibilityStatus());
		env.putBoolean("expected_portability_isEligible", isExpectedPortabilityEligibilityIsEligible());
	}

	// Call GET /credit-operations/{contractId}/portability-eligibility for each contractId
	protected void searchForEligibleContractAndSave() {
		eventLog.startBlock("Iterating through contractIds to find a contract with expected eligibility status");
		JsonObject wrapper = env.getObject("contractIds");
		JsonArray contractIds = wrapper.getAsJsonArray("contractIds");

		boolean eligibleContractSkippedUnsupportedPeriodicity = false;
		int i = 1;
		for (JsonElement idElement : contractIds) {
			call(exec().startBlock(String.format("Checking Contract No.%s", i)));
			String contractId = OIDFJSON.getString(idElement);
			env.putString("contractId", contractId);
			callAndStopOnFailure(getCreditPortabilityEndpointCondition());
			callAndStopOnFailure(SetResourceMethodToGet.class);
			callAndStopOnFailure(setProtectedResourceUrlCreditPortabilityEligibility());
			callAndStopOnFailure(FAPIBrazilExtractClientMTLSCertificateSubject.class);
			callAndStopOnFailure(ClearRequestObjectFromEnvironment.class);
			callAndStopOnFailure(ClearContentTypeHeaderForResourceEndpointRequest.class);
			callAndStopOnFailure(AddJWTAcceptHeaderRequest.class);
			callAndStopOnFailure(CreateRandomFAPIInteractionId.class);
			callAndStopOnFailure(AddFAPIInteractionIdToResourceEndpointRequest.class, "FAPI1-BASE-6.2.2-5");
			callAndStopOnFailure(CallProtectedResource.class);
			callAndStopOnFailure(EnsureResourceResponseCodeWas200.class);

			call(exec().mapKey("endpoint_response", "resource_endpoint_response_full"));
			call(exec().mapKey("endpoint_response_jwt", "consent_endpoint_response_jwt"));
			callAndStopOnFailure(EnsureContentTypeApplicationJwt.class);
			callAndStopOnFailure(ExtractSignedJwtFromResourceResponse.class);
			callAndStopOnFailure(FAPIBrazilValidateResourceResponseSigningAlg.class);
			callAndStopOnFailure(FAPIBrazilValidateResourceResponseTyp.class);

			callAndStopOnFailure(FAPIBrazilGetKeystoreJwksUri.class, Condition.ConditionResult.FAILURE);
			call(exec().mapKey("server", "org_server"));
			call(exec().mapKey("server_jwks", "org_server_jwks"));
			callAndStopOnFailure(CachedFetchServerKeys.class);
			call(exec().unmapKey("server"));
			call(exec().unmapKey("server_jwks"));

			callAndContinueOnFailure(ValidateResourceResponseSignature.class, Condition.ConditionResult.FAILURE, "BrazilOB-6.1");
			callAndContinueOnFailure(ValidateResourceResponseJwtClaims.class, Condition.ConditionResult.FAILURE, "BrazilOB-6.1");
			call(exec().unmapKey("endpoint_response"));
			call(exec().unmapKey("endpoint_response_jwt"));

			if (!env.getBoolean("onlyIsEligibleCheck")) {
				callAndStopOnFailure(CheckPortabilityEligibilityWithExpectedValues.class);
			} else {
				callAndStopOnFailure(CheckPortabilityEligibility.class);
			}
			i++;
			call(exec().endBlock());
			if (env.getBoolean("portability_eligibility_check")) {
				env.putString("eligible_contractId", contractId);
				eventLog.log("Found eligible contract", args("contractId", contractId));
				getCompanyCnpjForContract();
				eventLog.log("Found companyCnpj", args("companyCnpj", env.getString("companyCnpj")));
				call(new OpenApiValidatorSequence(EnsureResourceResponseCodeWas200.class, getPortabilityEligibilityOASValidator()));
				eventLog.endBlock();
				callAndStopOnFailure(GetLoansV2Endpoint.class);
				callAndStopOnFailure(PrepareUrlForFetchingLoanContractResource.class);
				preCallProtectedResource("GET Loans Contracts/{contractId}");
				eventLog.startBlock("Expect 200 - Validate the GET Loans Contracts/{contractId} response");
				call(validateGetLoansContractId());
				callAndStopOnFailure(ExtractContractIdentificationValues.class);
				callAndStopOnFailure(ExtractInstalmentPeriodicity.class);
				callAndStopOnFailure(CheckContractInstalmentPeriodicityIsSupportedByPortability.class);
				eventLog.endBlock();
				if (env.getBoolean("instalment_periodicity_supported")) {
					return;
				}
				env.putBoolean("portability_eligibility_check", false);
				eligibleContractSkippedUnsupportedPeriodicity = true;
				eventLog.log("Skipping eligible contract because its Loans instalmentPeriodicity is not supported by the Credit Portability proposedContract",
					args("contractId", contractId, "instalmentPeriodicity", env.getString("instalment_periodicity")));
			}
		}

		if (eligibleContractSkippedUnsupportedPeriodicity) {
			handleNoSupportedPeriodicityContractFoundEvent();
			return;
		}
		handleNoEligibleContractFoundEvent();
	}

	protected void handleNoEligibleContractFoundEvent() {
		throw new TestFailureException(getId(), String.format(
			"No contract found with productSubType '%s' and eligibility status '%s' (isEligible = %s)",
			env.getString("productSubType"), env.getString("expected_portability_status"), env.getBoolean("expected_portability_isEligible")
		));
	}

	protected void handleNoSupportedPeriodicityContractFoundEvent() {
		throw new TestFailureException(getId(), String.format(
			"Found a contract with productSubType '%s' and eligibility status '%s' (isEligible = %s), but its Loans instalmentPeriodicity is not supported by the Credit Portability proposedContract (e.g. OUTROS), and no other eligible contract with a supported periodicity was found",
			env.getString("productSubType"), env.getString("expected_portability_status"), env.getBoolean("expected_portability_isEligible")
		));
	}

	// v1.1 onwards requires interestRates to contain a NOMINAL/AA entry and an EFETIVA/AA entry; v1 does not.
	protected boolean requiresInterestRatesCheck() {
		return false;
	}

	protected ConditionSequence validateGetLoansContractId() {
		ConditionSequence sequence = sequenceOf(
			condition(EnsureResourceResponseCodeWas200.class)
		);
		if (requiresInterestRatesCheck()) {
			sequence = sequence.then(condition(EnsureLoanContractInterestRatesContainsNominalAndEfetivaAA.class));
		}
		return sequence;
	}

	// Polling GET /credit-operations/{contractId}/portability-eligibility
	protected void pollPortabilityEligibility() {
		eventLog.startBlock("Polling GET /credit-operations/{contractId}/portability-eligibility");
		repeatSequence(this::getPortabilityEligibilitySequence)
			.untilTrue("portability_eligibility_check")
			.trailingPause(5)
			.times(10)
			.validationSequence(this::getPortabilityEligibilityValidationSequence)
			.onTimeout(sequenceOf(
				condition(TestTimedOut.class),
				condition(ChuckWarning.class)))
			.run();
		eventLog.endBlock();
	}

	protected ConditionSequence getPortabilityEligibilitySequence() {
		return sequenceOf(
			condition(getCreditPortabilityEndpointCondition()),
			condition(SetResourceMethodToGet.class),
			condition(setProtectedResourceUrlCreditPortabilityEligibility()),
			condition(AddJWTAcceptHeaderRequest.class),
			condition(CallProtectedResource.class),
			condition(EnsureResourceResponseCodeWas200.class)
		);
	}

	protected ConditionSequence getPortabilityEligibilityValidationSequence() {
		return new OpenApiValidatorSequence(EnsureResourceResponseCodeWas200.class, getPortabilityEligibilityOASValidator())
			.then(condition(CheckPortabilityEligibilityWithExpectedValues.class));
	}

	protected ConditionSequence validateGetLoansContractList() {
		return sequenceOf(
			condition(EnsureResourceResponseCodeWas200.class),
			condition(getExtractContractIdBy())
		);
	}

	protected Class<? extends Condition> prepareUrlForFetchingWarranties() {
		return PrepareUrlForFetchingLoanContractWarrantiesResource.class;
	}

	protected Class<? extends Condition> validateContractWarranty() {
		return CheckContractDoesNotHaveWarranty.class;
	}

	protected void getAndValidateWarranties() {
		eventLog.startBlock("Iterating through contractIds to check the required warranty condition");

		JsonObject wrapper = env.getObject("contractIds");
		JsonArray contractIds = wrapper.getAsJsonArray("contractIds");
		JsonArray filteredContractIds = new JsonArray();

		for (int i = 0; i < contractIds.size(); i++) {
			call(exec().startBlock(String.format("Checking warranties for Contract No.%s", i+1)));
			String contractId = OIDFJSON.getString(contractIds.get(i));
			env.putString("contractId", contractId);

			callAndStopOnFailure(ClearRequestObjectFromEnvironment.class);
			callAndStopOnFailure(ClearContentTypeHeaderForResourceEndpointRequest.class);
			callAndStopOnFailure(GetLoansV2Endpoint.class);
			callAndStopOnFailure(prepareUrlForFetchingWarranties());
			callAndStopOnFailure(SetResourceMethodToGet.class);
			preCallProtectedResource(String.format("Fetching warranties for contract %s", contractId));
			callAndStopOnFailure(validateContractWarranty());

			if (env.getBoolean("contract_warranty_check")) {
				filteredContractIds.add(contractId);
			}
			call(exec().endBlock());
		}
		eventLog.endBlock();

		if (filteredContractIds.isEmpty()) {
			throw new TestFailureException(getId(), String.format(
				"No contract found with productSubType '%s' matching the required warranty condition",
				env.getString("productSubType")
			));
		}

		JsonObject filteredWrapper = new JsonObject();
		filteredWrapper.add("contractIds", filteredContractIds);
		env.putObject("contractIds", filteredWrapper);

		eventLog.log("Filtered contracts by the required warranty condition", args("filteredContractIds", filteredContractIds));
	}

	protected Class<? extends  Condition> getExtractContractIdBy() {
		return isPayrollCreditPortability()
			? ExtractContractIdByProductSubTypeCategory.class
			: ExtractContractIdByProductSubType.class;
	}

	protected ConditionSequence validateGetLoansContract() {
		return sequenceOf(
			condition(EnsureResourceResponseCodeWas200.class),
			condition(ExtractDueInstalments.class)
		);
	}

	// Call the POST /portabilities endpoint
	protected void performPortabilityRequestFlow(String blockTitle, boolean extractPortabilityId) {
		runInBlock(blockTitle, () -> {
			call(callEndpointStepOneSequence());
			callAndStopOnFailure(getCreditPortabilityEndpointCondition());
			callAndStopOnFailure(SetResourceMethodToPost.class);
			callAndStopOnFailure(setProtectedResourceUrlCreditPortabilityPortabilitiesEndpoint());
			callAndStopOnFailure(getPortabilityRequestPreparer());
			callAndStopOnFailure(CreatePortabilityRequestEntityClaims.class);
			call(callEndpointStepTwoSequence());
			validateStep(getExpectedPostPortabilityResponseCode(), getPayrollEligibilityOASValidator());
			if (extractPortabilityId) {
				callAndStopOnFailure(ExtractPortabilityId.class);
				env.removeNativeValue("portability_cancelled");
			}
			validatePortabilityResponseParticularSteps();
			eventLog.endBlock();
		});
	}

	// GET portabilities/{portabilityId}/account-data
	protected void performGetAccount() {
		useClientCredentialsAccessToken();
		callAndStopOnFailure(getCreditPortabilityEndpointCondition());
		callAndStopOnFailure(SetResourceMethodToGet.class);
		callAndStopOnFailure(setResourceUrlToCreditPortabilityAccountData());
		preCallProtectedResource("GET portabilities/{portabilityId}/account-data - Expect 200 and Validate the response", true);
		call(new OpenApiValidatorSequence(EnsureResourceResponseCodeWas200.class, getGetCreditPortabilityAccountDataOASValidator()));
		eventLog.endBlock();
	}

	// Call the GET /portabilities/{portabilityId} endpoint
	protected void performGetPortabilityId() {
		callAndStopOnFailure(ClearRequestObjectFromEnvironment.class);
		callAndStopOnFailure(ClearContentTypeHeaderForResourceEndpointRequest.class);
		callAndStopOnFailure(getCreditPortabilityEndpointCondition());
		callAndStopOnFailure(setResourceUrlToCreditPortabilityStatus());
		callAndStopOnFailure(SetResourceMethodToGet.class);
		preCallProtectedResource("GET /portabilities/{portabilityId} endpoint", true);
	}

	// Validate the GET /portabilities/{portabilityId} response and ensure data.status equals "RECEIVED"
	protected void validateGetPortabilityIdResponseAndStatusReceived() {
		eventLog.startBlock("Expect 200 - Validate the response and ensure data.status equals \"RECEIVED\"");
		call(new OpenApiValidatorSequence(EnsureResourceResponseCodeWas200.class, getCreditPortabilityIdentificationOASValidator()));
		callAndStopOnFailure(EnsureContractStatusWasReceived.class);
		eventLog.endBlock();
	}

	// Validate the GET/portabilities/{portabilityId} response and ensure status equals "CANCELLED" and statusReason.reasonType is 'CANCELADO_PELO_CLIENTE'
	protected void validateGetPortabilityIdResponseAndStatusCancelled() {
		eventLog.startBlock("Expect 200 - Validate the response and ensure the status field is equal to \"CANCELLED\" and statusReason.reasonType is 'CANCELADO_PELO_CLIENTE");
		call(new OpenApiValidatorSequence(EnsureResourceResponseCodeWas200.class, getCreditPortabilityIdentificationOASValidator()));
		callAndStopOnFailure(EnsureContractStatusWasCancelled.class);
		callAndStopOnFailure(EnsureContractRejectionReasonWasCanceladoPeloCliente.class);
	}

	protected void validatePortabilityResponseParticularSteps() {
	}

	protected void checkConsentAuthorisedStatus() {
		env.mapKey("consent_endpoint_response_full", "resource_endpoint_response_full");
		fetchConsentToCheckStatus("AUTHORISED", new EnsureConsentWasAuthorised());
		env.unmapKey("consent_endpoint_response_full");

		env.mapKey("old_access_token", "authorization_code_access_token");
		callAndStopOnFailure(LoadOldAccessToken.class);
		callAndStopOnFailure(SaveAccessToken.class);
		env.unmapKey("old_access_token");
	}

	protected void performResourcesApiV3Polling() {
		eventLog.startBlock("Call the GET /resources endpoint");
		callAndStopOnFailure(ClearRequestObjectFromEnvironment.class);
		callAndStopOnFailure(ClearContentTypeHeaderForResourceEndpointRequest.class);
		callAndStopOnFailure(GetResourcesV3Endpoint.class);
		callAndStopOnFailure(SetProtectedResourceUrlToSingleResourceEndpoint.class);

		ResourceApiV2PollingSteps pollingSteps = new ResourceApiV2PollingSteps(this::repeatSequence, 10, 4, false);
		runInBlock("Expects a 200 or 202 - Validate Response", () -> call(pollingSteps));

		callAndStopOnFailure(EnsureResourceResponseCodeWas200or202.class);

		int status = Optional.ofNullable(env.getInteger("resource_endpoint_response_full", "status"))
			.orElseThrow(() -> new TestFailureException(getId(), "Could not find resource_endpoint_response_full"));

		if (status == HttpStatus.OK.value()) {
			eventLog.startBlock("Expect 200 - Validate Response");
			callAndContinueOnFailure(GetResourcesOASValidatorV3.class, Condition.ConditionResult.FAILURE);
			eventLog.endBlock();
		} else if (status == HttpStatus.ACCEPTED.value()) {
			eventLog.startBlock("If 202 is returned: Start polling up to 5 minutes until 200 status is returned");
			ResourceApiV2PollingSteps secondPollingSteps = new ResourceApiV2PollingSteps(this::repeatSequence, 30, 10, true);
			runInBlock("Expect 200 - Validate Response", () -> call(secondPollingSteps));
			callAndStopOnFailure(EnsureResourceResponseCodeWas200.class);
			callAndContinueOnFailure(GetResourcesOASValidatorV3.class, Condition.ConditionResult.FAILURE);
			eventLog.endBlock();
		}
		eventLog.endBlock();

		// Restore the loans endpoint URL after Resources API polling
		// (GetResourcesV3Endpoint overwrites resource.resourceUrl which is needed for loans calls)
		callAndStopOnFailure(GetLoansV2Endpoint.class);
	}

	protected void createClientCredentialsToken() {
		runInBlock("Create a client_credentials token", () -> {
			call(callTokenEndpointShortVersion());
		});
	}

	// Call the GET Loans Contracts/{contractId}/payments endpoint and retrieve totalRemainingAmount
	protected void performPaymentFlow() {
		env.mapKey("access_token", "authorization_code_access_token");
		callAndStopOnFailure(ClearRequestObjectFromEnvironment.class);
		callAndStopOnFailure(ClearContentTypeHeaderForResourceEndpointRequest.class);
		callAndStopOnFailure(GetLoansV2Endpoint.class);
		callAndStopOnFailure(PrepareUrlForFetchingLoanContractPaymentsResource.class);
		callAndStopOnFailure(SetResourceMethodToGet.class);
		preCallProtectedResource("Call the GET Loans Contracts/{contractId}/payments endpoint");
		eventLog.startBlock("Expect 200 - Validate the response and retrieve totalRemainingAmount");
		callAndStopOnFailure(EnsureResourceResponseCodeWas200.class);
		callAndStopOnFailure(ExtractTotalRemainingAmount.class);
		env.unmapKey("access_token");
		eventLog.endBlock();
	}

	// Call the GET Loans Contracts/{contractId}/payments endpoint and retrieve contractOutstandingBalance
	protected void executePaymentFlowAndExtractContractOutstandingBalance() {
		callAndStopOnFailure(ClearRequestObjectFromEnvironment.class);
		callAndStopOnFailure(ClearContentTypeHeaderForResourceEndpointRequest.class);
		callAndStopOnFailure(GetLoansV2Endpoint.class);
		callAndStopOnFailure(PrepareUrlForFetchingLoanContractPaymentsResource.class);
		callAndStopOnFailure(SetResourceMethodToGet.class);
		preCallProtectedResource("Call the GET Loans Contracts/{contractId}/payments endpoint");
		eventLog.startBlock("Expect 200 - Validate the response and retrieve contractOutstandingBalance");
		callAndStopOnFailure(EnsureResourceResponseCodeWas200.class);
		callAndStopOnFailure(ExtractOutstandingBalance.class);
		eventLog.endBlock();
	}

	protected void callGetCreditPortabilityEndpoint(String header, Class<? extends ResourceBuilder> protectedResourceUrl, Class<? extends Condition> ensureError) {
		runInBlock(header, () -> {
			callAndStopOnFailure(ClearRequestObjectFromEnvironment.class);
			callAndStopOnFailure(ClearContentTypeHeaderForResourceEndpointRequest.class);
			callAndStopOnFailure(getCreditPortabilityEndpointCondition());
			callAndStopOnFailure(SetResourceMethodToGet.class);
			callAndStopOnFailure(protectedResourceUrl);
			callAndStopOnFailure(AddJWTAcceptHeaderRequest.class);
			callAndStopOnFailure(CreateRandomFAPIInteractionId.class);
			callAndStopOnFailure(AddFAPIInteractionIdToResourceEndpointRequest.class);
			callAndStopOnFailure(CallProtectedResource.class);
			callAndContinueOnFailure(ensureError, Condition.ConditionResult.FAILURE);
			eventLog.endBlock();
		});
	}

	// Idempotency Steps
	protected void performPortabilityRequestFlowWithExistingIdempotencyKey(String blockTitle, boolean modifyPayload) {
		runInBlock(blockTitle, () -> {
			call(callEndpointStepOneSequenceWithExistingIdempotencyKey());
			callAndStopOnFailure(getCreditPortabilityEndpointCondition());
			callAndStopOnFailure(SetResourceMethodToPost.class);
			callAndStopOnFailure(setProtectedResourceUrlCreditPortabilityPortabilitiesEndpoint());
			Class<? extends Condition> expectedResponseCode = getExpectedPostPortabilityResponseCode();
			callAndStopOnFailure(getPortabilityRequestPreparer());
			callAndStopOnFailure(CreatePortabilityRequestEntityClaims.class);
			if (modifyPayload) {
				callAndStopOnFailure(ModifyPortabilityPayloadCustomerContact.class);
				expectedResponseCode = EnsureResourceResponseCodeWas422.class;
			}
			else {
				callAndStopOnFailure(ModifyPayloadToOldValues.class);
			}
			call(callEndpointStepTwoSequence());
			validateStep(expectedResponseCode, getPayrollEligibilityOASValidator());
			if (modifyPayload) {
				validateErrorResponseCode(EnsureErrorResponseCodeFieldWasErroIdempotencia.class);
			}
			validatePortabilityResponseParticularSteps();
			eventLog.endBlock();
		});
	}

	protected ConditionSequence callEndpointStepOneSequenceWithExistingIdempotencyKey() {
		return sequenceOf(
			condition(CreateEmptyResourceEndpointRequestHeaders.class),
			condition(AddFAPIAuthDateToResourceEndpointRequest.class).requirements("FAPI1-BASE-6.2.2-3"),
			condition(AddIpV4FapiCustomerIpAddressToResourceEndpointRequest.class).requirements("FAPI1-BASE-6.2.2-4"),
			condition(CreateRandomFAPIInteractionId.class),
			condition(AddFAPIInteractionIdToResourceEndpointRequest.class).requirements("FAPI1-BASE-6.2.2-5"),
			condition(AddIdempotencyKeyHeader.class),
			condition(SetApplicationJwtContentTypeHeaderForResourceEndpointRequest.class),
			condition(SetApplicationJwtAcceptHeaderForResourceEndpointRequest.class)
		);
	}

	protected void callPostPatchCreditPortabilityEndpoint(String header, Boolean isPost, Class<? extends ResourceBuilder> protectedResourceUrl, Class<? extends Condition> prepareRequestBody, Boolean createEntityClaim, Class<? extends Condition> ensureError) {
		runInBlock(header, () -> {
			call(callEndpointStepOneSequence());
			callAndStopOnFailure(getCreditPortabilityEndpointCondition());
			if (isPost){
				callAndStopOnFailure(SetResourceMethodToPost.class);
			}
			else {
				callAndStopOnFailure(SetResourceMethodToPatch.class);
			}
			callAndStopOnFailure(protectedResourceUrl);
			callAndStopOnFailure(prepareRequestBody);
			if (createEntityClaim){
				callAndStopOnFailure(CreatePortabilityRequestEntityClaims.class);
			}
			call(callEndpointStepTwoSequence());
			callAndStopOnFailure(ensureError);
			eventLog.endBlock();
		});
	}

	protected void callGetLoansSetProductSubTypeAndValidateResponse() {
		preCallProtectedResource("GET Loans Contracts API");
		eventLog.startBlock(getLoansEventLogMessage());
		env.putString(getProductTypeEnvKey(), getProductSubType());
		call(validateGetLoansContractList());
	}

	protected String getProductTypeEnvKey() {
		return isPayrollCreditPortability()
			? "productSubTypeCategory"
			: "productSubType";
	}

	protected String getProductSubType() {
		return "CREDITO_PESSOAL_SEM_CONSIGNACAO";
	}

	protected String getLoansEventLogMessage() {
		return "Validate the response and retrieve all contractIds with productSubType as "
			+ getProductSubType() + " and companyCnpj";
	}

	protected Class<? extends Condition> setProtectedResourceUrlCreditPortabilityPortabilitiesEndpoint() {
		return isPayrollCreditPortability()
			? SetProtectedResourceUrlToPayrollCreditPortabilityPortabilitiesEndpoint.class
			: SetProtectedResourceUrlToCreditPortabilityPortabilitiesEndpoint.class;
	}

	protected Class<? extends  Condition> setProtectedResourceUrlCreditPortabilityEligibility() {
		return isPayrollCreditPortability()
			? SetProtectedResourceUrlToPayrollCreditPortabilityEligibility.class
			: SetProtectedResourceUrlToCreditPortabilityEligibility.class;
	}

	protected Class<? extends OpenApiValidator> getPortabilityEligibilityOASValidator() {
		return isPayrollCreditPortability()
			? GetPayrollCreditPortabilityEligibilityOASValidatorV1.class
			: setGetCreditPortabilityEligibilityOASValidator();
	}

	protected Class<? extends OpenApiValidator> setGetCreditPortabilityEligibilityOASValidator() {
		return GetCreditPortabilityEligibilityOASValidatorV1.class;
	}

	protected Class<? extends OpenApiValidator> getPayrollEligibilityOASValidator() {
		return isPayrollCreditPortability()
			? PostPayrollCreditPortabilityPortabilitiesOASValidatorV1.class
			: setPostCreditPortabilityPortabilitiesOASValidator();
	}

	protected Class<? extends OpenApiValidator> setPostCreditPortabilityPortabilitiesOASValidator() {
		return PostCreditPortabilitiesOASValidatorV1.class;
	}
	protected Class<? extends Condition> setResourceUrlToCreditPortabilityStatus() {
		return isPayrollCreditPortability()
			? SetProtectedResourceUrlToPayrollCreditPortabilityStatus.class
			: SetProtectedResourceUrlToCreditPortabilityStatus.class;
	}

	protected Class<? extends Condition> setResourceUrlToCreditPortabilityAccountData() {
		return isPayrollCreditPortability()
			? SetProtectedResourceUrlToPayrollCreditPortabilityAccountData.class
			: SetProtectedResourceUrlToCreditPortabilityAccountData.class;
	}

	protected Class<? extends OpenApiValidator> getGetCreditPortabilityAccountDataOASValidator() {
		return isPayrollCreditPortability()
			? GetPayrollCreditPortabilityAccountDataOASValidatorV1.class
			: setGetCreditPortabilityAccountDataOASValidator();
	}

	protected Class<? extends OpenApiValidator> setGetCreditPortabilityAccountDataOASValidator() {
		return GetCreditPortabilityAccountDataOASValidatorV1.class;
	}

	protected Class<? extends OpenApiValidator> getPostCreditPortabilityIdentificationPaymentOASValidator() {
		return isPayrollCreditPortability()
			? PostPayrollCreditPortabilityIdentificationPaymentOASValidatorV1.class
			: setPostCreditPortabilityIdentificationPaymentOASValidator();
	}

	protected Class<? extends OpenApiValidator> setPostCreditPortabilityIdentificationPaymentOASValidator() {
		return PostCreditPortabilityIdentificationPaymentOASValidatorV1.class;
	}

	protected Class<? extends OpenApiValidator> getPatchCreditPortabilityIdentificationOASValidator() {
		return isPayrollCreditPortability()
			? PatchPayrollCreditPortabilityIdentificationOASValidatorV1.class
			: setPatchCreditPortabilityIdentificationOASValidator();
	}

	protected Class<? extends OpenApiValidator> setPatchCreditPortabilityIdentificationOASValidator() {
		return PatchCreditPortabilityIdentificationOASValidatorV1.class;
	}

	protected Class<? extends Condition> setResourceUrlToCreditPortabilityPaymentEndpoint() {
		return isPayrollCreditPortability()
			? SetProtectedResourceUrlToPayrollCreditPortabilityPaymentEndpoint.class
			: SetProtectedResourceUrlToCreditPortabilityPaymentEndpoint.class;
	}

	protected Class<? extends Condition> setResourceUrlToCreditPortabilityRequestDischargeEndpoint() {
		return SetProtectedResourceUrlToPayrollCreditPortabilityRequestDischargeEndpoint.class;
	}

	protected Class<? extends OpenApiValidator> getCreditPortabilityRequestDischargeOASValidator() {
		return PostPayrollCreditPortabilityRequestDischargeOASValidatorV1.class;
	}

	// Call the PATCH /portabilities/{portabilityId}/cancel endpoint
	protected void performPatchPortabilityCancellation() {
		eventLog.startBlock("Call the PATCH /portabilities/{portabilityId}/cancel endpoint");
		call(callEndpointStepOneSequence());
		callAndStopOnFailure(SetResourceMethodToPatch.class);
		callAndStopOnFailure(getPortabilityCancelRequestPreparer());
		callAndStopOnFailure(setProtectedResourceUrlCreditPortabilityCancelEndpoint());
		callAndStopOnFailure(CreatePortabilityRequestEntityClaims.class);
		call(callEndpointStepTwoSequence());
		validateStep(getExpectedPatchPortabilityResponseCode(), getPatchCreditPortabilityIdentificationOASValidator());
		if (getExpectedPatchPortabilityResponseCode() == EnsureResourceResponseCodeWas200.class) {
			env.putBoolean("portability_cancelled", true);
		}
		eventLog.endBlock();
	}

	protected Class<? extends Condition> getPortabilityCancelRequestPreparer() {
		return PreparePortabilityCancellationWithRejectedByUsuario.class;
	}

	protected Class<? extends Condition> setProtectedResourceUrlCreditPortabilityCancelEndpoint() {
		return isPayrollCreditPortability()
			? SetProtectedResourceUrlToPayrollCreditPortabilityCancelEndpoint.class
			: SetProtectedResourceUrlToCreditPortabilityCancelEndpoint.class;
	}

	protected Class<? extends OpenApiValidator> getCreditPortabilityIdentificationOASValidator() {
		return isPayrollCreditPortability()
			? GetPayrollCreditPortabilityIdentificationOASValidatorV1.class
			: setGetCreditPortabilityIdentificationDataOASValidator();
	}

	protected Class<? extends OpenApiValidator> setGetCreditPortabilityIdentificationDataOASValidator() {
		return GetCreditPortabilityIdentificationOASValidatorV1.class;
	}

	// POLL the GET /portabilities/{portabilityId} for up to 10 minutes while the status is RECEIVED or PENDING
	protected void performPollingGetPortabilityIdUntilStatus() {
		eventLog.startBlock(String.format("POLL the GET /portabilities/{portabilityId} for up to 10 minutes while the status is %s", getPortabilityPollingStatusDescription()));
		repeatSequence(this::getPortabilityPollingSequence)
			.untilTrue("portability_status_check_for_reject")
			.trailingPause(10)
			.times(60)
			.onTimeout(sequenceOf(
				condition(TestTimedOut.class),
				condition(ChuckWarning.class)))
			.run();
		eventLog.endBlock();

		runInBlock(String.format("Expect 200 - Validate the response and ensure the status field is equal to %s", getPollPortabilityIdFinalStatus()), () -> {
			call(new OpenApiValidatorSequence(EnsureResourceResponseCodeWas200.class, getCreditPortabilityIdentificationOASValidator()));
			callAndStopOnFailure(ensureFinalStatusAfterPolling());
			ensureFinalStatusReasonAfterPolling();
		});
	}

	protected void performPollingGetPortabilityIdWithTime(String statusTitle, int times, int trailingPause, Class<? extends Condition> statusCondition, String statusDescription, Class<? extends Condition> finalStatusCondition) {
		eventLog.startBlock(String.format(
			"POLL the GET /portabilities/{portabilityId} %s", statusTitle));
		repeatSequence(() -> getPortabilityPollingSequenceWithStatus(statusCondition))
			.untilTrue("portability_status_check_for_reject")
			.trailingPause(trailingPause)
			.times(times)
			.onTimeout(sequenceOf(
				condition(TestTimedOut.class),
				condition(ChuckWarning.class)))
			.run();

		eventLog.endBlock();

		runInBlock(String.format("Expect 200 - Validate the response and ensure the status field is equal to %s", statusDescription), () -> {
			call(new OpenApiValidatorSequence(EnsureResourceResponseCodeWas200.class, getCreditPortabilityIdentificationOASValidator()));
			callAndStopOnFailure(finalStatusCondition);
		});
	}

	protected void performSecondPollingGetPortabilityIdWhileStatusIs() {
		eventLog.startBlock(String.format("POLL the GET /portabilities/{portabilityId} for up to 10 minutes while the status is %s", getPortabilitySecondPollingStatusDescription()));
		repeatSequence(this::getPortabilitySecondPollingSequence)
			.untilTrue("portability_status_check_for_reject")
			.trailingPause(10)
			.times(60)
			.onTimeout(sequenceOf(
				condition(TestTimedOut.class),
				condition(ChuckWarning.class)))
			.run();
		eventLog.endBlock();

		runInBlock(String.format("Expect 200 - Validate the response and ensure the status field is equal to %s", getSecondPollPortabilityIdFinalStatus()), () -> {
			call(new OpenApiValidatorSequence(EnsureResourceResponseCodeWas200.class, getCreditPortabilityIdentificationOASValidator()));
			callAndStopOnFailure(ensureFinalStatusAfterSecondPolling());
			ensureFinalStatusReasonAfterSecondPolling();
		});
	}

	protected String getPortabilityPollingStatusDescription() {
		return "RECEIVED or PENDING";
	}

	protected String getPortabilitySecondPollingStatusDescription() {
		return "ACCEPTED_SETTLEMENT_COMPLETED or REJECTED";
	}

	protected ConditionSequence getPortabilityPollingSequence() {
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
			condition(getStatusPollStatusCondition())
		);
	}

	protected ConditionSequence getPortabilityPollingSequenceWithStatus(Class<? extends Condition> statusCondition) {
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
			condition(statusCondition)
		);
	}

	protected ConditionSequence getPortabilitySecondPollingSequence() {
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
			condition(getStatusPollStatusConditionTwo())
		);
	}

	protected Class<? extends Condition> ensureFinalStatusAfterPolling() {
		return EnsureContractStatusWasCancelled.class;
	}

	protected Class<? extends Condition> ensureFinalStatusAfterSecondPolling() {
		return EnsureContractStatusWasRejected.class;
	}

	protected void ensureFinalStatusReasonAfterPolling() {}
	protected void ensureFinalStatusReasonAfterSecondPolling() {}

	protected Class<? extends Condition> getStatusPollStatusCondition() {
		return CheckPortabilityStatusWasRcvdOrPndg.class;
	}

	protected Class<? extends Condition> getStatusPollStatusConditionTwo() {
		return CheckPortabilityStatusWasAcceptedSettlementCompletedOrRejected.class;
	}

	protected void executeParticularTestSteps() {
	}

	protected Class<? extends Condition> getPortabilityRequestPreparer() {
		return isPayrollCreditPortability()
			? PreparePayrollPortabilityRequest.class
			: getCreditPortabilityRequestPreparer();
	}

	protected Class<? extends Condition> getCreditPortabilityRequestPreparer() {
		return PreparePortabilityRequest.class;
	}

	// toggle methods to enable/disable specific test steps
	protected boolean enablePortabilityRequest() {
		return true;
	}

	protected boolean shouldExtractPortabilityId() {
		return true;
	}

	protected boolean isExpectedPortabilityEligibilityIsEligible() {
		return true;
	}

	protected boolean enableCreateClientCredentialsToken() {
		return false;
	}

	protected boolean enablePaymentFlowAndExtractContractOutstandingBalance() {
		return false;
	}

	protected boolean enableFvpCompanyDataInPortabilityRequest() {
		return false;
	}

	protected boolean enableResourcesApiV3Polling() {
		return false;
	}

	// values that need to be overridden in some test modules
	protected String getPortabilityRequestTitle() {
		return "Call the POST /portabilities endpoint with the parameters specified in the test description";
	}

	protected Class<? extends Condition> getExpectedPostPortabilityResponseCode() {
		return EnsureResourceResponseCodeWas202.class; // default value.
	}

	protected Class<? extends Condition> getExpectedPatchPortabilityResponseCode() {
		return EnsureResourceResponseCodeWas200.class;
	}

	protected String getPollPortabilityIdFinalStatus() {
		return ContractCreditPortabilityStatusEnum.ACCEPTED_SETTLEMENT_IN_PROGRESS.toString();
	}

	protected String getSecondPollPortabilityIdFinalStatus() {
		return "REJECTED and statusReason.reasonType as DECURSO_DO_PRAZO_PARA_PAGAMENTO";
	}

	protected String getPollPortabilityPaymentTitle() {
		return ContractCreditPortabilityStatusEnum.ACCEPTED_SETTLEMENT_IN_PROGRESS.toString();
	}

	protected String getExpectedPortabilityEligibilityStatus() {
		return ContractCreditPortabilityEligibilityStatusEnum.DISPONIVEL.name();
	}

	protected void validateErrorResponseCode(Class<? extends Condition> condition) {
		call(exec().mapKey("endpoint_response", "resource_endpoint_response_full"));
		callAndContinueOnFailure(condition, Condition.ConditionResult.FAILURE);
		call(exec().unmapKey("endpoint_response"));
	}

	private void getCompanyCnpjForContract() {
		String contractId = env.getString("contractId");
		JsonObject map = env.getObject("contractIdCompanyCnpjMap");
		String companyCnpj = OIDFJSON.getString(map.get(contractId));
		env.putString("companyCnpj", companyCnpj);
	}
}
