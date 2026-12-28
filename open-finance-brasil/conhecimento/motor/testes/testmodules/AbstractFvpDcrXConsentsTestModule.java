package net.openid.conformance.openbanking_brasil.testmodules;

import com.google.common.base.Strings;
import net.openid.conformance.ConditionSequenceRepeater;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.AddClientAssertionToRequest;
import net.openid.conformance.condition.client.AddClientIdToRequest;
import net.openid.conformance.condition.client.AddFAPIAuthDateToResourceEndpointRequest;
import net.openid.conformance.condition.client.CallTokenEndpointAndReturnFullResponse;
import net.openid.conformance.condition.client.CheckIfTokenEndpointResponseError;
import net.openid.conformance.condition.client.CheckTokenEndpointHttpStatus200;
import net.openid.conformance.condition.client.ClientManagementEndpointAndAccessTokenRequired;
import net.openid.conformance.condition.client.CreateClientAuthenticationAssertionClaims;
import net.openid.conformance.condition.client.CreateTokenEndpointRequestForClientCredentialsGrant;
import net.openid.conformance.condition.client.ExtractAccessTokenFromTokenResponse;
import net.openid.conformance.condition.client.FAPIBrazilSignPaymentConsentRequest;
import net.openid.conformance.condition.client.GetResourceEndpointConfiguration;
import net.openid.conformance.condition.client.SignClientAuthenticationAssertion;
import net.openid.conformance.fapi1advancedfinal.FAPI1AdvancedFinalBrazilDCRHappyFlow;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddDummyPersonalProductTypeToConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.CopyClientJwksToClient;
import net.openid.conformance.openbanking_brasil.testmodules.support.CreatePaymentConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.GetAuthServerFromParticipantsEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.InsertProdCpfValueToConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.AbstractGetXFromAuthServer;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetPaymentConsentsV5Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.v3.GetConsentV3Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.AddImmediatePurposeToConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.SignedPaymentConsentWithoutValidationSequence;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.sequence.client.CallDynamicRegistrationEndpointAndVerifySuccessfulResponse;
import net.openid.conformance.variant.ClientAuthType;

import java.util.function.Supplier;

public abstract class AbstractFvpDcrXConsentsTestModule extends FAPI1AdvancedFinalBrazilDCRHappyFlow {

	private static final String CONSENTS_URL_REGEX = "^https://.*?/open-banking/consents/v\\d+/consents$";

	protected ClientAuthType clientAuthType;

	protected abstract Class<? extends AbstractGetXFromAuthServer> getConsentEndpoint();
	protected abstract Class<? extends AbstractCondition> setConsentScopeOnTokenEndpointRequest();
	protected abstract void insertConsentProdValues();
	protected abstract void runTests();

	protected ConditionSequenceRepeater repeatSequence(Supplier<ConditionSequence> conditionSequenceSupplier) {
		return new ConditionSequenceRepeater(env, getId(), conditionSequenceSupplier, repeaterExecutionContext());
	}

	protected ConditionSequenceRepeater.ExecutionContext repeaterExecutionContext() {
		return new ConditionSequenceRepeater.ExecutionContext() {
			@Override
			public void call(ConditionSequence sequence) {
				AbstractFvpDcrXConsentsTestModule.this.call(sequence);
			}

			@Override
			public void callAndStopOnFailure(Class<? extends Condition> conditionClass) {
				AbstractFvpDcrXConsentsTestModule.this.callAndStopOnFailure(conditionClass);
			}

			@Override
			public void startBlock(String name) {
				eventLog.startBlock(name);
			}
		};
	}

	@Override
	public void start() {
		setStatus(Status.RUNNING);
		prepareToRunTests();
		runTests();
		super.onPostAuthorizationFlowComplete();
	}

	@Override
	protected void configureClient() {
		clientAuthType = getVariant(ClientAuthType.class);
		env.putString("config","resource.consentUrl","");
		env.putString("config","resource.resourceUrl","");
		super.configureClient();
	}

	@Override
	protected void setupResourceEndpoint() {
		// not needed as resource endpoint won't be called
	}

