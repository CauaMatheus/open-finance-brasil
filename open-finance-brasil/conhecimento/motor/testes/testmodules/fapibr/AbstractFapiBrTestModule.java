package net.openid.conformance.openbanking_brasil.testmodules.fapibr;

import net.openid.conformance.condition.client.ExtractMTLSCertificatesFromConfiguration;
import net.openid.conformance.condition.client.GetResourceEndpointConfiguration;
import net.openid.conformance.condition.client.GetStaticClientConfiguration;
import net.openid.conformance.condition.client.ValidateMTLSCertificatesHeader;
import net.openid.conformance.fapi1advancedfinal.AbstractFAPI1AdvancedFinalServerTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddPaymentConsentRequestBodyToConfigOpenFvp;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddProductTypeToPhase2Config;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddSandboxDirectoryKeystoreToConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.CopyBrazilCpfToLoggedUserIdentification;
import net.openid.conformance.openbanking_brasil.testmodules.support.EnsureBrazilCpf;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.setPaymentAmountTo.SetPaymentAmountTo1BRLOnConsent;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv5.purpose.AddImmediatePurposeToConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.GetAuthServerFromParticipantsEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.EnsureFapiBrConsentEndpointWasResolved;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetFapiBrDataConsentEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetPaymentConsentsV5Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.SetFapiBrClientScopeFromConsentFamily;
import com.google.common.base.Strings;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.ensureConsentStatusWas.EnsureConsentWasAuthorised;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.ensureConsentStatusWas.EnsureConsentWasAwaitingAuthorisation;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentConsentStatus.EnsurePaymentConsentStatusWasAuthorised;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.ensurePaymentConsentStatus.EnsurePaymentConsentStatusWasAwaitingAuthorisation;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantConfigurationFields;
import net.openid.conformance.variant.VariantHidesConfigurationFields;
import net.openid.conformance.openbanking_brasil.testmodules.support.fapibr.CheckPARResponseExpiresInIsAtLeast120Seconds;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.FapiBrFetchConsentSteps;

@VariantConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"server.discoveryUrl",
	"client.client_id",
	"client.jwks",
	"mtls.key",
	"mtls.cert",
	"mtls.ca",
	"directory.discoveryUrl",
	"resource.brazilCpf",
	"resource.brazilCnpj",
	"resource.businessEntityIdentification",
	"resource.brazilOrganizationId"
})
@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"resource.consentUrl",
	"consent.productType"
})
public abstract class AbstractFapiBrTestModule extends AbstractFAPI1AdvancedFinalServerTestModule {

	@Override
	protected void configureClient() {
		callAndStopOnFailure(GetStaticClientConfiguration.class);

		exposeEnvString("client_id");

		callAndContinueOnFailure(ValidateMTLSCertificatesHeader.class, Condition.ConditionResult.WARNING);
		callAndContinueOnFailure(ExtractMTLSCertificatesFromConfiguration.class, Condition.ConditionResult.FAILURE);

		validateClientConfiguration();
	}

	@Override
	protected void setupResourceEndpoint() {
		eventLog.startBlock("Resolve the consent endpoint from the Directory");

		callAndStopOnFailure(AddSandboxDirectoryKeystoreToConfig.class);
		callAndStopOnFailure(GetAuthServerFromParticipantsEndpoint.class);
		callAndStopOnFailure(GetFapiBrDataConsentEndpoint.class);
		if (consentEndpointNotYetResolved()) {
			callAndStopOnFailure(GetPaymentConsentsV5Endpoint.class);
		}
		callAndStopOnFailure(EnsureFapiBrConsentEndpointWasResolved.class);

		callAndStopOnFailure(SetFapiBrClientScopeFromConsentFamily.class);

		callAndStopOnFailure(GetResourceEndpointConfiguration.class);

		if (paymentConsentsFamilyWasResolved()) {
			callAndStopOnFailure(CopyBrazilCpfToLoggedUserIdentification.class);
			callAndStopOnFailure(AddPaymentConsentRequestBodyToConfigOpenFvp.class);
			callAndStopOnFailure(SetPaymentAmountTo1BRLOnConsent.class);
			callAndStopOnFailure(AddImmediatePurposeToConsentRequest.class);
		} else {
			callAndStopOnFailure(EnsureBrazilCpf.class);
			callAndStopOnFailure(AddProductTypeToPhase2Config.class);
		}

		eventLog.endBlock();
	}

	@Override
	protected void requestProtectedResource() {
		// No resource API call
	}

	private boolean paymentConsentsFamilyWasResolved() {
		return EnsureFapiBrConsentEndpointWasResolved.PAYMENT_CONSENTS_FAMILY
			.equals(env.getString(EnsureFapiBrConsentEndpointWasResolved.CONSENT_FAMILY_ENV_KEY));
	}

	private boolean consentEndpointNotYetResolved() {
		return Strings.isNullOrEmpty(env.getString("config", "resource.consentUrl"));
	}


	@Override
	protected void performPARRedirectWithRequestUri() {
		checkRequestUriMinimumValidity();
		super.performPARRedirectWithRequestUri();
	}

	protected void checkRequestUriMinimumValidity() {
		callAndContinueOnFailure(CheckPARResponseExpiresInIsAtLeast120Seconds.class, Condition.ConditionResult.FAILURE, "FAPI-BR-5.1-17");
	}

	protected void ensureCreatedConsentIsAwaitingAuthorisation() {
		if (brazilPayments.isTrue()) {
			callAndContinueOnFailure(EnsurePaymentConsentStatusWasAwaitingAuthorisation.class, Condition.ConditionResult.FAILURE);
		} else {
			callAndContinueOnFailure(EnsureConsentWasAwaitingAuthorisation.class, Condition.ConditionResult.FAILURE);
		}
	}

	protected void fetchConsentAndEnsureAwaitingAuthorisation() {
		eventLog.startBlock("Fetching the created consent - expecting AWAITING_AUTHORISATION");
		call(new FapiBrFetchConsentSteps(brazilPayments.isTrue()));
		if (brazilPayments.isTrue()) {
			callAndContinueOnFailure(EnsurePaymentConsentStatusWasAwaitingAuthorisation.class, Condition.ConditionResult.FAILURE);
		} else {
			callAndContinueOnFailure(EnsureConsentWasAwaitingAuthorisation.class, Condition.ConditionResult.FAILURE);
		}
		eventLog.endBlock();
	}

	protected void fetchConsentAndEnsureAuthorised() {
		eventLog.startBlock("Fetching the consent after the redirect - expecting AUTHORISED");
		call(new FapiBrFetchConsentSteps(brazilPayments.isTrue()));
		if (brazilPayments.isTrue()) {
			callAndContinueOnFailure(EnsurePaymentConsentStatusWasAuthorised.class, Condition.ConditionResult.FAILURE);
		} else {
			callAndContinueOnFailure(EnsureConsentWasAuthorised.class, Condition.ConditionResult.FAILURE);
		}
		eventLog.endBlock();
	}
}
