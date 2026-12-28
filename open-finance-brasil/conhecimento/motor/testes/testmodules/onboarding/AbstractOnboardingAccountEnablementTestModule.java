package net.openid.conformance.openbanking_brasil.testmodules.onboarding;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.ConditionSequenceRepeater;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.CallProtectedResource;
import net.openid.conformance.condition.client.FAPIBrazilAddExpirationToConsentRequest;
import net.openid.conformance.condition.client.FAPIBrazilCallPaymentConsentEndpointWithBearerToken;
import net.openid.conformance.openbanking_brasil.testmodules.phase2.AbstractPhase2TestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddPaymentConsentRequestBodyToConfigOpenFvp;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddResourceUrlToConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.BuildResourcesConfigResourceUrlFromConsentUrl;
import net.openid.conformance.openbanking_brasil.testmodules.support.CleanBrazilIds;
import net.openid.conformance.openbanking_brasil.testmodules.support.EnforceAbsenceOfDebtorAccount;
import net.openid.conformance.openbanking_brasil.testmodules.support.EnsureExpirationWasNotReturned;
import net.openid.conformance.openbanking_brasil.testmodules.support.FAPIBrazilCallPaymentConsentEndpointWithBearerTokenAnyMethod;
import net.openid.conformance.openbanking_brasil.testmodules.support.FAPIBrazilCallPaymentConsentEndpointWithBearerTokenAnyMethodAnyHeaders;
import net.openid.conformance.openbanking_brasil.testmodules.support.PaymentConsentIdExtractor;
import net.openid.conformance.openbanking_brasil.testmodules.support.PrepareToFetchConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.RemoveProxyFromConsentConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.SelectMANUCodeLocalInstrument;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetProtectedResourceUrlToConsentSelfEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetProtectedResourceUrlToSelfEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.ValidateSelfLinkRegex;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.ensureConsentStatusWas.AbstractEnsureConsentStatusWas;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.ensureConsentStatusWas.EnsureConsentWasAuthorised;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.ensureConsentStatusWas.EnsureConsentWasAwaitingAuthorisation;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.AbstractGetXFromAuthServer;
import net.openid.conformance.openbanking_brasil.testmodules.support.onboarding.CopyBrazilIdsToPaymentConsentIdentification;
import net.openid.conformance.openbanking_brasil.testmodules.support.onboarding.CopyConditionalCreditorFieldsToResource;
import net.openid.conformance.openbanking_brasil.testmodules.support.onboarding.LogPaymentConsentDebtorAccount;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.AddJWTAcceptHeaderRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.EditPaymentConsentRequestBodyToIncludeDefinedCreditor;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.EditPaymentConsentRequestBodyToIncludeDefinedCreditorAccount;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentConsentStatus.EnsurePaymentConsentStatusWasAuthorised;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentConsentStatus.EnsurePaymentConsentStatusWasAwaitingAuthorisation;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.setPaymentAmountTo.SetPaymentAmountTo05BRLOnConsent;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.validators.PaymentConsentValidatorV2;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.AddImmediatePurposeToConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.ScopesAndPermissionsBuilder;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFCategoryEnum;
import net.openid.conformance.openbanking_brasil.testmodules.support.scopesAndPermissionsBuilder.enums.OPFScopesEnum;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.CallGetPaymentConsentEndpointSequence;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.ValidateSelfEndpoint;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.ConditionCallBuilder;
import net.openid.conformance.testmodule.TestFailureException;
import org.springframework.http.HttpStatus;

import java.util.Optional;

public abstract class AbstractOnboardingAccountEnablementTestModule extends AbstractPhase2TestModule {

	private boolean customerDataFlow;

	protected abstract Class<? extends AbstractGetXFromAuthServer> getConsentsEndpoint();

	protected abstract Class<? extends AbstractGetXFromAuthServer> getPaymentConsentsEndpoint();

	protected abstract Class<? extends Condition> getPostCustomerDataConsentValidator();

	protected abstract Class<? extends Condition> getConsentValidator();

	protected abstract Class<? extends Condition> getPostPaymentConsentValidator();

	protected abstract Class<? extends Condition> getPaymentConsentValidator();

	@Override
	protected void configureClient() {
		callAndStopOnFailure(CleanBrazilIds.class, Condition.ConditionResult.FAILURE);
		Optional.ofNullable(env.getElementFromObject("config", "resource"))
			.map(JsonElement::getAsJsonObject)
			.ifPresent(resource -> resource.remove("consentUrl"));

		super.configureClient();

		selectValidationFlow();
	}

