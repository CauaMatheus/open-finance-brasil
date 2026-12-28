package net.openid.conformance.openbanking_brasil.testmodules.creditOperations.loans.testmodules.v2n7;

import net.openid.conformance.condition.Condition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.creditOperations.loans.testmodules.AbstractLoansApiOperationalLimitsTest;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.loans.v2n7.GetLoansIdentificationV2n7OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.loans.v2n7.GetLoansListV2n7OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.loans.v2n7.GetLoansPaymentsV2n7OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.loans.v2n7.GetLoansScheduledInstalmentsV2n7OASValidator;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.loans.v2n7.GetLoansWarrantiesV2n7OASValidator;
import net.openid.conformance.testmodule.PublishTestModule;


@PublishTestModule(
	testName = "loans_api_operational-limits_test-module_v2-7",
	displayName = "This test will make sure that the server is not blocking access to the APIs as long as the operational limits for the Loans API are considered correctly\n",
	summary = """
		This test will require the user to have set at least two ACTIVE resources on the Loans API.

		This test will make sure that the server is not blocking access to the APIs as long as the operational limits for the Loans API are considered correctly.

		- Make Sure that the fields “Client_id for Operational Limits Test” (client_id for OL) and at least the CPF for Operational Limits (CPF for OL) test have been provided
		- Using the HardCoded clients provided on the test summary link, use the client_id for OL and the CPF/CNPJ for OL passed on the configuration and create a Consent Request sending the Credit Operations permission group - Expect Server to return a 201
		- Return a Success if Consent Response is a 201 containing all permissions required on the scope of the test. Return a Warning and end the test if the consent request returns either a 422 or a 201 without Permission for this specific test.
		- Redirect User to authorize the Created Consent - Expect a successful authorization
		- With the authorized consent id (1), call the GET Loans List API 30 Times - Expect a 200 - Save the first returned ACTIVE resource id (R_1) and the second saved returned active resource id (R_2)
		- With the authorized consent id (1), call the GET Loans Identification API with the saved Resource ID (R_1) 30 Times
		- With the authorized consent id (1), call the GET Loans Warranties API with the saved Resource ID (R_1) 8 Times - Expect a 200 response
		- With the authorized consent id (1), call the GET Loans Scheduled Instalments API with the saved Resource ID (R_1) 30 Times - Expect a 200 response
		- With the authorized consent id (1), call the GET Loans Payments API with the saved Resource ID (R_1) 120 Times - Expect a 200 response
		- Repeat the exact same process done with the first tested resources (R_1) but now, execute it against the second returned Resource (R_2)
		""",
	profile = OBBProfile.OBB_PROFILE,
	configurationFields = {
		"server.discoveryUrl",
		"client.client_id",
		"client.jwks",
		"mtls.key",
		"mtls.cert",
		"mtls.ca",
		"directory.discoveryUrl",
		"resource.brazilCpfOperational",
		"resource.brazilCnpjOperationalBusiness"
	}
)
public class LoansApiOperationalLimitsTestModuleV2n7 extends AbstractLoansApiOperationalLimitsTest {

	@Override
	protected int getNumberOfExecutions() {
		return 30;
	}

	@Override
	protected Class<? extends Condition> contractsResponseValidator() {
		return GetLoansListV2n7OASValidator.class;
	}

	@Override
	protected Class<? extends Condition> contractIdValidator() {
		return GetLoansIdentificationV2n7OASValidator.class;
	}

	@Override
	protected Class<? extends Condition> contractWarrantiesValidator() {
		return GetLoansWarrantiesV2n7OASValidator.class;
	}

	@Override
	protected Class<? extends Condition> contractScheduledInstalmentsValidator() {
		return GetLoansScheduledInstalmentsV2n7OASValidator.class;
	}

	@Override
	protected Class<? extends Condition> contractPaymentsValidator() {
		return GetLoansPaymentsV2n7OASValidator.class;
	}

	@Override
	protected void validateResponse() {
		callResourceEndpointMultipleTimes(getNumberOfExecutions(), "Get Loans List API");
		super.validateResponse();
	}

	@Override
	protected int getNumberOfWarrantiesExecutions() {
		return 8;
	}

	@Override
	protected int getNumberOfPaymentsExecutions() {
		return 120;
	}
}
