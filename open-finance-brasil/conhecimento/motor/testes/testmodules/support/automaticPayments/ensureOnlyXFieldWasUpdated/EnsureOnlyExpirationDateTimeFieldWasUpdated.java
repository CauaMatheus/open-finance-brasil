package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.ensureOnlyXFieldWasUpdated;

import com.google.gson.JsonObject;
import net.openid.conformance.testmodule.OIDFJSON;

import java.util.Optional;

public class EnsureOnlyExpirationDateTimeFieldWasUpdated extends AbstractEnsureOnlyXFieldWasUpdated {

	@Override
	protected void removeAllowedField(JsonObject obj) {
		obj.remove("expirationDateTime");
	}

	@Override
	protected String extractFieldValue(JsonObject obj) {
		try {
			return Optional.ofNullable(obj)
				.map(o -> o.get("expirationDateTime"))
				.map(OIDFJSON::getString)
				.orElse(null);
		} catch (Exception e) {
			return null;
		}
	}

	@Override
	protected String getAllowedFieldDescription() {
		return "expirationDateTime";
	}
}
