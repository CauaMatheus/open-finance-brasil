package net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createPatchConsentEdition.fvp;

import com.google.gson.JsonObject;
import net.openid.conformance.openbanking_brasil.testmodules.support.automaticPayments.createPatchConsentEdition.AbstractCreatePatchRecurringConsentsForEditionRequestBody;
import net.openid.conformance.util.JsonObjectBuilder;

import java.util.Map;

public abstract class AbstractCreateFvpRiskSignalsPatchRecurringConsentsForEditionRequestBody extends AbstractCreatePatchRecurringConsentsForEditionRequestBody {

	@Override
	protected JsonObject getRiskSignals() {
		return new JsonObjectBuilder()
			.addField("deviceId", "7f4e2c1d8a6b3f09")
			.addField("isRootedDevice", false)
			.addField("screenBrightness", 128)
			.addField("elapsedTimeSinceBoot", 86400000)
			.addField("osVersion", "1.2")
			.addField("userTimeZoneOffset", "-03")
			.addField("language", "pt")
			.addField("accountTenure", "2024-12-17")
			.addFields("screenDimensions", Map.of(
				"height", 2340,
				"width", 1080
			)).build();
	}
}
