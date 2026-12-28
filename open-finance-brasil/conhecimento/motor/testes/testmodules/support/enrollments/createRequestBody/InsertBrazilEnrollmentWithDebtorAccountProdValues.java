package net.openid.conformance.openbanking_brasil.testmodules.support.enrollments.createRequestBody;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.payments.DictHomologKeys;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.util.JsonObjectBuilder;

import java.util.Map;

public class InsertBrazilEnrollmentWithDebtorAccountProdValues extends AbstractCondition {

	@Override
	@PreEnvironment(strings = "enrollment_permissions")
	@PostEnvironment(required = "resource_request_entity_claims")
	public Environment evaluate(Environment env) {
		String[] permissions = env.getString("enrollment_permissions").split("\\W");

		JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder()
			.addFields("data.loggedUser.document", Map.of(
				"identification", DictHomologKeys.PROXY_PRODUCTION_CPF,
				"rel", "CPF")
			)
			.addFields("data.debtorAccount", Map.of(
				"ispb", DictHomologKeys.PROXY_PRODUCTION_ISPB,
				"issuer", DictHomologKeys.PROXY_PRODUCTION_BRANCH_NUMBER,
				"number", DictHomologKeys.PROXY_PRODUCTION_ACCOUNT_NUMBER,
				"accountType", DictHomologKeys.PROXY_PRODUCTION_ACCOUNT_TYPE)
			);

		JsonObject enrollmentsRequest = jsonObjectBuilder.build();
		JsonObject data = enrollmentsRequest.getAsJsonObject("data");
		data.add("permissions", new Gson().toJsonTree(permissions));

		env.putObject("resource_request_entity_claims", enrollmentsRequest);

		logSuccess("Enrollments request body was created and added to environment",
			args("enrollments request body", enrollmentsRequest));

		return env;
	}
}