	protected void selectValidationFlow() {
		customerDataFlow = env.getString("config", "resource.consentUrl") != null;
		if (customerDataFlow) {
			runInBlock("Consents API registered - validating the account on the customer data flow",
				() -> callAndStopOnFailure(BuildResourcesConfigResourceUrlFromConsentUrl.class));
			buildCustomerDataScopesAndPermissions();
		} else {
			runInBlock("Consents API not registered - validating the account on the payment initiation flow", () -> {
				callAndStopOnFailure(getPaymentConsentsEndpoint());
				if (env.getString("config", "resource.consentUrl") == null) {
					throw new TestFailureException(getId(), "Neither the consents nor payment consents endpoint is registered for the server at the directory");
				}
				callAndStopOnFailure(AddResourceUrlToConfig.class);
				callAndStopOnFailure(CopyBrazilIdsToPaymentConsentIdentification.class);
				callAndStopOnFailure(CopyConditionalCreditorFieldsToResource.class);
			});
			new ScopesAndPermissionsBuilder(env, eventLog)
				.addScopes(OPFScopesEnum.PAYMENTS, OPFScopesEnum.OPEN_ID)
				.build();
		}
	}

	private void buildCustomerDataScopesAndPermissions() {
		ScopesAndPermissionsBuilder scopesAndPermissionsBuilder = new ScopesAndPermissionsBuilder(env, eventLog)
			.addPermissionsBasedOnCategory(OPFCategoryEnum.INVESTMENTS, OPFCategoryEnum.EXCHANGES)
			.addScopesBasedOnCategory(OPFCategoryEnum.INVESTMENTS, OPFCategoryEnum.EXCHANGES)
			.addScopes(OPFScopesEnum.OPEN_ID);
		if (isBusiness()) {
			scopesAndPermissionsBuilder
				.addPermissionsBasedOnCategory(OPFCategoryEnum.ALL_BUSINESS_PHASE2)
				.addScopesBasedOnCategory(OPFCategoryEnum.ALL_BUSINESS_PHASE2);
		} else {
			scopesAndPermissionsBuilder
				.addPermissionsBasedOnCategory(OPFCategoryEnum.ALL_PERSONAL_PHASE2)
				.addScopesBasedOnCategory(OPFCategoryEnum.ALL_PERSONAL_PHASE2);
		}
		scopesAndPermissionsBuilder.build();
	}

	@Override
	protected ConditionSequence getConsentAndResourceV2EndpointSequence() {
		return sequenceOf(
			condition(getConsentsEndpoint()).dontStopOnFailure().onFail(Condition.ConditionResult.INFO)
		);
	}

