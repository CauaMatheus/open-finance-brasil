package net.openid.conformance.openbanking_brasil.testmodules.customerAPI.testmodule.v2n3;

import com.google.gson.JsonObject;
import net.openid.conformance.condition.Condition;
import net.openid.conformance.condition.client.jsonAsserting.AbstractJsonAssertingCondition;
import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.AbstractCustomerPersonalDataApiTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.support.AddEmployerDataUserToConfig;
import net.openid.conformance.openbanking_brasil.testmodules.support.EnsurePaychecksBankLink;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetPersonalIdentificationsV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.v3.GetConsentV3Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.customerRegistrationData.v2.PersonalIdentificationResponseOASValidatorV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.customerRegistrationData.v2.PersonalQualificationResponseOASValidatorV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.customerRegistrationData.v2.PersonalRelationsResponseOASValidatorV2n3;
import net.openid.conformance.sequence.ConditionSequence;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;
import org.apache.commons.lang3.StringUtils;

@PublishTestModule(
	testName = "customer-personal_api_conditional-employer-data_test-module_v2-3",
	displayName = "Validates the structure of all personal customer data API resources V2-3",
	summary = """
		Validates the structure of all personal Customer Data API Endpoints. This test will simulate that the bank is receiving employer data through a salary account and sharing it at the paychecksBankLink object. This test is conditional for institutions that support Salary Account, and will only be executed if the field "brazilCpf for Employer Data tests" is filled at the config, otherwise it will be skipped.

		- Creates a Consent with the customer personal permissions ("CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ","CUSTOMERS_PERSONAL_ADITTIONALINFO_READ","RESOURCES_READ")
		- Expects a success 201 - Check all of the fields sent on the consent API are spec compliant
		- Calls GET Personal Qualifications resources V2
		- Expects a success 200
		- Calls GET Personal financial relations resources V2
		- Expects a success 200 - Ensure paychecksBankLink field is included in response and validate response
		- Calls GET Personal identifications relations resources V2
		- Expects a success 200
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
		"resource.brazilCpf",
		"resource.employerDataCpf"
	}
)
@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"resource.brazilCnpj", "resource.consentUrl"
})
public class CustomerPersonalConditionalEmployerDataTestModuleV2n3 extends AbstractCustomerPersonalDataApiTestModule {

	@Override
	protected void onConfigure(JsonObject config, String baseUrl) {
		if(StringUtils.isBlank(env.getString("config", "resource.employerDataCpf"))) {
			fireTestSkipped("Employer CPF is empty, the test will be skipped");
		}
		callAndStopOnFailure(AddEmployerDataUserToConfig.class);
		super.onConfigure(config, baseUrl);
	}

	@Override
	protected ConditionSequence getEndpoints() {
		return sequenceOf(
			condition(GetConsentV3Endpoint.class),
			condition(GetPersonalIdentificationsV2Endpoint.class)
		);
	}

	@Override
	protected Class<? extends AbstractJsonAssertingCondition> getPersonalQualificationValidator() {
		return PersonalQualificationResponseOASValidatorV2n3.class;
	}

	@Override
	protected Class<? extends AbstractJsonAssertingCondition> getPersonalRelationsValidator() {
		return PersonalRelationsResponseOASValidatorV2n3.class;
	}

	@Override
	protected Class<? extends AbstractJsonAssertingCondition> getPersonalIdentificationValidator() {
		return PersonalIdentificationResponseOASValidatorV2n3.class;
	}

	@Override
	protected void validatePersonalRelationsResponse() {
		super.validatePersonalRelationsResponse();
		callAndContinueOnFailure(EnsurePaychecksBankLink.class, Condition.ConditionResult.FAILURE);
	}
}
