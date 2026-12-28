package net.openid.conformance.openbanking_brasil.testmodules.optimisedJourney.v1.abstractModule;

import com.google.gson.JsonObject;
import net.openid.conformance.ConditionSequenceRepeater;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.AddFAPIAuthDateToResourceEndpointRequest;
import net.openid.conformance.condition.client.AddFAPIInteractionIdToResourceEndpointRequest;
import net.openid.conformance.condition.client.CallConsentEndpointWithBearerToken;
import net.openid.conformance.condition.client.CallProtectedResource;
import net.openid.conformance.condition.client.ClearAcceptHeaderForResourceEndpointRequest;
import net.openid.conformance.condition.client.CompareIdTokenClaims;
import net.openid.conformance.condition.client.CreateEmptyResourceEndpointRequestHeaders;
import net.openid.conformance.condition.client.CreateRandomFAPIInteractionId;
import net.openid.conformance.condition.client.EnsureAccessTokenValuesAreDifferent;
import net.openid.conformance.condition.client.ExtractRefreshTokenFromTokenResponse;
import net.openid.conformance.condition.client.ExtractTLSTestValuesFromOBResourceConfiguration;
import net.openid.conformance.condition.client.ExtractTLSTestValuesFromResourceConfiguration;
import net.openid.conformance.condition.client.FAPIBrazilAddExpirationToConsentRequest;
import net.openid.conformance.condition.client.FAPIBrazilCallPaymentConsentEndpointWithBearerToken;
import net.openid.conformance.condition.client.GetResourceEndpointConfiguration;
import net.openid.conformance.condition.client.SetProtectedResourceUrlToAccountsEndpoint;
import net.openid.conformance.condition.client.SetProtectedResourceUrlToSingleResourceEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.AbstractOBBrasilFunctionalTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.account.PrepareUrlForFetchingAccountBalances;
import net.openid.conformance.openbanking_brasil.testmodules.support.AccountSelector;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.AddJWTAcceptHeaderRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddProductTypeToPhase2Config;
import net.openid.conformance.openbanking_brasil.testmodules.support.CallConsentEndpointWithBearerTokenAnyHttpMethod;
import net.openid.conformance.openbanking_brasil.testmodules.support.ChuckWarning;
import net.openid.conformance.openbanking_brasil.testmodules.support.ClearContentTypeHeaderForResourceEndpointRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.ClearRequestObjectFromEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.CreatePaymentConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.EnsureOnlyOneAccountIdWasReturned;
import net.openid.conformance.openbanking_brasil.testmodules.support.EnsureOnlyOneResourceIdWithStatusAvailable;
import net.openid.conformance.openbanking_brasil.testmodules.support.ExpectJWTResponse;
import net.openid.conformance.openbanking_brasil.testmodules.support.FAPIBrazilCallPaymentConsentEndpointWithBearerTokenAnyMethod;
import net.openid.conformance.openbanking_brasil.testmodules.support.FAPIBrazilCallPaymentConsentEndpointWithBearerTokenAnyMethodAnyHeaders;
import net.openid.conformance.openbanking_brasil.testmodules.support.LoadConsentsAccessToken;
import net.openid.conformance.openbanking_brasil.testmodules.support.PrepareToFetchConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.PrepareToPostConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.SaveAccessToken;
import net.openid.conformance.openbanking_brasil.testmodules.support.SaveConsentsAccessToken;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetProtectedResourceUrlToConsentSelfEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetProtectedResourceUrlToPaymentsEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetProtectedResourceUrlToSelfEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetResourceMethodToGet;
import net.openid.conformance.openbanking_brasil.testmodules.support.ValidateSelfLinkRegex;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.BodyExtractor;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.AddAutomaticPaymentToTheResource;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.AddRecurringPaymentConsentRequestBodyToConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.AddRecurringPaymentResourceUrlToConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.AddRiskSignalsManualObjectToPixPaymentBody;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.FAPIBrazilAddRecurringConsentIdToClientScope;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.SetProtectedResourceUrlToRecurringPaymentsEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.addLocalInstrument.AddManuLocalInstrument;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createRecurringConfigurationObject.AbstractCreateRecurringConfigurationObject;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createRecurringConfigurationObject.CreateSweepingRecurringConfigurationObjectWithAllFields;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.EditRecurringPaymentBodyToSetUserDefinedCreditorAccount;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.editPaymentBody.EditRecurringPaymentsBodyToRemoveProxy;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.setAutomaticPaymentAmount.AbstractSetAutomaticPaymentAmount;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.setAutomaticPaymentAmount.SetAutomaticPaymentAmountTo1;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.AbstractGetXFromAuthServer;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetAccountsV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetAutomaticPaymentRecurringConsentV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.v3.GetConsentV3Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.v3.GetResourcesV3Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureConsentResponseCodeWas200;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas200;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas200or202;
import net.openid.conformance.openbanking_brasil.testmodules.support.optimisedJourney.AddJourneyIsLinkedToConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.optimisedJourney.AddJourneyObjectToConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.optimisedJourney.AddRecurringPaymentsToClientScope;
import net.openid.conformance.openbanking_brasil.testmodules.support.optimisedJourney.EditRecurringPaymentsConsentBodyToSetConsentsExpiration;
import net.openid.conformance.openbanking_brasil.testmodules.support.optimisedJourney.EnsureAvailableAmountDecreasedByOne;
import net.openid.conformance.openbanking_brasil.testmodules.support.optimisedJourney.EnsureJourneyObjectIsPresent;
import net.openid.conformance.openbanking_brasil.testmodules.support.optimisedJourney.ExtractAvailableAmount;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentConsentStatus.AbstractEnsurePaymentConsentStatusWas;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentConsentStatus.EnsurePaymentConsentStatusWasAuthorised;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentConsentStatus.EnsurePaymentConsentStatusWasAwaitingAuthorisation;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentStatus.ExtractAuthorisedConsentDebtorAccountIspb;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.ScopesAndPermissionsBuilder;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFPermissionsEnum;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFScopesEnum;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.CallPixPaymentsEndpointSequence;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.OpenBankingBrazilAutomaticPaymentsPreAuthorizationSteps;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.ResourceApiV2PollingSteps;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.ValidateRegisteredEndpoints;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.ValidateSelfEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.ValidateWellKnownUriSteps;
import net.openid.conformance.openbanking_brasil.testmodules.support.warningMessages.AvailableAmountUpdatePollingTimeout;
import net.openid.conformance.openbanking_brasil.testmodules.v2.GenerateRefreshAccessTokenSteps;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.sequence.client.RefreshTokenRequestSteps;
import net.openid.conformance.testmodule.ConditionCallBuilder;
import net.openid.conformance.testmodule.OIDFJSON;
import net.openid.conformance.testmodule.TestFailureException;
import net.openid.conformance.variant.ClientAuthType;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpMethod;

