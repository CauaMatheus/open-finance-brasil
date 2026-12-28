package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.loans.v2n7;

import com.google.gson.JsonObject;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.loans.AbstractGetLoansScheduledInstalmentsOASValidator;
import net.openid.conformance.testmodule.OIDFJSON;


public class GetLoansScheduledInstalmentsV2n7OASValidator extends AbstractGetLoansScheduledInstalmentsOASValidator {

	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/openBanking/loans/loans-v2.7.0.yml";
	}

	@Override
	protected void assertData(JsonObject data) {
		super.assertData(data);

		int paidInstalments = OIDFJSON.getInt(data.get("paidInstalments"));
		int pastDueInstalments = OIDFJSON.getInt(data.get("pastDueInstalments"));
		int dueInstalments = OIDFJSON.getInt(data.get("dueInstalments"));

		assertFieldHasValueWhenPresent(
			data,
			"totalNumberOfInstalments",
			paidInstalments + dueInstalments + pastDueInstalments
		);
	}
}
