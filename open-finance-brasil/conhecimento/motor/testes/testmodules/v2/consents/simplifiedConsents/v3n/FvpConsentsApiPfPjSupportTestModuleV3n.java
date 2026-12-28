package net.openid.conformance.openbanking_brasil.testmodules.v2.consents.simplifiedConsents.v3n;

import com.google.gson.JsonElement;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.AddFAPIInteractionIdToResourceEndpointRequest;
import net.openid.conformance.condition.client.CreateEmptyResourceEndpointRequestHeaders;
import net.openid.conformance.condition.client.CreateRandomFAPIInteractionId;
import net.openid.conformance.condition.client.FAPIBrazilAddExpirationToConsentRequest;
import net.openid.conformance.condition.client.SetConsentsScopeOnTokenEndpointRequest;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.specLoader.consentsv3n3.BuildPostConsentsV3n3Request;
import net.openid.conformance.openbanking_brasil.specLoader.consentsv3n3.CopyBuiltRequestBodyToConsentEndpointRequest;
import net.openid.conformance.openbanking_brasil.specLoader.consentsv3n3.LoadConsentsV3n3SpecInEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.AbstractFvpDcrXConsentsTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.CallConsentEndpointWithBearerTokenAnyHttpMethod;
import net.openid.conformance.openbanking_brasil.testmodules.support.PrepareToDeleteConsent;
import net.openid.conformance.openbanking_brasil.testmodules.support.PrepareToFetchConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.PrepareToPostConsentRequest;
import net.openid.conformance.openbanking_brasil.testmodules.support.SetContentTypeApplicationJson;
import net.openid.conformance.openbanking_brasil.testmodules.support.ciba.GetDeclaredProductTypesFromDirectory;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.pfPjSupport.CheckConsentResponseWasNot529;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.pfPjSupport.ConsentHolderType;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.pfPjSupport.EnsureHolderTypeSharingMatchesDirectoryFlag;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.pfPjSupport.PauseBeforeRetryingConsentOn529;
import net.openid.conformance.openbanking_brasil.testmodules.support.consent.pfPjSupport.PrepareHolderTypeConsent;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.AbstractGetXFromAuthServer;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.v3.GetConsentV3Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.BodyExtractor;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.OIDFJSON;
import net.openid.conformance.testmodule.PublishTestModule;

import java.text.ParseException;
import java.util.Optional;

@PublishTestModule(
	testName = "fvp-consents_api_pf-pj-support_test-module_v3-3-1",
	displayName = "Validate that consent API V3-3-1 shares personal and business customer data as the PF and PJ account flags declare",
	summary = """
		Ensure that the customer data the Authorisation Server shares for a personal and for a business holder matches the PF and PJ account flags declared in the Directory

		- Obtain the Authorisation Server from the Directory participants endpoint and resolve the consents v3 endpoint. If the family is not registered, skip this test, as there is no product to assert against
		- Create a client by performing a DCR against the provided server - Expect Success
		- Read the Suporta Contas PF and Suporta Contas PJ flags declared in the Directory
		- Call the POST Consents endpoint with CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ and RESOURCES_READ, and no businessEntity
		- Call the POST Consents endpoint with CUSTOMERS_BUSINESS_IDENTIFICATIONS_READ and RESOURCES_READ, and a businessEntity carrying the CNPJ 44471172000119
		- Treat a 201 carrying the customer permission as the holder type being shared, and a 422 SEM_PERMISSOES_FUNCIONAIS_RESTANTES as it not being shared
		- Expect the personal holder type shared when Suporta Contas PF is declared, and not shared when it is not
		- Expect the business holder type shared when Suporta Contas PJ is declared, and not shared when it is not
		- Fail on any other response, including a 201 that does not carry the permission, recording the returned permissions or the error code and the detail field, reporting the scenario as not read rather than as a divergence of the flag
		- If the Institution returns a 529 instead of the expected status, wait 10 seconds and retry the endpoint call - Do this sequence 3 times. Return a failure if all three calls were a 529
		- Run every scenario to the end, delete every consent created and delete the created client
		""",
	profile = OBBProfile.OBB_PROFILE,
	configurationFields = {
		"server.authorisationServerId",
		"client.client_id",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"directory.discoveryUrl"
	}
)
public class FvpConsentsApiPfPjSupportTestModuleV3n extends AbstractFvpDcrXConsentsTestModule {

	private static final String OUTSTANDING_CONSENT_ID_ENV_KEY = "pf_pj_outstanding_consent_id";

	@Override
	protected Class<? extends AbstractGetXFromAuthServer> getConsentEndpoint() {
		return GetConsentV3Endpoint.class;
	}

	@Override
	protected Class<? extends AbstractCondition> setConsentScopeOnTokenEndpointRequest() {
		return SetConsentsScopeOnTokenEndpointRequest.class;
	}

	@Override
	protected void insertConsentProdValues() {}

