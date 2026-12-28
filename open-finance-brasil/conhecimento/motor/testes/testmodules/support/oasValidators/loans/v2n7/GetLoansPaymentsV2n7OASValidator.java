package net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.loans.v2n7;

import com.google.gson.JsonObject;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.loans.AbstractGetLoansPaymentsOASValidator;
import net.openid.conformance.testmodule.Environment;


public class GetLoansPaymentsV2n7OASValidator extends AbstractGetLoansPaymentsOASValidator {

	@Override
	protected String getPathToOpenApiSpec() {
		return "swagger/openBanking/loans/loans-v2.7.0.yml";
	}

	@Override
	protected void assertSchemaSuccessfulResponseAdditionalConstraints(Environment env, JsonObject body) {
		super.assertSchemaSuccessfulResponseAdditionalConstraints(body);
		assertProductSubType(env, body.getAsJsonObject("data"));
	}

	protected void assertProductSubType(Environment env, JsonObject data) {
		String productSubType = env.getString("productSubType");
		if ("CREDITO_PESSOAL_SEM_CONSIGNACAO".equals(productSubType)) {
			if (!data.has("totalRemainingAmount")) {
				throw error(String.format("totalRemainingAmount is required when productSubType is %s", productSubType));
			}

			if (!data.has("lastUpdatedContractOutstandingBalance")) {
				throw error(String.format("lastUpdatedContractOutstandingBalance is required when productSubType is %s", productSubType));
			}
		}
	}
}
