package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensureOnlyXFieldWasUpdated;

import com.google.gson.JsonObject;
import net.openid.conformance.testmodule.OIDFJSON;

import java.util.Optional;

public class EnsureOnlyCreditorNameFieldWasUpdated extends AbstractEnsureOnlyXFieldWasUpdated {

	@Override
	protected void removeAllowedField(JsonObject obj) {
		obj.getAsJsonArray("creditors")
			.get(0)
			.getAsJsonObject()
			.remove("name");
	}

	@Override
	protected String extractFieldValue(JsonObject obj) {
		try {
			return Optional.ofNullable(obj)
				.map(o -> o.getAsJsonArray("creditors"))
				.filter(arr -> arr.size() > 0)
				.map(arr -> arr.get(0).getAsJsonObject().get("name"))
				.map(OIDFJSON::getString)
				.orElse(null);
		} catch (Exception e) {
			return null;
		}
	}

	@Override
	protected String getAllowedFieldDescription() {
		return "creditors.name";
	}
}