	@Override
	protected Class<? extends Condition> addPaymentConsentRequestBodyToConfig() {
		return AddPaymentConsentRequestBodyToConfigOpenFvp.class;
	}

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		super.onConfigure(config, baseUrl);
		if (!customerDataFlow) {
			callAndStopOnFailure(EditPaymentConsentRequestBodyToIncludeDefinedCreditorAccount.class);
			callAndStopOnFailure(EditPaymentConsentRequestBodyToIncludeDefinedCreditor.class);
			callAndStopOnFailure(SetPaymentAmountTo05BRLOnConsent.class);
			callAndStopOnFailure(SelectMANUCodeLocalInstrument.class);
			callAndStopOnFailure(RemoveProxyFromConsentConfig.class);
			callAndStopOnFailure(AddImmediatePurposeToConsentRequest.class);
			callAndStopOnFailure(EnforceAbsenceOfDebtorAccount.class);
		}
	}

	@Override
	protected ConditionSequence createOBBPreauthSteps() {
		ConditionSequence steps = super.createOBBPreauthSteps();
		if (customerDataFlow) {
			steps.skip(FAPIBrazilAddExpirationToConsentRequest.class, "testing consent without expiration");
		}
		return steps;
	}

	@Override
	protected Class<? extends Condition> getPostConsentValidator() {
		return customerDataFlow ? getPostCustomerDataConsentValidator() : getPostPaymentConsentValidator();
	}

	@Override
	protected void performPreAuthorizationSteps() {
		super.performPreAuthorizationSteps();
		if (customerDataFlow) {
			fetchConsentToCheckStatus("AWAITING_AUTHORISATION", new EnsureConsentWasAwaitingAuthorisation());
		} else {
			callAndContinueOnFailure(EnsurePaymentConsentStatusWasAwaitingAuthorisation.class, Condition.ConditionResult.FAILURE);
		}
	}

	@Override
	protected void performPostAuthorizationFlow() {
		if (customerDataFlow) {
			super.performPostAuthorizationFlow();
			return;
		}

		runInBlock("Checking the created payment consent - Expecting AUTHORISED status", () -> {
			callAndStopOnFailure(PaymentConsentIdExtractor.class);
			callAndStopOnFailure(PrepareToFetchConsentRequest.class);
			call(new CallGetPaymentConsentEndpointSequence()
				.replace(PaymentConsentValidatorV2.class, condition(getPaymentConsentValidator())
					.dontStopOnFailure()
					.onFail(Condition.ConditionResult.FAILURE)));
		});

		runInBlock("Check payment consent status and report the debtor account", () -> {
			callAndContinueOnFailure(EnsurePaymentConsentStatusWasAuthorised.class, Condition.ConditionResult.FAILURE);
			callAndStopOnFailure(LogPaymentConsentDebtorAccount.class);
		});

		onPostAuthorizationFlowComplete();
	}

	@Override
	protected void fetchConsentToCheckStatus(String status, AbstractEnsureConsentStatusWas statusCondition) {
		env.mapKey("consent_endpoint_response_full", "resource_endpoint_response_full");
		super.fetchConsentToCheckStatus(status, statusCondition);
		runInBlock("Validate GET consent response", () -> {
			callAndContinueOnFailure(getConsentValidator(), Condition.ConditionResult.FAILURE);
			if ("AWAITING_AUTHORISATION".equals(status)) {
				callAndStopOnFailure(EnsureExpirationWasNotReturned.class);
			}
		});
		env.unmapKey("consent_endpoint_response_full");
	}

	@Override
	protected void requestProtectedResource() {
		if (validationStarted) {
			return;
		}
		validationStarted = true;
		fetchConsentToCheckStatus("AUTHORISED", new EnsureConsentWasAuthorised());
	}

	@Override
	protected void validateResponse() {}

	@Override
	protected void call(ConditionCallBuilder builder) {
		super.call(builder);

		if (FAPIBrazilCallPaymentConsentEndpointWithBearerToken.class.equals(builder.getConditionClass()) ||
			FAPIBrazilCallPaymentConsentEndpointWithBearerTokenAnyMethod.class.equals(builder.getConditionClass()) ||
			FAPIBrazilCallPaymentConsentEndpointWithBearerTokenAnyMethodAnyHeaders.class.equals(builder.getConditionClass())) {
			validatePaymentConsentSelfLink();
		}
	}

	// Payment consent path
	private void validatePaymentConsentSelfLink() {
		String responseFull = "consent_endpoint_response_full";
		if (ConditionSequenceRepeater.isSelfLinkValidationSuppressed(env) || !isEndpointCallSuccessful(responseFull)) {
			return;
		}

		call(exec().startBlock("Validate Consent Self link"));
		env.mapKey(ValidateSelfLinkRegex.RESPONSE_ENV_KEY, responseFull);
		callAndContinueOnFailure(ValidateSelfLinkRegex.class, Condition.ConditionResult.FAILURE);
		env.unmapKey(ValidateSelfLinkRegex.RESPONSE_ENV_KEY);

		env.putString("recursion", "true");
		env.mapKey("resource_endpoint_response_full", responseFull);
		try {
			call(new ValidateSelfEndpoint()
				.replace(SetProtectedResourceUrlToSelfEndpoint.class, condition(SetProtectedResourceUrlToConsentSelfEndpoint.class))
				.replace(CallProtectedResource.class, sequenceOf(
					condition(AddJWTAcceptHeaderRequest.class),
					condition(CallProtectedResource.class)
				)));
		} finally {
			env.unmapKey("resource_endpoint_response_full");
			env.putString("recursion", "false");
		}
	}

	private boolean isEndpointCallSuccessful(String responseFull) {
		Integer status = env.getInteger(responseFull, "status");
		return status != null && (status == HttpStatus.CREATED.value() || status == HttpStatus.OK.value());
	}

	@Override
	public void cleanup() {
		if (customerDataFlow) {
			super.cleanup();
		}
	}

	private boolean isBusiness() {
		return "business".equals(env.getString("config", "consent.productType"));
	}
}
