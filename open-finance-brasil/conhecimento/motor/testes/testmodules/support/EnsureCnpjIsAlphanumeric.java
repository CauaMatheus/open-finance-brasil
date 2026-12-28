package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.jayway.jsonpath.JsonPath;
import com.jayway.jsonpath.PathNotFoundException;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.BodyExtractor;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;
import net.openid.conformance.util.JWTUtil;

import java.text.ParseException;
import java.util.regex.Pattern;

public class EnsureCnpjIsAlphanumeric extends AbstractCondition {
	static final Pattern ALPHANUMERIC_CNPJ = Pattern.compile("^(?=[0-9A-Z]*[A-Z])[0-9A-Z]{12}[0-9]{2}$");


	@Override
	@PreEnvironment(required = "resource_endpoint_response_full", strings = "cnpj_path")
	public Environment evaluate(Environment env) {
		JsonObject response = env.getObject("resource_endpoint_response_full");
		String bodyStr = OIDFJSON.getString(response.get("body"));

		JsonElement responseBody;
		try {
			if (BodyExtractor.isJwt(bodyStr)) {
				JsonObject jwt = JWTUtil.jwtStringToJsonObjectForEnvironment(bodyStr);
				responseBody = jwt.getAsJsonObject("claims");
			} else {
				responseBody = JsonParser.parseString(bodyStr).getAsJsonObject();
			}
		} catch (ParseException e) {
			throw error("Could not parse response body as JWT", e, args("body", bodyStr));
		}

		String cnpjPath = env.getString("cnpj_path");

		JsonElement result;
		try {
			result = JsonPath.read(responseBody, cnpjPath);
		} catch (PathNotFoundException e) {
			throw error("Could not find cnpjNumber at path in response body", args("path", cnpjPath));
		}

		if (result.isJsonArray()) {
			for (JsonElement el : result.getAsJsonArray()) {
				validateCnpj(OIDFJSON.getString(el), cnpjPath);
			}
		} else {
			validateCnpj(OIDFJSON.getString(result), cnpjPath);
		}

		logSuccess("All CNPJs at path are alphanumeric", args("path", cnpjPath));
		return env;
	}

	private void validateCnpj(String cnpj, String path) {
		if (!ALPHANUMERIC_CNPJ.matcher(cnpj).matches()) {
			throw error("CNPJ is not alphanumeric", args("cnpj", cnpj, "path", path));
		}
	}
}
