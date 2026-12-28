package net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.customerData;

import net.openid.conformance.openbanking_brasil.OBBProfile;
import net.openid.conformance.openbanking_brasil.testmodules.alphanumericCnpj.AbstractAlphanumericCnpjTestModule;
import net.openid.conformance.openbanking_brasil.testmodules.customerAPI.PrepareToGetPersonalFinancialRelationships;
import net.openid.conformance.openbanking_brasil.testmodules.customerAPI.PrepareToGetPersonalQualifications;
import net.openid.conformance.openbanking_brasil.testmodules.customerAPI.RemoveBrazilCnpjFromResource;
import net.openid.conformance.openbanking_brasil.testmodules.support.directory.GetPersonalIdentificationsV2Endpoint;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.customerRegistrationData.v2.PersonalQualificationResponseOASValidatorV2n3;
import net.openid.conformance.openbanking_brasil.testmodules.support.oasValidators.customerRegistrationData.v2.PersonalRelationsResponseOASValidatorV2n3;
import net.openid.conformance.testmodule.PublishTestModule;
import net.openid.conformance.variant.FAPI1FinalOPProfile;
import net.openid.conformance.variant.VariantHidesConfigurationFields;

import java.util.List;

@PublishTestModule(
	testName = "customer-personal_api_alphanumeric_cnpj_test-module_v2-3",
	displayName = "customer-personal_api_alphanumeric_cnpj_test-module_v2-3",
	summary = """
		Using a Software Statement from Open Finance Brasil - CNPJ Test org, register a new client on the target authorization server and perform an authorization flow. Note that this test overrides the 'alias' value in the configuration, so you may see your test being interrupted if other users are testing.

		**Prerequisites:** Must return at least one employer linked to the customer with an alphanumeric CNPJ. Must list at least one alphanumeric CNPJ of an employer received through salary portability requested by the customer. Must have an alphanumeric CNPJ for the paycheck bank (banco-folha).

		- Perform a DCR on the provided authorization server
		- Expect a successful registration granting the requested scopes
		- Create a consent with personal permissions (CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ, CUSTOMERS_PERSONAL_ADITTIONALINFO_READ, RESOURCES_READ)
		- Expect status 201
		- Call GET /personal/qualifications
		- Expect status 200
		- Validate response: employers/cnpjCpf field must return alphanumeric CNPJ
		- Call GET /personal/financial-relations
		- Expect status 200
		- Validate response: employerCnpjCpf and paycheckBankCnpj fields must return alphanumeric CNPJs
		- Delete the registered client
		""",
	profile = OBBProfile.OBB_PROFIlE_PHASE2_VERSION2,
	configurationFields = {
		"server.discoveryUrl"
	}
)
@VariantHidesConfigurationFields(parameter = FAPI1FinalOPProfile.class, value = "openbanking_brazil", configurationFields = {
	"client.org_jwks",
	"resource.brazilPixPayment",
	"directory.client_id",
	"resource.brazilCnpj"
})
public class CustomerPersonalDataAlphanumericCnpjTestModuleV2n3 extends AbstractAlphanumericCnpjTestModule {

	@Override
	protected String getModuleScope() {
		return "openid consents customers resources";
	}

	@Override
	protected void performAuthorizationFlow() {
		performConsentCreationAndRedirect("Create consent with personal permissions", () -> {
			callAndStopOnFailure(RemoveBrazilCnpjFromResource.class);
			env.putString("consent_permissions", "CUSTOMERS_PERSONAL_IDENTIFICATIONS_READ CUSTOMERS_PERSONAL_ADITTIONALINFO_READ RESOURCES_READ");
		});
	}

	@Override
	protected void runTests() {
		resolveResourceUrlFromRegisteredEndpoint(GetPersonalIdentificationsV2Endpoint.class);
		runInBlock("Validate GET /personal/qualifications response", () -> {
			callResourceEndpointAndValidateCnpj(
				PrepareToGetPersonalQualifications.class,
				PersonalQualificationResponseOASValidatorV2n3.class,
				List.of(),
				List.of("$.data.employers[*].cnpjCpf")
			);
			ensureAtLeastOneAlphanumericCnpjFound("$.data.employers[*].cnpjCpf");
		});

		runInBlock("Validate GET /personal/financial-relations response", () -> {
			callResourceEndpointAndValidateCnpj(
				PrepareToGetPersonalFinancialRelationships.class,
				PersonalRelationsResponseOASValidatorV2n3.class,
				List.of(),
				List.of(
					"$.data.paychecksBankLink[*].employerCnpjCpf",
					"$.data.paychecksBankLink[*].paycheckBankCnpj"
				)
			);
			ensureAtLeastOneAlphanumericCnpjFound("$.data.paychecksBankLink[*].employerCnpjCpf");
			ensureAtLeastOneAlphanumericCnpjFound("$.data.paychecksBankLink[*].paycheckBankCnpj");
		});
	}

}