package net.openid.conformance.openbanking_brasil.testmodules.support;

import net.openid.conformance.condition.PreEnvironment;
import net.openid.conformance.testmodule.Environment;

import java.util.Map;

public class ValidateSecondPageHasAtLeastOneRecord extends ValidateNumberOfRecords {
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

		if (numberOfReturnedRecords < 1) {
			throw error("Second page must contain at least 1 record",
				Map.of("Number of returned records", numberOfReturnedRecords));
		} else {
			logSuccess("Second page contains at least 1 record");
		}
		return env;
	}
}
