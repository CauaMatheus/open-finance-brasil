package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensureOnlyXFieldWasUpdated;

import com.google.gson.JsonObject;
import net.openid.conformance.testmodule.OIDFJSON;

import java.util.Optional;

public class EnsureOnlyMaximumVariableAmountFieldWasUpdated extends AbstractEnsureOnlyXFieldWasUpdated {

	@Override
	protected void removeAllowedField(JsonObject obj) {
		obj.getAsJsonObject("recurringConfiguration")
			.getAsJsonObject("automatic")
			.remove("maximumVariableAmount");
	}

	@Override
	protected String extractFieldValue(JsonObject obj) {
		try {
			return Optional.ofNullable(obj)
				.map(o -> o.getAsJsonObject("recurringConfiguration"))
				.map(rc -> rc.getAsJsonObject("automatic"))
				.map(auto -> auto.get("maximumVariableAmount"))
				.map(OIDFJSON::getString)
				.orElse(null);
		} catch (Exception e) {
			return null;
		}
	}

	@Override
	protected String getAllowedFieldDescription() {
		return "recurringConfiguration.automatic.maximumVariableAmount";
	}
}
