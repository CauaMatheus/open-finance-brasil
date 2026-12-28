package net.openid.conformance.openbanking_brasil.testmodules.support.sequences;

import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.condition.client.EnsureContentTypeApplicationJwt;
import net.openid.conformance.condition.client.EnsureContentTypeJson;
import net.openid.conformance.condition.client.ExtractSignedJwtFromResourceResponse;
import net.openid.conformance.condition.client.FAPIBrazilGetKeystoreJwksUri;
import net.openid.conformance.condition.client.FAPIBrazilValidateResourceResponseSigningAlg;
import net.openid.conformance.condition.client.FAPIBrazilValidateResourceResponseTyp;
import net.openid.conformance.openbanking_brasil.condition.CachedFetchServerKeys;
import net.openid.conformance.condition.client.ValidateResourceResponseJwtClaims;
import net.openid.conformance.condition.client.ValidateResourceResponseSignature;
import net.openid.conformance.openbanking_brasil.testmodules.support.ensureResponseCode.ExpectedHttpStatus;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.OpenApiValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.BodyExtractor;
import net.openid.conformance.sequence.AbstractConditionSequence;
import net.openid.conformance.testmodule.Environment;

import java.lang.reflect.InvocationTargetException;

public class OpenApiValidatorSequence extends AbstractConditionSequence {
	private final Class<? extends OpenApiValidator> validatorClass;
	private final Class<? extends Condition> ensureStatusClass;

	public OpenApiValidatorSequence(Class<? extends Condition> ensureStatusClass, Class<? extends OpenApiValidator> validatorClass) {
		this.ensureStatusClass = ensureStatusClass;
		this.validatorClass = validatorClass;
	}

	@Override
	public void evaluate() {
		OpenApiValidator.PayloadEnvKey payloadKey = OpenApiValidator.PayloadEnvKey.FULL_RESPONSE_ENV_KEY;
		try {
			payloadKey = this.validatorClass.getDeclaredConstructor().newInstance().payloadEnvKey();
		} catch (InstantiationException | IllegalAccessException | InvocationTargetException | NoSuchMethodException e) {
			ex(e);
		}

		call(exec().startBlock(String.format("Expect %s - Validate the response according to the specification", getHttpStatus())));
		// Setup.
		call(exec().mapKey("endpoint_response", payloadKey.getKey()));
		callAndStopOnFailure(AddOpenApiValidatorSequenceSkips.class, Condition.ConditionResult.FAILURE);
		call(exec().unmapKey("endpoint_response"));
		call(condition(FAPIBrazilGetKeystoreJwksUri.class).skipIfStringsMissing("response_is_jwt", "org_server_jwks_is_missing"));
		call(exec().mapKey("server", "org_server"));
		call(exec().mapKey("server_jwks", "org_server_jwks"));
		call(condition(CachedFetchServerKeys.class).skipIfStringsMissing("response_is_jwt", "org_server_jwks_is_missing"));
		call(exec().unmapKey("server"));
		call(exec().unmapKey("server_jwks"));
		// Validate status code.
		call(exec().mapKey("endpoint_response", payloadKey.getKey()));
		call(condition(this.ensureStatusClass));
		call(exec().unmapKey("endpoint_response"));
		// JWT Validation.
		call(exec().mapKey("endpoint_response", payloadKey.getKey()));
		call(exec().mapKey("endpoint_response_jwt", "consent_endpoint_response_jwt"));
		call(condition(EnsureContentTypeApplicationJwt.class).requirement("BrazilOB-6.1").skipIfStringMissing("response_is_jwt"));
		call(condition(ExtractSignedJwtFromResourceResponse.class).requirement("BrazilOB-6.1").skipIfStringMissing("response_is_jwt"));
		call(condition(FAPIBrazilValidateResourceResponseSigningAlg.class).requirement("BrazilOB-6.1").skipIfStringMissing("response_is_jwt"));
		call(condition(FAPIBrazilValidateResourceResponseTyp.class).requirement("BrazilOB-6.1").skipIfStringMissing("response_is_jwt"));
		call(condition(ValidateResourceResponseSignature.class).requirement("BrazilOB-6.1").skipIfStringMissing("response_is_jwt"));
		call(condition(ValidateResourceResponseJwtClaims.class).requirement("BrazilOB-6.1").skipIfStringMissing("response_is_jwt"));
		call(exec().unmapKey("endpoint_response"));
		call(exec().unmapKey("endpoint_response_jwt"));
		// JSON Validation.
		call(exec().mapKey("endpoint_response", payloadKey.getKey()));
		call(condition(EnsureContentTypeJson.class).requirement("BrazilOB-6.1").skipIfStringMissing("response_is_json"));
		call(exec().unmapKey("endpoint_response"));
		// OAS Validation.
		callAndContinueOnFailure(this.validatorClass, Condition.ConditionResult.FAILURE);
		call(exec().endBlock());
	}

	public static class AddOpenApiValidatorSequenceSkips extends AbstractCondition {
		@PreEnvironment(required = {"endpoint_response"})
		@Override
		public Environment evaluate(Environment env) {
			env.removeNativeValue("response_is_jwt");
			env.removeNativeValue("response_is_json");
			env.removeNativeValue("org_server_jwks_is_missing");

			var isJwt = BodyExtractor.isJwt(env, "endpoint_response");
			log("Identified response body of type " + (isJwt ? "jwt" : "json"));
			env.putString(isJwt ? "response_is_jwt" : "response_is_json", "true");
			if (env.getObject("org_server_jwks") == null) {
				log("Organization JWKS not loaded yet");
				env.putString("org_server_jwks_is_missing", "true");
			} else {
				log("Organization JWKS already loaded");
			}
			return env;
		}
	}

	private String getHttpStatus() {
		ExpectedHttpStatus ann = ensureStatusClass.getAnnotation(ExpectedHttpStatus.class);
		return ann != null ? ann.value() : ensureStatusClass.getSimpleName();
	}

}