import java.text.ParseException;
import java.util.Optional;

/**
 * This Abstract Class performs the following test steps:
 * • Creates a Consent with the complete set of the accounts permission group ("ACCOUNTS_READ", "ACCOUNTS_BALANCES_READ", "RESOURCES_READ", "ACCOUNTS_OVERDRAFT_LIMITS_READ"), and set journey.isLinked to true.
 * • Expect 201 — Validate the response and retrieve consentId.
 * • Call the POST recurring-consents endpoint with sweeping accounts fields sending journey.isLinked as True and journey.linkId containing data-consent Id (URN)
 * • Expect 201
 * • Call the GET recurring-consents endpoint
 * • Expect 201 — Ensure status as AWAITING_AUTHORISATION
 * • Call PAR endpoint including consentId and recurringConsentId
 * • Expect 201 — Retrieve request_uri
 * • Redirect the user to authorize the Consent using the provided request_uri
 * • Expect a Successful authorization with an authorization code created
 * • Call the GET recurring-consents endpoint
 * • Expect 201 — Ensure status is AUTHORISED
 * • Call the GET /consents endpoint.
 * • Expect 200 — Ensure status is AUTHORISED, the journey.isLinked is set to True and journey.linkId contains recurring-consents Id (URN)
 * • Call GET /recurring-consents/{recurringConsentId}.
 * • Expect 200 — Ensure status is AUTHORISED, the journey.isLinked is set to True and journey.linkId contains the data-consent Id (URN), retrieve debtorAccount.number
 * • Call GET /account — Ensure there is only one accountId and retrieve it. Ensure data.number matches recurring-consents debtorAccount.number
 * • Calls GET /accounts/{accountId}/balances specifying the accountId
 * • Expects a 200 response — Retrieve original availableAmount.amount
 * • Call the POST recurring-payments endpoint with the amount set to 1.00 BRL sending creditor information as provided in test plan configuration.
 * • Expect 201
 * • Calls GET /accounts/{accountId}/balances specifying the accountId one more time
 * • Expects a 200 response — Validate that new availableAmount.amount = original availableAmount.amount - 1.00 BRL
 */

