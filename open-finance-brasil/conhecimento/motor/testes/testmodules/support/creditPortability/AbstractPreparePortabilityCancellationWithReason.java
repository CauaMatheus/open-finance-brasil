package net.openid.conformance.openbanking_brasil.testmodules.support.creditPortability;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.AbstractCondition;
import net.openid.conformance.condition.PostEnvironment;
import net.openid.conformance.testmodule.Environment;

public abstract class AbstractPreparePortabilityCancellationWithReason extends AbstractCondition {

	@Override
	@PostEnvironment(required = "resource_request")
	public Environment evaluate(Environment env) {

		String rejectedBy = getRejectedBy();
		String type = getRejectionType();
		String additionalInfo = getRejectionTypeAdditionalInfo();

		if (rejectedBy == null || type == null) {
			throw error("Missing required fields", args(
				"rejected_by", rejectedBy,
				"rejection_type", type
			));
		}

		if (type.equals("OUTROS") && (additionalInfo == null || additionalInfo.trim().isEmpty())) {
			throw error("typeAdditionalInfo is required when type is OUTROS");
		}

		JsonObject reason = new JsonObject();
		reason.addProperty("type", type);
		if (type.equals("OUTROS")) {
			reason.addProperty("typeAdditionalInfo", additionalInfo);
		}

		JsonObject data = new JsonObject();
		data.addProperty("rejectedBy", rejectedBy);
		data.add("reason", reason);

		JsonObject request = new JsonObject();
		request.add("data", data);

		env.putObject("resource_request", request);
		logSuccess("Prepared cancellation request with reason", request);

		return env;
	}

	protected String getRejectedBy() {
		return "PROPONENTE";
	}

	protected String getRejectionType() {
		return "CANCELADO_PELO_CLIENTE";
	}

	protected String getRejectionTypeAdditionalInfo() {
		return "Informações adicionais";
	}
}
