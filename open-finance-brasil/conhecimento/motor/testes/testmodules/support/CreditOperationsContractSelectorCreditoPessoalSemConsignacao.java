package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.openbanking_brasil.testmodules.support.paymentsv2.BodyExtractor;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.text.ParseException;
import java.util.Optional;

public class CreditOperationsContractSelectorCreditoPessoalSemConsignacao extends AbstractCondition {

	@Override
	@PreEnvironment(required = "resource_endpoint_response_full")
	@PostEnvironment(strings = "contractId")
	public Environment evaluate(Environment env) {
		JsonObject body;
		try {
			body = OIDFJSON.toObject(
				BodyExtractor.bodyFrom(env, "resource_endpoint_response_full")
					.orElseThrow(() -> error("Could not extract body from response"))
			);
		} catch (ParseException e) {
			throw error("Could not parse body");
		}

		JsonArray data = Optional.ofNullable(body.get("data")).orElse(new JsonArray()).getAsJsonArray();
		if(data.isEmpty()) {
			throw error("Data field is empty, no further processing required.");
		}

		for(JsonElement element : data){
			JsonObject contractObject = element.getAsJsonObject();
			if(contractObject.has("productSubType") && OIDFJSON.getString(contractObject.get("productSubType")).equals("CREDITO_PESSOAL_SEM_CONSIGNACAO")){
				String contractId = OIDFJSON.getString(contractObject.get("contractId"));
				String productSubType = OIDFJSON.getString(contractObject.get("productSubType"));
				env.putString("productSubType", productSubType);
				env.putString("contractId", contractId);
				logSuccess("Retrieved contract ID from response list");
				return env;
			}
		}
		throw error("No contract with productSubType set as CREDITO_PESSOAL_SEM_CONSIGNACAO, no further processing required.");
	}

}
