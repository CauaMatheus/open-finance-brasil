package net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.openData;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.AbstractNoAuthAlphanumericCnpjTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetInvestmentsBankFixedIncomesEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetInvestmentsFundsEndpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.investments.bankFixedIncomes.v1n1.GetInvestmentsBankFixedIncomesOASValidatorV1n1;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.investments.funds.v1n1.GetInvestmentsFundsOASValidatorV1n1;
import net.openid.conformance.testmodule.PublishTestModule;

import java.util.List;

@PublishTestModule(
	testName = "opendata-investments_api_alphanumeric_cnpj_test-module_v1-1",
	displayName = "opendata-investments_api_alphanumeric_cnpj_test-module_v1-1",
	summary = """
		To run this module the institution must have a data set containing alphanumeric CNPJs with both letters and numbers.

		Endpoint calls will only be made to endpoints registered in the Directory. Otherwise, the call will be skipped.

		- Call GET /funds without authentication
		- Expect status 200
		- Validate response — at least one record must return cnpjNumber (fund), admin.cnpjNumber and fundManager.cnpjNumber as alphanumeric CNPJs
		- Call GET /bank-fixed-incomes without authentication
		- Expect status 200
		- Validate response — at least one record must return issuerInstitutionCnpjNumber (a third-party issuer) as an alphanumeric CNPJ
		""",
	profile = OBBProfile.OBB_PROFILE_ALPHANUMERIC_CNPJ

)
public class OpenDataInvestmentsAlphanumericTestModuleV1n1 extends AbstractNoAuthAlphanumericCnpjTestModule {
	@Override
	protected void runTests() {
		runInBlock("Validate Investments Funds response", () -> callResourceEndpointAndValidateCnpj(
				GetInvestmentsFundsEndpoint.class,
				GetInvestmentsFundsOASValidatorV1n1.class,
				List.of(),
				List.of("$.data[*].cnpjNumber", "$.data[*].admin.cnpjNumber", "$.data[*].fundManager.cnpjNumber")));
		runInBlock("Validate Investments Bank Fixed Incomes response", () -> callResourceEndpointAndValidateCnpj(
				GetInvestmentsBankFixedIncomesEndpoint.class,
				GetInvestmentsBankFixedIncomesOASValidatorV1n1.class,
				List.of(),
				List.of("$.data[*].issuerInstitutionCnpjNumber")));
	}
}