	@Override
	protected boolean scopeContains(String requiredScope) {
		// Not needed as scope field is optional
		return false;
	}

	@Override
	protected void callRegistrationEndpoint() {
		checkConsentURL();

		call(sequence(CallDynamicRegistrationEndpointAndVerifySuccessfulResponse.class));
		callAndContinueOnFailure(ClientManagementEndpointAndAccessTokenRequired.class, Condition.ConditionResult.FAILURE, "BrazilOBDCR-7.1", "RFC7592-2");
		eventLog.endBlock();
	}

	protected void checkConsentURL() {
		eventLog.startBlock("Checking consentURL");
		callAndStopOnFailure(GetAuthServerFromParticipantsEndpoint.class);
		callAndContinueOnFailure(getConsentEndpoint(), Condition.ConditionResult.WARNING);
		String consentUrl = env.getString("config", "resource.consentUrl");
		if (Strings.isNullOrEmpty(consentUrl) || (isConsentsV3() && !consentUrl.matches(CONSENTS_URL_REGEX))) {
			fireTestSkipped("Authorisation Server does not have consent url available");
		}
		eventLog.endBlock();
	}

	protected void prepareToRunTests() {
		eventLog.startBlock("Calling Token Endpoint using Client Credentials");
		call(callTokenEndpointShortVersion());
		eventLog.endBlock();

		eventLog.startBlock("Configuring dummy data");
		configureDummyData();
		eventLog.endBlock();
	}

	protected void configureDummyData() {
		callAndStopOnFailure(AddDummyPersonalProductTypeToConfig.class);
		insertConsentProdValues();
		callAndStopOnFailure(GetResourceEndpointConfiguration.class);
		callAndStopOnFailure(InsertProdCpfValueToConfig.class);
		if (isPaymentConsentV5()) {
			// 'purpose' is a payments v5 consent field; the v4 contract rejects it as a forbidden key.
			callAndStopOnFailure(AddImmediatePurposeToConsentRequest.class);
		}
	}

	protected boolean isPaymentConsentV5() {
		return GetPaymentConsentsV5Endpoint.class.equals(getConsentEndpoint());
	}

	protected boolean isConsentsV3() {
		return GetConsentV3Endpoint.class.equals(getConsentEndpoint());
	}

	protected ConditionSequence callTokenEndpointShortVersion() {
		ConditionSequence sequence = sequenceOf(
			condition(CreateTokenEndpointRequestForClientCredentialsGrant.class),
			condition(setConsentScopeOnTokenEndpointRequest()),
			exec().mapKey("request_form_parameters", "token_endpoint_request_form_parameters"),
			condition(AddClientIdToRequest.class),
			condition(CreateClientAuthenticationAssertionClaims.class).dontStopOnFailure(),
			condition(SignClientAuthenticationAssertion.class).dontStopOnFailure(),
			condition(AddClientAssertionToRequest.class).dontStopOnFailure(),
			exec().unmapKey("request_form_parameters"),
			condition(CallTokenEndpointAndReturnFullResponse.class),
			condition(CheckTokenEndpointHttpStatus200.class),
			condition(CheckIfTokenEndpointResponseError.class),
			condition(ExtractAccessTokenFromTokenResponse.class)
		);

		if (clientAuthType == ClientAuthType.MTLS) {
			sequence.skip(CreateClientAuthenticationAssertionClaims.class, "Not needed for MTLS")
				.skip(SignClientAuthenticationAssertion.class, "Not needed for MTLS")
				.skip(AddClientAssertionToRequest.class, "Not needed for MTLS");
		}
		return sequence;
	}

	protected ConditionSequence getPaymentsConsentSequence() {
		return new SignedPaymentConsentWithoutValidationSequence()
			.insertAfter(AddFAPIAuthDateToResourceEndpointRequest.class, condition(CreatePaymentConsentRequest.class))
			.insertBefore(FAPIBrazilSignPaymentConsentRequest.class, condition(CopyClientJwksToClient.class));
	}

	@Override
	protected void onPostAuthorizationFlowComplete() {
		// not needed as resource endpoint won't be called
	}

	@Override
	protected void logFinalEnv() {
		//Not needed here
	}
}