	@Override
	protected void runTests() {
		eventLog.startBlock("Read the PF and PJ Account Flags");
		callAndStopOnFailure(GetDeclaredProductTypesFromDirectory.class);
		eventLog.endBlock();

		eventLog.startBlock("Load the Consents API V3-3-1 Specification");
		callAndStopOnFailure(LoadConsentsV3n3SpecInEnvironment.class);
		eventLog.endBlock();

		runHolderTypeScenario(ConsentHolderType.PERSONAL);
		runHolderTypeScenario(ConsentHolderType.BUSINESS);
	}

	private void runHolderTypeScenario(ConsentHolderType holderType) {
		env.putString(ConsentHolderType.ENV_KEY, holderType.name());

		eventLog.startBlock(String.format("Create the %s holder consent", holderType.label()));
		callAndStopOnFailure(PrepareHolderTypeConsent.class);
		repeatSequence(this::postConsentSequence)
			.untilTrue(CheckConsentResponseWasNot529.ENV_KEY)
			.times(3)
			.run();
		rememberOutstandingConsent();

		eventLog.startBlock(String.format("Evaluate the %s holder consent", holderType.label()));
		callAndContinueOnFailure(EnsureHolderTypeSharingMatchesDirectoryFlag.class, Condition.ConditionResult.FAILURE);
		eventLog.endBlock();

		deleteOutstandingConsent(String.format("Delete the %s holder consent", holderType.label()));

		env.removeNativeValue(ConsentHolderType.ENV_KEY);
	}

	private ConditionSequence postConsentSequence() {
		return sequenceOf(
			exec().removeObject("consent_endpoint_response_full"),
			condition(PrepareToPostConsentRequest.class),
			condition(CreateEmptyResourceEndpointRequestHeaders.class),
			condition(CreateRandomFAPIInteractionId.class),
			condition(AddFAPIInteractionIdToResourceEndpointRequest.class),
			condition(BuildPostConsentsV3n3Request.class),
			condition(CopyBuiltRequestBodyToConsentEndpointRequest.class),
			condition(FAPIBrazilAddExpirationToConsentRequest.class),
			condition(SetContentTypeApplicationJson.class),
			condition(CallConsentEndpointWithBearerTokenAnyHttpMethod.class).dontStopOnFailure().onFail(Condition.ConditionResult.FAILURE),
			condition(CheckConsentResponseWasNot529.class),
			condition(PauseBeforeRetryingConsentOn529.class)
		);
	}

	private boolean consentWasCreated() {
		Integer status = env.getInteger("consent_endpoint_response_full", "status");
		return status != null && status == 201;
	}

	private void rememberOutstandingConsent() {
		env.removeNativeValue(OUTSTANDING_CONSENT_ID_ENV_KEY);
		if (!consentWasCreated()) {
			return;
		}
		String consentId = createdConsentId();
		if (consentId != null) {
			env.putString(OUTSTANDING_CONSENT_ID_ENV_KEY, consentId);
		}
	}

	private String createdConsentId() {
		JsonElement body;
		try {
			Optional<JsonElement> parsed = BodyExtractor.bodyFrom(env, "consent_endpoint_response_full");
			if (parsed.isEmpty()) {
				return null;
			}
			body = parsed.get();
		} catch (ParseException | RuntimeException e) {
			return null;
		}
		if (!body.isJsonObject()) {
			return null;
		}
		JsonElement data = body.getAsJsonObject().get("data");
		if (data == null || !data.isJsonObject()) {
			return null;
		}
		JsonElement consentId = data.getAsJsonObject().get("consentId");
		if (consentId == null || !consentId.isJsonPrimitive() || !consentId.getAsJsonPrimitive().isString()) {
			return null;
		}
		return OIDFJSON.getString(consentId);
	}

	private void deleteOutstandingConsent(String blockTitle) {
		String consentId = env.getString(OUTSTANDING_CONSENT_ID_ENV_KEY);
		if (consentId == null) {
			return;
		}
		eventLog.startBlock(blockTitle);
		env.putString("consent_id", consentId);
		callAndContinueOnFailure(PrepareToFetchConsentRequest.class, Condition.ConditionResult.FAILURE);
		callAndContinueOnFailure(PrepareToDeleteConsent.class, Condition.ConditionResult.FAILURE);
		callAndContinueOnFailure(CreateRandomFAPIInteractionId.class, Condition.ConditionResult.FAILURE);
		callAndContinueOnFailure(AddFAPIInteractionIdToResourceEndpointRequest.class, Condition.ConditionResult.FAILURE);
		callAndContinueOnFailure(CallConsentEndpointWithBearerTokenAnyHttpMethod.class, Condition.ConditionResult.FAILURE);
		env.removeNativeValue(OUTSTANDING_CONSENT_ID_ENV_KEY);
		eventLog.endBlock();
	}

	@Override
	public void cleanup() {
		deleteOutstandingConsent("Delete a consent left behind by an interrupted scenario");
		super.cleanup();
	}
}