public class AbstractOptimisedJourneyApiSweepingPaymentsCoreTestModule extends AbstractOBBrasilFunctionalTestModule {

	@Override
	protected void configureClient() {
		callAndStopOnFailure(AddProductTypeToPhase2Config.class);
		call(new ValidateWellKnownUriSteps());
		call(new ValidateRegisteredEndpoints(getConsentAndResourceV2EndpointSequence()));
		super.configureClient();
	}

	protected ConditionSequence getConsentAndResourceV2EndpointSequence() {
		return sequenceOf(condition(GetConsentV3Endpoint.class),
			condition(GetAccountsV2Endpoint.class)
		);
	}

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		ScopesAndPermissionsBuilder scopesAndPermissionsBuilder = new ScopesAndPermissionsBuilder(env,eventLog);
		scopesAndPermissionsBuilder.addPermissions(
			OPFPermissionsEnum.ACCOUNTS_READ,
			OPFPermissionsEnum.ACCOUNTS_BALANCES_READ,
			OPFPermissionsEnum.RESOURCES_READ,
			OPFPermissionsEnum.ACCOUNTS_OVERDRAFT_LIMITS_READ)
		.addScopes(
			OPFScopesEnum.ACCOUNTS,
			OPFScopesEnum.RESOURCES,
			OPFScopesEnum.CONSENTS,
			OPFScopesEnum.OPEN_ID)
		.build();
	}

	@Override
	protected void performPreAuthorizationSteps() {
		call(createOBBPreAuthSteps());

		saveValuesToEnv();

		callAndStopOnFailure(getPaymentsConsentEndpoint());
		env.putString("recurring_consents_url", OIDFJSON.getString(env.getElementFromObject("resource", "consentUrl")));
		callAndStopOnFailure(consentBodyCondition().getClass());
		addRecurringPaymentConsentRequestBodyToConfig();

		call(createOBBPaymentsPreAuthSteps());

		callAndStopOnFailure(SaveAccessToken.class);
		env.putString("recurring_consent_id", env.getString("consent_id"));
		checkAwaitingAuthorisationStatus();
	}

	protected void checkAwaitingAuthorisationStatus() {
		fetchConsentToCheckStatus("recurring-consent","AWAITING_AUTHORISATION", new EnsurePaymentConsentStatusWasAwaitingAuthorisation());
	}

	protected Class<? extends AbstractGetXFromAuthServer> getPaymentsConsentEndpoint() {
		return GetAutomaticPaymentRecurringConsentV2Endpoint.class;
	}

	protected ConditionSequence createOBBPreAuthSteps() {
		return super.createOBBPreauthSteps().insertAfter(FAPIBrazilAddExpirationToConsentRequest.class,
			condition(AddJourneyIsLinkedToConsentRequest.class));
	}

	protected ConditionSequence createOBBPaymentsPreAuthSteps() {
		return new OpenBankingBrazilAutomaticPaymentsPreAuthorizationSteps(addTokenEndpointClientAuthentication, false)
			.insertAfter(CreatePaymentConsentRequest.class, condition(AddJourneyObjectToConsentRequest.class))
			.insertAfter(FAPIBrazilAddRecurringConsentIdToClientScope.class, condition(AddRecurringPaymentsToClientScope.class)
		);
	}

	protected AbstractCreateRecurringConfigurationObject consentBodyCondition() {
		return new CreateSweepingRecurringConfigurationObjectWithAllFields();
	}

	@Override
	protected void performPostAuthorizationFlow() {
		fetchConsentToCheckStatus("recurring-consent","AUTHORISED", new EnsurePaymentConsentStatusWasAuthorised());

		checkAuthorisationForConsentsEndpoint("consents");
		useClientCredentialsAccessToken();
		checkAuthorisationForConsentsEndpoint("recurring-consents");

		eventLog.startBlock(currentClientString() + "Call token endpoint");
		createAuthorizationCodeRequest();
		requestAuthorizationCode();
		requestProtectedResource();
		executeFurtherTestSteps();
		onPostAuthorizationFlowComplete();
	}

	@Override
	protected void requestAuthorizationCode() {
		super.requestAuthorizationCode();
		callAndStopOnFailure(ExtractRefreshTokenFromTokenResponse.class);
	}

	@Override
	protected void requestProtectedResource() {
		saveAuthorizationCode();
		makeRefreshTokenCall();
		performResourcesApiV3Polling();
		addResourceOrConsentUrlToResourceObj("resourceUrl", env.getString("accounts_url"));
		callAndStopOnFailure(SetProtectedResourceUrlToSingleResourceEndpoint.class);
		makeRefreshTokenCall();
		saveAuthorizationCode();
		super.requestProtectedResource();
	}

	protected void performResourcesApiV3Polling() {
		eventLog.startBlock("Call the GET /resources endpoint using the refresh_token");
		callAndStopOnFailure(ClearRequestObjectFromEnvironment.class);
		callAndStopOnFailure(ClearContentTypeHeaderForResourceEndpointRequest.class);
		callAndStopOnFailure(GetResourcesV3Endpoint.class);
		callAndStopOnFailure(SetProtectedResourceUrlToSingleResourceEndpoint.class);

		ResourceApiV2PollingSteps pollingSteps = new ResourceApiV2PollingSteps(this::repeatSequence, 10, 4, false);
		runInBlock("Expects a 200 or 202 - Validate Response", () -> call(pollingSteps));

		callAndStopOnFailure(EnsureResourceResponseCodeWas200or202.class);

		int status = Optional.ofNullable(env.getInteger("resource_endpoint_response_full", "status"))
			.orElseThrow(() -> new TestFailureException(getId(), "Could not find resource_endpoint_response_full"));

		if (status == HttpStatus.ACCEPTED.value()) {
			eventLog.startBlock("If 202 is returned: Start polling up to 5 minutes until 200 status is returned");
			ResourceApiV2PollingSteps secondPollingSteps = new ResourceApiV2PollingSteps(this::repeatSequence, 30, 10, true);
			runInBlock("Expect 200 - Validate Response", () -> call(secondPollingSteps));
			callAndStopOnFailure(EnsureResourceResponseCodeWas200.class);
			eventLog.endBlock();
		}

		callAndContinueOnFailure(EnsureOnlyOneResourceIdWithStatusAvailable.class, Condition.ConditionResult.FAILURE);
		eventLog.endBlock();
	}

	protected void saveAuthorizationCode() {
		env.mapKey("old_access_token", "authorization_code_access_token");
		callAndStopOnFailure(SaveAccessToken.class);
		eventLog.log("Saved the authorization_code access token", env.getObject("authorization_code_access_token"));
		env.unmapKey("old_access_token");
	}

	protected void checkAuthorisationForConsentsEndpoint(String consent) {
		fetchConsentToCheckStatus(consent,"AUTHORISED", new EnsurePaymentConsentStatusWasAuthorised());
		callAndContinueOnFailure(EnsureJourneyObjectIsPresent.class,Condition.ConditionResult.FAILURE);
		userAuthorisationCodeAccessToken();
	}

	protected void executeFurtherTestSteps() {
		callAccountBalanceEndpoint();
		callPaymentsEndpoint();
		makeRefreshTokenCall();
		performPollingGetAccountBalanceUntilAmountUpdate();
	}

	protected void callAccountBalanceEndpoint() {
		eventLog.startBlock("Fetch Account Balance");
		addResourceOrConsentUrlToResourceObj("resourceUrl", env.getString("accounts_url"));
		callAccountBalanceSequence();
		eventLog.endBlock();
	}

	protected void callAccountBalanceSequence() {
		call(getAccountBalanceSequence()
			.insertAfter(EnsureResourceResponseCodeWas200.class, condition(ExtractAvailableAmount.class)));
	}

	protected void callPaymentsEndpoint() {
		setupPaymentsResourceEndpoint();
		startPixPaymentsBlock();
		ConditionSequence pixSequence = getPixPaymentSequence();
		call(pixSequence);
	}

	// POLL the GET /accounts/{accountId}/balances for up to 10 minutes while the available amount is updated
	protected void performPollingGetAccountBalanceUntilAmountUpdate() {
		eventLog.startBlock("POLL the GET accounts/{accountId}/balances for up to 10 minutes while the available amount is updated");
		addResourceOrConsentUrlToResourceObj("resourceUrl", env.getString("accounts_url"));
		repeatSequence(this::getPollingBalanceWithValidationSequence)
			.untilTrue("available_amount_update_check")
			.trailingPause(30)
			.times(21)
			.refreshSequence(() -> new GenerateRefreshAccessTokenSteps(getVariant(ClientAuthType.class)), 5)
			.onTimeout(sequenceOf(
				condition(AvailableAmountUpdatePollingTimeout.class),
				condition(ChuckWarning.class)))
			.run();
		eventLog.endBlock();
	}

	@Override
	protected void validateResponse() {
		callAndContinueOnFailure(EnsureOnlyOneAccountIdWasReturned.class, Condition.ConditionResult.FAILURE);
		callAndStopOnFailure(AccountSelector.class);
	}

	protected void startPixPaymentsBlock() {
		eventLog.startBlock(currentClientString() + "Call pix/payments endpoint");
	}

	protected ConditionSequence getPixPaymentSequence() {
		return new CallPixPaymentsEndpointSequence().
			replace(SetProtectedResourceUrlToPaymentsEndpoint.class, condition(SetProtectedResourceUrlToRecurringPaymentsEndpoint.class));
	}

	protected void fetchConsentToCheckStatus(String consent, String status, AbstractEnsurePaymentConsentStatusWas statusCondition) {
		runInBlock(String.format("Checking the created %s - Expecting %s status", consent, status), () -> {
			if (consent.contains("recurring") || consent.contains("payments")) {
				callAndStopOnFailure(CreateEmptyResourceEndpointRequestHeaders.class);
				callAndStopOnFailure(AddFAPIAuthDateToResourceEndpointRequest.class);
				callAndStopOnFailure(CreateRandomFAPIInteractionId.class);
				callAndStopOnFailure(AddFAPIInteractionIdToResourceEndpointRequest.class, "FAPI1-BASE-6.2.2-5");
				callAndStopOnFailure(AddJWTAcceptHeaderRequest.class);
				callAndStopOnFailure(ExpectJWTResponse.class);
				addResourceOrConsentUrlToResourceObj("consentUrl", env.getString("recurring_consents_url"));
				env.putString("consent_id",env.getString("recurring_consent_id"));
				callAndStopOnFailure(PrepareToFetchConsentRequest.class);
				callAndContinueOnFailure(FAPIBrazilCallPaymentConsentEndpointWithBearerTokenAnyMethodAnyHeaders.class, Condition.ConditionResult.FAILURE);
			} else {
				callAndStopOnFailure(CreateEmptyResourceEndpointRequestHeaders.class);
				callAndStopOnFailure(AddFAPIAuthDateToResourceEndpointRequest.class);
				callAndStopOnFailure(CreateRandomFAPIInteractionId.class);
				callAndStopOnFailure(AddFAPIInteractionIdToResourceEndpointRequest.class, "FAPI1-BASE-6.2.2-5");
				callAndStopOnFailure(ClearAcceptHeaderForResourceEndpointRequest.class);
				addResourceOrConsentUrlToResourceObj("consentUrl", env.getString("consents_url"));
				env.putString("consent_id",env.getString("data_consent_id"));
				callAndStopOnFailure(LoadConsentsAccessToken.class);
				callAndStopOnFailure(PrepareToFetchConsentRequest.class);
				callAndStopOnFailure(CreateRandomFAPIInteractionId.class);
				callAndStopOnFailure(AddFAPIInteractionIdToResourceEndpointRequest.class, "FAPI1-BASE-6.2.2-5");
				callAndContinueOnFailure(CallConsentEndpointWithBearerTokenAnyHttpMethod.class, Condition.ConditionResult.FAILURE);
			}
			callAndContinueOnFailure(statusCondition.getClass(), Condition.ConditionResult.FAILURE); //Revert to callAndStop
			callAndStopOnFailure(EnsureConsentResponseCodeWas200.class);
			callAndContinueOnFailure(ExtractAuthorisedConsentDebtorAccountIspb.class, Condition.ConditionResult.INFO);
		});
	}

	protected void setupPaymentsResourceEndpoint() {
		callAndStopOnFailure(AddManuLocalInstrument.class);
		callAndStopOnFailure(addAutomaticPaymentToTheResource());
		callAndStopOnFailure(setAutomaticPaymentAmount().getClass());
		callAndStopOnFailure(PrepareToPostConsentRequest.class);
		callAndStopOnFailure(EditRecurringPaymentBodyToSetUserDefinedCreditorAccount.class);
		callAndStopOnFailure(EditRecurringPaymentsBodyToRemoveProxy.class);
		callAndStopOnFailure(AddRiskSignalsManualObjectToPixPaymentBody.class);
		callAndStopOnFailure(AddRecurringPaymentResourceUrlToConfig.class);
		callAndStopOnFailure(GetResourceEndpointConfiguration.class);
		callAndStopOnFailure(SetProtectedResourceUrlToSingleResourceEndpoint.class);
		callAndStopOnFailure(ExtractTLSTestValuesFromResourceConfiguration.class);
		callAndContinueOnFailure(ExtractTLSTestValuesFromOBResourceConfiguration.class, Condition.ConditionResult.INFO);
	}

	protected ConditionSequence getAccountBalanceSequence() {
		return sequenceOf(
			condition(CreateEmptyResourceEndpointRequestHeaders.class),
			condition(CreateRandomFAPIInteractionId.class),
			condition(AddFAPIInteractionIdToResourceEndpointRequest.class),
			condition(SetProtectedResourceUrlToAccountsEndpoint.class),
			condition(PrepareUrlForFetchingAccountBalances.class),
			condition(ClearRequestObjectFromEnvironment.class),
			condition(SetResourceMethodToGet.class),
			condition(CallProtectedResource.class),
			condition(EnsureResourceResponseCodeWas200.class)
			);
	}

	protected ConditionSequence getPollingBalanceWithValidationSequence() {
		return getAccountBalanceSequence()
			.then(condition(EnsureAvailableAmountDecreasedByOne.class));

	}

	protected Class<? extends Condition> addAutomaticPaymentToTheResource() {
		return AddAutomaticPaymentToTheResource.class;
	}

	protected AbstractSetAutomaticPaymentAmount setAutomaticPaymentAmount() {
		return new SetAutomaticPaymentAmountTo1();
	}

	protected void addRecurringPaymentConsentRequestBodyToConfig() {
		callAndStopOnFailure(AddRecurringPaymentConsentRequestBodyToConfig.class);
		callAndStopOnFailure(EditRecurringPaymentsConsentBodyToSetConsentsExpiration.class);
	}

	protected void saveValuesToEnv() {
		env.putString("data_consent_id",env.getString("consent_id"));
		env.putString("consents_url", OIDFJSON.getString(env.getElementFromObject("resource", "consentUrl")));
		env.putString("accounts_url", OIDFJSON.getString(env.getElementFromObject("resource", "resourceUrl")));
		callAndStopOnFailure(SaveConsentsAccessToken.class);
	}

	protected void addResourceOrConsentUrlToResourceObj(String urlType, String url) {
		JsonObject resource = env.getObject("config").getAsJsonObject("resource");
		resource.addProperty(urlType, url);
	}

	@Override
	protected void call(ConditionCallBuilder builder) {
		super.call(builder);

		String methodString = env.getString("http_method");
		HttpMethod method;
		if (methodString != null) {
			method = HttpMethod.valueOf(methodString);
			if (method.equals(HttpMethod.DELETE)) {
				return;
			}
		}

		if (CallProtectedResource.class.equals(builder.getConditionClass())) {
			forceGetCallToUseClientCredentialsToken(builder);
			validateSelfLinkUnlessSuppressed("resource_endpoint_response_full");
		}

		if (FAPIBrazilCallPaymentConsentEndpointWithBearerToken.class.equals(builder.getConditionClass()) ||
			FAPIBrazilCallPaymentConsentEndpointWithBearerTokenAnyMethod.class.equals(builder.getConditionClass()) ||
			FAPIBrazilCallPaymentConsentEndpointWithBearerTokenAnyMethodAnyHeaders.class.equals(builder.getConditionClass()) ||
			CallConsentEndpointWithBearerToken.class.equals(builder.getConditionClass()) ||
			CallConsentEndpointWithBearerTokenAnyHttpMethod.class.equals(builder.getConditionClass())) {
			validateSelfLinkUnlessSuppressed("consent_endpoint_response_full");
		}
	}


	private boolean isEndpointCallSuccessful(int status) {
		return status == HttpStatus.CREATED.value() || status == HttpStatus.OK.value();
	}

	protected void validateSelfLink(String responseFull) {

		String recursion = Optional.ofNullable(env.getString("recursion")).orElse("false");

		int status = Optional.ofNullable(env.getInteger(responseFull, "status"))
			.orElseThrow(() -> new TestFailureException(getId(), String.format("Could not find %s", responseFull)));

		String expectsFailure = Optional.ofNullable(env.getString("expects_failure")).orElse("false");

		if (!recursion.equals("true") && isEndpointCallSuccessful(status) && !expectsFailure.equals("true")) {

			env.putString("recursion", "true");
			call(exec().startBlock(responseFull.contains("consent") ? "Validate Consent Self link" : "Validate Self link"));
			env.mapKey("resource_endpoint_response_full", responseFull);

			ConditionSequence sequence = new ValidateSelfEndpoint();

			if (responseFull.contains("consent")) {
				sequence.replace(SetProtectedResourceUrlToSelfEndpoint.class, condition(SetProtectedResourceUrlToConsentSelfEndpoint.class));
				try {
					JsonObject body = OIDFJSON.toObject(
						BodyExtractor.bodyFrom(env, responseFull)
							.orElse(null)
					);
					if (body != null) {
						String self = Optional.ofNullable(body.getAsJsonObject("links"))
							.map(links -> links.get("self"))
							.map(OIDFJSON::getString)
							.orElse("");
						if (self.contains("automatic-payments") || (self.contains("/payments/") && self.contains("/consents/"))) {
							sequence.insertBefore(CallProtectedResource.class, condition(CreateEmptyResourceEndpointRequestHeaders.class));
							sequence.insertBefore(CallProtectedResource.class, condition(AddJWTAcceptHeaderRequest.class));
						}
					}
				} catch (ParseException e) {
					// If body extraction fails, skip JWT header addition (will use default JSON)
				}

				env.mapKey(ValidateSelfLinkRegex.RESPONSE_ENV_KEY, "consent_endpoint_response_full");
			} else {
				env.mapKey(ValidateSelfLinkRegex.RESPONSE_ENV_KEY, "resource_endpoint_response_full");
			}
			env.unmapKey(ValidateSelfLinkRegex.RESPONSE_ENV_KEY);

			call(sequence);
			env.unmapKey("resource_endpoint_response_full");
			env.putString("recursion", "false");
		}
		env.removeNativeValue("expects_failure");
	}

	protected void validateSelfLinkUnlessSuppressed(String responseFull) {
		if (ConditionSequenceRepeater.isSelfLinkValidationSuppressed(env)) {
			return;
		}

		validateSelfLink(responseFull);
	}

	protected void forceGetCallToUseClientCredentialsToken(ConditionCallBuilder builder) {
		if (CallProtectedResource.class.isAssignableFrom(builder.getConditionClass())) {
			String resourceUrl = Optional.ofNullable(env.getElementFromObject("resource", "resourceUrl"))
				.map(OIDFJSON::getString).orElse("");
			if (resourceUrl.contains("recurring-payments")) {
				eventLog.log("Load recurring-consents access token", env.getObject("old_access_token"));
				useClientCredentialsAccessToken();
			}
		}
	}

	protected void useClientCredentialsAccessToken(){
		env.mapKey("access_token", "old_access_token");
	}

	protected void userAuthorisationCodeAccessToken(){
		env.unmapKey("access_token");
	}

	protected void makeRefreshTokenCall() {
		call(new RefreshTokenRequestSteps(false, addTokenEndpointClientAuthentication)
			.skip(EnsureAccessTokenValuesAreDifferent.class, "Will not compare tokens")
			.skip(CompareIdTokenClaims.class, "Will not compare tokens"));
	}
}
