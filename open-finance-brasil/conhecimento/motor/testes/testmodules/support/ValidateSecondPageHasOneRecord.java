package net.openid.conformance.openbanking_brasil.testmodules.support;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;
import net.openid.conformance.testmodule.OIDFJSON;

import java.util.Map;

public class ValidateSecondPageHasOneRecord extends ValidateNumberOfRecords {
	@Override
	@PreEnvironment(strings = {"number_of_returned_records_from_page_1", "metaOnlyRequestDateTime"})
	public Environment evaluate(Environment env) {
		prepareRecordData(env);

		if (currentPageNumber != 2) {
			throw error("Page number in the self link is incorrect",
				Map.of("Self link", selfLink,
					"Provided page number", currentPageNumber,
					"Expected page number", 2));
		} else {
			logSuccess("Page number matches the number in the self link");
		}

		if (numberOfReturnedRecords != 1) {
			throw error("Second page must contain exactly 1 record",
				Map.of("Number of returned records", numberOfReturnedRecords,
					"Expected number of records", 1));
		} else {
			logSuccess("Second page contains exactly 1 record");
		}

		JsonElement body = bodyFrom(env, "resource_endpoint_response_full");
		JsonObject links = findByPath(body, "$.links").getAsJsonObject();
		if (links.has("next")) {
			throw error("Second page must be the last page but 'next' link was found",
				Map.of("next", OIDFJSON.getString(links.get("next"))));
		} else {
			logSuccess("Second page is the last page - no 'next' link present");
		}

		return env;
	}
}
