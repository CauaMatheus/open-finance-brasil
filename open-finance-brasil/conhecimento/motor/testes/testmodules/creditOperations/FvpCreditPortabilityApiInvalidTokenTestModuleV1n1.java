package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.fvp.open.v1n1;

import com.google.common.base.Strings;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.UnregisterDynamicallyRegisteredClient;
import net.openid.conformance.openbanking_brasil.testmodules.support.clientoverride.OverrideScopeWithOpenIdCreditPortabilityLoansResources;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.SetFvpCompanyData;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.SetMockContractData;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.creditPortability.abstracts.AbstractCreditPortabilityCorePathTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability.PreparePortabilityRequestV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.v3.GetConsentV3Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.InsertProdCpfValueToConfigIfAbsent;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.EnsureResourceResponseCodeWas401or403;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.GetCreditPortabilityAccountDataOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.GetCreditPortabilityEligibilityOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.GetCreditPortabilityIdentificationOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.PatchCreditPortabilityIdentificationOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.PostCreditPortabilitiesOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.creditPortability.v1n1.PostCreditPortabilityIdentificationPaymentOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.BrazilFvpDcrConfigureClientSequence;
import net.openid.conformance.openbanking_brasil.testmodules.support.sequences.OpenApiValidatorSequence;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.ClientAuthType;
import net.openid.conformance.variant.FAPI1FinalOPProfile;

@PublishTestModule(
	testName = "fvp_credit-portability_api_invalid_token_test-module_v1-1",
	displayName = "fvp_credit-portability_api_invalid_token_test-module_v1-1",
	summary = """
		Ensure that the POST /portabilities endpoint rejects a request authorized with a client_credentials token:

		- Generate a client-credentials token with scope consents
		- Call the POST /portabilities endpoint, sending a mocked but valid payload with data.institution.proposing.companyCnpj = FVP CNPJ and sending Authorization as a token with the client_credentials grant
		- Expects 401 or 403 - Validate error message
		""",
	profile = OBBProfile.OBB_PROFILE,
	configurationFields = {
		"server.discoveryUrl",
		"server.authorisationServerId",
		"client.client_id",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"directory.discoveryUrl",
		"resource.brazilCpf"
	}
)
public class FvpCreditPortabilityApiInvalidTokenTestModuleV1n1 extends AbstractCreditPortabilityCorePathTestModule {

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		callAndStopOnFailure(InsertProdCpfValueToConfigIfAbsent.class);
		super.onConfigure(config, baseUrl);
	}

	@Override
	protected String getPortabilityRequestTitle() {
		return "Call the POST /portabilities endpoint, sending Authorization as a token with the client_credentials grant";
	}

	@Override
	protected Class<? extends Condition> getExpectedPostPortabilityResponseCode() {
		return EnsureResourceResponseCodeWas401or403.class;
	}

	@Override
	protected boolean enableFvpCompanyDataInPortabilityRequest() {
		return true;
	}

	@Override
	protected ConditionSequence getConsentAndResourceV2EndpointSequence() {
		// The module mocks the loan contract and never reads the loans API. Resolve the consents
		// endpoint softly so a participant without it skips before DCR instead of interrupting here.
		return sequenceOf(condition(GetConsentV3Endpoint.class)
			.onFail(Condition.ConditionResult.WARNING).dontStopOnFailure());
	}

	@Override
	protected void performAuthorizationFlow() {
		performPreAuthorizationSteps();
		callAndStopOnFailure(SetMockContractData.class);
		callAndStopOnFailure(SetFvpCompanyData.class);
		performPortabilityRequestFlow(getPortabilityRequestTitle(), false);
		fireTestFinished();
	}

	@Override
	protected void validateStep(Class<? extends Condition> expectedStatusCode, Class<? extends OpenApiValidator> validatorClass) {
		call(new OpenApiValidatorSequence(EnsureResourceResponseCodeWas401or403.class, validatorClass));
	}

	@Override
	protected void configureClientCredentials() {
		// Resolve the credit-portability endpoint before DCR so a participant that does not offer the
		// product skips cleanly instead of failing the dynamic-registration scope check.
		callAndContinueOnFailure(getCreditPortabilityEndpointCondition(), Condition.ConditionResult.WARNING);
		if (Strings.isNullOrEmpty(env.getString("config", "resource.resourceUrl"))) {
			fireTestSkipped("Authorisation Server does not have the credit-portability endpoint registered");
		}
		callAndStopOnFailure(OverrideScopeWithOpenIdCreditPortabilityLoansResources.class);
		call(new BrazilFvpDcrConfigureClientSequence(
			getVariant(ClientAuthType.class),
			jarm.isTrue(),
			getVariant(FAPI1FinalOPProfile.class)));
	}

	@Override
	public void cleanup() {
		eventLog.startBlock("Unregister dynamically registered client");
		call(condition(UnregisterDynamicallyRegisteredClient.class)
			.skipIfObjectsMissing("client")
			.onSkip(Condition.ConditionResult.INFO)
			.onFail(Condition.ConditionResult.FAILURE)
			.dontStopOnFailure());
		eventLog.endBlock();
	}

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
