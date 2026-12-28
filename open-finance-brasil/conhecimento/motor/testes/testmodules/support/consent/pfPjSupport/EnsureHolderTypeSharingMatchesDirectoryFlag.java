package net.openid.conformance.openbanking_brasil.testmodules.support.consent.pfPjSupport;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.ciba.CibaProductType;
import net.openid.conformance.openbanking_brasil.testmodules.support.enums.consentsV3.CreateConsent422ErrorEnumV3;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.BodyExtractor;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.text.ParseException;
import java.util.Optional;

public class EnsureHolderTypeSharingMatchesDirectoryFlag extends AbstractCondition {

	private static final String NOT_SHARED_CODE = CreateConsent422ErrorEnumV3.SEM_PERMISSOES_FUNCIONAIS_RESTANTES.toString();

	private static final String RESPONSE_ENV_KEY = "consent_endpoint_response_full";

	@Override
	@PreEnvironment(strings = CibaProductType.DIRECTORY_ENV_KEY)
	public Environment evaluate(Environment env) {
		ConsentHolderType holderType = ConsentHolderType.declared(env)
			.orElseThrow(() -> error(ConsentHolderType.UNDECLARED_ERROR));
		boolean declared = CibaProductType.parseSet(env.getString(CibaProductType.DIRECTORY_ENV_KEY))
			.contains(holderType.productType());

		Integer status = env.getInteger(RESPONSE_ENV_KEY, "status");
		if (status == null) {
			throw error(notRead(holderType, "no response was received from the consents endpoint"));
		}

		JsonObject body = readBody(env, holderType, status);
		JsonArray errors = body.has("errors") && body.get("errors").isJsonArray()
			? body.getAsJsonArray("errors") : new JsonArray();
		boolean shared;

		if (status == 201) {
			JsonArray permissions = readPermissions(holderType, body);
			if (!permissions.contains(new JsonPrimitive(holderType.identificationPermission()))) {
				throw error(notRead(holderType, String.format("the institution returned a 201 without %s",
						holderType.identificationPermission())),
					args("status", status, "returned_permissions", permissions));
			}
			shared = true;
		} else if (status == 422 && hasErrorCode(errors, NOT_SHARED_CODE)) {
			shared = false;
		} else {
			throw error(notRead(holderType, String.format("the institution returned a %d", status)),
				args("status", status, "errors", errors));
		}

		String outcome = shared ? "shares" : "does not share";
		String flagState = declared ? "declared" : "not declared";
		if (shared != declared) {
			throw error(String.format("The institution %s the %s holder type, but '%s' is %s in the Directory",
					outcome, holderType.label(), holderType.directoryFlag(), flagState),
				args("status", status, "declared_in_directory", declared, "errors", errors));
		}

		logSuccess(String.format("The institution %s the %s holder type, matching '%s' being %s in the Directory",
				outcome, holderType.label(), holderType.directoryFlag(), flagState),
			args("status", status));
		return env;
	}

	private String notRead(ConsentHolderType holderType, String reason) {
		return String.format("The %s holder scenario could not be read, so it says nothing about '%s': %s",
			holderType.label(), holderType.directoryFlag(), reason);
	}

	private JsonObject readBody(Environment env, ConsentHolderType holderType, int status) {
		Optional<JsonElement> body;
		try {
			body = BodyExtractor.bodyFrom(env, RESPONSE_ENV_KEY);
		} catch (ParseException | RuntimeException e) {
			throw error(notRead(holderType,
					String.format("the institution returned a %d with a body that could not be read", status)),
				e, args("status", status));
		}
		return body.map(JsonElement::getAsJsonObject)
			.orElseThrow(() -> error(notRead(holderType,
					String.format("the institution returned a %d with no body", status)),
				args("status", status)));
	}

	private JsonArray readPermissions(ConsentHolderType holderType, JsonObject body) {
		JsonElement data = body.get("data");
		if (data == null || !data.isJsonObject()) {
			throw error(notRead(holderType, "the institution returned a 201 without a data object"),
				args("status", 201));
		}
		JsonElement permissions = data.getAsJsonObject().get("permissions");
		if (permissions == null || !permissions.isJsonArray()) {
			throw error(notRead(holderType, "the institution returned a 201 without a permissions array"),
				args("status", 201));
		}
		return permissions.getAsJsonArray();
	}

	private boolean hasErrorCode(JsonArray errors, String code) {
		return errors.asList().stream()
			.filter(JsonElement::isJsonObject)
			.map(element -> element.getAsJsonObject().get("code"))
			.filter(value -> value != null && value.isJsonPrimitive() && value.getAsJsonPrimitive().isString())
			.anyMatch(value -> code.equals(OIDFJSON.getString(value)));
	}
}
